String.prototype.string = function (len) { var s = "", i = 0; while (i++ < len) { s += this; } return s; };
String.prototype.zf = function (len) { return "0".string(len - this.length) + this; };
Number.prototype.zf = function (len) { return this.toString().zf(len); };
Number.prototype.pad = function(size) 
{
	var s = String(this);
	while (s.length < (size || 2)) {s = "0" + s;}
	return s;
}

Number.prototype.withCommas = function() {
	var reg = /(^[+-]?\d+)(\d{3})/;
	var n = (this + "");
	 
	while (reg.test(n)) n = n.replace(reg, "$1" + "," + "$2");
	 
	return n;
}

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
			case "hh": return ((h = d.getHours() % 12) ? h : 12).zf(2); // 시간
																		// (12시간
																		// 기준,
																		// 2자리)
			case "mm": return d.getMinutes().zf(2); // 분 (2자리)
			case "ss": return d.getSeconds().zf(2); // 초 (2자리)
			case "a/p": return d.getHours() < 12 ? "오전" : "오후"; // 오전/오후 구분
			default: return $1;
		}
	});
};

function getContextPath() {
	var hostIndex = location.href.indexOf( location.host ) + location.host.length;
	return location.href.substring( hostIndex, location.href.indexOf("/", hostIndex + 1) );
};

function addAlpha(color, opacity) {
	color = color.substring(0, 7);
	const _opacity = Math.round(Math.min(Math.max(opacity || 1, 0), 1) * 255);
	return color + _opacity.toString(16).toUpperCase();
}

function ExportExcel(frameId)
{
	var fileName = "Trend Data.xlsx";
	var data = new Array();
	var rows = $("#" + frameId + "dataGrid").data("JSGrid").data;
	var fields = $("#" + frameId + "dataGrid").data("JSGrid").fields;

	var header = new Array();
	for(var i = 0; i < fields.length; i++) header.push(fields[i].title);
	data.push(header);

	for(var i = 0; i < rows.length; i++) {
		var row = new Array();
		for(var j = 0; j < fields.length; j++) {
			var val = String(rows[i][fields[j].name]);
			if (j >= 1) val = Number(val.replace(/,/gi, ""));
			if (!val) val = "";
			row.push(val);
		}
		data.push(row);
	}

	var wb = XLSX.utils.book_new();
	var newWorksheet = XLSX.utils.aoa_to_sheet(data);
	XLSX.utils.book_append_sheet(wb, newWorksheet, "sheet1");
	var wbout = XLSX.write(wb, {bookType:"xlsx", type: "binary"});
	saveAs(new Blob([s2ab(wbout)],{type:"application/octet-stream"}), fileName);
}

function s2ab(s) { 
	var buf = new ArrayBuffer(s.length);	// convert s to arrayBuffer
	var view = new Uint8Array(buf);			// create uint8array as viewer
	for (var i=0; i<s.length; i++) view[i] = s.charCodeAt(i) & 0xFF;	// convert
																		// to
																		// octet
	return buf;
}

