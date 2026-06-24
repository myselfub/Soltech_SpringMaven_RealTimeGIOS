
// Trend Info get, remove, select, save -------------------------------------------------------------------------------------

//get
function openList(req){

	var strJSON = JSON.stringify(req);
	
	var httpRequest = new XMLHttpRequest();
	httpRequest.onreadystatechange = function()
	{
		if (httpRequest.readyState === XMLHttpRequest.DONE)
		{
			if (httpRequest.status === 200) 
			{

				var fileList = JSON.parse(httpRequest.responseText);

//				if (fileList.length > 0){
					req.onData(fileList);
//				}

			}
		}
	};

	httpRequest.open("POST", "/getStorageList");
	httpRequest.setRequestHeader("Content-Type", "application/json");
	httpRequest.send(strJSON);
}

function openUserList(req){

	var strJSON = JSON.stringify(req);

	var httpRequest = new XMLHttpRequest();
	httpRequest.onreadystatechange = function()
	{
		if (httpRequest.readyState === XMLHttpRequest.DONE)
		{
			if (httpRequest.status === 200)
			{
				var userList = JSON.parse(httpRequest.responseText);
				req.onData(userList);
			}
		}
	};

	httpRequest.open("POST", "/getUserList");
	httpRequest.setRequestHeader("Content-Type", "application/json");
	httpRequest.send(strJSON);
}

//remove
function removeList(request){

	var strJSON = JSON.stringify(request);

	var httpRequest = new XMLHttpRequest();
	httpRequest.onreadystatechange = function()
	{
		if (httpRequest.readyState === XMLHttpRequest.DONE)
		{
			if (httpRequest.status === 200)
			{
				var fileList = JSON.parse(httpRequest.responseText);
					request.onData(fileList);
			}
		}
	};

	httpRequest.open("POST", "/removeStorageList");
	httpRequest.setRequestHeader("Content-Type", "application/json");
	httpRequest.send(strJSON);
}

//function fileRemove(removeFiles, team, user, callback)
//{
//	console.log(removeFiles);
//	var fileList = new Array();
//
//	for(var fileName of removeFiles)
//	{
//		var file = {};
//		file.fileName = fileName;
//		fileList.push(file);
//	}
//	
//	//2021.03.02 Beomseok 메시지 내용 고객사 요청대로 변경
//	if(fileList.length == 0)
//	{
//		alert("삭제할 데이터를 선택해주세요");
//		return;
//	}
//	else
//	{
//		var request = {};
//		request.fileList = fileList;
//		request.onData = callback;
//		request.user_team = team;
//		request.user_id = user;
//
//		console.log(request);
//		
//		var fileList = removeList(request);
//	}
//}
function fileRemove(fileName, dam, group, callback)
{
	$.ajax({
		url: "/KHNP/BIZ/removeFile",
		async: true,
		dataType : "json",
		data: {dam_code: dam, group_name: group, trend_name: fileName},
		type: 'POST',
		success: function(obj){
			callback(obj);
		},
		error : function (request, status, error){
			console.log('code: '+request.status+"\n"+'message: '+request.responseText+"\n"+'error: '+error);
		}
	});
}

function fileRemoveAll(){
	var fileList = new Array();

	var files = document.querySelectorAll('.file');
	var length = files.length;

	for(var i = 0; i < length; i++){
		var className = files[i].className;
		//if(className.indexOf("selected") != -1){
//			var name = files[i].firstChild.id;
			var name = files[i].children[1].id;

			var file = {};
			file.fileName = name;
			fileList.push(file);
		//}
	}

	if(fileList.length == 0){
		//alert("select one more items");
		return;
	}else{
		var request = {};
		request.fileList = fileList;
		request.onData = setFileList;
		request.user_team = $("#team option:selected").val();

		var fileList = removeList(request);
	}
}

