const SELECT_CATEGORY = { BY_NAME:"byName", BY_DESC : "byDesc", BY_DRIVER: "byDriver", BY_AREA: "byArea" };
const s_ValueType = [ "Unknown", "Bool", "Integer", "Real", "String" ];

function getContextPath() {
	var hostIndex = location.href.indexOf( location.host ) + location.host.length;
	return location.href.substring( hostIndex, location.href.indexOf('/', hostIndex + 1) );
};

Date.prototype.format = function (f) 
{
	if (!this.valueOf()) return " ";
	var weekKorName = ["일요일", "월요일", "화요일", "수요일", "목요일", "금요일", "토요일"];
	var weekKorShortName = ["일", "월", "화", "수", "목", "금", "토"];
	var weekEngName = ["Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"];
	var weekEngShortName = ["Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"];
	var d = this;
	
	return f.replace(/(yyyy|yy|MM|dd|KS|KL|ES|EL|HH|hh|mm|ss|a\/p)/gi, function ($1) {
		switch ($1) {
			case "yyyy": return d.getFullYear(); // 년 (4자리)
			case "yy": return (d.getFullYear() % 1000).zf(2); // 년 (2자리)
			case "MM": return (d.getMonth() + 1).zf(2); // 월 (2자리)
			case "dd": return d.getDate().zf(2); // 일 (2자리)
			case "KS": return weekKorShortName[d.getDay()]; // 요일 (짧은 한글)
			case "KL": return weekKorName[d.getDay()]; // 요일 (긴 한글)
			case "ES": return weekEngShortName[d.getDay()]; // 요일 (짧은 영어)
			case "EL": return weekEngName[d.getDay()]; // 요일 (긴 영어)
			case "HH": return d.getHours().zf(2); // 시간 (24시간 기준, 2자리)
			case "hh": return ((h = d.getHours() % 12) ? h : 12).zf(2); // 시간 (12시간 기준, 2자리)
			case "mm": return d.getMinutes().zf(2); // 분 (2자리)
			case "ss": return d.getSeconds().zf(2); // 초 (2자리)
			case "a/p": return d.getHours() < 12 ? "오전" : "오후"; // 오전/오후 구분
			default: return $1;
		}
	});
};

String.prototype.string = function (len) { var s = '', i = 0; while (i++ < len) { s += this; } return s; };
String.prototype.zf = function (len) { return "0".string(len - this.length) + this; };
Number.prototype.zf = function (len) { return this.toString().zf(len); };
	
Loading = {
	start: function() {
		if (document.getElementById('loading')) {
			return;
		}
		var ele = document.createElement('div');
		ele.setAttribute('id', 'loading');

		var image = document.createElement('img');
		image.setAttribute('id', 'loading-image');
		image.setAttribute('src', getContextPath() + "/resources/images/Wait.gif");
		image.setAttribute('alt', "Loading...");

		ele.appendChild(image);
		document.body.append(ele);
	},
	stop: function() {
		var ele = document.getElementById('loading');
		if (ele) {
			ele.remove();
		}
	}
}

Number.prototype.pad = function(size) 
{
	var s = String(this);
	while (s.length < (size || 2)) {s = "0" + s;}
	return s;
}

Number.prototype.withCommas = function() {
	var reg = /(^[+-]?\d+)(\d{3})/;
	var n = (this + '');

	while (reg.test(n)) n = n.replace(reg, '$1' + ',' + '$2');
	 
	return n;
}

function setDarkTheme() {
	var element = document.body;
	var content = document.getElementById("DarkModetext");
	element.className = "dark-mode";
	//content.innerText = "Dark Mode is ON";
}

function MsgBox(txtHeader,txtContent) {
	Sexy.alert('<h1>'+txtHeader+'</h1><p>'+txtContent+'</p>');
}

function ConfirmBox(title, message, func) {
	Sexy.confirm('<h1>' + title + '</h1><p>' + message + '</p>', {
		textBoxBtnOk: 'Ok',
		textBoxBtnCancel: 'Cancel',
		onComplete: function(retCode) {
			console.log(retCode);
		}
	});
}

function getValueList(url, arr) {

	var obj = new Object();
	obj.cmd = "getValues";
	obj.param = new Array();
	
	for(let tagName of arr) {
		obj.param.push(tagName)
	}
	
	req(url, JSON.stringify(obj));
}

function putValue(url, tagName, valType, value) {
	var obj = new Object();
	obj.cmd = "putValues";
	obj.param = new Array();
	
	var now = new Date(Date.now());
	var val = new Object();
	val.name = tagName;
	val.quality = 192;
	val.val = value;
	val.type = valType;
	val.time = now.format('yyyy-MM-dd HH:mm:ss.000');
	
	obj.param.push(val);
	
	req(url, JSON.stringify(obj));
}