(function(window, $, undefined) {
	let BIZTREND_DATA_KEY = "bizTrend";

	function workspace(element, config) {
		var $element = $(element);
		$element.data(BIZTREND_DATA_KEY, this);
		this._container = $element;
		this.data = [];
		this.active = true;

		this.id = element[0].id;

		this.onTaglistChanged = null; 
		this.onValueChanged = null; 

		this.canvas = element[0];
		this.context = this.canvas.getContext("2d");
		this.context.font = "12px Arial";
		this.canvas.style.zIndex= 10;

		this.createCanvas2();
		this.frontContext = this.frontCanvas.getContext("2d");
		this.frontContext.font = "12px Arial";

		this.setConfig(config);
		this.init();

		this.onSize();
	}

	workspace.prototype = {
		colorTable : [
			"#E6B0AA", "#D7BDE2", "#D4E6F1", "#D1F2EB", "#FDEBD0", "#F2F3F4", "#D6DBDF", "#F5B7B1", "#D2B4DE", "#82E0AA",
			"#85C1E9", "#73C6B6", "#82E0AA", "#F7DC6F", "#E59866", "#E59866", "#E74C3C", "#E74C3C", "#E74C3C", "#73C6B6"
		],
		tagList : new Array(),
		attr : {},
		viewList : new Array(),
		timerId : null,
		fetchTime : new Date(),

		createCanvas2 : function() {
			let self = this;

			this.frontCanvas = document.createElement("canvas");
			this.frontCanvas.id = this.canvas.id + "_front";
			this.frontCanvas.style.position = "fixed";
			this.frontCanvas.style.zIndex= 1;

			$("#" + this.canvas.id).before(this.frontCanvas);

			this.frontCanvas.onmousedown = function(e) { self.onMouseDown(e) };
			this.frontCanvas.onmouseup = function(e) { self.onMouseUp(e) };
			this.frontCanvas.onclick = function(e) { self.onClick(e) };
			this.frontCanvas.ondblclick = function(e) { self.onDblClick(e) };
			this.frontCanvas.onmousemove = function(e) { self.onMouseMove(e) };
		},

		initToolbox : function() {
			this.toolbox = {};
			this.toolbox.comm = 0;

			this.toolbox.undo = {};

			this.toolbox.excel = {};
			this.toolbox.excel.icon = new Image();
			this.toolbox.excel.icon.src = getContextPath() + "/resources/images/biznexus/excel.png";

			this.toolbox.picture = {};
			this.toolbox.picture.icon = new Image();
			this.toolbox.picture.icon.src = getContextPath() + "/resources/images/biznexus/picture.png";

			this.toolbox.up = {};
			this.toolbox.up.icon = new Image();
			this.toolbox.up.icon.src = getContextPath() + "/resources/images/biznexus/up.png";

			this.toolbox.down = {};
			this.toolbox.down.icon = new Image();
			this.toolbox.down.icon.src = getContextPath() + "/resources/images/biznexus/down.png";

			this.toolbox.clock = {};
			this.toolbox.clock.icon = new Image();
			this.toolbox.clock.icon.src = getContextPath() + "/resources/images/biznexus/clock.png";
		},

		initAttr : function() {
			this.attr.trendType = 0; 
			this.attr.backColor = "rgba(0, 0, 0, 1)";
			this.attr.textColor = "rgba(255,255,255,1)";
			this.attr.lineColor = "rgba(255,255,255,0.5)";
			this.attr.borderColor = "rgba(255,255,255,1)";
			this.attr.fontHeight = 0;
			this.attr.font = "12px Arial";
			this.attr.viewCount = 1;

			this.initViews();
		},

		initViews : function() {
			let viewList = new Array();
			for(let view of this.viewList) viewList.push(view);

			this.viewList = new Array();

			for(let idx = 1; idx <= this.attr.viewCount; idx++) {
				let view = {};

				if (typeof(viewList[idx - 1]) != "undefined")
					view = viewList[idx - 1];
				else {
					view.index = idx;
					view.indicator = [ null, null ];
					view.rect = {};
					view.area = {};
					view.start = null;
					view.end = null;
					view.span = this.span;
					view.lagTime = 0;
					view.singleAxis = false;
				}

				this.viewList.push(view);
			}
		},

		// start, end 시간 조정, span 시간 조정
		initDialog : function() {
			let dataGridDiv = document.createElement("div");
			dataGridDiv.id = this.frameId + "dataGridDlg";
			dataGridDiv.innerHTML = '<div id="' + this.frameId + 'dataGrid" style="padding: 0px 0px 40px 0px;"/>';
			document.body.appendChild(dataGridDiv);

			let modTimeDiv = document.createElement("div");
			modTimeDiv.id = this.frameId + "modTimeDlg";
			modTimeDiv.innerHTML = '<input id="' + this.frameId + 'date" type="date"><input id="' + this.frameId + 'time" type="time">';
			document.body.appendChild(modTimeDiv);

			let modSpanDiv = document.createElement("div");
			modSpanDiv.id = this.frameId + "modSpanDlg";
			modSpanDiv.innerHTML = '<input id="' + this.frameId + 'days" type="number" style="width:3em" min="0" max="999">days ' +
				'<input id="' + this.frameId + 'hours" type="number" style="width:3em" min="0" max="23">hours ' +
				'<input id="' + this.frameId + 'mins" type="number" style="width:3em" min="0" max="59">minutes';
			document.body.appendChild(modSpanDiv);

			let script = document.createElement("script");
			script.id = this.frameId + "trendScript";
			script.innerHTML = 
				'showDataGridDlg = function() { ' +
				'	$("#' + this.frameId + 'dataGridDlg").dialog("option", "title", "trend data").dialog("open");' +
				'};' +
				'$("#' + this.frameId + 'dataGridDlg").dialog({'+
				'	autoOpen: false,' +
				'	resizable:false,' +
				'	width: 800,' +
				'	buttons: {' +
				'		"Ok": function() {' +
				'			$(this).dialog("close");' +
				'		},' +
				'		"Close": function() {' +
				'			$(this).dialog("close");' +
				'		},'+
				'		"Export Excel": function() {' +
				'			ExportExcel("' + this.frameId + '");' + 
				'			$(this).dialog("close");' +
				'		}'+
				'	}' +
				'});' +
				'$("#' + this.frameId + 'dataGrid").jsGrid({' +
				'	width: "100%",' +
				'	height: "300px",' +
				'	paging: true,' +
				'	pageSize: 10000,' +
				'	pageButtonCount : 5,' +
				'	fields: ' +
				'	[' +
				'		{ name: "timeStamp", type: "text", width: 150, title :"time stamp", align: "center" }' +
				'	]' +
				'});' +
				'showSpanDlg = function(index, days, hours, mins) { ' +
				'	$("#' + this.frameId + 'days").val(days);' +
				'	$("#' + this.frameId + 'hours").val(hours);' +
				'	$("#' + this.frameId + 'mins").val(mins);' +
				'	$("#' + this.frameId + 'modSpanDlg").dialog("option", "title", index + ":Set Span").dialog("open");' +
				'};' +
				'$("#' + this.frameId + 'modSpanDlg").dialog({'+
				'	autoOpen: false,' +
				'	resizable:false,' +
				'	width: 300,' +
				'	buttons: {' +
				'		"Ok": function() {' +
				'			let title = $("#' + this.frameId + 'modSpanDlg").dialog("option", "title");' +
				'			let token = title.split(":");' +
				'			$("#' + this.id + '").bizTrend("setSpan", token[0], $("#' + this.frameId + 'days").val(), $("#' + this.frameId + 'hours").val(), $("#' + this.frameId + 'mins").val());' +
				'			$(this).dialog("close");' +
				'		},' +
				'		"Close": function() {' +
				'			$(this).dialog("close");' +
				'		}'+
				'	}' +
				'});' +
				'showModTimeDlg = function(index, cat, time) { ' +
				'	let date = new Date(time);' +
				'	let dateOnly = date.getFullYear() + "-" + (date.getMonth() + 1).pad(2) + "-" + date.getDate().pad(2);' +
				'	let timeOnly = date.getHours().pad(2) + ":" + date.getMinutes().pad(2) + ":00";' +
				'	$("#' + this.frameId + 'date").val(dateOnly);' +
				'	$("#' + this.frameId + 'time").val(timeOnly);' +
				'	$("#' + this.frameId + 'modTimeDlg").dialog("option", "title", index + ":" +cat).dialog("open");' +
				'};' +
				'$("#' + this.frameId + 'modTimeDlg").dialog({'+
				'	autoOpen: false,' +
				'	resizable:false,' +
				'	width: 300,' +
				'	buttons: {' +
				'		"Ok": function() {' +
				'			let title = $("#' + this.frameId + 'modTimeDlg").dialog("option", "title");' +
				'			let token = title.split(":");' +
				'			$("#' + this.id + '").bizTrend(token[1] == "start time" ? "setStart" : "setEnd", token[0], $("#' + this.frameId + 'date").val() + " " + $("#' + this.frameId + 'time").val());' +
				'			$(this).dialog("close");' +
				'		},' +
				'		"Close": function() {' +
				'			$(this).dialog("close");' +
				'		}'+
				'	}' +
				'});';
			document.body.appendChild(script);
		},

		init : function() {
			this.initAttr();
			this.initToolbox();
			this.initDialog();
		},

		getMinMax : function(view) {
			let min = null, max = null;
			for(let tagName in this.tagList) {
				let tag = this.tagList[tagName];
				if (tag.enable == false) continue;
				if (tag.index != view.index) continue;

				tag.min = null;
				tag.max = null;

				for(let val of tag.values) {
					if (val.val == "ERR") continue;

					let tTime = new Date(val.time);

					if (tTime.getTime() < view.start.getTime()) continue;
					if (tTime.getTime() > view.end.getTime()) continue;

					if (view.singleAxis == true) {
						if (min == null) min = Number(val.val);
						if (max == null) max = Number(val.val);
						min = Math.min(min, val.val);
						max = Math.max(max, val.val);
					}

					if (tag.min == null) tag.min = Number(val.val);
					if (tag.max == null) tag.max = Number(val.val);
					tag.min = Math.min(tag.min, val.val);
					tag.max = Math.max(tag.max, val.val);

					tag.time = val.time;
					tag.val = val.val;
				}
			}

			let range = Math.abs(max - min);
			if (range == 0) range = 1;

			let scaleMin = min - range * 0.2;
			let scaleMax = max + range * 0.2;

			for(let tagName in this.tagList) {
				let tag = this.tagList[tagName];
				if (tag.enable == false) continue;
				if (tag.index != view.index) continue;

				if (view.singleAxis == true) {
					tag.scaleMin = Math.round(scaleMin * 10) / 10;
					tag.scaleMax = Math.round(scaleMax * 10) / 10;
				}
				else {
					if (tag.autoScale == true) {
						tag.scaleMin = Math.round((tag.min - Math.abs(tag.max - tag.min) * 0.2) * 10) / 10;
						tag.scaleMax = Math.round((tag.max + Math.abs(tag.max - tag.min) * 0.2) * 10) / 10;
					}
				}
			}
		},

		calcMinMax : function() {
			for(let view of this.viewList) {
				this.getMinMax(view);
			}
		},

		onValues : function(data) {
			for(let tag of data) {
				if (typeof(this.tagList[tag.name]) == "undefined") continue;
				this.tagList[tag.name].values = tag.values;
			}

			this.calcMinMax();

			if (this.onValueChanged != null) this.onValueChanged(this.tagList);

			if (this.toolbox.comm > 1) {
				this.toolbox.comm = 0;
				this.fetch();
			}
		},

		onTimer : function() {
			if (this.active) {
				let now = new Date();
				if ((now.getTime() - this.fetchTime.getTime()) >= this.interval) {
					this.fetch();
				}
			}
		},

		setTag : function(tag, tagInfo, color, values) {
			tag.type = 1;				// 1:line, 2: step
			tag.index = 1;
			tag.source = 1;
			tag.enable = true;
			tag.autoScale = true;
			tag.name = tagInfo.name;
			tag.desc = tagInfo.desc;
			tag.color = tagInfo.color || color;
			tag.min = 0;
			tag.max = 0;
			tag.scaleMin = tagInfo.scaleMin || 0;
			tag.scaleMax = tagInfo.scaleMax || 0;
			tag.values = values;
		},

		setValues : function(tagValues) {
			this.tagList = new Array();
			for(let idx in tagValues) {
				let tagInfo = tagValues[idx];

				let tag = {};
				this.setTag(tag, tagInfo, this.colorTable[idx % this.colorTable.length], tagInfo.values);

				this.tagList[tagInfo.name] = tag;
			}

			this.calcMinMax();
			this.redraw();
		},

		delTag : function(tagName) {
			for(let name in this.tagList) {
				if (name == tagName) {
					delete this.tagList[name];
					break;
				}
			}
		},

		isExist : function(tagName) {
			let bExist = false;
			for(let name in this.tagList) {
				if (name == tagName) {
					bExist = true;
					break;
				}
			}
			return bExist;
		},

		setTagList : function(tagInfos) {
			for(let name in this.tagList) {
				let bFind = false;
				for(let tagInfo of tagInfos) {
					if (name == tagInfo.name) {
						bFind = true;
						break;
					}
				}
				if (bFind == false) this.delTag(name);
			}

			let idx = this.tagList.length;
			for(let tagInfo of tagInfos) {
				if (this.isExist(tagInfo.name) == false) {
					let tag = {};
					this.setTag(tag, tagInfo, this.colorTable[idx % this.colorTable.length], new Array());

					this.tagList[tagInfo.name] = tag;
				}
				idx++;
			}
			if (this.onTaglistChanged != null) {
				this.onTaglistChanged(this.tagList);
			}
		},

		setConfig : function(config) {
			// this.lagTime = 0;
			this.span = 2 * 3600;
			this.interval = 10 * 1000;
			this.frameId = "";

			// callback functions
			if (typeof(config.onTaglistChanged) != "undefined") this.onTaglistChanged = config.onTaglistChanged;
			if (typeof(config.onValueChanged) != "undefined") this.onValueChanged = config.onValueChanged;

			if (typeof(config.span) != "undefined") this.span = config.span;
			if (typeof(config.interval) != "undefined") this.interval = config.interval;
			if (typeof(config.tagList) != "undefined") this.setTagList(config.tagList);
			if (typeof(config.frame) != "undefined" && config.frame != "") {
				this.frame = $("#" + config.frame.id + " .contents-box").length > 0 ? $("#" + config.frame.id + " .contents-box")[0] : $("#" + config.frame.id)[0];
				this.frameId = config.frame.id + "_";
			}
		}, 

		startEnd : function(view) {
			if (view.start == null || this.timerId != null) {
				let now = new Date();

				view.start = new Date(now);
				view.end= new Date(now);
			}

			view.start.setSeconds(view.end.getSeconds() + view.lagTime - view.span);
			view.end.setSeconds(view.end.getSeconds() + view.lagTime);

			return {
				start : view.start,
				end : view.end
			}
		},

		getView : function(index) {
			let view = null;
			for(view of this.viewList) {
				if (view.index == index) break;
			}

			return view;
		},

		findView : function(x, y) {
			let view = null;
			for(view of this.viewList) {
				let rect = view.rect;
				if (rect.left <= x && rect.left + rect.width >= x &&
					rect.top <= y && rect.top + rect.height + this.attr.fontHeight * 2.5 >= y) {
						break;
				}
			}

			return view;
		},

		getEnabledTagCounnt : function() {
			let cnt = 0;

			for(let tagName in this.tagList) {
				if (this.tagList[tagName].enable == false) continue;
				cnt++;
			}

			return cnt;
		},

		fetch : function() {
			if (this.getEnabledTagCounnt() > 0) {
				if (this.toolbox.comm == 0 ) {
					bizTrend.valueManager.fetchTrendValues(this, this.tagList);
					this.fetchTime = new Date();
				}
				this.toolbox.comm++;
				for(let view of this.viewList)
					bizTrend.trendManager.drawFront(this, view);
			}
		},

		redraw : function() {
			this.canvas.width = this.canvas.clientWidth;
			this.canvas.height = this.canvas.clientHeight;
			this.frontCanvas.width = this.canvas.clientWidth;
			this.frontCanvas.height = this.canvas.clientHeight;

			bizTrend.trendManager.drawAll(this, true);
			// bizTrend.trendManager.drawToolbox(this);
		},

		refreshMode : function(bAuto) {
			let self = this;
			if (bAuto == true && this.timerID == null) {
				this.fetch();
				this.timerId = setInterval(function() { self.onTimer(); }, 100);
			}
			if (bAuto == false && this.timerID != null) clearInterval(this.timerId);
			this.redraw();
		},

		setSpan : function(index, days, hours, mins) {
			let view = this.getView(index);
			view.span = days * 3600 * 24 + hours * 3600 + mins * 60;
			if (view.span == 0) view.span = 30 * 60;
			this.redraw();
			this.fetch();
		},

		setStart : function(index, strTime) {
			let time = new Date(strTime);
			let view = this.getView(index);

			view.span = (view.end.getTime() - time.getTime()) / 1000; 

			let now = new Date();
			view.lagTime = (time - now) / 1000 + view.span;

			this.redraw();
			this.fetch();
		},

		setEnd : function(index, strTime) {
			let time = new Date(strTime);
			let view = this.getView(index);

			if (time.getTime() > view.start.getTime()) {
				view.span = (time.getTime() - view.start.getTime()) / 1000; 

				let now = new Date();
				view.lagTime = (time - now) / 1000;
			}
			this.redraw();
			this.fetch();
		},

		onSize : function() {
			let width = this.canvas.offsetWidth;
			let height = this.canvas.offsetHeight;

			this.setSize(width, height)
		},

		setSize : function(width, height) {
			this.canvas.clientWidth = width;
			this.canvas.clientHeight = height;
			this.canvas.width = width;
			this.canvas.height = height;

			this.frontCanvas.offsetWidth = width;
			this.frontCanvas.offsetHeight = height;

			this.redraw();
		},

		setFocus : function(name) {
			for(let tagName in this.tagList) {
				let tag = this.tagList[tagName];
				if (tag.name == name || name == "*") 
					tag.color = addAlpha(tag.color, 1.0);
				else
					tag.color = addAlpha(tag.color, 0.3);
			}

			this.redraw();
		},

		onDblClick : function(e) {
			let view = this.findView(e.offsetX, e.offsetY);
			
			if (e.offsetX - view.rect.left <= 0) {
				//view.singleAxis = view.singleAxis == true ? false : true;
				this.redraw();
			}
			else {
				bizTrend.trendManager.createOrDeleteIndicator(view, e.offsetX, e.offsetY); 
			}
			
			bizTrend.trendManager.drawFront(this, view);
		},

		onClick : function(e) {
		},

		onMouseUp : function(e) {
			bizTrend.trendManager.onMouseUp(this, e.offsetX, e.offsetY);
		},

		onMouseDown : function(e) {
			bizTrend.trendManager.onMouseDown(this, e.offsetX, e.offsetY);
		},

		onMouseMove : function(e) {
			bizTrend.trendManager.onMouseMove(this, e.offsetX, e.offsetY);
		},

		getRect : function() {
			let rect = {};
			rect.left = 0;;
			rect.top = 0;
			rect.width = this.canvas.clientWidth;
			rect.height = this.canvas.clientHeight;

			return rect;
		},

		newRect : function(view) {
			let layoutList = [ 
				[{ x:0, y:0, w:1.00, h:1.0 }],
				[{ x:0, y:0, w:0.5, h:1.0 }, { x:0.5, y:0, w:0.5, h:1.0 } ],
				[{ x:0, y:0, w:0.5, h:0.5 }, { x:0.5, y:0, w:0.5, h:0.5 }, { x:0, y:0.5, w:1.0, h:0.5 }],
				[{ x:0, y:0, w:0.5, h:0.5 }, { x:0.5, y:0, w:0.5, h:0.5 }, { x:0, y:0.5, w:0.5, h:0.5 }, { x:0.5, y:0.5, w:0.5, h:0.5 }]

			];

			let rect = {};
			let layout = layoutList[this.attr.viewCount - 1][view.index - 1];
			if (typeof(layout) != "undefined") {
				rect.left = layout.x * this.canvas.clientWidth;
				rect.top = layout.y * this.canvas.clientHeight;
				rect.width = this.canvas.clientWidth * layout.w - this.attr.fontHeight;
				rect.height = this.canvas.clientHeight * layout.h;
			}

			return rect;
		},

		// 2022.06.07 김유빈 추가 - Request Stop
		setActive : function(bActive) {
			this.active = bActive;
		},

		// 2022.06.07 김유빈 추가 - TODO: TagList Clear 
		clearTagList : function() {
			this.tagList = new Array();
		},

		// 2022.08.10 김유빈 추가
		btnCommandClick : function(cmd) {
			let bRefresh = false;
			let _trendManager = bizTrend.trendManager;
			let view = this.viewList[0];
			let spans = _trendManager.splitSpan(view.span);
			if (cmd != -1) {
				switch(cmd) {
					case 0 : _trendManager.adjViews(this, -1); break;
					case 2 : _trendManager.adjViews(this, 1); break;
					case 4 : _trendManager.saveImage(this); break;
					case 5 : _trendManager.showDataGrid(this); break;
					case 10 : showSpanDlg(view.index, spans.days, spans.hours, spans.mins); break;
					case 21 : showModTimeDlg(view.index, "start time", view.start); break; 
					case 22 : showModTimeDlg(view.index, "end time", view.end); break; 
				}
				bRefresh = true;
			}

			if (bRefresh == true) _trendManager.drawAll(this, true);
		}
	}

	$.fn.bizTrend = function(config, param, val1, val2, val3) {
		this.each(function() {
			var $element = $(this),
				instance = $element.data(BIZTREND_DATA_KEY);
 
			if (typeof(instance) == "undefined") {
				let obj = new workspace($element, config);
				window.addEventListener("resize", function() {
					obj.onSize(); } );
			} 
			else {
				switch(config) {
					case "setTagList" : 
						instance.setTagList(param);
						instance.fetch();
						instance.onSize();
						break;
					case "delTag" : 
						instance.delTag(param); 
						instance.fetch();
						instance.onSize();
						break;
					case "refresh" :
						instance.calcMinMax(); 
						instance.onSize(); 
						break;
					case "fetch" :
						instance.fetch(); 
						break;
					case "setValues" :
						instance.setValues(param); 
						break;
					case "refreshMode" :
						instance.refreshMode(param); 
						break;
					case "setStart" :
						instance.setStart(param, val1); 
						break;
					case "setEnd" :
						instance.setEnd(param, val1); 
						break;
					case "setSpan" :
						instance.setSpan(param, val1, val2, val3); 
						break;
					case "setFocus" :
						instance.setFocus(param); 
						break;
					case "setActive" :
						instance.setActive(param); 
						break;
					case "clearTagList" :
						instance.clearTagList(); 
						break;
					case "btnCommandClick" :
						instance.btnCommandClick(param); 
						break;
				}
			}
		});

		return this;
	};

	window.bizTrend = {
		version: "1.0.0"
	};
}(window, jQuery));

