var BizTrendManager = (function() 
{
	var m_PlotArr = new Array();

	var m_nAxisX = 5;
	var m_nAxisY = 4;
	var m_nLineTypeX = 1;
	var m_nLineTypeY = 1;

	var m_fWidth, m_fHeight, m_fFontHeight;
	var m_drawContext;

	var m_tEnd = new Date(), m_tStart = new Date(m_tEnd);
	var m_nSpanMin = 2 * 60 * 24;
	var m_nTimeOffset = 3600 * 24 * 365;
	var m_nTagIndex = 0;

	var m_tagList = new Array();
	this.m_Undo = new Array();

	var m_ptDragTime = { 'x': 0, 'y': 0 };
	var m_ptDragChart = { 'x': 0, 'y': 0 };
	var m_rectSelect = { 'x' : 0, 'y' : 0, 'width' : 0, 'height' : 0 };

	this.m_Font = '12px Arial';
	this.m_bgColor = "#484E5C";
	this.m_txtColor = "#FFFFFF";
	this.m_lineColor = "rgba(255, 255, 255, 1.0)";
	this.m_gridColor = "rgba(255, 255, 255, 0.2)";

	var m_MinMax = new Array(), m_MeanStd = new Array();

	var m_nTrendType = 0;

	var m_timeLock = true;

	// Multiple Trend에서만 사용하는 속성
	var m_bFull = false;
	var m_nActiveMatrix = -1;
	var m_DoShrink = { 'x': 0, 'y': 0, 'img' : null };
	var m_DoEnlargement = { 'x': 0, 'y': 0, 'img' : null };
	var m_DoChangeChart = { 'x': 0, 'y': 0, 'img' : null };
	////////////////////////////////////

	var m_Indicator = [ null, null];

	// DrawAll은 초당, RequestValues는 0.1초간격으로 요청 하기 위한 변수
	var m_nTick = 0;

	// 그리드 형태의 챠트를 그리기 위한 64 개의 column및row정보
	var s_pColumns = 
		[
			0, 1, 2, 3, 2, 3, 3, 4, 4, 5,
			5, 4, 4, 5, 5, 5, 6, 6, 6, 5,
			5, 6, 6, 6, 6, 6, 6, 6, 6, 6,
			6, 6, 6, 6, 6, 6, 6, 6, 6, 6,
			6, 6, 7, 7, 7, 7, 7, 7, 7, 7,
			7, 7, 7, 7, 7, 7, 8, 8, 8, 8,
			8, 8, 8, 8
		];
	var s_pRows	= 
		[
			0, 1, 1, 1, 2, 2, 2, 2, 2, 2,
			2, 3, 3, 3, 3, 3, 3, 3, 3, 4,
			4, 4, 4, 4, 4, 5, 5, 5, 5, 5,
			5, 6, 6, 6, 6, 6, 6, 7, 7, 7,
			7, 7, 7, 7, 7, 7, 7, 7, 7, 8,
			8, 8, 8, 8, 8, 8, 8, 8, 8, 8,
			8, 8, 8, 8
		];

	///////////////////////////////////////////////////////////////////////////
	// 데이터 최소, 최대, 평균 표준편차 계산함수
	// Factorial		: 팩토리얼 값을 계산한다.
	// Gaussian			: 정규분포 확율을 구한다.
	// CalcMinMax		: 모든 태그의 최소, 최대 값을 구한다.
	// CalcMean			: 주어진 데이터의 평균을 구한다
	// CalcStdDev		: 주어진 데이터의 표준편차를 구한다.

	var Factorial = function(x)
	{
		var fac = 1;
		while(x > 0)
		{
			fac *= x;
			x = x - 1;
		}
		return fac;
	}

	var Comnination = function(n, r)
	{
		return Factorial(n) / (Factorial(r) * Factorial(n - r));
	}

	var CorelationalCoefficient = function(values1, values2)
	{
		var fMean1 = CalcMean(values1);
		var fMean2 = CalcMean(values2);

		var fStd1 = CalcStdDev(values1, fMean1);
		var fStd2 = CalcStdDev(values2, fMean2);

		var sum = 0;
		for(var idx in values1)
			sum += (values1[idx].value - fMean1) * (values2[idx].value - fMean2);
		var cov = sum / values1.length;

		return cov / (fStd1 * fStd2);
	}

	var CalcRegression = function(values1, values2)
	{
		var fMean1 = CalcMean(values1);
		var fMean2 = CalcMean(values2);

		var v = CalcVariation(values1, fMean1);

		var sum = 0;
		for(var idx in values1)
			sum += (values1[idx].value - fMean1) * (values2[idx].value - fMean2);

		var b1 = sum / v;
		var b0 = fMean2 - b1 * fMean1;

		return {
			'b0' : b0,
			'b1' : b1
		}
	}

	var Gaussian = function(x, mean, s)
	{
		return (1 / (s * Math.sqrt(2 * Math.PI))) * Math.exp( -0.5 * Math.pow((x - mean) / s, 2.0 ));
	}

	var CalcMinMax = function()
	{
		for(var tag of m_tagList)
		{
			if(tag.enable == false) continue;
			if(tag.Values == null) continue;

			var min = null, max = null;
			for(val of tag.Values)
			{
				if(val.tTime < tag.from) continue;
				if(val.tTime > tag.to) continue;

				if(min == null) min = Number(val.value);
				if(max == null) max = Number(val.value);

				min = Math.min(min, val.value);
				max = Math.max(max, val.value);
			};

			m_MinMax[tag.name] = { 'min': min, 'max': max };
		}
	}

	var CalcMean = function(values)
	{
		var nCount = 0, fSum = 0;
		if(typeof values != 'undefined')
		{
			for(var obj of values)
			{
				if(obj.tTime < m_tStart) continue;
				if(obj.tTime > m_tEnd) continue;

				nCount++;
				fSum += Number(obj.value);
			}
		}
		return fSum / nCount;
	}

	var CalcVariation = function(values, fMean)
	{
		var fSum = 0;
		if(typeof values != 'undefined')
		{
			for(var obj of values)
			{
				if(obj.tTime < m_tStart) continue;
				if(obj.tTime > m_tEnd) continue;
				
				fSum += Math.pow(Number(obj.value) - fMean,2);
			}

			return fSum;
		}
		else
			return 0;
	}

	var CalcStdDev = function(values, fMean)
	{
		var nCount = 0, fSum = 0;
		if(typeof values != 'undefined')
		{
			for(var obj of values)
			{
				if(obj.tTime < m_tStart) continue;
				if(obj.tTime > m_tEnd) continue;
				
				nCount++;
				fSum += Math.pow(Number(obj.value) - fMean,2);
			}

			return Math.sqrt(fSum / (nCount - 1));
		}
		else
			return 0;
	}

	///////////////////////////////////////////////////////////////////////////
	// 좌표와 값(시간) 변환함수
	var ValueToY = function(val, min, max, top, height)
	{
		var ratio = 1 - (val - min) / (max - min);
		ratio = Math.max(0, ratio);
		ratio = Math.min(1, ratio);
		var y = ratio * height + top;
		y = Math.min(y, top + height);
		y = Math.max(y, top);

		return y;
	}

	var YToValue = function(y, min, max, top, height)
	{
		var ratio = 1 - (y - top) / height;

		return  ratio * (max - min) + min;
	}

	var ValueToX = function(val, min, max, left, width)
	{
		var ratio = (val - min) / (max - min);
		ratio = Math.max(0, ratio);
		ratio = Math.min(1, ratio);
		var x = ratio * width + left;
		x = Math.min(x, left + width);
		x = Math.max(x, left);

		return x;
	}

	var TimeToXEx = function(time, tStart, tEnd, left, width)
	{
		var ratio = (Number(time) - Number(tStart)) / (Number(tEnd) - Number(tStart));
		return ratio * Number(width) + Number(left);
	}

	var TimeToX = function(time, left, width)
	{
		var ratio = (Number(time) - Number(m_tStart)) / (Number(m_tEnd) - Number(m_tStart));
		return ratio * Number(width) + Number(left);
	}

	var XToTime = function(x, left, width)
	{
		var ratio = (x - left) / width;
		var time =	ratio * (Number(m_tEnd) - Number(m_tStart)) + Number(m_tStart);

		return new Date(time);
	}

	var XToTimeEx = function(x, tStart, tEnd, left, width)
	{
		var ratio = (x - left) / width;
		var time =	ratio * (Number(tEnd) - Number(tStart)) + Number(tStart);

		return new Date(time);
	}

	///////////////////////////////////////////////////////////////////////////
	// 각종 계산을 한다.
	// CalcEnabledCount : Enable된 태그의 숫자를 반환한다.
	// SingleMinMax	 : 태그별 min, max중에서 가장 큰 값을 반환한다.
	// CalcTextWidth	: min ~ max 사이의 문자 길이중에서 가장 긴 문자길이의 폭(pixel)을 반납한다.
	// CalcValue		: 보간법을 이용하여 주어진 시간의 값을 반환한다
	// GetIndexAndRect3 : Grid에서 차트를 그릴 경우 선택된 좌표의 태그와 RECT값 반환

	var CalcEnabledCount = function()
	{
		var nCount = 0;
		for(tag of m_tagList)
		{
			if(tag.enable == false) continue;
			nCount++;
		}

		return nCount;
	}

	var SingleMinMax = function(tagList)
	{
		var min = null, max = null;
		for(tagName in m_MinMax)
		{
			var nIndex = tagList.findIndex((item,idx) => { return item.name == tagName; });
			if(nIndex == -1) continue;

			var tag = tagList[nIndex];
			if(tag.enable == false) continue;

			if(min == null)
				min = tag.scaleMin != null ? Number(tag.scaleMin) : m_MinMax[tagName].min;
			else
				min = Math.min(min, tag.scaleMin != null ? Number(tag.scaleMin) : m_MinMax[tagName].min);

			if(max == null)
				max = tag.scaleMax != null ? Number(tag.scaleMax) :m_MinMax[tagName].max;
			else
				max = Math.max(max, tag.scaleMax != null ? Number(tag.scaleMax) : m_MinMax[tagName].max);
		}

		if(min == null) min = 0;
		if(max == null) max = 100;

		return {
			'min' : min,
			'max' : max
		}
	}

	// Y좌료의 Offset을 구하기 위하여 전 태그를 대상으로 Scale Text의 크기를 구한다.
	var GetTextWidth = function()
	{
		var textWidth = 0;
		for(var tag of m_tagList)
		{
			if(tag.enable == false) continue;
			MinMax = m_MinMax[tag.name];
			if(typeof MinMax == 'undefined') continue;

			if(tag.scaleMin != null) MinMax.min = Number(tag.scaleMin);
			if(tag.scaleMax != null) MinMax.max = Number(tag.scaleMax);

			width = CalcTextWidth(0, m_fHeight - m_fFontHeight * 3, MinMax.min, MinMax.max);
			textWidth = Math.max(textWidth, width);
		}

		// 2020.07.13 
		if(textWidth == 0) textWidth = CalcTextWidth(0, m_fHeight - m_fFontHeight * 3, 0, 100);

		return textWidth;
	}

	var CalcTextWidth = function(top, height, min, max)
	{
		var fTop = top + m_fFontHeight;
		var fBottom = (top + height);// - m_fFontHeight * 3;
		var fHeight = fBottom - fTop;

		// 구간 갯수를 계산한다.
		var nCount = fHeight / (m_fFontHeight * 5);
		nCount = nCount >= 10 ? 10 : nCount >= 5  ? 5 : 2;

		var fGap = (max - min) / nCount;

		var TextWidth = 0;
		var pScale = new Array(nCount + 1);
		for(var i = 0; i <= nCount; i++)
		{
			pScale[i] = min + fGap * i;
			var strVal = NumbericFormat(pScale[i], 1, true);
			TextWidth = Math.max(m_drawContext.measureText(strVal).width, TextWidth);
		}

		return TextWidth;
	}

	// values에는 시간정보만 있음
	var CalcValues = function(tag, values)
	{
		var nIndex = 0, time1 = null, time2 = null, val1 = null, val2 = null;
		for(var obj of tag.Values)
		{
			while(true)
			{
				if(Number(obj.tTime) == Number(values[nIndex].tTime))
				{
					values[nIndex].val2 = obj.value;
					nIndex++;
				}
				else if(obj.tTime.getTime() > values[nIndex].tTime.getTime())
				{
					time2 = obj.tTime;
					val2 = obj.value;

					values[nIndex].val2 = (Number(val2) - Number(val1)) / (Number(time2) - Number(time1)) * (Number(values[nIndex].tTime) - Number(time1)) + Number(val1);
					nIndex++;
				}
				else
					break;

				if(values.length <= nIndex) break;
			}

			time1 = obj.tTime;
			val1 = obj.value;

			if(values.length <= nIndex) break;
		}
	}

	var CalcValue = function(tag, time)
	{
		var time1 = null, time2 = null;
		time = new Date(time);

		var val, val1, val2;
		if(tag.Values != null)
		{
			for(var obj of tag.Values)
			{
				var baseTime = new Date(obj.tTime);
				baseTime.setMinutes(baseTime.getMinutes());
				if(baseTime <= time)
				{
					time1 = new Date(baseTime);
					val1 = obj.value;
				}

				if(baseTime > time)
				{
					time2 = new Date(baseTime);
					val2 = obj.value;
					break;
				}
			}

			if(tag.bStep == false)
			{
				if(time1 != null && time2 != null)
				{
					val = (Number(val2) - Number(val1)) / (Number(time2) - Number(time1)) * (Number(time) - Number(time1)) + Number(val1);
				}
			}
			else
			{
				val = Number(val1);
			}

			return val;
		}
	}

	var GetMinMax = function(tag)
	{
		var MinMax = m_MinMax[tag.name];
		if(typeof(MinMax) != 'undefined')
		{
			if(tag.scaleMin != null) MinMax.min = Number(tag.scaleMin);
			if(tag.scaleMax != null) MinMax.max = Number(tag.scaleMax);
		}

		if(m_nTrendType == 0) MinMax = SingleMinMax(m_tagList);

		return MinMax;
	}

	var GetRect = function()
	{
		var rect = null, bottom = 0, right = 0;
		for(var tag of m_tagList)
		{
			if(tag.enable == false) continue;
			if(tag.rect == null) continue;

			if(rect == null) 
				rect = Object.assign({}, tag.rect);
			else
			{
				rect.left = Math.max(rect.left, tag.rect.left);
				rect.top = Math.min(rect.top, tag.rect.top);
				right = Math.max(right, tag.rect.left + tag.rect.width);
				bottom = Math.max(bottom, tag.rect.top + tag.rect.height);
			}
		}

		if(rect != null && right > 0 && bottom > 0)
		{
			rect.width = right - rect.left;
			rect.height = bottom - rect.top;
		}

		return rect;
	}

	// Grid에서 차트를 그릴 경우 선택된 좌표의 태그와 RECT값 반환
	var GetIndexAndRect3 = function(x, y)
	{
		var nCount = 0, tagList = new Array();
		for(var tag of m_tagList)
		{
			if(tag.enable == false) continue;
			if(m_bFull == true && tag.active == false) continue;
			tagList.push(tag);
			nCount++;
		}
		var nCol = s_pColumns[nCount];
		var nRow = s_pRows[nCount];

		var nRowIndex = Math.floor(y / (m_fHeight / nRow));
		if(nRowIndex == nRow - 1 && nCount % nCol != 0) nCol = nCount % nCol;
		var nColIndex = Math.floor(x / (m_fWidth / nCol));

		var nIndex = nRowIndex * s_pColumns[nCount] + nColIndex;
		var left = nColIndex * (m_fWidth / nCol);
		var top = nRowIndex * (m_fHeight / nRow);

		return {
			'index' : nIndex,
			'tag'   : tagList[nIndex],
			'rect'  : { 'left' : left, 'top' : top, 'width' : m_fWidth / nCol, 'height' : m_fHeight / nRow }
		}
	}

	var GetIndexAndRect5 = function(x, y)
	{
		var nCount = 0, tagList = new Array();
		for(var tag of m_tagList)
		{
			if(tag.enable == false) continue;

			if(tag.group in tagList == false) 
			{
				tagList[tag.group] = new Array();
				nCount++;
			}

			tagList[tag.group].push(tag);
		}

		var nCol = s_pColumns[nCount];
		var nRow = s_pRows[nCount];

		var nRowIndex = Math.floor(y / (m_fHeight / nRow));
		if(nRowIndex == nRow - 1 && nCount % nCol != 0) nCol = nCount % nCol;
		var nColIndex = Math.floor(x / (m_fWidth / nCol));

		var nIndex = nRowIndex * s_pColumns[nCount] + nColIndex;
		var left = nColIndex * (m_fWidth / nCol);
		var top = nRowIndex * (m_fHeight / nRow);

		for(var tag of tagList[nIndex+1])
		{
			var rect = { 'left' : left, 'top' : top, 'width' : m_fWidth / nCol, 'height' : m_fHeight / nRow - 40 };
			//곽은지 수정 : multi trend에서도 indicator 나오게 하기 위해
			tag.rect = Object.assign({}, rect );
		}

		return {
			'index' : nIndex,
			'tag'   : tagList[nIndex+1],
			'rect'  : { 'left' : left, 'top' : top, 'width' : m_fWidth / nCol, 'height' : m_fHeight / nRow }
		}
	}

	///////////////////////////////////////////////////////////////////////////
	// 좌표 그리기 함수
	// bScale 값이 true이면 값 표시 
	var DrawAxisXbyTime = function(rect, tTime1, tTime2, bScaleX)
	{
		m_drawContext.beginPath();

		m_drawContext.fillStyle = this.m_txtColor;

		m_drawContext.lineWidth = 1;
		m_drawContext.strokeStyle = this.m_gridColor;

		m_drawContext.save();

		switch(m_nLineTypeX)
		{
			case 1 : break;
			case 2 : m_drawContext.setLineDash([5,15]); break;
		}

		// 구간 갯수를 계산한다.	
		var nCount = rect.width / (m_fFontHeight * 10);
		nCount = nCount >= 10 ? 10 : nCount >= 5  ? 5 : 2;

		// 자동으로 지정되지 않은 경우 설정된 값으로 X축을 그린다.
		if(m_nAxisX != -1 ) nCount = m_nAxisX;

		var tSpan = (tTime2 - tTime1) / (1000 * nCount);
		var tTime = new Date(tTime1);
		var nDay = tTime.getDate();
		var y = rect.top + rect.height + 1.5 * m_fFontHeight;
		for(var i = 0; i <= nCount; i++)
		{
			var x = TimeToX(tTime, rect.left, rect.width);
			m_drawContext.moveTo(x, y - 1 * m_fFontHeight);
			m_drawContext.lineTo(x, rect.top);

			if(bScaleX == true)
			{
				var strDate = tTime.format("yyyy-MM-dd");
				var strTime = tTime.format("HH:mm:ss");
				var nOffsetD = m_drawContext.measureText(strDate).width;
				var nOffsetT = m_drawContext.measureText(strTime).width;

				if(i == 0 || i == nCount || nDay != tTime.getDate())
				{
					var x1 =  x - nOffsetD / 2;
					if(i == 0) x1 += nOffsetD / 2;
					if(i == nCount) x1 -= nOffsetD / 2;

					m_drawContext.fillText(strDate, x1, y);
				}
				nDay = tTime.getDate();
			}

			var x2 =  x - nOffsetT / 2;
			if(i == 0) x2 += nOffsetT / 2;
			if(i == nCount) x2 -= nOffsetT / 2;

			m_drawContext.fillText(strTime, x2, y + m_fFontHeight);

			tTime.setSeconds(tTime.getSeconds() + tSpan);
		}

		m_drawContext.stroke();

		m_drawContext.restore();

		m_drawContext.beginPath();
		m_drawContext.lineWidth = 2;
		m_drawContext.strokeStyle = this.m_lineColor;

		m_drawContext.moveTo(rect.left, rect.top + rect.height);
		m_drawContext.lineTo(rect.left + rect.width, rect.top + rect.height);

		m_drawContext.stroke();
	}

	var DrawAxisXbyValue = function(rect, color, fMin, fMax, bScaleX, bGrid)
	{
		// 구간 갯수를 계산한다.
		var nCount = Math.floor(rect.width / (m_fFontHeight * 10));
		var fGap = (fMax - fMin) / nCount;

		var pScale = new Array(nCount + 1);
		for(var i = 0; i <= nCount; i++) pScale[i] = fMin + fGap * i;

		m_drawContext.beginPath();
		m_drawContext.fillStyle = color;
		m_drawContext.lineWidth = 1;
		m_drawContext.strokeStyle = bGrid == true ? this.m_gridColor : this.m_lineColor;

		var IntervalX = rect.width / nCount;
		var x = rect.left;
		var y = rect.top + rect.height + 1.5 * m_fFontHeight;
		for(var i = 0; i <= nCount; i++)
		{
			var strVal = NumbericFormat(pScale[i], 1, true);

			if(bScaleX == true)
			{
				var nOffset = m_drawContext.measureText(strVal).width;

				var x1 =  x - nOffset / 2;
				if(i == 0 || i == nCount)
				{
					if(i == 0) x1 += nOffset / 2;
					if(i == nCount) x1 -= nOffset / 2;

					m_drawContext.fillText(strVal, x1, y);
				}
				else
					m_drawContext.fillText(strVal, x1, y);
			}

			m_drawContext.moveTo(x, rect.top);
			m_drawContext.lineTo(x, rect.top + rect.height);

			x += IntervalX;
		}
		m_drawContext.stroke();

		m_drawContext.beginPath();
		m_drawContext.lineWidth = 2;
		m_drawContext.strokeStyle = color;

		m_drawContext.moveTo(rect.left, rect.top + rect.height);
		m_drawContext.lineTo(rect.left + rect.width, rect.top + rect.height);

		m_drawContext.stroke();
	}

	var DrawAxisYbyTime = function(rect, tTime1, tTime2, bScale)
	{
	}

	var DrawAxisYbyValue = function(rect, fMin, fMax, color, bScaleY, bGrid, bRight)
	{
		var fTop = rect.top;
		var fBottom = (rect.top + rect.height);

		// 구간 갯수를 계산한다.
		var nCount = rect.height / (m_fFontHeight * 5);
		nCount = nCount >= 10 ? 10 : nCount >= 5  ? 5 : 2;

		// 자동으로 지정되지 않은 경우 설정된 값으로 Y축을 그린다.
		if(m_nAxisY != -1 ) nCount = m_nAxisY;

		var fGap = (fMax - fMin) / nCount;

		var pScale = new Array(nCount + 1);
		for(var i = 0; i <= nCount; i++) pScale[i] = fMin + fGap * i;

		m_drawContext.beginPath();
		m_drawContext.fillStyle = color;
		m_drawContext.lineWidth = 1;
		m_drawContext.strokeStyle = bGrid == true ? this.m_gridColor : this.m_lineColor;
		m_drawContext.save();

		switch(m_nLineTypeY)
		{
			case 1 : break;
			case 2 : m_drawContext.setLineDash([5,15]); break;
		}

		var IntervalY = (fBottom - fTop) / nCount;
		var y = fTop + 4;
		for(var i = nCount; i >= 0; i--)
		{
			var strVal = NumbericFormat(pScale[i], 1, true);

			if(bScaleY == true)
			{
				var x = rect.left - m_drawContext.measureText(strVal).width - m_fFontHeight;
				if(bRight == true) x = rect.left + 8;
				m_drawContext.fillText(strVal, x, y);
			}

			if( i == 0 || i == nCount)
				m_drawContext.moveTo(rect.left + (bRight == true ? 8 : -8), y - 4.0);
			else
				m_drawContext.moveTo(rect.left + (bRight == true ? 4 : -4), y - 4.0);

			if(bGrid == true)
				m_drawContext.lineTo(rect.left + rect.width, y - 4.0);
			else
				m_drawContext.lineTo(rect.left, y - 4.0);

			y += IntervalY;
		}
		m_drawContext.stroke();
		m_drawContext.restore();

		m_drawContext.beginPath();
		m_drawContext.lineWidth = 2;
		m_drawContext.strokeStyle = color;

		m_drawContext.moveTo(rect.left, fTop);
		m_drawContext.lineTo(rect.left, fBottom);

		m_drawContext.stroke();
	}

	var DrawAxisXbyControlchart = function(pXBar, nCount, rc, TextWidth)
	{
		var y = rc.top + rc.height; // + m_fFontHeight;
		var ClassWidth = rc.width / nCount;
		var x = rc.left;

		m_drawContext.beginPath();
		m_drawContext.strokeStyle = this.m_txtColor;
		m_drawContext.moveTo(x, y);
		m_drawContext.lineTo(x + rc.width, y);
		x += ClassWidth / 2;
		var textLimit = rc.left;
		for(var idx in pXBar)
		{
			m_drawContext.moveTo(x, y - 4);
			m_drawContext.lineTo(x, y + 4);
			var textWidth = m_drawContext.measureText(idx).width;
			var textX = x - textWidth / 2;
			if(textX - 2 * m_fFontHeight > textLimit)
			{
				m_drawContext.fillText(idx, textX, y + m_fFontHeight * 1.5);
				textLimit = x + textWidth / 2;
			}

			x += ClassWidth;
		}

		m_drawContext.stroke();
	}

	///////////////////////////////////////////////////////////////////////////
	// 다양한 그래프를 그린다.
	// PlotSeparateLine : 그리드사이의 분리선을 그린다.
	// PlotLimit		: 상, 하한을 표시한다.
	// PlotLineGraph	: 꺽은선 그래프를 그린다.
	// PlotControlLimit : 관리상하한을 그린다.

	var PlotSeparateLine = function(x, y, width, height)
	{
		m_drawContext.beginPath();

		m_drawContext.lineWidth = 4;
		m_drawContext.strokeStyle = "rgba(0, 0, 0, 1)";

		m_drawContext.moveTo(x, y);
		m_drawContext.lineTo(x + width, y + height);
		m_drawContext.stroke();
	}

	var PlotLimit = function(tag, rect, min, max)
	{
		if(tag.limit == true && typeof(tag.low) != 'undefined' && typeof(tag.high) != 'undefined')
		{
			m_drawContext.beginPath();
			m_drawContext.strokeStyle = "rgba(255,0,0, 1.0)";
			m_drawContext.lineWidth = 2;
			if(tag.low != null)
			{
				var y = ValueToY(tag.low, min, max, rect.top, rect.height);

				m_drawContext.moveTo(rect.left, y);
				m_drawContext.lineTo(rect.left + rect.width, y);
			}

			if(tag.high != null)
			{
				var y = ValueToY(tag.high, min, max, rect.top, rect.height);

				m_drawContext.moveTo(rect.left, y);
				m_drawContext.lineTo(rect.left + rect.width, y);
			}
			m_drawContext.stroke();
		}
	}

	var PlotLineGraph = function(tag, min, max, rect)
	{
		m_drawContext.beginPath();
		m_drawContext.lineWidth = tag.boldLine == true ? 3 : 1;
		m_drawContext.strokeStyle = tag.lineColor;

		var prevX = 0, prevY = 0, y = 0;
		var bInit = false, val1 = 'undefined';
		if(tag.Values != null)
		{
			for(var val of tag.Values)
			{
				var tTime = new Date(val.tTime);

				var x =	TimeToXEx(tTime, tag.from, tag.to, rect.left, rect.width);
				if(x > rect.left + rect.width) break;

				if(x < rect.left)
				{
					val1 = val;
					continue;
				}

				prevY = y;
				y = ValueToY(val.value, min, max, rect.top, rect.height);

				if(bInit == false)
				{
					if(val1 == 'undefined')
						m_drawContext.moveTo(x, y);
					else
					{
						var x1 = TimeToXEx(val1.tTime, tag.from, tag.to, rect.left, rect.width);
						var y1 = ValueToY(val1.value, min, max, rect.top, rect.height);

						if(x1 == x)
							m_drawContext.moveTo(x, y);
						else
						{
							// 보간법을 이용하여 시작점의 y 좌료픞 계산한다.
							y1 = (y - y1) * ( rect.left - x1) / (x - x1) + y1;
							m_drawContext.moveTo(rect.left, y1);

							if(tag.bStep == true) m_drawContext.lineTo(x, y1);
							m_drawContext.lineTo(x, y);
						}
					}
				}
				else
				{
					if(tag.bStep == true) m_drawContext.lineTo(x, prevY);
					m_drawContext.lineTo(x, y);
				}

				bInit = true;
			}

			var tLast = XToTimeEx(rect.left + rect.width, tag.from, tag.to,rect.left, rect.width);
			var lastVal = CalcValue(tag, tLast);

			var x = TimeToX(tLast, rect.left, rect.width);
			if(tag.bStep == true)
				m_drawContext.lineTo(x, y);

			var y = ValueToY(lastVal, min, max, rect.top, rect.height);

			//m_drawContext.lineTo(x, y);

			m_drawContext.stroke();
		}
	}

	var PlotControlLimit = function(tag, cl, lcl, ucl, min, max, rect, TextWidth, bDrawSpec)
	{
		var x = rect.left;
		var y1 = ValueToY(cl, min, max, rect.top, rect.height);

		var y2 = ValueToY(ucl, min, max, rect.top, rect.height);
		var y3 = ValueToY(lcl, min, max, rect.top, rect.height);
		var y4 = null, y5 = null;

		if(bDrawSpec == true && tag.high != null) y4 = ValueToY(tag.high, min, max, rect.top, rect.height);
		if(bDrawSpec == true && tag.low != null) y5 = ValueToY(tag.low, min, max, rect.top, rect.height);

		m_drawContext.fillStyle = "rgba(255,200, 200, 0.5)";
		if(y4 != null) m_drawContext.fillRect(x, rect.top + m_fFontHeight, rect.width, y4 - rect.top);
		if(y5 != null) m_drawContext.fillRect(x, y5, rect.width, (rect.top + rect.height) - y5);

		m_drawContext.fillStyle = "rgba(200,255, 200, 0.5)";
		m_drawContext.fillRect(x, y2, rect.width, y3 - y2);

		m_drawContext.beginPath();
		m_drawContext.strokeStyle = tag.lineColor;
		m_drawContext.moveTo(x, y1);
		m_drawContext.lineTo(x + rect.width, y1);
		m_drawContext.stroke();

		var strCL = "CL = " +  NumbericFormat(cl, 3, true);
		var strUCL = "UCL = " +  NumbericFormat(ucl, 3, true);
		var strLCL = "LCL = " +  NumbericFormat(lcl, 3, true);

		var x1 = (x + rect.width) - m_drawContext.measureText(strCL).width - m_fFontHeight;
		var x2 = (x + rect.width) - m_drawContext.measureText(strUCL).width - m_fFontHeight;
		var x3 = (x + rect.width) - m_drawContext.measureText(strLCL).width - m_fFontHeight;

		m_drawContext.fillStyle = this.m_txtColor;
		m_drawContext.fillText(strCL, x1, y1);
		m_drawContext.fillText(strUCL, x2, y2 + m_fFontHeight);
		m_drawContext.fillText(strLCL, x3, y3);

		if(y4 != null)
		{
			var strUSL = "USL = " +  NumbericFormat(Number(tag.high), 3, true);
			m_drawContext.fillText(strUSL, x + m_fFontHeight, y4 + m_fFontHeight);
		}

		if(y5 != null)
		{
			var strLSL = "LSL = " +  NumbericFormat(Number(tag.low), 3, true);
			m_drawContext.fillText(strLSL, x + m_fFontHeight, y5 + m_fFontHeight);
		}
	}

	var PlotControLine = function(tag, pData, min, max, nCount, rect, TextWidth)
	{
		var ClassWidth = rect.width / nCount;
		var x = rect.left + ClassWidth / 2;

		m_drawContext.beginPath();
		m_drawContext.lineWidth = 2;
		m_drawContext.strokeStyle = tag.lineColor;

		var bMove = false;
		for(var idx in pData)
		{
			var y = ValueToY(pData[idx], min, max, rect.top, rect.height);
			if(bMove == false)
			{
				m_drawContext.moveTo(x, y);
				bMove = true;
			}
			m_drawContext.lineTo(x, y);

			x += ClassWidth;
		}
		m_drawContext.stroke();

		x = rect.left + ClassWidth / 2;
		for(var idx in pData)
		{
			var y = ValueToY(pData[idx], min, max, rect.top, rect.height);
			m_drawContext.drawEllipse( x - 3, y - 3, 6, 6, false);
			tag.tooltip.push({ 'x1' : x - 3, 'y1' : y - 3, 'x2' : x + 3, 'y2' : y + 3, 'val' : pData[idx] })

			x += ClassWidth;
		}
	}

	///////////////////////////////////////////////////////////////////////////
	// 다양한 챠트를 그린다.
	// PlotLineChart		 : 라인챠트를 그린다.
	// PlotControlChart		 : 관리도를 그린다.
	// PlotControlChartXBar  : X Bar 관리도를 그린다.
	// PlotControlChartRange : R 관리도를 그린다.

	var PlotLineChart = function(tag, rect, min, max)
	{
		PlotLimit(tag, rect, min, max);
		PlotLineGraph(tag, min, max, rect);
	}

	var PlotHistogramChart = function(tag, rect)
	{
		var rc = Object.assign({}, rect );
		var values = tag.Values;
		if(typeof values != 'undefined')
		{
			var fMean = CalcMean(values), fStd = CalcStdDev(values, fMean);

			var nClassCount = 20;
			var fRange = 6 * fStd, min = fMean - 3 * fStd, max = fMean + 3 * fStd;

			var	fClassWidth = Math.ceil(fRange / nClassCount);
			var pFreq = new Array(nClassCount).fill(0);

			for(var val of values)
			{
				var nIndex = Math.floor((val.value - min) / fClassWidth);
				pFreq[nIndex]++; 
			}

			var nMaxFreq = Math.max(...pFreq);

			var TextWidth1 = CalcTextWidth(0, rc.height, 0, nMaxFreq);
			var TextWidth2 = CalcTextWidth(0, rc.height, 0, 1.0);

			rc.width -= TextWidth1 + TextWidth2;

			var xText = 0, PaneWidth = 0;
			if(rc.width > rc.height * 1.5 && rc.height > m_fFontHeight * 20)
			{
				rc.width -= m_fFontHeight * 15;
				xText =  rc.left + rc.width + TextWidth1 + 2 * m_fFontHeight;
				PaneWidth = m_fFontHeight * 15 - TextWidth1 + 2 * m_fFontHeight;
			}

			rc.top += 2 * m_fFontHeight;
			rc.height -= 4 * m_fFontHeight;
			rc.left += TextWidth1 + 2 * m_fFontHeight;
			DrawAxisYbyValue(rc, 0, nMaxFreq, this.m_lineColor, true, false, false);

			rc.width -= 3 *  m_fFontHeight;
			var fMax = PlotHistogram(tag, rc, this.m_txtColor, tag.lineColor, pFreq, nMaxFreq, {'min' : min, 'max' : max}, fClassWidth, fMean, fStd);

			rc.left = (rect.left + rect.width) - TextWidth2 - m_fFontHeight;
			if(xText > 0) rc.left -= 15 * m_fFontHeight;

			DrawAxisYbyValue(rc, 0, 1.0, this.m_lineColor, true, false, true);

			if(xText > 0 )
			{
				PlotSeparateLine(xText, rc.top, 0, rc.height + m_fFontHeight);
				PlotStatisticalSummary(tag, fMean, fStd, xText + m_fFontHeight, rc.top, PaneWidth);
			}
		}
	}

	var PlotControlChartXBar = function(tag, pXBar, pRange, rect, TextWidth)
	{
		var rc = Object.assign({}, rect);
		rc.height = rc.height * 2 / 3 - m_fFontHeight * 2;

		var min = null, max = null;
		var nCount = 0, sumX = 0, sumR = 0;
		for(var idx in pXBar)
		{
			if(min == null) min = pXBar[idx];
			if(max == null) max = pXBar[idx];

			min = Math.min(min, pXBar[idx]);
			max = Math.max(max, pXBar[idx]);
			sumX += pXBar[idx];
			sumR += pRange[idx];

			nCount++;
		}

		// UCL, CL, LCL계산
		var cl = sumX / nCount;
		var lcl = cl - 0.180 * sumR / nCount;
		var ucl = cl + 0.180 * sumR / nCount;

		min = Math.min(min, lcl);
		max = Math.max(max, ucl);
		if(tag.low != null) min = Math.min(min, tag.low);
		if(tag.high != null) max = Math.max(max, tag.high);

		var range = max - min;
		min = min - range * 0.2;
		max = max + range * 0.2;

		rc.top += m_fFontHeight;
		rc.height -= m_fFontHeight;
		rc.left += TextWidth + m_fFontHeight;
		DrawAxisYbyValue(rc, min, max, this.m_lineColor, true, false, false);
		DrawAxisXbyControlchart(pXBar, nCount, rc, TextWidth);

		PlotControlLimit(tag, cl, lcl, ucl, min, max, rc, TextWidth, true);
		PlotControLine(tag, pXBar, min, max, nCount, rc, TextWidth);
	}

	var PlotControlChartRange = function(tag, pRange, rect, TextWidth)
	{
		var rc = Object.assign( {}, rect);
		rc.top = rc.top + rc.height * 2 / 3;
		rc.height = rc.height * 1 / 3;

		var min = null, max = null;
		var nCount = 0, sumR = 0;
		for(var idx in pRange)
		{
			if(min == null) min = pRange[idx];
			if(max == null) max = pRange[idx];

			min = Math.min(min, pRange[idx]);
			max = Math.max(max, pRange[idx]);

			sumR += pRange[idx];
			nCount++;
		}

		// UCL, CL, LCL계산
		var cl = sumR / nCount;
		var lcl = 0.415 * cl;
		var ucl = 1.585 * cl;

		min = Math.min(min, lcl);
		max = Math.max(max, ucl);

		var range = max - min;
		min = min - range * 0.2;
		max = max + range * 0.2;

		rc.left += TextWidth + m_fFontHeight;
		DrawAxisYbyValue(rc, min, max, this.m_lineColor, true, false, false);
		DrawAxisXbyControlchart(pRange, nCount, rc, TextWidth);

		PlotControlLimit(tag, cl, lcl, ucl, min, max, rc, TextWidth, false);
		PlotControLine(tag, pRange, min, max, nCount, rc, TextWidth);
	}

	var PlotControlChart = function(tag, rect)
	{
		var values = tag.Values;
		if(typeof values != 'undefined')
		{
			var pXBar = new Array(), pRange = new Array();
			var sum = 0, nCount = 0, nMaxCount = 0;
			var nHour = null, min = null, max = null;
			for(var val of values)
			{
				if(val.tTime < m_tStart) continue;
				if(val.tTime > m_tEnd) continue;

				if(min == null) min = val.value;
				if(max == null) max = val.value;
				if(nHour == null) nHour = val.tTime.getHours();

				if(nHour != val.tTime.getHours())
				{
					nHour = val.tTime.getHours();
					sum = nCount = 0;
					min = max = Number(val.value);
				}

				min = Math.min(val.value, min);
				max = Math.max(val.value, max);
				sum = sum + Number(val.value);
				nCount = nCount + 1;
				if(nCount == 20)
				{
					var strTime = val.tTime.format("MM/dd HH:00");

					pXBar[strTime] = sum / nCount;
					pRange[strTime] = max - min;

					nMaxCount = Math.max(nMaxCount, pXBar[strTime]);
				}
			}
		}

		var TextWidth = CalcTextWidth(0, rect.height, 0, nMaxCount);
		var rc = Object.assign({}, rect);

		rc.top += m_fFontHeight;
		rc.height -= 3 * m_fFontHeight;
		rc.left += m_fFontHeight;
		rc.width -= TextWidth + 2 * m_fFontHeight;

		PlotControlChartXBar(tag, pXBar, pRange, rc, TextWidth);
		PlotControlChartRange(tag, pRange, rc, TextWidth);
	}

	var PlotStatisticalSummary = function(tag, fMean, fStd, xText, top, PaneWidth)
	{
		m_drawContext.fillStyle = this.m_txtColor;

		var pTitle = ['Statistical Summary', '', 'Average :', 'Std-dev :', '', 'LSL :', 'USL :', '', 'K :', 'Cp :', 'Cpk :' , 'Cpl :', 'Cpu :'];
		var pValue = ['','', NumbericFormat(fMean, 3, true), NumbericFormat(fStd, 3, true), '', '', '', '', '', '', '', '', ''];

		if(tag.low != null) pValue[5] = NumbericFormat(Number(tag.low), 2, true);
		if(tag.high != null) pValue[6] = NumbericFormat(Number(tag.high), 2, true);
		if(tag.low != null && tag.high != null)
		{
			var K = Math.abs((tag.high + tag.low) / 2 - fMean) / ((tag.high - tag.low) / 2);
			pValue[8] = NumbericFormat(K, 3, true);
			var Cp = (tag.high - tag.low) / (6 * fStd);
			pValue[9] = NumbericFormat(Cp, 3, true);
			pValue[10] = NumbericFormat((1 - K) * Cp, 3, true);
			pValue[11] = NumbericFormat((fMean - tag.low) / (3 * fStd), 3, true);
			pValue[12] = NumbericFormat((tag.high - fMean) / (3 * fStd), 3, true);
		}

		if(tag.low != null && tag.high == null)
			pValue[9] = pValue[10] = pValue[11] = NumbericFormat((fMean - tag.low) / (3 * fStd), 3, true);

		if(tag.high != null && tag.low == null)
			pValue[9] = pValue[10] = pValue[12] = NumbericFormat((tag.high - fMean) / (3 * fStd), 3, true);

		var y = top + 2.5 * m_fFontHeight;
		for(var idx = 0; idx < pTitle.length; idx++)
		{
			var w = m_drawContext.measureText(pTitle[idx]).width;
			var x1 = xText +  PaneWidth / 2 - w;
			var x2 = xText +  PaneWidth / 2 + m_fFontHeight;
			if(idx == 0) x1 = xText;

			m_drawContext.fillText(pTitle[idx], x1, y);
			m_drawContext.fillText(pValue[idx], x2, y);

			y += m_fFontHeight * 1.5;
		}
	}

	var PlotHistogram = function(tag, rect, lineColor, barColor, pFreq, nMaxFreq, MinMax, fClassWidth, fMean, fStd)
	{
		var rc = Object.assign({}, rect);
		var nFreq = pFreq.length;
		var bottom = rc.top + rc.height;
		var fBinWidth = rc.width / nFreq;

		m_drawContext.beginPath();
		m_drawContext.lineWidth = 2;
		m_drawContext.strokeStyle = lineColor;
		m_drawContext.moveTo(rc.left, bottom);
		m_drawContext.lineTo(rc.left + rc.width, bottom);
		m_drawContext.stroke();

		m_drawContext.beginPath();
		m_drawContext.lineWidth = 1;
		m_drawContext.strokeStyle = lineColor;

		var pNormDist = new Array(nFreq);
		var x = rc.left, fValue = MinMax.min, fTextLimit = 0;
		for(var idx = 0; idx <= nFreq; idx++)
		{
			m_drawContext.moveTo(x, bottom - 4);
			m_drawContext.lineTo(x, bottom + 4);

			// 계급값을 출력한다.
			var fClassValue = fValue + fClassWidth / 2;
			var strClassValue = NumbericFormat(fClassValue, 1, true);
			var textWidth = m_drawContext.measureText(strClassValue).width;

			var xText = x + fBinWidth / 2 - textWidth / 2;

			if(xText > fTextLimit && idx < nFreq)
			{
				m_drawContext.fillStyle = lineColor;
				m_drawContext.fillText(strClassValue, xText, bottom + 1.5 * m_fFontHeight);
				fTextLimit = xText + 2 * textWidth; 
			}

			var fBarHeight = pFreq[idx] / nMaxFreq * (rc.height - m_fFontHeight);

			if(idx < nFreq)
			{
				m_drawContext.fillStyle = barColor;
				m_drawContext.fillRect(x + 2, bottom, fBinWidth - 4, -1 * fBarHeight);
				pNormDist[idx] = Gaussian(fClassValue, fMean, fStd);
			}

			tag.tooltip.push({ 'x1' : x + 2, 'y1' : rc.top + rc.height - fBarHeight, 'x2': x + fBinWidth - 2, 'y2': bottom, 'val' : pFreq[idx] })

			x += fBinWidth;
			fValue += fClassWidth;
		}
		m_drawContext.stroke();

		var bInit = false, fMax = 1.0;
		x = rc.left + fBinWidth / 2;

		m_drawContext.beginPath();
		m_drawContext.lineWidth = 2;
		for(var idx = 0; idx < nFreq; idx++)
		{
			var y = (1 - pNormDist[idx] / fMax) * rc.height + rc.top;// + m_fFontHeight;
			if(bInit == false)
			{
				m_drawContext.moveTo(x, y);
				bInit = true;
			}
			else
				m_drawContext.lineTo(x, y);

			x += fBinWidth;
		}

		m_drawContext.stroke();

		return fMax;
	}

	var PlotScatterChart = function(tag1, tag2, MinMax1, MinMax2, rect, color)
	{
		var values = new Array();
		for(var obj of tag1.Values)
		{
			if(obj.tTime < m_tStart) continue;
			if(obj.tTime > m_tEnd) continue;

			values.push({'tTime' : obj.tTime, 'val1' : Number(obj.value), 'val2' : null });
		}

		CalcValues(tag2, values);

		var rc = Object.assign({}, rect);
		rc.top += m_fFontHeight * 2;
		rc.height -= m_fFontHeight * 5;

		m_drawContext.beginPath();
		m_drawContext.lineWidth = 2;
		m_drawContext.strokeStyle = color;

		var values1 = new Array(), values2 = new Array();

		for(var idx in values)
		{
			var obj = values[idx];

			var x = ValueToX(obj.val1, MinMax1.min, MinMax1.max, rc.left, rc.width);
			var y = ValueToY(obj.val2, MinMax2.min, MinMax2.max, rc.top, rc.height);

			m_drawContext.moveTo(x - 1,y - 1);
			m_drawContext.lineTo(x + 1,y - 1);
			m_drawContext.lineTo(x + 1,y + 1);
			m_drawContext.lineTo(x - 1,y + 1);
			m_drawContext.lineTo(x - 1,y - 1);

			values1.push({'tTime' : obj.tTime, 'value' : Number(obj.val1) });
			values2.push({'tTime' : obj.tTime, 'value' : Number(obj.val2) });
		}

		m_drawContext.stroke();

		// 상관계수 출력한다
		var r = CorelationalCoefficient(values1, values2);
		var reg = CalcRegression(values1, values2);

		var strR = 'y = ' + NumbericFormat(reg.b0, 3, true) + ' + ' + NumbericFormat(reg.b1, 3, true) + 'x	   ' 
					+ 'Corelational coefficient = ' + NumbericFormat(r, 3, true);

		m_drawContext.fillText(strR, rc.left, rect.top - m_fFontHeight);

		m_drawContext.beginPath();
		m_drawContext.lineWidth = 2;
		m_drawContext.strokeStyle = color;

		var y1 = ValueToY(reg.b0, MinMax2.min, MinMax2.max, rc.top, rc.height);
		var y2 = ValueToY(reg.b0 + reg.b1 * MinMax1.max, MinMax2.min, MinMax2.max, rc.top, rc.height);

		m_drawContext.moveTo(rc.left, y1);
		m_drawContext.lineTo(rc.left + rc.width, y2);

		m_drawContext.stroke();
	}

	///////////////////////////////////////////////////////////////////////////
	// 챠트를 그린다.
	// DrawDefault : 데이터가 없을 경우 기본 형태의 그래프를 그린다.
	// DrawChart0  : 여러데이터를 하나의 좌표로 그린다.
	// DrawChart1  : 여러데이터를 여러개의 Y축 좌표로 모아서 그린다.
	// DrawChart2  : 여러데이터를 수직으로 나누어서 그린다.
	// DrawChart3  : Grid 형식의 챠트를 그린다.
	// DrawChart4  : 산점도를 그린다. 
	var DrawDefault = function(rect)
	{
		var textWidth = CalcTextWidth(rect.top, rect.height, 0, 100);

		rect.left += 2 * m_fFontHeight + textWidth;
		rect.width -= 2 * m_fFontHeight + textWidth;

		DrawAxisYbyValue(rect, 0, 100, this.m_lineColor, true, true, false);
		DrawAxisXbyTime(rect, m_tStart, m_tEnd, true);
	}

	//2021.05.28 jgs, 0차트 그룹별 보기 기능 활성화
	var DrawChart0 = function()
	{
		var MinMax = new Array();

		for(tag of m_tagList)
		{
			if(tag.enable == false) continue;
			if(tag.group == m_nCurrGroup)
			{
				var min = 0, max = 100;
				if(typeof(m_MinMax[tag.name]) != 'undefined') 
				{
					min = m_MinMax[tag.name].min;
					max = m_MinMax[tag.name].max;
					if(tag.scaleMin != null) min = Number(tag.scaleMin);
					if(tag.scaleMax != null) max = Number(tag.scaleMax);
				}

				// Updated by Moon on 2021-06-07
				var range = Math.abs(max - min);
				if(range == 0) 
					range = 1;
				else
					range *= 0.1;

				MinMax[tag.name] = { 'min' : min - range, 'max' : max + range };
				// End of Update
			}
		}

		var rect = { 'left' : 0, 'top' : m_fFontHeight, 'width' : m_fWidth - m_fFontHeight, 'height' : m_fHeight - 4 * m_fFontHeight};

		var bScaleY = true, textWidth = CalcTextWidth(rect.top, rect.height, MinMax.min, MinMax.max);

		rect.left += 2 * m_fFontHeight + (bScaleY == true ? textWidth : 0);
		rect.width -= 2 * m_fFontHeight + (bScaleY == true ? textWidth : 0);

		var y1 = rect.top + 4, y2 = rect.top + rect.height - 4;
		DrawAxisYbyValue(rect, MinMax.min, MinMax.max, this.m_lineColor, false, true, false);
		DrawAxisXbyTime(rect, m_tStart, m_tEnd, true);
		for(tag of m_tagList)
		{
			if(tag.enable == false) continue;
			if(tag.group == m_nCurrGroup)
			{
				if(MinMax[tag.name].min == null) continue;
				if(MinMax[tag.name].max == null) continue;

				var min = MinMax[tag.name].min;
				var max = MinMax[tag.name].max;
				var range = Math.abs(max - min);

				PlotLineChart(tag, rect, MinMax[tag.name].min, MinMax[tag.name].max);

				// 최대, 최소 표시
				var strMin = NumbericFormat(MinMax[tag.name].min, 1, true);
				var strMax = NumbericFormat(MinMax[tag.name].max, 1, true);
				var x = rect.left - m_drawContext.measureText(strMax).width - m_fFontHeight;
				m_drawContext.fillStyle = tag.lineColor;
				m_drawContext.fillText(strMax, x, y1);
				m_drawContext.fillText(strMin, x, y2);
				y1 += m_fFontHeight;
				y2 -= m_fFontHeight;
			}
		}
		for(tag of m_tagList)
			tag.rect = Object.assign({}, rect );
	}

	//2021.05.30 jgs, 1, 2, 3, 4 차트 그룹별 보기 기능 활성화
	var DrawChart1 = function()
	{
		var rect = { 'left' : 0, 'top' : m_fFontHeight, 'width' : m_fWidth - m_fFontHeight, 'height' : m_fHeight - 4 * m_fFontHeight};

		var MinMax = new Array(), nCount = CalcEnabledCount(), nIndex = 0;
		if(nCount > 0)
		{
			for(tag of m_tagList)
			{
				if(tag.enable == false) continue;
				if(tag.group == m_nCurrGroup)
				{
					var min = 0, max = 100;
					if(typeof(m_MinMax[tag.name]) != 'undefined')
					{
						min = m_MinMax[tag.name].min;
						max = m_MinMax[tag.name].max;
						if(tag.scaleMin != null) min = Number(tag.scaleMin);
						if(tag.scaleMax != null) max = Number(tag.scaleMax);
					}

					MinMax[tag.name] = { 'min' : min, 'max' : max };

					var textWidth = CalcTextWidth(rect.top, rect.height, min, max);

					rect.left += 2 * m_fFontHeight + textWidth;
					rect.width -= 2 * m_fFontHeight + textWidth;

					nIndex = nIndex + 1;
					var bGrid = nIndex == nCount;
					DrawAxisYbyValue(rect, min, max, tag.lineColor, true, bGrid, false);

					tag.rect = Object.assign({}, rect );
				}
			}

			DrawAxisXbyTime(rect, m_tStart, m_tEnd, true);

			for(tag of m_tagList)
			{
				if(tag.enable == false) continue;
				if(tag.group == m_nCurrGroup){
				PlotLineChart(tag, rect, MinMax[tag.name].min, MinMax[tag.name].max);
				}
			}
		}
		else
			DrawDefault(rect);
	}

	var DrawChart2 = function()
	{
		var rect = { 'left' : 0, 'top' : m_fFontHeight, 'width' : m_fWidth - m_fFontHeight, 'height' : m_fHeight};

		var MinMax = new Array(), nCount = CalcEnabledCount(), MaxTextWidth = 0;
		if(nCount > 0)
		{
			for(tag of m_tagList)
			{
				if(tag.enable == false) continue;
				if(tag.group == m_nCurrGroup){
				var min = 0, max = 100;
				if(typeof(m_MinMax[tag.name]) != 'undefined')
				{
					min = m_MinMax[tag.name].min;
					max = m_MinMax[tag.name].max;
					if(tag.scaleMin != null) min = Number(tag.scaleMin);
					if(tag.scaleMax != null) max = Number(tag.scaleMax);
				}
				MinMax[tag.name] = { 'min' : min, 'max' : max };
				MaxTextWidth = Math.max( MaxTextWidth, CalcTextWidth(rect.top, rect.height, min, max));
				}
			}

			rect.left += 2 * m_fFontHeight + MaxTextWidth;
			rect.width -= 2 * m_fFontHeight + MaxTextWidth;

			var height = rect.height / nCount, nIndex = 0;
			for(tag of m_tagList)
			{
				if(tag.enable == false) continue;
				if(tag.group == m_nCurrGroup){
				nIndex = nIndex + 1;
				rect.height = height - m_fFontHeight * (nIndex == nCount ? 4 : 2);
				DrawAxisYbyValue(rect, MinMax[tag.name].min, MinMax[tag.name].max, tag.lineColor, true, true, false);
				DrawAxisXbyTime(rect, m_tStart, m_tEnd, (nIndex == nCount ? true : false));

				PlotLineChart(tag, rect, MinMax[tag.name].min, MinMax[tag.name].max);

				tag.rect = Object.assign({}, rect );
				rect.top += height;
				}
			}
		}
		else
		{
			rect.height -= 4 * m_fFontHeight
			DrawDefault(rect);
		}
	}

	var PlotTrendChart = function(tag, rect, min, max)
	{
		var rc = Object.assign({}, rect);
		rc.top += m_fFontHeight * 2;
		rc.height -= m_fFontHeight * 5;

		var bScaleY = true, textWidth = CalcTextWidth(rc.top, rc.height, min, max);

		rc.left += 2 * m_fFontHeight + (bScaleY == true ? textWidth : 0);
		rc.width -= 2 * m_fFontHeight + (bScaleY == true ? textWidth : 0);

		DrawAxisYbyValue(rc, min, max, this.m_lineColor, true, true, false);
		DrawAxisXbyTime(rc, m_tStart, m_tEnd, true);
		PlotLineChart(tag, rc, min, max);

		tag.rect = Object.assign({}, rc);
	}

	var DrawChartOnCell = function(tag, rect)
	{
		var min = 0, max = 100;
		if(typeof(m_MinMax[tag.name]) != 'undefined')
		{
			min = m_MinMax[tag.name].min;
			max = m_MinMax[tag.name].max;
		}

		m_drawContext.fillStyle = this.m_txtColor;
		m_drawContext.fillText(tag.name, rect.left + 4, rect.top + m_fFontHeight);
		//2021.06.03 jgs, 현업 요청 desc 표시
		m_drawContext.fillStyle = this.m_txtColor;
		tag.desc = m_TagRef[tag.name];
		m_drawContext.fillText(tag.desc, rect.left + 150, rect.top + m_fFontHeight);

		tag.tooltip = new Array();

		switch(tag.chartType)
		{
			case 0 : PlotTrendChart(tag, rect, min, max); break;
			case 1 : PlotControlChart(tag, rect); break;
			case 2 : PlotHistogramChart(tag, rect); break; 
		}
	}

	var DrawChartOnGrid = function(tagList, rect, columns, rows)
	{
		var rc = Object.assign({}, rect), nIndex = 0;
		rc.height = rect.height / rows - 4 * (rows - 1);
		for(var row = 0; row < rows; row++)
		{
			var nLen = Math.min((row + 1) * columns, tagList.length);
			var nCol = nLen % columns;
			nCol = nCol == 0 ? columns : nCol;
			for(var col = 0; col < nCol; col++)
			{
				rc.width = rect.width / nCol - m_fFontHeight;// * (nCol == 1 ? 1 : 4 * (nCol - 1));
				rc.left = col * rect.width / nCol;

				tagList[nIndex].rect = Object.assign({}, rc);
				DrawChartOnCell(tagList[nIndex], rc);
				nIndex = nIndex + 1;

				if(rc.left > 0 && rc.left < m_fWidth)
					PlotSeparateLine(rc.left, rc.top, 0, rc.height + 8);
			}
			rc.top += rect.height / rows;

			if(rc.top < m_fHeight)
				PlotSeparateLine(0, rc.top, m_fWidth, 0);

		}
	}

	var DrawChart3 = function()
	{
		var rect = { 'left' : 0, 'top' : 0, 'width' : m_fWidth, 'height' : m_fHeight};

		var nCount = 0, tagList = new Array();
		for(var tag of m_tagList)
		{
			if(tag.enable == false) continue;
			if(tag.group == m_nCurrGroup){
			if(m_bFull == true && tag.active == false) continue;
			tagList.push(tag);
			nCount++;
			}
		}

		var TextWidth = GetTextWidth() + m_fFontHeight;

		if(nCount > 0)
		{
			DrawChartOnGrid(tagList, rect, s_pColumns[nCount], s_pRows[nCount]);

			// 명령어 이미지를 그린다.
			if(m_nActiveMatrix != -1)
			{
				if(m_bFull == false)
				{
					m_drawContext.drawImage(m_DoEnlargement.img, m_DoEnlargement.x, m_DoEnlargement.y);
					m_drawContext.drawImage(m_DoChangeChart.img, m_DoChangeChart.x, m_DoChangeChart.y);
				}
				else
				{
					m_drawContext.drawImage(m_DoShrink.img,  m_fWidth - (14 * 1) - 4, 4);
					m_drawContext.drawImage(m_DoChangeChart.img, m_fWidth - (14 * 2) - 4, 4);
				}
			}
		}
		else
		{
			rect.top += m_fFontHeight;
			rect.height -= 4 * m_fFontHeight;
			var rect = { 'left' : 0, 'top' : m_fFontHeight, 'width' : m_fWidth - m_fFontHeight, 'height' : m_fHeight - 4 * m_fFontHeight};
			DrawDefault(rect);
		}
	}

	var DrawScatterChartOnCell = function(tag1, tag2, rect)
	{
		var MinMax1 = GetMinMax(tag1);
		var MinMax2 = GetMinMax(tag2);

		if(typeof(MinMax1) != 'undefined' && typeof(MinMax2) != 'undefined')
		{
			var strTitle = tag1.name + ' : ' + tag2.name;
			m_drawContext.fillStyle = this.m_txtColor;
			m_drawContext.fillText(strTitle, rect.left + 4, rect.top + m_fFontHeight);

			var rc = Object.assign({}, rect );
			rc.top += m_fFontHeight * 4;
			rc.height -= m_fFontHeight * 6;

			var textWidth2 = CalcTextWidth(rc.top, rc.height, MinMax2.min, MinMax2.max);

			rc.left += 2 * m_fFontHeight + textWidth2;
			rc.width -= 2 * m_fFontHeight + textWidth2;

			var textWidth1 = CalcTextWidth(rc.top, rc.height, MinMax1.min, MinMax1.max);
			DrawAxisXbyValue(rc, this.m_lineColor, MinMax1.min, MinMax1.max, true, true);
			DrawAxisYbyValue(rc, MinMax2.min, MinMax2.max, this.m_lineColor, true, true, false);

			PlotScatterChart(tag1, tag2, MinMax1, MinMax2, rc, tag1.lineColor);
		}
		tag1.rect = Object.assign({}, rc );
		tag2.rect = Object.assign({}, rc );
	}

	var DrawScatterChartOnGrid = function(tagList, rect, nCount)
	{
		columns = s_pColumns[nCount];
		rows = s_pRows[nCount];

		var rc = Object.assign({}, rect), nIndex1 = 0, nIndex2 = 1;
		rc.height = rect.height / rows - 4 * (rows - 1);
		for(var row = 0; row < rows; row++)
		{
			var nLen = Math.min((row + 1) * columns, nCount);
			var nCol = nLen % columns;
			nCol = nCol == 0 ? columns : nCol;
			for(var col = 0; col < nCol; col++)
			{
				rc.width = rect.width / nCol - m_fFontHeight;
				rc.left = col * rect.width / nCol;

				DrawScatterChartOnCell(tagList[nIndex1], tagList[nIndex2], rc);
				nIndex2 = nIndex2 + 1;
				if(nIndex2 >= tagList.length)
				{
					nIndex1 = nIndex1 + 1;
					nIndex2 = nIndex1 + 1;
				}

				if(rc.left > 0 && rc.left < m_fWidth)
					PlotSeparateLine(rc.left, rc.top, 0, rc.height + 8);
			}
			rc.top += rect.height / rows;

			if(rc.top < m_fHeight)
				PlotSeparateLine(0, rc.top, m_fWidth, 0);

		}
	}

	var DrawChart4 = function()
	{
		var rect = { 'left' : 0, 'top' : 0, 'width' : m_fWidth, 'height' : m_fHeight};

		var nCount = 0, tagList = new Array();
		for(var tag of m_tagList)
		{
			if(tag.enable == false) continue;
			if(tag.group == m_nCurrGroup){
			if(m_bFull == true && tag.active == false) continue;
			tagList.push(tag);
			nCount++;
			}
		}

		var TextWidth = GetTextWidth() + m_fFontHeight;

		if(nCount > 1)
		{
			nCount = Comnination(nCount, 2);
			DrawScatterChartOnGrid(tagList, rect, nCount);
		}
		else
		{
			rect.top += m_fFontHeight;
			rect.height -= 4 * m_fFontHeight;
			var rect = { 'left' : 0, 'top' : m_fFontHeight, 'width' : m_fWidth - m_fFontHeight, 'height' : m_fHeight - 4 * m_fFontHeight};
			DrawDefault(rect);
		}
	}

	var DrawChart5OnCell = function(grpName, tagList, rect)
	{
		var rc = Object.assign({}, rect);
		var MinMax = SingleMinMax(tagList);

		m_drawContext.fillStyle = this.m_txtColor;
		m_drawContext.fillText(grpName, rc.left + 4, rc.top + m_fFontHeight);

		rc.top += m_fFontHeight * 2;
		rc.height -= m_fFontHeight * 5;

		var bScaleY = true, textWidth = CalcTextWidth(rc.top, rc.height, MinMax.min, MinMax.max);

		rc.left += 2 * m_fFontHeight + (bScaleY == true ? textWidth : 0);
		rc.width -= 2 * m_fFontHeight + (bScaleY == true ? textWidth : 0);

		DrawAxisYbyValue(rc, MinMax.min, MinMax.max, this.m_lineColor, true, true, false);
		DrawAxisXbyTime(rc, m_tStart, m_tEnd, true);

		for(tag of tagList)
			PlotLineChart(tag, rc, MinMax.min, MinMax.max);
	}

	var DrawChart5OnGrid = function(tagList, nCount, rect, columns, rows)
	{
		var GrpList = Array();
		for(var idx in tagList) GrpList.push(idx);

		var rc = Object.assign({}, rect), nIndex = 0;
		rc.height = rect.height / rows - 4 * (rows - 1);
		for(var row = 0; row < rows; row++)
		{
			var nLen = Math.min((row + 1) * columns, nCount);
			var nCol = nLen % columns;
			nCol = nCol == 0 ? columns : nCol;
			for(var col = 0; col < nCol; col++)
			{
				rc.width = rect.width / nCol - m_fFontHeight;// * (nCol == 1 ? 1 : 4 * (nCol - 1));
				rc.left = col * rect.width / nCol;

				var grp = GrpList[nIndex];
				if(typeof(grp) == 'undefined') break;

				DrawChart5OnCell("GRP" + grp, tagList[grp], rc);
				nIndex++;

				if(rc.left > 0 && rc.left < m_fWidth)
					PlotSeparateLine(rc.left, rc.top, 0, rc.height + 8);
			}
			rc.top += rect.height / rows;

			if(rc.top < m_fHeight)
				PlotSeparateLine(0, rc.top, m_fWidth, 0);
		}
	}

	// Multiple tags on grid
	var DrawChart5 = function()
	{
		var rect = { 'left' : 0, 'top' : 0, 'width' : m_fWidth, 'height' : m_fHeight};

		var nCount = 0, tagList = new Array();

		for(var tag of m_tagList)
		{
			if(tag.enable == false) continue;
			if(tag.group in tagList == false) 
			{
				tagList[tag.group] = new Array();
				nCount++;
			}
			//곽은지 수정 : multi trend에서도 indicator 나오게 하기 위해
			tag.rect = Object.assign({}, rect);
			tagList[tag.group].push(tag);
		}

		var TextWidth = GetTextWidth() + m_fFontHeight;

		if(nCount > 0)
		{
			DrawChart5OnGrid(tagList, nCount, rect, s_pColumns[nCount], s_pRows[nCount]);
		}
		else
		{
			rect.top += m_fFontHeight;
			rect.height -= 4 * m_fFontHeight;
			var rect = { 'left' : 0, 'top' : m_fFontHeight, 'width' : m_fWidth - m_fFontHeight, 'height' : m_fHeight - 4 * m_fFontHeight};
			DrawDefault(rect);
		}
	}

	///////////////////////////////////////////////////////////////////////////
	// 인디케이터  표시 관련
	// DrawIndicator				: 인디케이터 표시
	// DrawValueByTagAndIndicator	: 인디케이터에 걸치는 태그의 값을 표시 - 파라메터에 tag를 요구함
	// DrawValueByIndicator			: 인디케이터에 걸치는 태그의 값을 표시   
	var DrawIndicator = function(ptIndicator, rect)
	{
		if(ptIndicator != null)
		{
			if(m_nTrendType == 3)
			{
				var obj = GetIndexAndRect3( ptIndicator.x, ptIndicator.y);
				if(typeof(obj.tag) != 'undefined') rect = obj.tag.rect;
			}

			//곽은지 추가
			if(m_nTrendType == 5)
			{
				var obj = GetIndexAndRect5( ptIndicator.x, ptIndicator.y);
				if(typeof(obj.tag) != 'undefined') rect = obj.tag[0].rect;
			}

			m_drawContext.beginPath();
			m_drawContext.strokeStyle = "rgba(0, 255, 0, 1.0)";
			m_drawContext.lineWidth = 2;

			m_drawContext.moveTo(ptIndicator.x, rect.top);
			m_drawContext.lineTo(ptIndicator.x, rect.top + rect.height);
			m_drawContext.stroke();

			var tTime = XToTime(ptIndicator.x, rect.left, rect.width);
			var strTime = tTime.format("yyyy-MM-dd HH:mm:ss");
			var timeWidth = m_drawContext.measureText(strTime).width;

			var x = ptIndicator.x - timeWidth / 2;
			if(x <rect.left) x = rect.left;
			if(x + timeWidth > (rect.left + rect.width)) x = (rect.left + rect.width) - timeWidth;

			m_drawContext.fillStyle = "rgba(0, 255, 0, 1.0)";
			m_drawContext.fillText(strTime, x, rect.top);
		}
	}

	var DrawValueByTagAndIndicator = function(tagList, ptIndicator)
	{
		var totalY = tagList[0].rect.top;

		for(tag of tagList)
		{
			if(tag.enable == false) continue;

			var rect = GetRect();
			var MinMax = GetMinMax(tag);
			if(typeof(MinMax) != 'undefined')
			{
				var tTime = XToTimeEx(ptIndicator.x, tag.from, tag.to, tag.rect.left, tag.rect.width);
				var val = CalcValue(tag, tTime);

				var x = ptIndicator.x;
				var y = totalY;

				m_drawContext.strokeStyle = tag.lineColor;
				m_drawContext.drawEllipse( x - 3, y + m_fFontHeight / 2 - 3, 6, 6, false);

				m_drawContext.fillStyle = "rgba(0, 0, 0, 0.5)";

				var strVal = NumbericFormat(val, 3, true);
				var strTime = tTime.format("yyyy-MM-dd HH:mm:ss");
				var textWidth = m_drawContext.measureText('aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa').width;
				textWidth = Math.max(textWidth, m_drawContext.measureText(tag.name).width);

				textWidth = Math.max(textWidth, m_drawContext.measureText(strTime).width);
				if(x + textWidth >= tag.rect.left + tag.rect.width) x -= textWidth + 2 * m_fFontHeight;
				m_drawContext.fillRect(x, y, textWidth + m_fFontHeight+2, m_fFontHeight * 3.5);

				m_drawContext.fillStyle = tag.lineColor;
				m_drawContext.fillText(tag.name, x + m_fFontHeight, y + 1 * m_fFontHeight);
				m_drawContext.fillText(strTime , x + m_fFontHeight, y + 2 * m_fFontHeight);
				m_drawContext.fillText(strVal  , x + m_fFontHeight, y + 3 * m_fFontHeight);

				totalY += (m_fFontHeight * 3.5);

				/*
				if(tag.from != m_tStart || tag.to != m_tEnd) 
				{
					textWidth = Math.max(textWidth, m_drawContext.measureText(strTime).width);
					if(x + textWidth >= tag.rect.left + tag.rect.width) x -= textWidth + 2 * m_fFontHeight;
					m_drawContext.fillRect(x, y, textWidth + m_fFontHeight+2, m_fFontHeight * 3.5);

					m_drawContext.fillStyle = tag.lineColor;
					m_drawContext.fillText(tag.name.split("--")[0], x + m_fFontHeight, y + 1 * m_fFontHeight);
					m_drawContext.fillText(strTime , x + m_fFontHeight, y + 2 * m_fFontHeight);
					m_drawContext.fillText(strVal  , x + m_fFontHeight, y + 3 * m_fFontHeight);

					totalY += (m_fFontHeight * 3.5);
				}
				else
				{
					if(x + textWidth >= tag.rect.left + tag.rect.width) x -= textWidth + 2 * m_fFontHeight;

					m_drawContext.fillRect(x, y, textWidth + m_fFontHeight+2, m_fFontHeight * 2.5);
						
					m_drawContext.fillStyle = tag.lineColor;
					m_drawContext.fillText(tag.name.split("--")[0], x + m_fFontHeight, y + 1 * m_fFontHeight);
					m_drawContext.fillText(strVal  , x + m_fFontHeight, y + 2 * m_fFontHeight);

					totalY += (m_fFontHeight * 2.5);
				}
				*/
			}
		}
	}

	var DrawValueByIndicator = function(ptIndicator)
	{
		if(ptIndicator != null)
		{
			if(m_nTrendType == 3)
			{
				var obj = GetIndexAndRect3( ptIndicator.x, ptIndicator.y);

				var tagList = new Array();
				tagList.push(obj.tag);

				if(typeof(obj.tag) != 'undefined') DrawValueByTagAndIndicator(tagList, ptIndicator);
			}else if(m_nTrendType == 5)	//곽은지 추가
			{
				var obj = GetIndexAndRect5( ptIndicator.x, ptIndicator.y);

				var tagList = new Array();
				for(tag of obj.tag)
					tagList.push(tag);

				if(typeof(obj.tag) != 'undefined') DrawValueByTagAndIndicator(tagList, ptIndicator);
			}
			else
			{
				DrawValueByTagAndIndicator(m_tagList, ptIndicator);
			}
		}
	}

	var DrawIndicatorInformation = function(rect, pInd1, pInd2)
	{
		// 인디케이터 정보 출력
		var bFlag = true;
		if(pInd1 == null || pInd2 == null) bFlag = false;
		if(bFlag == true)
		{
			var tTime1 = XToTime(pInd1.x, rect.left, rect.width);
			var tTime2 = XToTime(pInd2.x, rect.left, rect.width);

			m_drawContext.beginPath();
			m_drawContext.strokeStyle = "rgba(0, 255, 0, 0.5)";
			m_drawContext.lineWidth = 1;

			m_drawContext.moveTo(pInd1.x, rect.top + m_fFontHeight * 2);
			m_drawContext.lineTo(pInd2.x, rect.top + m_fFontHeight * 2);
			m_drawContext.stroke();

			var gap = Math.abs(tTime1.getTime() - tTime2.getTime());
			var gapS = Math.floor(gap / 1000) % 60;
			var gapM = Math.floor(gap / 1000 / 60) % 60;
			var gapH = Math.floor(gap / 1000 / 3600);

			var strGap = gapH + ":" + gapM + ":" + gapS;
			var gapWidth = m_drawContext.measureText(strGap).width;

			var x = Math.min(pInd1.x, pInd2.x) + Math.abs(pInd1.x - pInd2.x) / 2 - gapWidth / 2;

			m_drawContext.fillStyle = "rgba(0, 255, 0, 1.0)";
			m_drawContext.fillText(strGap, x, rect.top + m_fFontHeight * 2);
		}
	}

	///////////////////////////////////////////////////////////////////////////
	// 이벤트 처리함수
	//
	var OnChangeChartType = function(tagName)
	{
		m_Indicator = [ null, null];

		var nIndex = m_tagList.findIndex((item,idx) => { return item.name == tagName; });
		if(nIndex != -1) m_tagList[nIndex].chartType = (m_tagList[nIndex].chartType + 1) % 3;
		DrawTrend();
	}

	var OnChangeActive = function(nIndex, rect)
	{
		m_nActiveMatrix = nIndex;

		m_DoEnlargement.x = rect.left + rect.width - (14 * 1) - 4;
		m_DoEnlargement.y = rect.top + 4;

		m_DoChangeChart.x = rect.left + rect.width - (14 * 2) - 4;
		m_DoChangeChart.y = rect.top + 4;

		DrawTrend();
	}

	var OnToggleFull = function(tagName)
	{
		m_bFull = m_bFull == true ? false : true;
		for(tag of m_tagList) tag.active = false;

		var nIndex = m_tagList.findIndex((item,idx) => { return item.name == tagName; });
		if(nIndex != -1) 
		{
			m_tagList[nIndex].active = true;
			m_tagList[nIndex].Indicator = [null, null];
		}

		DrawTrend();
	}

	var OnMouseUp3 = function(x, y)
	{
		var nCount = 0, tagList = new Array();
		for(var tag of m_tagList)
		{
			if(tag.enable == false) continue;
			if(m_bFull == true && tag.active == false) continue;
			tagList.push(tag);
			nCount++;
		}
		var nCol = s_pColumns[nCount];
		var nRow = s_pRows[nCount];

		var nRowIndex = Math.floor(y / (m_fHeight / nRow));
		if(nRowIndex == nRow - 1 && nCount % nCol != 0) nCol = nCount % nCol;
		var nColIndex = Math.floor(x / (m_fWidth / nCol));

		// 좌표값을 매트릭스 별 상대 좌표로 변환
		var w = m_fWidth / nCol, h = m_fHeight / nRow;
		x = x % w;
		y = y % h;

		var nIndex = nRowIndex * s_pColumns[nCount] + nColIndex;

		x += 4;
		var nCmd = Math.floor(((m_fWidth / nCol) - x) / 14);

		if(nCmd == 0 && y <= 16) OnToggleFull(tagList[nIndex].name);
		if(nCmd == 1 && y <= 16) OnChangeChartType(tagList[nIndex].name);
	}

	var DrawSelect = function()
	{
		if(Math.abs(m_rectSelect.width) > 0 && Math.abs(m_rectSelect.height) > 0)
		{
			var rect = Object.assign({}, m_rectSelect);

			if(rect.width < 0)
			{
				rect.x += rect.width;
				rect.width = Math.abs(rect.width);
			}

			if(rect.height < 0)
			{
				rect.y += rect.height;
				rect.height = Math.abs(rect.height);
			}

			m_drawContext.fillStyle = "rgba(255,255,255, 0.5)";
			m_drawContext.fillRect(rect.x, rect.y, rect.width, rect.height);
		}
	}

	var LoadImages = function()
	{
		// 명령처리를 위한 이미지로드
		if(m_DoShrink.img == null)
		{
			m_DoShrink.img = new Image();
			m_DoShrink.img.src = "/resources/images/biz/shrink.png";
		}

		if(m_DoEnlargement.img == null)
		{
			m_DoEnlargement.img = new Image();
			m_DoEnlargement.img.src = "/resources/images/biz/enlargement.png";
		}

		if(m_DoChangeChart.img == null)
		{
			m_DoChangeChart.img = new Image();
			m_DoChangeChart.img.src = "/resources/images/biz/change.png";
		}
	}

	var DrawTrend = function()
	{
		LoadImages();

		if(m_timeLock == false)
		{
			m_tEnd = new Date();
			//m_tEnd = new Date('2021-04-26 23:59:59');
			m_nTimeOffset = 1000;
			m_tEnd.setSeconds(m_tEnd.getSeconds() - m_nTimeOffset);

			RequestValues(false);
		}

		// m_tEnd = new Date('2021-04-26 23:59:59');

		m_tStart = new Date(m_tEnd);
		m_tStart.setMinutes(m_tStart.getMinutes() - m_nSpanMin);

		m_drawContext.clearRect(0, 0, m_fWidth, m_fHeight);
		m_drawContext.fillStyle = this.m_bgColor;
		m_drawContext.fillRect(0, 0, m_fWidth, m_fHeight);

		CalcMinMax();

		switch(m_nTrendType)
		{
			case 0 : DrawChart0(); break;
			case 1 : DrawChart1(); break;
			case 2 : DrawChart2(); break;
			case 3 : DrawChart3(); break;	// Multiple trend
			case 4 : DrawChart4(); break;
			case 5 : DrawChart5(); break;
		}
		DrawSelect();

		if(m_nTrendType == 3)
		{
			for(tag of m_tagList)
			{
				if(m_bFull == true && tag.active == false) continue;
				if(tag.chartType != 0) continue;
				for(var i = 0; i < tag.Indicator.length; i++)
				{
					DrawIndicator(tag.Indicator[i], tag.rect);
					DrawValueByIndicator(tag.Indicator[i]);
				}

				DrawIndicatorInformation(tag.rect, tag.Indicator[0], tag.Indicator[1]);
			}
		}
		else
		{
			var rect = GetRect();
			if(rect != null)
			{
				for(var i = 0; i < m_Indicator.length; i++)
				{
					DrawIndicator(m_Indicator[i], rect);
					DrawValueByIndicator(m_Indicator[i]);
				}

				DrawIndicatorInformation(rect, m_Indicator[0], m_Indicator[1]);
			}
		}
	}

	var DrawAll = function()
	{
		//RequestValues(false);
		DrawTrend();
	}

	async function requestTrend(tag)
	{
		Loading.start();
		var tTime1 = new Date(tag.from);
		var tTime2 = new Date(tag.to);

		var reqObj = {};
		var requestFunctionName= "/fetchValues";

		//2020.07.28 - duplicated tag
		reqObj.tagName = (tag.name.indexOf("--") == -1) ? tag.name : (tag.name).split("--")[0];
		reqObj.startTime = tTime1.format("yyyy-MM-dd HH:mm:ss");
		reqObj.endTime = tTime2.format("yyyy-MM-dd HH:mm:ss");
		reqObj.type = tag.type;

		//2020.09.07 YCO - Data Sampling을 위한 옵션 추가
		reqObj.timeType = tag.timeType;
		reqObj.unit = tag.unit;
		reqObj.frequency = tag.frequency;

		var strJSON = JSON.stringify(reqObj);

		await requestTrendValues(reqObj.tagName, strJSON);

		Loading.stop();
	}

	var requestTrendValues = function(strTag, strJSON)
	{
		Loading.start();
		return new Promise((resolve, reject) => {
			$.ajax (
			{
				type: 'POST',
				contentType: 'application/json; charset=utf-8',
				url: '/fetchPHDValues',
				dataType: 'json',
				cache : false,
				data: strJSON,
				success: function (tagValues)
				{
					var obj = JSON.parse(strJSON);
					var tStart = StringToDate(obj.startTime);
					var tEnd = StringToDate(obj.endTime);

					for(var tag of m_tagList)
					{
						if(tag.enable == false) continue;
						if(tag.name != strTag) continue;

						if(tag.Values != null)
						{
							if(Math.abs(tStart.getTime() - tag.from.getTime()) / 1000 > 60) continue;
							if(Math.abs(tEnd.getTime() - tag.to.getTime()) / 1000 > 60) continue;
						}

						onResponse(tag, tagValues);
					}

					Loading.stop();
					resolve();
				},
				error: function (request, status, error)
				{
					console.log('code: '+request.status+"\n"+'message: '+request.responseText+"\n"+'error: '+error);
					Loading.stop();
					reject();
				}
			});
		});

	}

	async function RequestValues(bForce)
	{
		Loading.start();
		for(var tag of m_tagList)
		{
			if(tag.enable == false) continue;
			if(m_bFull == true && m_nTrendType == 3 && tag.active == false) continue;

			var lInterval = (tag.to.getTime() - tag.from.getTime()) / 2000;
			var bRequest = Math.abs(tag.reqFrom - tag.from.getTime()) > lInterval || 
					Math.abs(tag.reqTo - tag.to.getTime()) > lInterval;

			if(bRequest == true || bForce == true)
			{
				tag.reqFrom = tag.from.getTime();
				tag.reqTo = tag.to.getTime();

				await requestTrend(tag);
			}
		}
		Loading.stop();
	}

	var onResponse = function(tag, tagValues)
	{
		Loading.start();
		tag.Values = new Array();

		try{
			for(var tagValue of tagValues.values)
			{
				var tTime = StringToDate(tagValue.timestamp);

				var val = {};
				val.tTime = new Date(tTime);
				val.value = tagValue.value;

				tag.Values.push(val);
			}
		}catch(exception){
			if(exception.constructor.name == "TypeError"){
				console.log(tag.name + " 태그의 정보를 불러올 수 없습니다");
			}
			console.error("catch : " + exception.message);
		}
		tag.Values.sort(function (a, b)
		{ 
			return a.tTime < b.tTime ? -1 : a.tTime > b.tTime ? 1 : 0;
		});

		DrawTrend();
		Loading.stop();
	}

	var OnEnableIndicator = function(rect, x, y)
	{
		// 	인디케이터 선택처리
		for(var i = 0; i < m_Indicator.length; i++)
		{
			if(m_Indicator[i] != null && Math.abs(x - m_Indicator[i].x) <= 4) m_Indicator[i].enable = true;
		}
	}

	var OnMouseDown3 = function(x, y)
	{
		var obj = GetIndexAndRect3( x, y);
		if(typeof(obj.tag) != 'undefined')
		{
			for(var i = 0; i < obj.tag.Indicator.length; i++)
			{
				if(obj.tag.Indicator[i] != null && Math.abs(x - obj.tag.Indicator[i].x) <= 4) obj.tag.Indicator[i].enable = true;
			}
		}
	}

	var OnMouseDown  = function(e)
	{
		if(m_nTrendType == 3)
		{
			OnMouseDown3(e.offsetX, e.offsetY);
		}
		else
		{
			var rect = GetRect();

			if(rect != null)
			{
				if(e.offsetX >= rect.left && e.offsetX <= (rect.left + rect.width) && 
					e.offsetY < (rect.top + rect.height))
				{
					m_ptDragChart.x = e.offsetX;
					m_ptDragChart.y = e.offsetY;

					m_rectSelect.x = e.offsetX;
					m_rectSelect.y = e.offsetY;
				}

				// timeline 드래그
				if(e.offsetX >= rect.left && e.offsetX <= (rect.left + rect.width) && 
					e.offsetY >= (rect.top + rect.height))
				{
					m_ptDragTime.x = e.offsetX;
					m_ptDragTime.y = e.offsetY;
				}

				OnEnableIndicator(rect, e.offsetX, e.offsetY);
			}
		}
	}

	var OnMouseUp  = function(e)
	{
		var rect = GetRect();

		// 그래프 영역 처리
		if(rect != null && m_ptDragChart.x > 0 && Math.abs(m_rectSelect.width) >= 20)
		{
			var obj = {};
			obj.Span = m_nSpanMin;
			obj.TimeOffset = m_nTimeOffset
			obj.MinMax = m_MinMax;
			obj.tag = new Array();
			for(var tag of m_tagList)
				obj.tag.push({'from' : tag.from, 'to' : tag.to});

			m_Undo.push(obj);

			m_nSpanMin = (Math.abs(e.offsetX - m_ptDragChart.x) * m_nSpanMin) / rect.width;

			var tTime = XToTime(e.offsetX, rect.left, rect.width);
			var nTotalSeconds = (tTime - m_tEnd) / 1000;
			m_nTimeOffset += nTotalSeconds;
			if(m_nTrendType == 0){
				var MinMax = SingleMinMax(m_tagList);

				for(var obj of m_MinMax)
				{
					obj.min = YToValue(m_rectSelect.y + m_rectSelect.height, MinMax.min, MinMax.max, rect.top, rect.height);
					obj.max = YToValue( m_rectSelect.y, MinMax.min, MinMax.max, rect.top, rect.height);
				}

				var x1 = Math.min(e.offsetX, m_ptDragChart.x);
				var x2 = Math.max(e.offsetX, m_ptDragChart.x);

				for(var idx = 0; idx < m_tagList.length; idx++)
				{
					tag = m_tagList[idx];

					tag.from = XToTimeEx(x1, tag.from, tag.to, rect.left, rect.width);
					tag.to = XToTimeEx(x2,  tag.from, tag.to, rect.left, rect.width);

					OnUpdateFromTo(idx, tag.from, tag.to);
				}
			}
			else
			{
				for(var obj of m_MinMax)
				{
					obj.min = YToValue(m_rectSelect.y + m_rectSelect.height, obj.min, obj.max, rect.top, rect.height);
					obj.max = YToValue(m_rectSelect.y, obj.min, obj.max, rect.top, rect.height);
				}
			}
		}

		m_ptDragTime.x = m_ptDragTime.y = 0;
		m_ptDragChart.x = m_ptDragChart.y = 0;
		m_rectSelect.x = m_rectSelect.y = m_rectSelect.width = m_rectSelect.height = 0;

		for(var i = 0; i < m_Indicator.length; i++)
		{
			if(m_Indicator[i] != null) m_Indicator[i].enable = false;
		}

		// Type 3 인디케이터 처리
		for(var tag of m_tagList)
		{
			for(var i = 0; i < tag.Indicator.length; i++)
			{
				if(tag.Indicator[i] != null) tag.Indicator[i].enable = false;
			}
		}

		DrawTrend(); //set m_tStart, m_tEnd, m_mSpanMin

		// 2020.07.03
		var undoCnt = m_Undo.length;
		OnZoomChange(undoCnt, m_tStart, m_tEnd, m_nSpanMin);
		OnTrendMove(m_tStart, m_tEnd, m_nSpanMin);

		// 매트릭스 트렌드에서의 이벤트 처리
		if(m_nTrendType == 3) OnMouseUp3(e.offsetX, e.offsetY);
	}

	var OnIndicatorMove = function(x)
	{
		var bDone = false;

		if(m_nTrendType == 3)
		{
			for(var tag of m_tagList)
			{
				for(var idx = 0; idx < tag.Indicator.length; idx++)
				{
					if(tag.Indicator[idx] != null && tag.Indicator[idx].enable == true)
					{
						tag.Indicator[idx].x = x;
						bDone = true;
					}
				}
			}
		}
		else
		{
			for(var idx = 0; idx < m_Indicator.length; idx++)
			{
				if(m_Indicator[idx] != null && m_Indicator[idx].enable == true)
				{
					m_Indicator[idx].x = x;
					bDone = true;
				}
			}
		}

		return bDone;
	}

	var OnTooltip = function(tag, x, y)
	{
		if(typeof(tag.tooltip) != 'undefined')
		{
			for(var obj of tag.tooltip)
			{
				if(x >= obj.x1 && x <= obj.x2 && y >= obj.y1 && y <= obj.y2)
				{
					var strVal = NumbericFormat(obj.val, 2, true);
					var textWidth = m_drawContext.measureText(strVal).width;

					setTooltipPosition(true, x, y, strVal, textWidth, this.m_txtColor, tag.lineColor);
					break;
				}
				else
					setTooltipPosition(false);
			}
		}
	}

	var OnMouseMove3 = function(x, y)
	{
		var obj = GetIndexAndRect3( x, y);
		if(typeof(obj.tag) != 'undefined')
		{
			var rect = obj.tag.rect;
			if(rect.left <= x && rect.left + rect.width >= x)
			{
				var bDone = OnIndicatorMove(x);
				if(bDone == true) DrawTrend();
			}

			OnTooltip(obj.tag, x, y);
		}

		if(m_nActiveMatrix != obj.index) OnChangeActive(obj.index, obj.rect);
	}

	var OnMouseMove = function(e)
	{
		// GRID 챠트에서 이벤트 처리
		if(m_nTrendType == 3)
		{
			OnMouseMove3(e.offsetX, e.offsetY);
		}
		else
		{
			var rect = GetRect();

			// Timeline 처리
			if(rect != null && m_ptDragTime.x > 0)
			{
				var deltaMin = ((e.offsetX - m_ptDragTime.x) * m_nSpanMin) / rect.width;
				m_nTimeOffset += deltaMin * 60;

				DrawTrend();

				m_ptDragTime.x = e.offsetX;
				m_ptDragTime.y = e.offsetY;
			}

			// 인디케이터 좌표 계산
			if(rect != null &&  rect.left <= e.offsetX && rect.left + rect.width >= e.offsetX)
			{
				var bDone = OnIndicatorMove(e.offsetX);
				if(bDone == true) DrawTrend();

				if(bDone == false && m_ptDragChart.x > 0) // Selection Area 처리
				{
					m_rectSelect.width = e.offsetX - m_rectSelect.x;
					m_rectSelect.height = e.offsetY - m_rectSelect.y;
					
					DrawTrend();
				}
			}
		}
	}

	var OnMouseOut = function(e)
	{
		m_nActiveMatrix = -1;
		m_ptDragTime.x = m_ptDragTime.y = 0;
		m_ptDragChart.x = m_ptDragChart.y = 0;
		m_rectSelect.x = m_rectSelect.y = m_rectSelect.width = m_rectSelect.height = 0;
	}

	var OnCreateOrDeleteIndicator = function(rect, x, y)
	{
		if(x >= rect.left && x <= (rect.left + rect.width) )
		{
			var bDelete = false;
			if(m_nTrendType == 3)
			{
				var obj = GetIndexAndRect3(x, y);
				for(var idx = 0; idx < obj.tag.Indicator.length; idx++)
				{
					if(obj.tag.Indicator[idx] == null) continue;
					if( Math.abs(x - obj.tag.Indicator[idx].x) <= 4 )
					{
						obj.tag.Indicator[idx] = null;
						bDelete = true;
						break;
					}
				}
			}
			else
			{
				for(var idx = 0; idx < m_Indicator.length; idx++)
				{
					if(m_Indicator[idx] == null) continue;
					if( Math.abs(x - m_Indicator[idx].x) <= 4 )
					{
						m_Indicator[idx] = null;
						bDelete = true;
						break;
					}
				}
			}

			if(bDelete == false)
			{
				if(m_nTrendType == 3)
				{
					var obj = GetIndexAndRect3( x, y);
					for(var idx = 0; idx < obj.tag.Indicator.length; idx++)
					{
						if(obj.tag.Indicator[idx] != null) continue;
						obj.tag.Indicator[idx] = { 'x' : x, 'y' : y, 'enable' : false };
						break;
					}
				}
				else
				{
					for(var idx = 0; idx < m_Indicator.length; idx++)
					{
						if(m_Indicator[idx] != null) continue;
						m_Indicator[idx] = { 'x' : x, 'y' : y, 'enable' : false }; // enable은 버튼이 눌리면 true 떼면 false로 처리
						break;
					}
				}
			}

			DrawTrend();
		}
	}

	var OnDblClick3 = function(x, y)
	{
		var obj = GetIndexAndRect3( x, y);

		if(typeof(obj.tag) != 'undefined' && obj.tag.chartType == 0)
		{
			OnCreateOrDeleteIndicator(obj.rect, x, y);
		}
	}

	//곽은지 추가
	var OnDblClick5 = function(x, y)
	{
		var obj = GetIndexAndRect5( x, y);

		if(typeof(obj.tag) != 'undefined')
		{
			OnCreateOrDeleteIndicator(obj.rect, x, y);
		}
	}

	var OnDblClick = function(e)
	{
		if(m_nTrendType == 3)
		{
			OnDblClick3(e.offsetX, e.offsetY);
		}
		else if(m_nTrendType == 5)	//곽은지 추가
		{
			OnDblClick5(e.offsetX, e.offsetY);
		}
		else if(m_nTrendType < 3)
		{
			var rect = GetRect();
			if(rect != null) OnCreateOrDeleteIndicator(rect, e.offsetX, e.offsetY);
		}
	}

	var SetCanvas = function(ctx)
	{
		m_drawContext = ctx;
		m_drawContext.canvas.onmousedown  = OnMouseDown ;
		m_drawContext.canvas.onmouseup  = OnMouseUp;
		m_drawContext.canvas.onmousemove = OnMouseMove;
		m_drawContext.canvas.ondblclick = OnDblClick;
		m_drawContext.canvas.onmouseout = OnMouseOut;

		m_fWidth = Number(ctx.canvas.width);
		m_fHeight = Number(ctx.canvas.height);

		m_drawContext.font = this.m_Font;

		m_fFontHeight = m_drawContext.measureText("M").width * 1.2;
	}

	var SetStartTime = function(tTime)
	{
		m_nSpanMin = (m_tEnd - tTime) / ( 1000 * 60);
	}

	var SetEndTime = function(tTime)
	{
		var now = new Date();
		m_nTimeOffset = (now - tTime) / 1000;
		m_tEnd = tTime;
		m_tStart = new Date(m_tEnd);
		m_tStart.setMinutes(m_tStart.getMinutes() - m_nSpanMin);
	}

	var SetSpan = function(nSpanMin)
	{
		m_nSpanMin = nSpanMin;
		m_tStart = new Date(m_tEnd);
		m_tStart.setMinutes(m_tStart.getMinutes() - m_nSpanMin);

		//2021.06.04 jgs, 파일 오픈시 span 값을 days, hours, mins에 적용 
		var spanArray = makeSpanData(nSpanMin);
		document.getElementById("days").value = spanArray[0];
		document.getElementById("hours").value = spanArray[1];
		document.getElementById("mins").value = spanArray[2];

		// 모든 태그의 스팬값을 변경한다.
		for(tag of m_tagList)
			tag.from.setMinutes(tag.from.getMinutes() - m_nSpanMin);
	}

	var AddTag = function(tagName, color, group, timeType, unit, frequency)
	{
		m_bFull = false;
		// chartType속성과 active속성은 multiple trend에서만 사용하는 속성
		var tagInfo = 
		{
			'name' : tagName, 
			'lineColor' : color, 
			'scaleMin' : null, 
			'scaleMax' : null, 
			'chartType' : 0, 
			'active': false, 
			'stepped' : false,
			'boldLine' : false,
			'enable' : true, 
			'timeType' : timeType, 
			'unit' : unit, 
			'frequency' : frequency,
			'group' : group,
			'from' : new Date(m_tStart),
			'to' : new Date(m_tEnd),
			'reqFrom' : 0,
			'reqTo' : 0,
			'Values' : null,
			'Indicator' : [null, null],
			'rect' : null
		};
		m_tagList.push(tagInfo);
	}

	var SetTrendType = function(type)
	{
		var strType = type.substring(4,5);
		nType = Number(strType);

		m_nTrendType = nType - 1;
		m_Indicator = [ null, null];

		for(var tag of m_tagList)
		{
			tag.Indicator = [ null, null];
		}

		DrawTrend();
	}

	var DelTag = function(tagName)
	{
		var nIndex = m_tagList.findIndex((item,idx) =>
		{
			return item.name == tagName;
		});

		m_tagList.splice(nIndex, 1);
		//delete m_tagValues[tagName];
	}

	var DelAllTag = function() 
	{
		m_tagList = [];
		//m_tagValues = [];
		m_Undo = [];
		//m_UndoInit = {};
		m_MinMax = [];
	}

	var Undo = function()
	{
		var obj = m_Undo.pop();
		if(typeof(obj) != 'undefined')
		{
			m_nSpanMin = obj.Span;
			m_nTimeOffset = obj.TimeOffset;
			m_MinMax = obj.MinMax;

			for(idx = 0; idx < obj.tag.length; idx++)
			{
				var tag = m_tagList[idx];
				tag.from = obj.tag[idx].from;
				tag.to = obj.tag[idx].to;

				OnUpdateFromTo(idx, tag.from, tag.to);
			}

			DrawTrend();
		}
		var undoCnt = m_Undo.length;
		OnZoomChange(undoCnt, m_tStart, m_tEnd, m_nSpanMin);

	}

	var UndoReset = function()
	{	
		m_nSpanMin = m_Undo[0].Span;
		m_nTimeOffset = m_Undo[0].TimeOffset;
		m_MinMax = m_Undo[0].MinMax;

		m_Undo = [];
		DrawTrend();

		var undoCnt = m_Undo.length;
		OnZoomChange(undoCnt, m_tStart, m_tEnd, m_nSpanMin);
	}

	// 챠트타입을 변경합니다.
	// 기본은 1 : line, 2:관리도, 3: 히스토그램
	var SetChartType = function(tagName, byType)
	{
		var nIndex = m_tagList.findIndex((item,idx) => { return item.name == tagName; });

		if(nIndex != -1)
		{
			var tag = m_tagList[nIndex];
			tag.chartType = byType;

			DrawTrend();
		}
	}

	var SetEnable = function(rowIndex, bEnable)
	{
		var tag = m_tagList[rowIndex];
		tag.enable = bEnable;

		DrawAll();
	}

	var SetStepLine = function(rowIndex, bEnable)
	{
		var tag = m_tagList[rowIndex];
		tag.bStep = bEnable;

		DrawTrend();
	}

	var SetBoldLine = function(rowIndex, bEnable)
	{
		var tag = m_tagList[rowIndex];
		tag.boldLine = bEnable;

		DrawTrend();
	}

	var SetFilled = function(rowIndex, bEnable)
	{
		var tag = m_tagList[rowIndex];
		tag.bFill = bEnable;

		DrawTrend();
	}

	var SetLow = function(rowIndex, low)
	{
		var tag = m_tagList[rowIndex];
		tag.low = low;
		DrawTrend();
	}

	var SetHigh = function(rowIndex, high)
	{
		var tag = m_tagList[rowIndex];
		tag.high = high;
		DrawTrend();
	}

	var SetScaleMin = function(rowIndex, scaleMin)
	{
		var tag = m_tagList[rowIndex];
		tag.scaleMin = scaleMin;
		DrawTrend();
	}

	var SetScaleMax = function(rowIndex, scaleMax)
	{
		var tag = m_tagList[rowIndex];
		tag.scaleMax = scaleMax;
		DrawTrend();
	}

	var SetDisplayLimit = function(rowIndex, limit)
	{
		var tag = m_tagList[rowIndex];
		tag.limit = limit;
		DrawTrend();
	}

	var SetTimeType = function(rowIndex, timeType)
	{
		// timeType( "0" : Raw / "1" : Snapshot / "2" : Min / "3" : Max / "4" : Average )
		var tag = m_tagList[rowIndex];
		tag.timeType = timeType;

		if(tag.frequency == null || tag.frequency < 1)
		{
			switch(tag.unit)
			{
				case 0:
					tag.frequency = 600;
					break;
				case 1:
					tag.frequency = 10;
					break;
				default:
					tag.frequency = 1;
					break;
			}
		}

		DrawTrend();
	}

	var SetUnit = function(rowIndex, unit)
	{
		// unit( "0" : Sec / "1" : Min / "2" : Hour / "3" : Day )
		var tag = m_tagList[rowIndex];
		tag.unit = unit;

		DrawTrend();
	}

	var SetFrequency = function(rowIndex, frequency)
	{
		var tag = m_tagList[rowIndex];
		tag.frequency = frequency;

		DrawTrend();
	}

	var SetColor = function(rowIndex, color)
	{
		var tag = m_tagList[rowIndex];
		tag.lineColor = color;
		tag.color = color;
		DrawTrend();
	}

	var SetGroup = function(rowIndex, group)
	{
		var tag = m_tagList[rowIndex];
		tag.group = group;
		DrawTrend();
	}

	var SetBackground = function(color, textColor)
	{
		this.m_bgColor = color;
		this.m_txtColor = textColor;
		this.m_lineColor = textColor;
		//곽은지 수정 : 배경 흰색일때 격자 보이게 하기 위해
		this.m_gridColor = textColor;

		DrawTrend();
	}

	var SetTimelock = function(bEnable)
	{
		m_timeLock = bEnable;
	}

	var SetCommon = function(tagList)
	{
		for(var i = 0; i < m_tagList.length; i++)
		{
			m_tagList[i].from = new Date(tagList[i].from);
			m_tagList[i].to = new Date(tagList[i].to);
			m_tagList[i].low = tagList[i].low;
			m_tagList[i].high = tagList[i].high;
			m_tagList[i].limit = true;
			m_tagList[i].scaleMin = tagList[i].scaleMin;
			m_tagList[i].scaleMax = tagList[i].scaleMax;
			m_tagList[i].enable = tagList[i].enable;
		}
	}

	var SetFromTo = function(rowIndex, tFrom, tTo)
	{
		var tag = m_tagList[rowIndex];
		tag.from = new Date(tFrom);
		tag.to = new Date(tTo);
	}

	function NumbericFormat(nVal, nDec, bComma)
	{
		if(typeof nVal == 'undefined')
			return nVal;
		else
		{
			nVal = nVal.toFixed(nDec);

			var strVal = nVal.toString();

			var decPart = strVal.split(".");
			if(bComma == true)
				strVal = decPart[0].replace(/\B(?=(\d{3})+(?!\d))/g,",") + (decPart[1] ? "." + decPart[1] : "");

			return strVal;
		}
	}

	var CountMinMax = function()
	{
		var count = 0;
		for(var i = 0; i < m_tagList.length; i++)
		{
			var tag = m_tagList[i];
			if(tag.enable == true)
			{
				if(typeof(m_MinMax[tag.name]) != 'undefined') count++;
			}
		}
		return count;
	}

	var Refresh = function()
	{
		if(m_nTick++ % 10 == 0)	DrawAll();
	}

	var Loading = {
		start: function() {
			var maskHeight = $(document).height();
			var maskWidth  = $(document).width();

			var mask  ="<div id='mask' style='position:absolute; z-index:9000; background-color:#000000; display:none; left:0; top:0;'>";
				mask +="	<img id='loadingImg' src='/images/biz/loading.gif' style='position:relative; width:60px; height:60px; display: block; margin: 0px auto;'/>";
				mask +="</div>";

			$('body').append(mask);

			$('#mask').css({
					'width' : maskWidth
					,'height': maskHeight
					,'opacity' :'0.3'
			});
			$('#loadingImg').css({
				'top': maskHeight / 2 - 150
			});

			$('#mask').show();
		},
		stop: function() {
			var ele = document.getElementById('mask');
			if (ele) {
				ele.remove();
			}
		}
	}

	return	{
		setStartTime : function(tTime) { SetStartTime(tTime);  },
		setFromTo	 : function(rowIndex, tFrom, tTo) { SetFromTo(rowIndex, tFrom, tTo);  },
		setEndTime   : function(tTime) { SetEndTime(tTime); },
		setSpan		 : function(span) { SetSpan(span); },
		addTag		 : function(rowIndex, tagName, color, timeType, unit, frequency) { AddTag(rowIndex, tagName, color, timeType, unit, frequency);},
		delTag		 : function(rowIndex) { DelTag(rowIndex); DrawTrend(); },
		delAllTag	 : function() { DelAllTag();  },		
		setCanvas	 : function(ctx) { SetCanvas(ctx);DrawTrend(); },
		setTrendType : function(type) { SetTrendType(type); },
		undo		 : function() { Undo(); },
		undoReset	 : function() { UndoReset();}, 
		refresh		 : function() { Refresh(); return [m_tStart, m_tEnd, m_MinMax, m_MeanStd]},
		setEnable	 : function(rowIndex, bEnable) { SetEnable(rowIndex, bEnable) },
		setStepLine	 : function(rowIndex, bEnable) { SetStepLine(rowIndex, bEnable) },
		setBoldLine  : function(rowIndex, bEnable) { SetBoldLine(rowIndex, bEnable) },
		setFilled	 : function(rowIndex, bEnable) { SetFilled(rowIndex, bEnable) },
		setLow		 : function(rowIndex, low) { SetLow(rowIndex, low) },
		setHigh		 : function(rowIndex, high) { SetHigh(rowIndex, high) },
		setColor	 : function(rowIndex, color){ SetColor(rowIndex, color) },
		setScaleMin  : function(rowIndex, scaleMin){ SetScaleMin(rowIndex, scaleMin) },
		setDisplayLimit : function(rowIndex, display){ SetDisplayLimit(rowIndex, display) },
		setScaleMax  : function(rowIndex, scaleMax){ SetScaleMax(rowIndex, scaleMax) },
		setBackground: function(color, textColor){ SetBackground(color, textColor) },
		setTimeType  : function(rowIndex, timeType){ SetTimeType(rowIndex, timeType) },
		setUnit		 : function(rowIndex, unit){ SetUnit(rowIndex, unit) },
		setFrequency : function(rowIndex, frequency) { SetFrequency(rowIndex, frequency) },
		setTimelock  : function(bEnable){ SetTimelock(bEnable) },
		setCommon	 : function(tagList){ SetCommon(tagList) },
		getTagList   : function() { return m_tagList;},
		getUndoCount : function(){ return m_Undo.length;},
		setGroup	 : function(rowIndex, group){ SetGroup(rowIndex, group) },
		setCountOfAxisX : function(nCount) { m_nAxisX = nCount },
		setCountOfAxisY : function(nCount) { m_nAxisY = nCount },
		setLineTypeAxisX : function(nType) { m_nLineTypeX = nType },
		setLineTypeAxisY : function(nType) { m_nLineTypeY = nType },
		getCountOfAxisX : function() { return m_nAxisX },
		getCountOfAxisY : function() { return m_nAxisY },
		getLineTypeAxisX : function() { return m_nLineTypeX },
		getLineTypeAxisY : function() { return m_nLineTypeY },
		redrawAll : function() { DrawAll(); },
		RequestValues: function(bForce) { RequestValues(bForce); }
	}
})();
