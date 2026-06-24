var bizPath = "../../../../tiles/khnp/biz/";

function isNumber(s) 
{
  s += ''; 
  s = s.replace(/^\s*|\s*$/g, ''); 
  if (s == '' || isNaN(s)) return false;
  return true;
}

function StringToDate(strDate)
{
	var strDateTime = strDate.replace(/-|:/g, " ");
	var p = strDateTime.split(" ");
	var dateTime = new Date(Number(p[0]), Number(p[1]) - 1, Number(p[2]), Number(p[3]), Number(p[4]), Number(p[5]));
	
	return dateTime;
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

// 2018-11-08 주어진 색상의 보색구하기
function oppositeColor(col)
{
	col = col.toUpperCase();
	var result = "#";
	var list1 = "0123456789ABCDEF";
	var list2 = "FEDCBA9876543210";
	
	for(var i = 0; i < col.length; i++)
	{
		var ch = col.charAt(i);
		for(var n = 0; n < list1.length; n++)
		{
			if(ch == list1.charAt(n))
				result += list2.charAt(n);
		}
	}
	
	return result;
}

function normalization(x, in_min, in_max, out_min, out_max)
{
	return (x - in_min) * (out_max - out_min) / (in_max - in_min) + out_min;
}

Number.prototype.zeroPad = function(digits) 
{
	var loop = digits;
	var zeros = "";
	while (loop) 
	{
		zeros += "0";
		loop--;
	}
	return (this.toString().length > digits) ? this.toString() : (zeros + this).slice(-digits);
}

Date.prototype.format = function(f) 
{
	if (!this.valueOf()) return " ";
	
	var d = this;

	return f.replace(/(yyyy|yy|MM|dd|E|hh|mm|ss|a\/p)/gi, function($1) 
	{
		switch ($1)
		{
			case "yyyy": return d.getFullYear();
			case "yy": return (d.getFullYear() < 10 ? "0" : "") + (d.getFullYear() % 1000);
			case "MM": return (d.getMonth() < 9 ? "0" : "") + (d.getMonth() + 1);
			case "dd": return (d.getDate() < 10 ? "0" : "") + d.getDate();
			case "HH": return (d.getHours() < 10 ? "0" : "") + d.getHours();
			case "hh": return (d.getHours() < 10 ? "0" : "") + d.getHours();
			case "mm": return (d.getMinutes() < 10 ? "0" : "") + d.getMinutes();
			case "ss": return (d.getSeconds() < 10 ? "0" : "") + d.getSeconds();
			default: return $1;
		}
	});
};

function inRect(nLeft, nTop, nWidth, nHeight)
{
	this.x = nLeft;
	this.y = nTop;
	this.width = nWidth;
	this.height = nHeight;
	this.contains = function(x, y)
	{
		return (this.x <= x && x <= this.x + this.width && this.y <= y && y <= this.y + this.height);
	}
}

function drawUnderLine(context, UxBase, x, y, metrics)
{
	context.beginPath(); 
	context.strokeStyle = UxBase.m_TextColor;
	//context.lineWidth = thickness; 
	context.moveTo(x,y+3);
	context.lineTo(x+metrics.width,y+3); 
	context.stroke();
}

CanvasRenderingContext2D.prototype.drawEllipse = function (x, y, w, h, fillmode)
{
	var kappa = .5522848,
	ox = (w / 2) * kappa, // control point offset horizontal
	oy = (h / 2) * kappa, // control point offset vertical
	xe = x + w, // x-end
	ye = y + h, // y-end
	xm = x + w / 2, // x-middle
	ym = y + h / 2; // y-middle

	this.beginPath();
	this.moveTo(x, ym);
	this.bezierCurveTo(x, ym - oy, xm - ox, y, xm, y);
	this.bezierCurveTo(xm + ox, y, xe, ym - oy, xe, ym);
	this.bezierCurveTo(xe, ym + oy, xm + ox, ye, xm, ye);
	this.bezierCurveTo(xm - ox, ye, x, ym + oy, x, ym);

	if (fillmode != true)
	{
		this.fill();
	}
	else
	{
		this.clip();
	}
	this.closePath();
	this.stroke();
}

CanvasRenderingContext2D.prototype.drawRoundRect = function (x, y, w, h, r, fillmode, mode)
{
	this.beginPath();
	if (mode == "full")
	{
		this.moveTo(x, y + r);
		this.lineTo(x, y + h - r);
		this.arcTo(x, y + h, x + r, y + h, r);
		this.lineTo(x + w - r, y + h);
		this.arcTo(x + w, y + h, x + w, y + h-r, r);
		this.lineTo(x + w, y + r);
		this.arcTo(x + w, y, x + w - r, y, r);
		this.lineTo(x + r, y);
		this.arcTo(x, y, x, y + r, r);
	}
	else if (mode == "upper")
	{
		this.moveTo(x, y + r);
		this.lineTo(x, y + h);
		this.lineTo(x + w, y + h);
		this.lineTo(x + w, y + r);
		this.arcTo(x + w, y, x + w - r, y, r);
		this.lineTo(x + r, y);
		this.arcTo(x, y, x, y + r, r);
	}
	else if (mode == "lower")
	{
		this.moveTo(x, y + r);
		this.lineTo(x, y + h - r);
		this.arcTo(x, y + h, x + r, y + h, r);
		this.lineTo(x + w - r, y + h);
		this.arcTo(x + w, y + h, x + w, y + h-r, r);
		this.lineTo(x + w, y);
		this.lineTo(x, y);
		this.lineTo(x, y + r);
	}
	else
	{
		console.log("is not mode!!");
	}
	
	if (fillmode != true)	this.fill();
	else					this.clip();
	
	this.stroke();
}

CanvasRenderingContext2D.prototype.drawTriangle = function (x, y, w, h, fillmode, mode)
{
	this.beginPath();
	if (mode == "full")
	{
		this.moveTo(x+(w/2), y);
		this.lineTo(x+w, y+h);
		this.lineTo(x, y+h);
		this.lineTo(x+(w/2), y);
	}
	else if (mode == "right")
	{
		this.moveTo(x, y);
		this.lineTo(x+w, y+h);
		this.lineTo(x, y+h);
		this.lineTo(x, y);
	}
	else
	{
		console.log("is not mode!!");
	}
	
	if (fillmode != true)	this.fill();
	else					this.clip();
	
	this.stroke();
}

CanvasRenderingContext2D.prototype.drawParallelogram = function (x, y, w, h, ofs, fillmode)
{
	this.beginPath();
	this.moveTo(x + ofs, y);
	this.lineTo(x + w, y);
	this.lineTo(x + w - ofs, y + h);
	this.lineTo(x, y + h);
	this.lineTo(x + ofs, y);
	
	if (fillmode != true)	this.fill();
	else					this.clip();
	
	this.stroke();
}

CanvasRenderingContext2D.prototype.drawTrapezoid = function (x, y, w, h, ofs, fillmode)
{
	this.beginPath();
	this.moveTo(x + ofs, y);
	this.lineTo(x + w - ofs, y);
	this.lineTo(x + w, y + h);
	this.lineTo(x, y + h);
	this.lineTo(x + ofs, y);
	
	if (fillmode != true)	this.fill();
	else					this.clip();
	
	this.stroke();
}

CanvasRenderingContext2D.prototype.drawRhombus = function (x, y, w, h, fillmode)
{
	this.beginPath();
	this.moveTo(x + w/2, y);
	this.lineTo(x, y + h/2);
	this.lineTo(x + w/2, y + h);
	this.lineTo(x + w, y + h/2);
	this.lineTo(x + w/2, y);
	
	if (fillmode != true)	this.fill();
	else					this.clip();
	
	this.stroke();
}

CanvasRenderingContext2D.prototype.drawPentagon = function (x, y, w, h, fillmode)
{
	var numberOfSides = 5;

	this.beginPath();
	this.moveTo(x+w/2, y);
	this.lineTo(x+w, y+h*2/5);
	this.lineTo(x+w*3/4, y+h);
	this.lineTo(x+w*1/4, y+h);
	this.lineTo(x, y+h*2/5);
	this.lineTo(x+w/2, y);
	// 정오각형 소스
	/*this.moveTo(x+w/2, y);
    var radius = 250;
	for(var i=1;i<=numberOfSides; ++i){
		var th = i * 2 * Math.PI/5;
		var tempX= (x+w/2) + radius * Math.sin(th);
		var tempY = y + radius - radius * Math.cos(th);
		this.lineTo(tempX,tempY);
	}*/
	
	if (fillmode != true)	this.fill();
	else					this.clip();
	
	this.stroke();
}

CanvasRenderingContext2D.prototype.drawAngularGage = function (type, x, y, w, h, val, min, max, fillColor, baseColor)
{
	// 중심점 구하기
	var mx = x + w / 2.0;
	var my = y + h / 2.0;
	// 반지름 구하기
	var radius = w / 2.0 - this.lineWidth / 2;
	// 데이터 영역 구하기
	var valNormal = 0;
	var startA = 0;
	var endA = 0;
	var endV = 0;
	if (type == 21)
	{
		valNormal = normalization(val, min, max, 1.5, 3.5);
		startA = 1.5*Math.PI;
		endA = 3.5*Math.PI;
		endV = valNormal*Math.PI;
	}
	else if (type == 22)
	{
		valNormal = normalization(val, min, max, 0.7, 2.3);
		startA = 0.7*Math.PI;
		endA = 2.3*Math.PI;
		endV = valNormal*Math.PI;
	}
	else if (type == 23)
	{
		valNormal = normalization(val, min, max, 1, 2);
		startA = 1*Math.PI;
		endA = 2*Math.PI;
		endV = valNormal*Math.PI;
	}
	else	console.log("AngularGage type["+type+"] is not type!");
	
	
	// gauge 바깥 백그라운드 원 그리고 채우기
	//this.fillStyle = baseColor;
	//this.strokeStyle = "rgba(255,255,255,0)";
	this.strokeStyle = baseColor;
	this.beginPath();
	this.arc(mx, my, radius, startA, endA, false);
	//this.lineTo(mx, my);
	//this.fill();
	this.stroke();
	this.closePath();
	
	// gauge 실 데이터 부분 채우기
	if(val != 0.0)
	{
		//this.fillStyle = fillColor;
		//this.strokeStyle = "rgba(255,255,255,0)";
		this.strokeStyle = fillColor;
		this.beginPath();
		this.arc(mx, my, radius, startA, endV, false);
		//this.lineTo(mx, my);
		//this.fill();
		this.stroke();
		this.closePath();
	}
	
	// gauge 안쪽 흰 바탕 칠하기
	/*
	radius = radius - 25;
	
	this.fillStyle = "rgba(255,255,255,1)";
	this.strokeStyle = "rgba(255,255,255,1)";
	this.beginPath();
	this.arc(mx, my, radius, startA * 0.99, endA, false);
	this.lineTo(mx, my);
	this.fill();
	this.stroke();
	this.closePath();
	*/
}

CanvasRenderingContext2D.prototype.drawAngularGage1 = function (type, x, y, w, h, val, min, max, fillColor, baseColor)
{
	var sAngle = 0;
	var eAngle = 0;
	var totalData = 0;
	if (type == 24)
	{
		sAngle = 135;
		eAngle = 500;
		totalData = 61;
	}
	else if (type == 25)
	{
		sAngle = 60;
		eAngle = 360;
		totalData = 51;
	}
	else if (type == 26)
	{
		sAngle = 270;
		eAngle = 450;
		totalData = 31;
	}
	else	console.log("AngularGage type["+type+"] is not type!");
	
	var r = w / 2.0;
	var mx = x + w / 2.0;
	var my = y + h / 2.0;
	var nCnt = 0;
	for(var fAngle = sAngle; fAngle <= eAngle; fAngle += 6)
	{
		var x1 = mx - r * Math.cos((fAngle + sAngle - 180.0) * Math.PI / 180.0);
		var y1 = my - r * Math.sin((fAngle + sAngle - 180.0) * Math.PI / 180.0);
		var x2 = mx - (r * 0.8) * Math.cos((fAngle + sAngle - 180.0) * Math.PI / 180.0);
		var y2 = my - (r * 0.8) * Math.sin((fAngle + sAngle - 180.0) * Math.PI / 180.0);
		
		var valNormal = normalization(val, min, max, 0, totalData);
		
		this.beginPath();
		this.lineWidth = r/16;
		if(valNormal >= nCnt && valNormal != 0.0)	
			this.strokeStyle = fillColor;
		else					
			this.strokeStyle = baseColor;
		
		this.moveTo(x1, y1);
		this.lineTo(x2, y2);
		this.stroke();
		nCnt++;
	}
}

CanvasRenderingContext2D.prototype.drawCircularGauge = function (type, x, y, w, h, val, arrGaugeColorList, niddleColor)
{
	// 중심점 구하기
	var mx = x + w / 2.0;
	var my = y + h / 2.0;
	// 반지름 구하기
	var radius = w / 2.0;
	//var radius = (w-5) / 2.0;
	var radius1 = radius / 10;
	var radius2 = radius1 * 3;
	// 원 내의 최대/최소값
	var nMin = 0;
	var nMax = 0;
	// 실제 값 영역 구하기
	var min = 0;
	var max = 0;
	var valNormal = 0;
	var startA = 0;
	var endA = 0;
	var endV = 0;
	var sAngle = 0;
	var eAngle = 0;
	var fAngle = 0;
	
	var arrMinMax = new Array();
	for (var ls = 0; ls < arrGaugeColorList.length; ls++)
	{
		arrMinMax.push(arrGaugeColorList[ls].from);
		arrMinMax.push(arrGaugeColorList[ls].to);
	}
	
	min = Math.min.apply(null, arrMinMax);
	max = Math.max.apply(null, arrMinMax);
	
	if (type == UxType.CircularGauge1)
	{
		sAngle = 135;
		eAngle = 495;
		nMin = 1.5;
		nMax = 3.5;
		
		startA = nMin*Math.PI;
		endA = nMax*Math.PI;
	}
	else if (type == UxType.CircularGauge2)
	{
		sAngle = 60;
		eAngle = 360;
		nMin = 0.7;
		nMax = 2.3;
		
		startA = nMin*Math.PI;
		endA = nMax*Math.PI;
	}
	else if (type == UxType.CircularGauge3)
	{
		sAngle = 270;
		eAngle = 450;
		nMin = 1;
		nMax = 2;
		
		startA = nMin*Math.PI;
		endA = nMax*Math.PI;
	}
	else	console.log("CircularGauge type["+type+"] is not type!");

	var valPrev = startA;
	for (var ls = 0; ls < arrGaugeColorList.length; ls++)
	{
		var maxVal = arrGaugeColorList[ls].to;
		endV = normalization(maxVal, min, max, nMin, nMax);
		endV = endV*Math.PI;
		// gauge 외각 백그라운드 채우기
		this.fillStyle = arrGaugeColorList[ls].color;
		//this.strokeStyle = arrGaugeColorList[ls].color;
		this.strokeStyle = "rgba(255,0,0,0)";
		this.lineWidth = 10;
		this.beginPath();
		this.arc(mx, my, radius, valPrev, endV, false);
		this.lineTo(mx, my);
		this.fill();
		this.stroke();
		//this.closePath();
		
		valPrev = endV;
	}
	
	// 실제값 표기
	fAngle = normalization(val, min, max, sAngle, eAngle);

	var x1 = mx - (w * 0.4) * Math.cos((fAngle + sAngle + 180.0) * Math.PI / 180.0);
	var y1 = my - (w * 0.4) * Math.sin((fAngle + sAngle + 180.0) * Math.PI / 180.0);
	var x2 = mx - (w * 0.3) * Math.cos((fAngle + sAngle + 175.0) * Math.PI / 180.0);
	var y2 = my - (w * 0.3) * Math.sin((fAngle + sAngle + 175.0) * Math.PI / 180.0);
	var x3 = mx - (w * 0.3) * Math.cos((fAngle + sAngle + 185.0) * Math.PI / 180.0);
	var y3 = my - (w * 0.3) * Math.sin((fAngle + sAngle + 185.0) * Math.PI / 180.0);

	this.beginPath();
	this.lineWidth = 1;
	this.fillStyle = "rgba(255,255,255,1)";
	this.strokeStyle = "rgba(255,255,255,0)";
	this.arc(mx, my, radius2, 1.5*Math.PI, 3.5*Math.PI, false);
	this.fill();
	this.stroke();

	this.fillStyle = niddleColor;
	this.strokeStyle = niddleColor;
	this.beginPath();
	this.lineTo(mx, my);
	this.lineTo(x2, y2);
	this.lineTo(x1, y1);
	this.lineTo(x3, y3);
	this.moveTo(mx, my);
	this.arc(mx, my, radius1, 1.5*Math.PI, 3.5*Math.PI, false);
	this.fill();
	this.stroke();
	this.closePath();

}

CanvasRenderingContext2D.prototype.drawLinearGauge = function (type, x, y, w, h, val, objGaugeProperties, objEffectByFill, obj)
{
	// draw Box
	this.lineWidth = obj.m_nLineWidth;
	this.strokeStyle = obj.m_LineColor;
	this.fillStyle = obj.m_GaugeProperties.baseColor;
	this.fillRect( x+10, y+5, w-20, h-5);
	
	var range = objEffectByFill.max - objEffectByFill.min;
	var selectWidth = (w - 20.0) / range;
	var dblBase = 0.0001;
	
	// draw Scale
	if (Math.abs(range) > 0)
	{
		var fHeight = h - 5.0;
		while (true)
		{
			if (range / dblBase <= 10.0) break;
			dblBase *= 10;
		}

		if (range / dblBase < 2.0) dblBase /= 10.0;

		// Small Scale
		dblBase /= 10.0;
		this.beginPath();
		this.strokeStyle = "rgba(0,0,0,1)";
		if (dblBase * selectWidth > 5.0)
		{
			var mx = x + 10.0;
			while (mx <= (x+w) - 10.0)
			{
				var tempY1 = y + 7.0 * fHeight / 8.0;
				var tempY2 = y + h;
				this.moveTo(mx, tempY1);
				this.lineTo(mx, tempY2);
				this.stroke();
				mx += dblBase * selectWidth;
			}
		}
		this.closePath();
		
		// Large scale
		dblBase *= 10.0;
		this.beginPath();
		//this.strokeStyle = "rgba(255,255,255,1)";
		if (dblBase * selectWidth > 10.0)
		{
			var mx = x + 10.0;
			var TextX = x + 10.0; 
			var fVal = objEffectByFill.min + dblBase;
			var tempY1 = y + 6.0 * fHeight / 8.0;
			var tempY2 = y + h;
			this.font = obj.m_Font;
			this.fillStyle = obj.m_TextColor;
			while (mx <= (x+w))
			{
				this.moveTo(mx, tempY1);
				this.lineTo(mx, tempY2);
				this.stroke();
				if (mx > TextX)
				{
					this.fillText(fVal, mx-8, y+h+12);
					fVal += dblBase;
					TextX = mx;
				}
				else if (mx == TextX)
				{
					this.fillText(0, mx-4, y+h+12);
					TextX = mx;
				}
				mx += dblBase * selectWidth;
			}
		}
		this.closePath();
	}
	
	// draw Niddle 
	var val = parseFloat(obj.m_Text);
	this.beginPath();
	this.strokeStyle = obj.m_GaugeProperties.niddleColor;
	this.fillStyle = obj.m_GaugeProperties.niddleColor;
	this.moveTo((val*selectWidth)+x+10 - 5.0, y - 4 );
	this.lineTo((val*selectWidth)+x+10 + 5.0, y - 4 );
	this.lineTo((val*selectWidth)+x+10 + 5.0, y + 4.0 * fHeight / 8.0);
	this.lineTo((val*selectWidth)+x+10,  y + 7.0 * fHeight / 8.0);
	this.lineTo((val*selectWidth)+x+10 - 5.0, y + 4.0 * fHeight / 8.0);
	this.fill();
	this.stroke();
}