(function(bizTrend, $, undefined) {

	let numbericFormat = function(nVal, nDec, bComma) {
		if (typeof nVal == "undefined")
			return nVal;
		else {
			nVal = nVal.toFixed(nDec);

			var strVal = nVal.toString();

			var decPart = strVal.split(".");
			if (bComma == true)
				strVal = decPart[0].replace(/\B(?=(\d{3})+(?!\d))/g,",") + (decPart[1] ? "." + decPart[1] : "");

			return strVal;
		}
	}

	let timeToX = function(time, start, end, left, width) {
		var ratio = (Number(time) - Number(start)) / (Number(end) - Number(start));
		return ratio * Number(width) + Number(left);
	}

	let valueToY = function(val, min, max, top, height) {
		let ratio = 1 - (val - min) / (max - min);
		ratio = Math.max(0, ratio);
		ratio = Math.min(1, ratio);
		var y = ratio * height + top;
		y = Math.min(y, top + height);
		y = Math.max(y, top);

		return y;
	}

	let xToTime = function(x, start, end, left, width) {
		var ratio = (x - left) / width;
		var time =	ratio * (Number(end) - Number(start)) + Number(start);

		return new Date(time);
	}

	let yToValue = function(y, min, max, top, height) {
		var ratio = 1 - (y - top) / height;

		return ratio * (max - min) + min;
	}



	function trendManager() {
	}

	trendManager.prototype = {
		moveIndicator : function(view, x) {
			var bDone = false;
			for(var ind of view.indicator) {
				if (ind == null) continue;
				if (ind.enable == false) continue;
				if (view.rect.left > x) continue;
				if (view.rect.left + view.rect.width < x) continue;
				ind.x = x;
				bDone = true;
				break;
			}

			return bDone;
		},

		setNow : function(workspace) {
			workspace.lagTime = 0;
			workspace.fetch();
			this.drawAll(workspace, false);
		},

		moveTime : function(workspace, span) {
			workspace.lagTime -= span;
			workspace.fetch();
			for(let view of workspace.viewList)
				this.draw(workspace, view);
		},

		shiftTime : function(workspace, view, x1, x2) {
			if (workspace.timerId != null) {
				let startEnd = workspace.startEnd(view);
				let rect = view.rect;

				let start = xToTime(x1, startEnd.start, startEnd.end, rect.left, rect.width);
				let end = xToTime(x2, startEnd.start, startEnd.end, rect.left, rect.width);

				let sececonds = (end.getTime() - start.getTime()) / 1000;
				if (view.area.x1 < view.area.x2) sececonds = -sececonds;
				view.lagTime += sececonds;

				workspace.calcMinMax();
				this.draw(workspace, view);

				workspace.fetch();
			}
		},

		zoomTime : function(workspace, view, x1, x2) {
			let startEnd = workspace.startEnd(view);
			let rect = view.rect;

			view.start = xToTime(x1, startEnd.start, startEnd.end, rect.left, rect.width);
			view.end = xToTime(x2, startEnd.start, startEnd.end, rect.left, rect.width);
			view.span = (view.end.getTime() - view.start.getTime()) / 1000;

			let now = new Date();
			view.lagTime = (view.end - now) / 1000;

			workspace.calcMinMax();
			this.draw(workspace, view);
			if (workspace.timerId != null) workspace.fetch();
		},

		adjTime : function(workspace, x, y) {
			let bRefresh = false;
			let view = workspace.findView(x, y);
			if (typeof(view.area.x1) != "undefined") {
				view.area.x2 = x;
				view.area.y2 = y;

				let x1 = Math.min(view.area.x1, view.area.x2);
				let x2 = Math.max(view.area.x1, view.area.x2);

				let y1 = Math.min(view.area.y1, view.area.y2);
				let y2 = Math.max(view.area.y1, view.area.y2);

				if (x2 - x1 > 10) {
					if (y2 - y1 > 200) 
						this.zoomTime(workspace, view, x1, x2);
					else 
						this.shiftTime(workspace, view, x1, x2);

					bRefresh = true;
				}

				view.area = {};
			}

			return bRefresh;
		},

		adjViews : function(workspace, cnt) {
			let view = Number(workspace.attr.viewCount);
			view += cnt;
			view = Math.min(view, 4);
			view = Math.max(view, 1);
			workspace.attr.viewCount = view;
			workspace.redraw();
			workspace.initViews();
		},

		getCommand : function(workspace, x, y) {
			let rect = workspace.viewList[0].rect;
			let nCmd = -1;

			if (y < rect.top) {
				nCmd = Math.floor((x - rect.left) / 24);
			}
			else {
				let view = workspace.findView(x , y);
				rect = view.rect;
				if (y >= rect.top && y <= rect.top + 24) {
					nCmd = Math.floor((rect.left + rect.width - x) / 24);
					nCmd = nCmd >= 0 && nCmd <= 3 ? 10 : -1;
				}
				else {
					if (y > rect.top + rect.height && y < rect.top + rect.height + 2 * workspace.attr.fontHeight ) {
						nCmd = Math.floor((x - rect.left) / 24);
						nCmd = nCmd >= 0 && nCmd <= 1 ? 21 : -1;
						if (nCmd == -1) {
							nCmd = Math.floor((rect.left + rect.width - x) / 24);
							nCmd = nCmd >= 0 && nCmd <= 1 ? 22 : -1;
						} 
					}
				}
			}

			return nCmd;
		},

		resampleData : function(workspace) {
			let secs1 = workspace.viewList[0].start.getTime();

			let data = new Array();
			for(let tagName in workspace.tagList) {
				let tag = workspace.tagList[tagName];
				if (tag.values.length == 0) continue;

				let time = new Date(Math.floor(secs1 / 60000) * 60000);
				let val1 = null, val2 = null;
				//let decPos = tag.values[0].val.lastIndexOf(".") == -1 ? 0 : tag.values[0].val.length - tag.values[0].val.lastIndexOf(".") - 1;
				// 2024.02.02 jgs 수정. 배희섭 차장 요청 소수점 3자리
				let decPos = 3;

				let idx = 0;
				for(let val of tag.values) {
					let t = new Date(val.time);
					val2 = val;
					while(time.getTime() <= t.getTime()) {
						if (val1 != null) {
							let t1 = new Date(val1.time);
							let t2 = new Date(val2.time);
							let newVal = (Number(val2.val) - Number(val1.val)) / (t2.getTime() - t1.getTime()) * (time.getTime() - t1.getTime()) + Number(val1.val);
							newVal = numbericFormat(newVal, decPos, true);

							if (data.length > idx) {
								let row = data[idx];
								row[tagName] = newVal;
							} 
							else {
								let row = {};
								row.timeStamp = time.format("yyyy-MM-dd HH:mm");
								row[tagName] = newVal;
								data.push(row);
							}

							idx++; 
						}
						time.setSeconds(time.getSeconds() + 60);
					}
					val1 = val;
				}
			}

			return data;
		},

		saveImage : function(workspace) {
			const link = document.createElement("a");
			link.download = "trend.png";
			link.href = workspace.canvas.toDataURL();
			link.click();
			link.delete;
		},

		showDataGrid : function(workspace) {
			var fields = $("#" + workspace.frameId + "dataGrid").data("JSGrid").fields;
			fields.splice(1);
			for(let tagName in workspace.tagList) {
				let field = {}
				field.name = tagName;
				field.type = "text"
				field.title = tagName;
				field.align = "right";
				field.width = 150;

				fields.push(field);
			}

			$("#" + workspace.frameId + "dataGrid").jsGrid("option", "fields", fields);

			if (fields.length > 1) {
				let data = this.resampleData(workspace);
				$("#" + workspace.frameId + "dataGrid").jsGrid("option", "data", data);
				showDataGridDlg();
			}
		},

		doCommand : function(workspace, x, y) {
			let bRefresh = false;
			let view = workspace.findView(x,y);

			let cmd = this.getCommand(workspace, x, y);
			let spans = this.splitSpan(view.span);
			if (cmd != -1) {
				switch(cmd) {
					case 0 : this.adjViews(workspace, -1); break;
					case 2 : this.adjViews(workspace, 1); break;
					case 4 : this.saveImage(workspace); break;
					case 5 : this.showDataGrid(workspace); break;		// to
																		// data
					case 10 : showSpanDlg(view.index, spans.days, spans.hours, spans.mins); break;
					case 21 : showModTimeDlg(view.index, "start time", view.start); break; 
					case 22 : showModTimeDlg(view.index, "end time", view.end); break; 
				}

				bRefresh = true;
			}

			return bRefresh;
		},

		onMouseUp : function(workspace, x, y) {
			let view = workspace.findView(x,y);
			for(var ind of view.indicator) {
				if (ind == null) continue;
				ind.enable = false;
			}

			let bRefresh = false;
			if (this.adjTime(workspace, x, y) == true) bRefresh = true;
			if (this.doCommand(workspace, x, y) == true) bRefresh = true;

			if (bRefresh == true) this.drawAll(workspace, true);
		},

		onMouseDown : function(workspace, x, y) {
			let view = workspace.findView(x,y);
			if (y > view.rect.top) {
				let bFlag = false;
				for(var ind of view.indicator) {
					if (ind == null) continue;
					if (Math.abs(x - ind.x) <= 4) {
						ind.enable = true;
						bFlag = true;
					}
				}

				if (bFlag == false) {
					view.area.x1 = x;
					view.area.y1 = y;
				}
			}
		},

		onMouseMove : function(workspace, x, y) {
			let view = workspace.findView(x,y);

			let bDrawFront = false;
			var bDone = this.moveIndicator(view, x);
			if (bDone == true) bDrawFront = true;

			if (typeof(view.area.x1) != "undefined") {
				view.area.x2 = x;
				view.area.y2 = y;

				bDrawFront = true;
			}

			let cmd = this.getCommand(workspace, x, y);

			document.body.style.cursor = "default";
			if (cmd == 0 || cmd == 2 || cmd == 4 || cmd == 5 || cmd == 10 || cmd == 11) 
				document.body.style.cursor = "Pointer";

			if (y > view.rect.top + view.rect.height) {
				if (x - view.rect.left > 0 && x - view.rect.left < 60) {
					document.body.style.cursor = "Pointer";
				}

				if (view.rect.left + view.rect.width - x < 60) {
					document.body.style.cursor = "Pointer";
				}
			}

			if (bDrawFront == true) this.drawFront(workspace, view);
		},

		drawAll : function(workspace, clearBack) {
			if (clearBack == true) {
				let rect = workspace.getRect();
				rect.top += workspace.attr.fontHeight * 1.6;
				this.drawBackground(workspace);
			}

			for(let view of workspace.viewList) {
				this.draw(workspace, view);
				this.drawFront(workspace);
			}

		},

		draw : function(workspace, view) {
			let rect = workspace.newRect(view);

			workspace.context.font = workspace.attr.font;
			workspace.attr.fontHeight = workspace.context.measureText("M").width * 1.2;
			this.drawTrend(workspace, rect, view);

			view.rect = rect;
		},

		findValues : function(workspace, view, time) {
			let retValues = new Array();

			for(let tagName in workspace.tagList) {
				let tag = workspace.tagList[tagName];
				if (tag.enable == false) continue;
				if (tag.index != view.index) continue;

				let obj1 = {}, obj2 = {};
				for(let val of tag.values) {
					let tTime = new Date(val.time);
					if (time.getTime() == tTime.getTime()) {
						retValues[tag] = val.val;
						break;
					}
					else if (time.getTime() < tTime.getTime()) {
						obj2 = val;

						let tTime1 = new Date(obj1.time);
						let tTime2 = new Date(obj2.time);

						if (tag.type == 1)
							retValues[tagName] = (Number(obj2.val) - Number(obj1.val)) / (tTime2.getTime() - tTime1.getTime()) * (time.getTime() - tTime1.getTime()) + Number(obj1.val);
						else
							retValues[tagName] = obj1.val;
						break;
					}
					obj1 = val;
				}
			}

			return retValues;
		},

		splitSpan : function(span) {
			let days = Math.floor(span / (3600 * 24)); span -= days * 3600 * 24;
			let hours = Math.floor(span / 3600); span -= hours * 3600;
			let mins = Math.floor(span / 60); span -= mins * 60;

			return {
				"days" : days,
				"hours" : hours,
				"mins" : mins
			};
		},

		drawSpan : function(context, span, x, y) {
			let spans = this.splitSpan(span);
			let strSpan = spans.days.pad(4) + "days " + spans.hours.pad(2) + ":" + spans.mins.pad(2);
			context.fillText(strSpan, x, y);
		},

		drawMainToolbox : function(workspace) {
			let context = workspace.frontContext;
			context.fillStyle = "rgba(0, 255, 120, 1.0)";

			let rect = workspace.getRect();
			// context.clearRect(rect.left, rect.top, rect.width,
			// workspace.attr.fontHeight * 1.6);
			context.clearRect(rect.left, rect.top, rect.width, rect.height);
			rect = workspace.viewList[0].rect;
			context.font = workspace.attr.font;

			if (workspace.toolbox.comm == true)
				context.drawImage(workspace.toolbox.clock.icon, 0, 4);

			let x = rect.left;

			x += 0 * 24; context.drawImage(workspace.toolbox.down.icon, x, 4);
			x += 1 * 24; context.fillText(workspace.attr.viewCount.pad(2), x, 14);;
			x += 1 * 24; context.drawImage(workspace.toolbox.up.icon, x, 4);
			x += 2 * 24; context.drawImage(workspace.toolbox.picture.icon, x, 4);
			x += 1 * 24; context.drawImage(workspace.toolbox.excel.icon, x, 4);
		} ,

		drawToolbox : function(workspace, view) {
			let context = workspace.frontContext;
			let rect = view.rect;
			let y = rect.top + 14; 
			let x = rect.left + rect.width - 2 * workspace.attr.fontHeight;

			context.fillStyle = "rgba(0, 255, 120, 1.0)";
			// 2022.08.10 김유빈 추가
			context.font = "15px Arial";

			x -= 3 * (2 * 15); this.drawSpan(context, view.span, x, y);
		},

		drawFront : function(workspace) {
			this.drawMainToolbox(workspace);
			for(let view of workspace.viewList) {
				let context = workspace.frontContext;
				let rect = view.rect;

				let startEnd = workspace.startEnd(view);
				this.drawIndicator(workspace, view, startEnd, rect, view.indicator[0]);
				this.drawIndicator(workspace, view, startEnd, rect, view.indicator[1]);

				if (typeof(view.area.x1) != "undefined") {
					let x = Math.min(view.area.x1, view.area.x2);
					let y = Math.min(view.area.y1, view.area.y2);
					let w = Math.abs(view.area.x1 - view.area.x2);
					let h = Math.abs(view.area.y1 - view.area.y2);

					if (h > 200) {
						context.fillStyle = "rgba(0, 0, 255, 0.5)";
						context.fillRect(x, y, w, h);
					}
				}

				this.drawToolbox(workspace, view);
			}
		},

		drawBackground : function(workspace) {
			let context = workspace.context;

			let rect = workspace.getRect();

			context.clearRect(rect.left, rect.top, rect.width, rect.height);
			context.fillStyle = workspace.attr.backColor;
			context.fillRect(rect.left, rect.top, rect.width, rect.height);
		},

		drawIndicator : function(workspace, view, startEnd, rect, ind) {
			if (ind != null) {
				let context = workspace.frontContext;
				context.beginPath();
				context.strokeStyle = "rgba(0, 255, 0, 1.0)";
				context.lineWidth = 2;

				context.moveTo(ind.x, rect.top);
				context.lineTo(ind.x, rect.top + rect.height);
				context.stroke();

				let tTime = xToTime(ind.x, startEnd.start, startEnd.end, rect.left, rect.width);
				let strTime = tTime.format("yyyy-MM-dd HH:mm:ss");
				let timeWidth = context.measureText(strTime).width;

				var x = ind.x - timeWidth / 2;
				if (x <rect.left) x = rect.left;
				if (x + timeWidth > (rect.left + rect.width)) x = (rect.left + rect.width) - timeWidth;

				let fontHeight = context.measureText("M").width * 1, y = rect.top + rect.height - 2;
				context.fillStyle = "rgba(0, 255, 0, 1.0)";
				context.fillText(strTime, x, y);

				y -= fontHeight * 1.4;
				let values = this.findValues(workspace, view, tTime);

				for(let tagName in values) {
					let val = Number(values[tagName]);
					let strVal = "[" + tagName + "] " + numbericFormat(val, 1, true);

					context.fillStyle = workspace.tagList[tagName].color;
					context.font = workspace.attr.font;

					let valWidth = context.measureText(strVal).width;
					if (view.rect.left + view.rect.width > valWidth + ind.x + 4)
						context.fillText(strVal, ind.x + 4, y);
					else
						context.fillText(strVal, ind.x - 4 - valWidth, y);

					y -= fontHeight * 1.4;
				}
			}
		},

		drawTrend1 : function(workspace, rect, view) {
			this.drawYaxisByValue(workspace, rect, view);
			this.drawXaxisByTime(workspace, rect, view);
			this.drawLineChart(workspace, rect, view);
		},

		drawTrend : function(workspace, rect, view) {

			let attr = workspace.attr;
			rect.left += attr.fontHeight;
			rect.width -= attr.fontHeight;
			rect.top += 2 * attr.fontHeight;
			rect.height -= 5 * attr.fontHeight;

			switch(attr.trendType) {
				case 0 : this.drawTrend1(workspace, rect, view); 
			}
		},

		drawLineChart : function(workspace, rect, view) {
			let context = workspace.context;
			let startEnd = workspace.startEnd(view);

			let idx = 1;
			for(let tagName in workspace.tagList) {
				let tag = workspace.tagList[tagName]
				if (tag.enable == false) continue;
				if (tag.index != view.index) continue;

				context.fillStyle = tag.color;
				context.fillText(tag.name, rect.left + 4, rect.top + idx * workspace.attr.fontHeight * 1.2);
				idx++; 

				context.beginPath();
				context.strokeStyle = tag.color;

				let values = tag.values, bInit = true;

				let prevY = 0;
				for(let val of values) {

					let tTime = new Date(val.time);
					let x = timeToX(tTime, startEnd.start, startEnd.end, rect.left, rect.width);

					x = Math.max(x, rect.left);
					x = Math.min(x, rect.left + rect.width);

					let y = 0;
					if (val.val != "ERR") {
						y = valueToY(val.val, tag.scaleMin, tag.scaleMax, rect.top, rect.height);
						if (y < rect.top || y > rect.top + rect.height) continue;
					}
					else {
						bInit = true;
						continue;
					}

					if (bInit == true) {
						context.moveTo(x, y);
						bInit = false;
					} 
					else {
						if (tag.type == 2) {			// steped chart
							context.lineTo(x, prevY);
						}

						context.lineTo(x,y);
					}

					prevY = y;
				}
				context.stroke();
			}
		},

		drawXaxisByTime : function(workspace, rect, view) {
			let context = workspace.context;
			let startEnd = workspace.startEnd(view);
			let attr = workspace.attr;

			context.beginPath();
			context.fillStyle = attr.textColor;
			context.lineWidth = 1;
			context.strokeStyle = attr.lineColor;
			context.font = workspace.attr.font;

			// 구간 갯수를 계산한다.
			var nCount = rect.width / (attr.fontHeight * 10);
			nCount = nCount >= 10 ? 10 : nCount >= 5 ? 5 : 2; 

			var tSpan = (startEnd.end - startEnd.start) / (1000 * nCount);
			var tTime = new Date(startEnd.start);
			var nDay = tTime.getDate();
			var y = rect.top + rect.height + 1.5 * attr.fontHeight;
			for(var i = 0; i <= nCount; i++)
			{
				var x = timeToX(tTime, startEnd.start, startEnd.end, rect.left, rect.width);

				context.moveTo(x, y - 1.5 * attr.fontHeight);
				context.lineTo(x, rect.top);

				var strDate = tTime.format("yyyy-MM-dd");
				var strTime = tTime.format("HH:mm:ss");
				var nOffsetD = context.measureText(strDate).width;
				var nOffsetT = context.measureText(strTime).width;

				if (i == 0 || i == nCount || nDay != tTime.getDate())
				{
					var x1 = x - nOffsetD / 2;
					if (i == 0) x1 += nOffsetD / 2;
					if (i == nCount) x1 -= nOffsetD / 2;

					context.fillText(strDate, x1, y);
				}
				nDay = tTime.getDate();

				var x2 = x - nOffsetT / 2;
				if (i == 0) x2 += nOffsetT / 2;
				if (i == nCount) x2 -= nOffsetT / 2;

				context.fillText(strTime, x2, y + attr.fontHeight);

				tTime.setSeconds(tTime.getSeconds() + tSpan);

			}
			context.stroke();

			context.lineWidth = 2;
			context.strokeStyle = attr.borderColor;
			context.strokeRect(rect.left, rect.top, rect.width, rect.height);
		},

		drawYaxisByValue : function(workspace, rect, view) {
			let context = workspace.context;
			let scaleMin = null, scaleMax = null;
			let textWidth = context.measureText(numbericFormat(0, 2, true)).width;

			for(let tagName in workspace.tagList) {
				let tag = workspace.tagList[tagName];

				if (tag.enable == false) continue;
				if (tag.index != view.index) continue;

				tag.scaleMin = Number(tag.scaleMin);
				tag.scaleMax = Number(tag.scaleMax);

				textWidth = Math.max(textWidth, context.measureText(numbericFormat(tag.scaleMin, 2, true)).width);
				textWidth = Math.max(textWidth, context.measureText(numbericFormat(tag.scaleMax, 2, true)).width);

				//if (tag.autoScale == false) continue;

				if (scaleMin == null) scaleMin = tag.scaleMin;
				if (scaleMax == null) scaleMax = tag.scaleMax;

				scaleMin = Math.min(scaleMin, tag.scaleMin);
				scaleMax = Math.max(scaleMax, tag.scaleMax);
			}

			let offsetY = 4;
			if (view.singleAxis == false) {
				for(let tagName in workspace.tagList) {
					let tag = workspace.tagList[tagName];
					if (tag.enable == false) continue;
					if (tag.index != view.index) continue;

					offsetY += workspace.attr.fontHeight
					this.drawYaxisByValue1(workspace, rect, tag.scaleMin, tag.scaleMax, offsetY, textWidth, tag.color, false);
				}
			}

			offsetY = 4;
			this.drawYaxisByValue1(workspace, rect, scaleMin, scaleMax, offsetY, textWidth, workspace.attr.textColor, true);
		},

		drawYaxisByValue1 : function(workspace, rect, scaleMin, scaleMax, offsetY, textWidth, textColor, flag) {
			let context = workspace.context;
			context.font = workspace.attr.font;

			let attr = workspace.attr;

			let top = rect.top;
			let bottom = (rect.top + rect.height);

			let count = rect.height / (attr.fontHeight * 5);
			count = count >= 10 ? 10 : count >= 5 ? 5 : 2; 

			let gap = (scaleMax - scaleMin) / count;

			let arrScale = new Array(count + 1);
			for(let i = 0; i <= count; i++) {
				arrScale[i] = numbericFormat(scaleMin + gap * i, 2, true);
			}

			context.beginPath();
			context.fillStyle = textColor;
			context.lineWidth = 1;
			context.strokeStyle = attr.lineColor;
			context.save();

			let gapY = (bottom - top) / count, y = rect.top + offsetY;;

			for(var i = count; i >= 0; i--) {
				var x = rect.left + textWidth - context.measureText(arrScale[i]).width;
				if (flag == false && i == 0) y = rect.top + rect.height - offsetY + attr.fontHeight - 4;

				if (gap > 0) context.fillText(arrScale[i], x, y);

				if (flag == true) {
					context.moveTo(rect.left + textWidth + attr.fontHeight - ( i == 0 || i == count ? 8 : 4), y - 4.0);
					context.lineTo(rect.left + rect.width, y - 4.0);
				}

				y += gapY;
			}

			context.stroke();
			context.restore();

			if (flag == true) {
				rect.left = rect.left + textWidth + attr.fontHeight;
				rect.width -= textWidth + attr.fontHeight;
			}
		},

		createOrDeleteIndicator : function(view, x, y) {
			if (y > view.rect.top + 24 && y < view.rect.top + view.rect.height) {
				var bDelete = false;
				for(var idx = 0; idx < view.indicator.length; idx++) {
					if (view.indicator[idx] == null) continue;
					if ( Math.abs(x - view.indicator[idx].x) <= 4 ) {
						view.indicator[idx] = null;
						bDelete = true;
						break;
					}
				}

				if (bDelete == false) {
					for(var idx = 0; idx < view.indicator.length; idx++) {
						if (view.indicator[idx] != null) continue;
						view.indicator[idx] = { "x" : x, "y" : y, "enable" : false }; // enable은
																						// 버튼이
																						// 눌리면
																						// true
																						// 떼면
																						// false로
																						// 처리
						break;
					}
				}
			}
		}
	}

	bizTrend.trendManager = new trendManager();
}(bizTrend, jQuery));