//select
//function getTrendInfo(request, fileName){
//
//	var strJSON = JSON.stringify(request);
//
//	var httpRequest = new XMLHttpRequest();
//	httpRequest.onreadystatechange = function()
//	{
//		if (httpRequest.readyState === XMLHttpRequest.DONE)
//		{
//			if (httpRequest.status === 200)
//			{
//
//				var trendInfo = JSON.parse(httpRequest.responseText);
//
//				if (trendInfo.length > 0){
//					request.onData(trendInfo, fileName);
//				} 
//
//			}
//		}
//	};
//
//	httpRequest.open("POST", "/getFile");
//	httpRequest.setRequestHeader("Content-Type", "application/json");
//	httpRequest.send(strJSON);
//}

//function fileSelect(openFiles, team, user_id, callback)
//{
//	console.log(openFiles);
//	var fileList = new Array();
//
//	for(var fileName of openFiles)
//	{
//		var file = {};
//		file.fileName = fileName;
//		fileList.push(file);
//	}
//
//	var request = {};
//	request.fileList = fileList;
//	request.onData = callback;
//	request.user_team = team;
//	request.user_id = user_id;
//
//	var trendInfo = getTrendInfo(request, openFiles[0]);
//}
function fileSelect(fileName, dam, group, callback)
{
	$.ajax({
		url: "/KHNP/BIZ/getFile",
		async: true,
		dataType : "json",
		data: {dam_code: dam, group_name: group, trend_name: fileName},
		type: 'POST',
		success: function(obj){
			callback(obj);
		},
		error : function (request, status, error){
			console.log('code: '+request.status+"\n"+'message: '+request.responseText+"\n"+'error: '+error);
		}
	});

}

function fillTo(tag, index)
{
	var obj = new Object();
	obj.index = index;
	obj.tagKey = tag.name;
	obj.tagName = tag.name;
	obj.group = tag.group;
	obj.enable = tag.enable;
	obj.timeType = tag.timeType;
	obj.unit = tag.unit;
	obj.frequency = tag.frequency;
	obj.low = tag.low;
	obj.high = tag.high;
	obj.shift = tag.shift;
	obj.from = tag.from;
	obj.to = tag.to;
	obj.steped = tag.stepLine;
	obj.color = tag.color;
	obj.scaleMin = tag.scaleMin;
	obj.scaleMax = tag.scaleMax;
	obj.limit = tag.limit;
	obj.boldLine = tag.boldLine;
	obj.desc = tag.desc;

	return obj;
}