function getDrivers(url) {
	var obj = new Object();
	obj.cmd = "getDrivers";
	obj.param = "";
	
	req(url, JSON.stringify(obj));
}

function getAreas(url) {
	var obj = new Object();
	obj.cmd = "getAreas";
	obj.param = "";
	
	req(url, JSON.stringify(obj));
}

function selectTags(url, cat, strVal) {
	var obj = new Object();
	obj.cmd = "selectTags";
	obj.param = new Object();
	obj.param.category = cat;
	obj.param.val = strVal;
	
	req(url, JSON.stringify(obj));
}

function addTag(url, tag) {
	var obj = new Object();
	obj.cmd = "addTags";
	obj.param = new Array();
	obj.param.push(tag);
	
	req(url, JSON.stringify(obj));
}

function addTags(url, tagList) {
	var obj = new Object();
	obj.cmd = "addTags";
	obj.param = tagList;
	
	req(url, JSON.stringify(obj));
}

function updateTags(url) {
	var obj = new Object();
	obj.cmd = "updateTags";
	obj.param = "";
	
	req(url, JSON.stringify(obj));
}

function deleteTag(tagName) {
	var obj = new Object();
	obj.cmd = "deleteTag";
	obj.param = tagName;
	
	req(url, JSON.stringify(obj));
}

function getScriptList(url) {
	var obj = new Object();
	obj.cmd = "scripts";
	obj.param = "";
	
	req(url,JSON.stringify(obj));
}

function getScript(url, scriptName) {
	var obj = new Object();
	obj.cmd = "getScript";
	obj.param = scriptName;
	
	req(url,JSON.stringify(obj));
}

function putScript(url, scrpt) {
	var obj = new Object();
	obj.cmd = "putScript";
	obj.param = scrpt;
	
	req(url, JSON.stringify(obj));
}

function delScript(url, scrpt) {
	var obj = new Object();
	obj.cmd = "delScript";
	obj.param = scrpt;
	
	req(url, JSON.stringify(obj));
}

function getLogs(url) {
	var obj = new Object();
	obj.cmd = "getLogs";
	obj.param = "";
	
	req(url, JSON.stringify(obj));
}

function fetchValues(url, start, end, tagList) {
	var obj = new Object();
	obj.cmd = "fetchValues";
	obj.param = {};
	obj.param.start = start.format('yyyy-MM-dd HH:mm:ss');
	obj.param.end = end.format('yyyy-MM-dd HH:mm:ss');
	obj.param.tagList = tagList;
	
	req(url, JSON.stringify(obj));
}


OnMessage = function(title, info) {
	MsgBox(title, info.msg);
}

OnNop = function() {
}

function req(url, reqData) {
	return new Promise((resolve, reject) => {
		$.ajax (
		{
			type: 'POST',
			contentType: 'application/json; charset=UTF-8',
			url: url,
			dataType: 'json',
			cache : false,
			data: reqData,
			success: function (obj) 
			{
				if(obj.cmd == "selectTags") OnSelectTags(obj.param);
				else if(obj.cmd == "getValues") OnValues(obj.param);
				else if(obj.cmd == "getDrivers") OnDrivers(obj.param);
				else if(obj.cmd == "getAreas") OnAreas(obj.param);
				else if(obj.cmd == "putValues") OnMessage(obj.cmd, obj.param);
				else if(obj.cmd == "addTags") OnMessage(obj.cmd, obj.param);
				else if(obj.cmd == "deleteTag") OnNop(obj.cmd, obj.param);
				else if(obj.cmd == "updateTags") OnMessage(obj.cmd, obj.param);
				else if(obj.cmd == "scripts") OnScripts(obj.cmd, obj.param);
				else if(obj.cmd == "getScript") OnGetScript(obj.cmd, obj.param);
				else if(obj.cmd == "putScript") OnMessage(obj.cmd, obj.param);
				else if(obj.cmd == "delScript") OnMessage(obj.cmd, obj.param);
				else if(obj.cmd == "getLogs") onGetLogs(obj.cmd, obj.param);
				else if(obj.cmd == "getDriverInfo") OnGetDriverInfo(obj.cmd, obj.param);
				else if(obj.cmd == "getDriverStat") OnGetDriverStat(obj.cmd, obj.param);
				else if(obj.cmd == "fetchValues") OnFetchValues(obj.param);
				else if(obj.cmd == "stopProcess") OnMessage(obj.cmd, obj.param);
				else if(obj.cmd == "setConfig") OnMessage(obj.cmd, obj.param);
				else console.log(obj);
				resolve();
			},
			error: function (request, status, error) 
			{
				console.log("Error" + "[" + status + "]" + error);
				reject();
			}
		});
	});
}