(function(bizTrend, $, undefined) {
	function reqTrendValues(reqData, workspace) {
		return new Promise((resolve, reject) => {
			$.ajax ( {
				type: "POST",
				contentType: "application/json; charset=UTF-8",
				url: "req-hdr",
				dataType: "json",
				cache : false,
				data: reqData,
				success: function (obj) {
					switch(obj.cmd) {
						case "fetchValues" : workspace.onValues(obj.param); break;
						default:
							//console.log(obj);
					}

					workspace.toolbox.comm = 0;
					workspace.redraw();

					resolve();
				},
				error: function (request, status, error) 
				{
					workspace.toolbox.comm = 0;
					workspace.redraw();

					console.error("Error" + "[" + status + "]" + error);
					reject();
				}
			});
		});
	}

	function valueManager() {
	}

	valueManager.prototype = {
		fetchTrendValues : function(workspace, tagList) {
			this.fetchTreandValuesByRtdb(workspace, tagList);
			setTimeout(()=>this.fetchTreandValuesByRdb(workspace, tagList), 100);
		},
		
		fetchTrend : function(workspace, tagNames, startEnd) {
			var obj = new Object();
			obj.cmd = "fetchValues";
			obj.param = {};
			obj.param.start = startEnd.start.format("yyyy-MM-dd HH:mm:ss");
			obj.param.end = startEnd.end.format("yyyy-MM-dd HH:mm:ss");
			obj.param.fit = true;
			obj.param.tagList = tagNames;

			reqTrendValues(JSON.stringify(obj), workspace);
		},
		
		fetchTreandValuesByRtdb : function(workspace, tagList) {
			for(let view of workspace.viewList) {
				let startEnd = workspace.startEnd(view);
				let tagNames = new Array();
				for(let name in tagList) {
					let tag = workspace.tagList[name];
					if (tag.enable == false) continue;
					if (tag.index != view.index) continue; 
					if (tag.source != 1) continue;
					tagNames.push(name);
				}

				if (tagNames.length > 0) {
					this.fetchTrend(workspace, tagNames, startEnd)
				}
			}
		},
		
		fetchTreandValuesByRdb : function(workspace, tagList) {
			for(let view of workspace.viewList) {
				let startEnd = workspace.startEnd(view);
				let tagNames = new Array();
				for(let name in tagList) {
					let tag = workspace.tagList[name];
					if (tag.enable == false) continue;
					if (tag.index != view.index) continue; 
					if (tag.source != 2) continue;
					tagNames.push('#' + name);
				}
		
				if (tagNames.length > 0) {
					this.fetchTrend(workspace, tagNames, startEnd)
				}	
			}
		}
	}

	bizTrend.valueManager = new valueManager();
}(bizTrend, jQuery));