/*
function saveTrendFile(fileName, team, user_id, start, end, spanMin, tagList, bgColor, callback)
{
	var trendInfo = {};
	trendInfo.start = start.format("yyyy-MM-dd HH:mm:ss");
	trendInfo.end = end.format("yyyy-MM-dd HH:mm:ss");
	trendInfo.span = spanMin;
	trendInfo.bgColor = bgColor;
	trendInfo.group = "1";
	trendInfo.user_team = team;

	var nIndex = 0;
	trendInfo.tagList = new Array();
	for(var tag of tagList)
	{
		trendInfo.tagList.push(fillTo(tag, nIndex++));
	}

	var file = {};
	file.fileName = fileName;
	file.trendInfo = JSON.stringify(trendInfo);
		
	var fileList = new Array();
	fileList.push(file);

	var request = {};
	request.fileList = fileList;
	request.onData = callback;
	request.user_team = team;
	request.user_id = user_id;

	console.log(request);

	save(request);
}
*/
function saveTrendFile(fileName, fileDesc, dam, group_name, start, end, spanMin, tagList, bgColor, callback){
	var data = {};
	data.dam_code = dam;
	data.group_name = group_name;
	data.trend_name = fileName;
	data.trend_desc = fileDesc;
	data.start_date = start;
	data.end_date = end;
	data.span = spanMin;
	data.bg_color = bgColor;
	var nIndex = 0;

	for(var tag of tagList)
	{
//		trendInfo.push(fillTo(tag, nIndex++));

		data['tagList[' + nIndex + '].dam_code'] = dam;
		data['tagList[' + nIndex + '].group_name'] = group_name;
		data['tagList[' + nIndex + '].trend_name'] = fileName;
		data['tagList[' + nIndex + '].index'] = nIndex;
		data['tagList[' + nIndex + '].name'] = tag.name;
		data['tagList[' + nIndex + '].group'] = tag.group;
		data['tagList[' + nIndex + '].enable'] = tag.enable;
		data['tagList[' + nIndex + '].timeType'] = tag.timeType;
		data['tagList[' + nIndex + '].frequency'] = tag.frequency;
		data['tagList[' + nIndex + '].low'] = tag.low;
		data['tagList[' + nIndex + '].high'] = tag.high;
		data['tagList[' + nIndex + '].shift'] = tag.shift;
		data['tagList[' + nIndex + '].from'] = tag.from;
		data['tagList[' + nIndex + '].to'] = tag.to;
		data['tagList[' + nIndex + '].steped'] = tag.stepLine;
		data['tagList[' + nIndex + '].color'] = tag.color;
		data['tagList[' + nIndex + '].scaleMin'] = tag.scaleMin;
		data['tagList[' + nIndex + '].scaleMax'] = tag.scaleMax;
		data['tagList[' + nIndex + '].limit'] = tag.limit;
		data['tagList[' + nIndex + '].boldLine'] = tag.boldLine;
		data['tagList[' + nIndex + '].desc'] = tag.desc;
		data['tagList[' + nIndex + '].unit'] = tag.unit;

		nIndex++;
	}

	$.ajax({
		url: "/KHNP/BIZ/saveFile",
		async: true,
		dataType : "json",
//		data: {dam_code: dam, group_name: group_name, trend_name: fileName, trend_desc: fileDesc, start_date: start, end_date: end, span: spanMin, bg_color: bgColor, tagList: trendInfo},
		data: data,
		type: 'POST',
		success: function(obj){
			callback(obj.result_trend, fileName);
		},
		error : function (request, status, error){
			console.log('code: '+request.status+"\n"+'message: '+request.responseText+"\n"+'error: '+error);
		}
	});
}

//save
//function save(request){
//
//	var strJSON = JSON.stringify(request);
//	
//	var httpRequest = new XMLHttpRequest();
//	httpRequest.onreadystatechange = function()
//	{
//		if (httpRequest.readyState === XMLHttpRequest.DONE)
//		{
//			if (httpRequest.status === 200)
//			{
//
//				var result = JSON.parse(httpRequest.responseText);
//
//				if (result.length > 0){
//					var fileName = (request.fileList[0].fileName).split(".")[0];
//					request.onData(result, fileName);
//					request.user_team = $("#team option:selected").val();
//				}
//
//			}
//		}
//	};
//
//	httpRequest.open("POST", "/saveFile");
//	httpRequest.setRequestHeader("Content-Type", "application/json");
//	httpRequest.send(strJSON);
//
//}

//--------------------------------------------------------------------------------------------------------------

// Trend Chart export ------------------------------------------------------------------------------------------
function exportPNG() {
	var canvas = document.getElementById("canvas");
	var url;

	var now = new Date().format("yyyyMMddHHmm");
	var name = document.title.split(" - ")[1];

	canvas.toBlob(function(blob) {
		url = window.URL.createObjectURL(blob);
		if(name != "untitled")saveAs(blob, name+".png");
		else				  saveAs(blob, now+"_"+name+".png");
		//saveAs(blob, now+"_"+name+".png");
	});
	setTimeout(function(){
		window.URL.revokeObjectURL(url); //메모리 leak 방지
	},2000);
}

//2021.03.05 Beomseok 엑셀 내부의 데이터 표시 형식 등 수정
//2021.04.13 Beomseok 태그 별 시트를 다르게 출력하는 방식 -> 1개의 시트에 데이터를 나열하는 방식으로 변경 
//2021.04.20 Beomseok 각 태그의 데이터 수가 다를 경우에도 정상적으로 동작하도록 수정
//2021.05.07 Beomseok 변경된 tagValues에 맞게 함수 로직 수정
function exportXLS(tagValues, start, end, fileName)
{
	var now = new Date().format("yyyyMMddHHmm");
	if(fileName.indexOf("untitled") != -1) fileName = now + "_"  + fileName;
	var workbook = XLSX.utils.book_new(); //create workbook

	//Row의 최대 값 만큼 Object를 생성하기 위해 최대 값 계산
	var maxLength = 0;
	for(var i = 0; i < tagValues.length; i++){
		if(tagValues[i].Values == null)	{
			alert("데이터를 수집 중입니다");
			return false;
		}
		if(maxLength < tagValues[i].Values.length) maxLength = tagValues[i].Values.length;
	}

	//1개의 시트에 모든 데이터가 입력될 수 있도록 태그 데이터를 가공하기 위한 객체 배열 생성
	var xlsTagValues = new Array();
	for(var i = 0; i < maxLength; i++){
		xlsTagValues.push(new Object());
	}

	for(var i = 0; i < tagValues.length; i++){
		for(var j = 0; j < tagValues[i].Values.length; j++){
			xlsTagValues[j][tagValues[i].name + "_tTime"] = tagValues[i].Values[j].tTime;
			xlsTagValues[j][tagValues[i].name + "_value"] = parseFloat(tagValues[i].Values[j].value).toFixed(2);
		}
	}

	var sheet = XLSX.utils.json_to_sheet(xlsTagValues, {cellStyles:true, cellDates:true, dateNF:"YYYY-MM-DD hh:mm:ss"});
	XLSX.utils.book_append_sheet(workbook, sheet, 'sheet1');

	//데이터 포맷 수정
	for(var R = 1; R <= xlsTagValues.length; ++R)
	{
		for(var C = 0; C < Object.keys(tagValues).length; C++ )
		{
			//Date
			var cell_address = {c:(C * 2), r:R};
			var cell_ref = XLSX.utils.encode_cell(cell_address);
			if(workbook.Sheets['sheet1'][cell_ref])
			{
				workbook.Sheets['sheet1'][cell_ref].t = "d";
			}

			//Number
			cell_address = {c:(C * 2) + 1, r:R};
			cell_ref = XLSX.utils.encode_cell(cell_address);
			if(workbook.Sheets['sheet1'][cell_ref])
			{
				workbook.Sheets['sheet1'][cell_ref].t = "n";
				workbook.Sheets['sheet1'][cell_ref].z = "0.00";
			}
		}
	}

	if(workbook.SheetNames.length > 0)
	{
		var csv = XLSX.write(workbook, {bookType:'xls',  type: 'binary'});
		saveAs(new Blob([s2ab(csv)],{type:"application/octet-stream"}), fileName+'.xls');
	}

}

////2021.04.13 Beomseok 함수 백업
//function exportXLS(tagValues, start, end, fileName)
//{
//	var now = new Date().format("yyyyMMddHHmm");
//	if(fileName.indexOf("untitled") != -1) fileName = now + "_"  + fileName;
//	var workbook = XLSX.utils.book_new(); //create workbook
//
//	console.log(tagValues);
//
//
//	var nCol = 0;
//	for(var key in tagValues){	
//		tagValues[key] = tagValues[key].filter(item => item.tTime.getTime() >= start.getTime() && item.tTime.getTime() <= end.getTime());
//		tagValues[key].forEach(item => item.value = parseFloat(item.value).toFixed(2));
//
//		var sheet = XLSX.utils.json_to_sheet(tagValues[key], {cellStyles:true, cellDates:true, dateNF:"YYYY-MM-DD hh:mm:ss"});
//		XLSX.utils.book_append_sheet(workbook, sheet, 'sheet1');
//
//		for(var R = 1; R <= tagValues[key].length; ++R) 
//		{
//			//Date
//			var cell_address = {c:nCol + 0, r:R};
//			var cell_ref = XLSX.utils.encode_cell(cell_address);
//			workbook.Sheets[key][cell_ref].t = "d";
//			//Number
//			cell_address = {c:nCol + 1, r:R};
//			cell_ref = XLSX.utils.encode_cell(cell_address);
//			workbook.Sheets[key][cell_ref].t = "n";
//			workbook.Sheets[key][cell_ref].z = "0.00";
//		}
//
//		nCol++;
//	}
//
//	if(workbook.SheetNames.length > 0)
//	{
//		var csv = XLSX.write(workbook, {bookType:'xls',  type: 'binary'});
//		saveAs(new Blob([s2ab(csv)],{type:"application/octet-stream"}), fileName+'.xls');
//	}
//
//}

//etc-----------------------------------------------------------------------------------------------------------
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

function makeTimeArray(start, end){
	var arrTime = new Array();
	start = start.substr(0,15) + "0:00";
	end = end.substr(0,15) + "0:00";
	var tempDiff = Date.parse(end) - Date.parse(start);
	var tempSetDate = new Date();
	var tempDate;
	for(var i = 0; i < tempDiff+(10*60*1000); i = i+(10*60*1000)){
		tempDate = Date.parse(start) + i;
		tempSetDate.setTime(tempDate);
		var tempSetDatemonth = (tempSetDate.getMonth() < 9 ? "0" : "") + (tempSetDate.getMonth() + 1);
		var tempSetDatedate = (tempSetDate.getDate() < 10 ? "0" : "") + tempSetDate.getDate();
		var tempSetDatehour = (tempSetDate.getHours() < 10 ? "0" : "") + tempSetDate.getHours();
		var tempSetDateminute = (tempSetDate.getMinutes() < 10 ? "0" : "") + tempSetDate.getMinutes();
		var tempSetDateF = tempSetDate.getFullYear() + "-" +tempSetDatemonth + "-" + tempSetDatedate + " " + tempSetDatehour + ":" + tempSetDateminute + ":00";
		//arrTime.push(tempSetDateF);
		arrTime[tempSetDateF];
	}
	return arrTime;
}

function makeTimeArray(start, end, spanSec){
	var arrTime = new Array();
	var tempDiff = Date.parse(end) - Date.parse(start);
	var tempSetDate = new Date();
	var tempDate;
	for(var i = 0; i < tempDiff+(spanSec*1000); i = i+(spanSec*1000)){
		tempDate = Date.parse(start) + i;
		var tempSetDate = new Date();
		tempSetDate.setTime(tempDate);
		arrTime.push(tempSetDate);
	}
	return arrTime;
}

function s2ab(s) {
	if (typeof ArrayBuffer !== 'undefined') {
		var buf = new ArrayBuffer(s.length);
		var view = new Uint8Array(buf);
		for (var i = 0; i != s.length; ++i) view[i] = s.charCodeAt(i) & 0xFF;
		return buf;
	} else {
		var buf = new Array(s.length);
		for (var i = 0; i != s.length; ++i) buf[i] = s.charCodeAt(i) & 0xFF;
		return buf;
	}
}

function makeSpanData(min) {
	var spanArray = new Array(3);

	var days = Math.floor(min / 60 / 24);
	var hours = Math.floor((min - (days * 60 * 24 )) / 60);
	var mins = min - (days * 60 * 24) - (hours * 60);

	//var daysStr = days;
	//var hourStr = (hours > 9)? hours : '0' + hours
	//var minStr = (mins > 9)? mins : '0' + mins

	spanArray[0] = days, spanArray[1] = hours, spanArray[2] = mins;
	return spanArray;
	return daysStr + ' 일 ' + hourStr + ':' + minStr;
}

function makeMinData(days, hours, mins) {

	var daystoMin = days * 24 * 60;
	var hourstoMin = hours * 60;
	var Min = mins * 1;

	var spanMin = daystoMin + hourstoMin + Min;
	return spanMin;
	//return daysStr + ' 일 ' + hourStr + ':' + minStr
}

function getRandomRGBA(){
	var r = Math.floor(Math.random()*256);		// Random between 0-255
	var g = Math.floor(Math.random()*256);		// Random between 0-255
	var b = Math.floor(Math.random()*256);		// Random between 0-255
	var rgb = 'rgb(' + r + ',' + g + ',' + b + ', 1)'; // Collect all to a string
	return rgb;
}

function getRandomHEX(){
	var rgb =  getRandomRGBA();
	var hex = RGBtoHEX(rgb);

	return hex;
}

function RGBtoHEX(rgbCode){
	var rgb = rgbCode.replace( /[^%,.\d]/g, "" );

	rgb = rgb.split( "," ); 

	for ( var x = 0; x < 3; x++ ) { 
			if ( rgb[ x ].indexOf( "%" ) > -1 ) rgb[ x ] = Math.round( parseFloat( rgb[ x ] ) * 2.55 );
	} 

	var toHex = function( string ){ 
			string = parseInt( string, 10 ).toString( 16 );
			string = ( string.length === 1 ) ? "0" + string : string;

			return string; 
	}; 

	var r = toHex( rgb[ 0 ] );
	var g = toHex( rgb[ 1 ] );
	var b = toHex( rgb[ 2 ] );

	var hexType = "#" + r + g + b;

	return hexType;
}

function HEXtoRGB( hexCode ){

	var hex = hexCode.replace( "#", "" );
	var value = hex.match( /[a-f\d]/gi );

	if ( value.length == 3 ) hex = value[0] + value[0] + value[1] + value[1] + value[2] + value[2];

	value = hex.match( /[a-f\d]{2}/gi );

	var r = parseInt( value[0], 16 );
	var g = parseInt( value[1], 16 );
	var b = parseInt( value[2], 16 );

	var rgbType = "rgb(" + r + ", " + g + ", " + b + ")";

	return rgbType;
} 

function getBright( rgbCode ){

	var rgb = rgbCode.replace( /[^%,.\d]/g, "" );

	rgb = rgb.split( "," );

	for ( var x = 0; x < 3; x++ ) {
			if ( rgb[ x ].indexOf( "%" ) > -1 ) rgb[ x ] = Math.round( parseFloat( rgb[ x ] ) * 2.55 );
	}

	var bright = 	Math.round(((parseInt(rgb[0]) * 299) +
					(parseInt(rgb[1]) * 587) +
					(parseInt(rgb[2]) * 114)) / 1000);
	return bright;
}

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

//drag
var img_L,img_T,targetObj;

function moveDrag(e){
	var e_obj = window.event? window.event : e;
	var dmvx = parseInt(e_obj.clientX + img_L);
	var dmvy = parseInt(e_obj.clientY + img_T);

	//console.log("x : " + dmvx ); console.log("y : " +dmvy);
	targetObj.style.left = dmvx +"px";
	targetObj.style.top = dmvy +"px";
	return false;

}

function startDrag(e, obj){
	targetObj = obj;
	var e_obj = window.event? window.event : e;
	//console.log(getLeft(obj));
	//console.log(getTop(obj));
	img_L = getLeft(obj) - e_obj.clientX;
	img_T = getTop(obj) - e_obj.clientY;

	document.onmousemove = moveDrag;
	document.onmouseup = stopDrag;

	//if(e_obj.preventDefault)e_obj.preventDefault();
}

function getLeft(o){
	//return parseInt(o.style.left.replace('px', ''));
	return parseInt(o.offsetLeft);
}

function getTop(o){
	//return parseInt(o.style.top.replace('px', ''));
	return parseInt(o.offsetTop);
}

function stopDrag(){
	document.onmousemove = null;
	document.onmouseup = null;
}

//--------------------------------------------------------------------------------------------------------------