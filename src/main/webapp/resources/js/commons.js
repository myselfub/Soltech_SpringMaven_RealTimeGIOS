/**
 * @target
 */
var common_js = {}; // This is WebSquare JavaScript Marker. Do not remove this
// line.

var commonSettings = {
	// 서버 통신 서비스 호출을 위한 Context Path
	CONTEXT_PATH : "",

	// 서버 통신 서비스 호출을 위한 Service Url (Context Path 이하 경로)
	SERVICE_URL : "",

	// 서버 통신 기본 모드 ( "asynchronous" / "synchronous") - "synchronous"는 비권장 통신 방식임
	DEFAULT_OPTIONS_MODE : "asynchronous",

	// 서버 통신 기본 미디어 타입
	DEFAULT_OPTIONS_MEDIATYPE : "application/json",

	// 서버 통신 Form 미디어 타입
	FORM_OPTIONS_MEDIATYPE : "application/x-www-form-urlencoded",

	// 서버 통신 기본 인코딩 타입
	DEFAULT_ENCODING : "UTF-8",

	// 서버 통신 기본 프로세싱 메세지
	DEFAULT_PROCESSMSG : "조회 중입니다.",
	DEFAULT_SEARCH_PROCESSMSG : "조회 중입니다.",
	DEFAULT_DELETE_PROCESSMSG : "삭제 중입니다.",
	DEFAULT_ADD_PROCESSMSG : "추가 중입니다.",
	DEFAULT_REGIST_PROCESSMSG : "등록 중입니다.",
	DEFAULT_SAVE_PROCESSMSG : "저장 중입니다.",
	DEFAULT_MODIFY_PROCESSMSG : "수정 중입니다.",
	DEFAULT_IMPORT_PROCESSMSG : "처리 중입니다.",
	DEFAULT_MOVE_PROCESSMSG : "이동 중입니다.",
	DEFAULT_PAYMENT_MAX : "결재 라인을 더 이상 추가할 수 없습니다.",
	DEFAULT_PAYMENT_EMPTY : "지정된 결재 라인이 없습니다.",
	DEFAULT_PAYMENT_EQUALS : "결재 라인 변동사항이 없습니다.",

	// BizNexus 기본 대기시간
	BIZ_DEFAULT_INTERVAL : 1000,

	// BizNexus 긴문자 대기시간
	BIZ_LONG_INTERVAL : 60 * 1000,

	// BizNexus 기본 레이아웃 경로
	getBizLayoutPath : function() {
		return this.getContextPath() + "/resources/layout/";
	},

	// BizNexus 기본 이미지 경로
	getBizImagesPath : function() {
		return this.getContextPath() + "/resources/images/";
	},

	// BizNexus 기본 URL 접두사
	getBizUrlPrefix : function() {
		return this.getContextPath() + "/";
	},

	// BizNexus 요청 URL
	getBizRequestUrl : function() {
		return this.getBizUrlPrefix() + "req-hdr";
	},

	getContextPath : function() {
		var hostIndex = location.href.indexOf(location.host)
				+ location.host.length;
		return location.href.substring(hostIndex, location.href.indexOf("/",
				hostIndex + 1)).replace("/m", "");
	},

	msg : "msg",

	slideSpeed : 600,

	// 비밀번호 처리 정규식
	pwRegex : /^(?=.*?[#?!@$%^&*-]).{9,}$/,

	// 요일
	weekDay : ["일", "월", "화", "수", "목", "금", "토"]
};

common_js.getContentAbleSize = function(frameId, margin, padding, minHeight) {
	var frameHeight = 0;
	var titleHeight = 0;
	var boxHeight = 0;
	var boxWidth = 0;
	var pagingHeight = 0;
	var defaultMinHeight = this.isMobile() ? window.innerHeight : 500;
	margin = typeof margin == "undefined" || !margin ? (8 + 1) : margin;
	padding = typeof padding == "undefined" || !padding ? (5 * 2) : padding;
	minHeight = typeof minHeight == "undefined" || !minHeight ? defaultMinHeight : minHeight;
	var frameInBody = document.getElementById(frameId);
	frameHeight = frameInBody ? frameInBody.offsetHeight : 0;
	var frameInTitles = document.querySelectorAll("#" + frameId + " .content-top");
	if (frameInTitles != null && frameInTitles) {
		for(frameInTitle of frameInTitles) {
			titleHeight += frameInTitle.offsetHeight;
		}
	}
	var frameInBoxs = document.querySelectorAll("#" + frameId + " .search-box");
	if (frameInBoxs != null && frameInBoxs) {
		for(frameInBox of frameInBoxs) {
			boxHeight += frameInBox.offsetHeight + padding + Math.ceil(margin / frameInBoxs.length);
			boxWidth += frameInBox.offsetWidth + padding;
		}
	}
	var frameInPagings = document.querySelectorAll("#" + frameId + " .w2pageList");
	if (frameInPagings != null && frameInPagings) {
		for(frameInPaging of frameInPagings) {
			pagingHeight += frameInPaging.offsetHeight + Math.ceil(margin / frameInPagings.length);
		}
	}
	var height = frameHeight - titleHeight - boxHeight - pagingHeight - Math.floor(margin / 2) - 1;
	if (height < minHeight) {
		height = minHeight;
	}
	var width = Math.round(height * 1.7);
	if (width < 200) {
		width = 200;
	}

	return {
		"width" : width,
		"height" : height,
		"frameWidth" : boxWidth
	};
};

common_js.globalErrorHandler = function(resObj) {
	var scopeCom = gcm.win._getScope(resObj.id).com;

	var detailStr = "HTTP STATUS INFO";
	detailStr += resObj.responseReasonPhrase;
	detailStr += " ";
	detailStr += resObj.responseStatusCode;
	detailStr += "URI:";
	detailStr += resObj.resourceUri;
	detailStr += resObj.responseBody;

	var msgObj = {
		statusCode : "E",
		errorCode : "E9998",
		message : "서버 오류입니다. 자세한 내용은 관리자에게 문의하시기 바랍니다.",
		messageDetail : detailStr
	};

	// com.win.alert("test");
	scopeCom.sbm.resultMsg(msgObj.message);
};

common_js.ckEditorTextChange = function(orgText, type) {
	var resultText = "";
	orgText = orgText || "";
	if (!type || "html" == type) {
		orgText = orgText.replaceAll("<br />", "\n");
		orgText = orgText.replaceAll(" ", "&nbsp;");
		var textSplit = orgText.split("\n");
		if (textSplit.length > 1) {
			textSplit.forEach(text => {
				text = "<p>" + text + "</p>";
				resultText += text;
			});
		} else {
			resultText = orgText;
		}
	} else if (type && "data" == type) {
		orgText = orgText.replaceAll("&nbsp;", " ");
		orgText = orgText.replaceAll("<p>", "");
		orgText = orgText.replaceAll("</p>", "\n");
		resultText = orgText;
	} else if (type && "4data" == type) {
		orgText = orgText.replaceAll("\n", "");
		orgText = orgText.replaceAll("&nbsp;", " ");
		orgText = orgText.replaceAll("<p></p>", "");
		orgText = orgText.replaceAll("<p>", "");
		orgText = orgText.replaceAll("</p>", "\n");
		if (orgText.substr(-1) == "\n") {
			orgText = orgText.substr(0, orgText.length-1);
		}
		resultText = orgText;
	} else if ("text" == type) {
		orgText = orgText.replaceAll("&nbsp;", " ");
		orgText = orgText.replaceAll("<p>", "<br>");
		orgText = orgText.replaceAll("</p>", "");
		resultText = orgText;
	}
	return resultText;
};

common_js.ckEditorTextRemoveHtmlTag = function(text) {
	text = text.replace(/<br\/>/ig, "\n");
	text = text.replace(/<(\/p)([^>]*)>/ig, "\n");
	text = text.replace(/<(\/)?([a-zA-Z]*)(\s[a-zA-Z]*=[^>]*)?(\s)*(\/)?>/ig, "");
	text = text.replace(/(<([^>]+)>)/gi, "");
	text = text.replace(/&nbsp;/gi," ");
	text = text.replace(/&ensp;/gi,"  ");
	text = text.replace(/&emsp;/gi,"    ");

	return text;
};

common_js.ckEditorResetTimeoutAddEvent = function(id, event, func) {
	if (CKEDITOR.instances[id]?.document != undefined) {
		CKEDITOR.instances[id].document["$"].addEventListener(event, function(e) {
			func(e);
		});
		return;
	} else {
		setTimeout(function() {
			common_js.ckEditorResetTimeoutAddEvent(id, event, func);
		}, 100);
	}
};

common_js.ckEditorResetTimeoutReadOnly = function(id, bool) {
	if (CKEDITOR.instances[id]?.document != undefined) {
		CKEDITOR.instances[id].setReadOnly(bool);
		return;
	} else {
		setTimeout(function() {
			common_js.ckEditorResetTimeoutReadOnly(id, bool);
		}, 100);
	}
};

common_js.ckEditorEditIconChange = function() {
	var iconList = document.querySelectorAll('button.ck-button.ck-block-toolbar-button svg.ck-icon.ck-button__icon[viewBox="0 0 20 20"] path[d="M6.999 2H15a1 1 0 0 1 0 2h-1.004v13a1 1 0 1 1-2 0V4H8.999v13a1 1 0 1 1-2 0v-7A4 4 0 0 1 3 6a4 4 0 0 1 3.999-4z"]');
	if (!iconList.length) {
		return false;
	}
	iconList.forEach(elm => {
		elm.parentElement.setAttribute("viewBox", "0 0 576 512");
		elm.setAttribute("d", "M402.6 83.2l90.2 90.2c3.8 3.8 3.8 10 0 13.8L274.4 405.6l-92.8 10.3c-12.4 1.4-22.9-9.1-21.5-21.5l10.3-92.8L388.8 83.2c3.8-3.8 10-3.8 13.8 0zm162-22.9l-48.8-48.8c-15.2-15.2-39.9-15.2-55.2 0l-35.4 35.4c-3.8 3.8-3.8 10 0 13.8l90.2 90.2c3.8 3.8 10 3.8 13.8 0l35.4-35.4c15.2-15.3 15.2-40 0-55.2zM384 346.2V448H64V128h229.8c3.2 0 6.2-1.3 8.5-3.5l40-40c7.6-7.6 2.2-20.5-8.5-20.5H48C21.5 64 0 85.5 0 112v352c0 26.5 21.5 48 48 48h352c26.5 0 48-21.5 48-48V306.2c0-10.7-12.9-16-20.5-8.5l-40 40c-2.2 2.3-3.5 5.3-3.5 8.5z");
	});
	return true;
};

common_js.ckEditorObserve = function(txaId, func) {
	var frameId = txaId.startsWith("#") ? $(txaId) : $("#" + txaId);
	var iconChanged = false;
	var observer = new MutationObserver(function(mutations) {
		mutations.forEach(function(mutation) {
			if (!txaId.includes("Menual" || !txaId.includes("cke"))) {
				if (!iconChanged) {
					iconChanged = common_js.ckEditorEditIconChange();
					observer.disconnect();
					return;
				}
			} else {
				if (!iconChanged) {
					iconChanged = common_js.ckEditorEditIconChange();
				}
				if (func && typeof func == "function") {
					func();
				}
			}
		});
	});

	observer.observe(frameId[0], {
		attributes : true
	});
};

common_js.getStringDelHtmlTag = function(value) { 
	return value.replace(/(<([^>]+)>)/ig,"");
};

common_js.fillText = function(text, fillChar, maxLength, direction) {
	while (text.length < maxLength) {
		if (!direction || direction == "front" || direction == "0") { // 앞부터
			text = fillChar + text;
		} else { // 뒤부터
			text += fillChar;
		}
	}
	return text;
};

common_js.parseDate = function(date, format) {
	if (!date || date == "" || date == null || typeof(date) == "undefined") {
		date = new Date();
	} else if (typeof date == "string") {
		if (date.indexOf("-") < 0 && date.indexOf(".") < 0) {
			var dateFormat = "";
			var yLength = format.split("y").length - 1;
			var MLength = format.split("M").length - 1;
			var dLength = format.split("d").length - 1;
			var HLength = format.split("H").length - 1;
			var hLength = format.split("h").length - 1;
			var mLength = format.split("m").length - 1;
			var sLength = format.split("s").length - 1;

			if (yLength > 0) {
				dateFormat += date.substr(format.indexOf("y"), yLength);
			} else {
				dateFormat += new Date().getFullYear();
			}
			if (MLength > 0 && date.length >= yLength) {
				dateFormat += "-" + date.substr(format.indexOf("M"), MLength);
			} else {
				dateFormat += "-" + (new Date().getMonth() + 1);
			}
			if (dLength > 0 && date.length >= MLength) {
				dateFormat += "-" + date.substr(format.indexOf("d"), dLength);
			} else {
				dateFormat += "-" + new Date().getDate();
			}
			date_ = new Date(dateFormat);

			if (HLength > 0 || hLength > 0) {
				date_.setHours(HLength > 0 ? date.substr(format.indexOf("H"), HLength) : date.substr(format.indexOf("h"), hLength));
			}
			if (mLength > 0) {
				date_.setMinutes(date.substr(format.indexOf("m"), mLength));
			}
			if (sLength > 0) {
				date_.setSeconds(date.substr(format.indexOf("s"), sLength));
			}
			date = date_;
		} else {
			var reg = /["가-힣"]/;
			if (reg.test(date)) {
				date = date.replace("시", ":").replace("분", ":").replace("초", ":");
				date.substr(0, date.lastIndex(":"));
			}
			date = new Date(date);
		}
	} else if (typeof date == "number") {
		date = new Date(date);
	} else if (typeof date == "object") {
		return date;
	} else {
		return null;
	}
	return date;
};

common_js.parseDateFormat = function(date, format, option) {
	date = this.parseDate(date, format);
	if (!date) {
		return null;
	}
	if (!format) {
		return null;
	}
	if (!option) {
		option = 0;
	}

	var result;
	if (option == 0) {
		result = format;
	} else {
		result = {};
	}
	if (format.includes("yyyy")) {
		var year = date.getFullYear();
		if (option == 0) {
			result = result.replace("yyyy", year);
		} else {
			result.year = year;
		}
	} else if (format.includes("yy")) {
		var year = String(date.getFullYear()).substr(-2);
		if (option == 0) {
			result = result.replace("yyyy", year);
		} else {
			result.year = year;
		}
	}

	if (format.includes("MM")) {
		var month = date.getMonth() + 1;
		month = (month >= 10 ? month : "0" + month);
		if (option == 0) {
			result = result.replace("MM", month);
		} else {
			result.month = month;
		}
	} else if (format.includes("M")) {
		var month = (date.getMonth() + 1);
		if (option == 0) {
			result = result.replace("M", month);
		} else {
			result.month = month;
		}
	}

	if (format.includes("day")) {
		var weekday = date.getDay();
		if (option == 0) {
			result = result.replace("day", commonSettings["weekDay"][weekday]) + "요일";
		} else {
			result.weekday = commonSettings["weekDay"][weekday] + "요일";
		}
	} else if (format.includes("dy")) {
		var weekday = date.getDay();
		if (option == 0) {
			result = result.replace("dy", commonSettings["weekDay"][weekday]);
		} else {
			result.weekday = commonSettings["weekDay"][weekday];
		}
	}

	if (format.includes("dd")) {
		var day = date.getDate();
		day = (day >= 10 ? day : "0" + day);
		if (option == 0) {
			result = result.replace("dd", day);
		} else {
			result.day = day;
		}
	} else if (format.includes("d")) {
		var day = date.getDate();
		if (option == 0) {
			result = result.replace("d", day);
		} else {
			result.day = day;
		}
	}

	if (format.includes("HH")) {
		var hour = date.getHours();
		hour = hour >= 10 ? hour : "0" + hour;
		if (option == 0) {
			result = result.replace("HH", hour);
		} else {
			result.hour = hour;
		}
	} else if (format.includes("H")) {
		var hour = date.getHours();
		if (option == 0) {
			result = result.replace("H", hour);
		} else {
			result.hour = hour;
		}
	} else if (format.includes("hh")) {
		var hour = date.getHours();
		var ampm = hour >= 12 ? "P.M " : "A.M ";
		hour = hour % 12;
		hour = hour ? hour : 12;
		hour = hour >= 10 ? hour : "0" + hour;
		if (option == 0) {
			result = result.replace("hh", ampm + hour);
		} else {
			result.ampm = ampm;
			result.hour = hour;
		}
	} else if (format.includes("h")) {
		var hour = date.getHours();
		var ampm = hour >= 12 ? "P.M " : "A.M ";
		hour = hour % 12;
		hour = hour ? hour : 12;
		if (option == 0) {
			result = result.replace("h", ampm + hour);
		} else {
			result.ampm = ampm;
			result.hour = hour;
		}
	}

	if (format.includes("mm")) {
		var minute = date.getMinutes();
		minute = minute >= 10 ? minute : "0" + minute;
		if (option == 0) {
			result = result.replace("mm", minute);
		} else {
			result.minute = minute;
		}
	} else if (format.includes("m")) {
		var month = (date.getMonth() + 1);
		if (option == 0) {
			result = result.replace("m", minute);
		} else {
			result.minute = minute;
		}
	}

	if (format.includes("ss")) {
		var second = date.getSeconds();
		second = second >= 10 ? second : "0" + second;
		if (option == 0) {
			result = result.replace("ss", second);
		} else {
			result.second = second;
		}
	} else if (format.includes("s")) {
		var second = date.getSeconds();
		if (option == 0) {
			result = result.replace("s", second);
		} else {
			result.second = second;
		}
	}

	return result;
};

/**
 * 특정일자에 날짜를 더한다.
 * 
 * param <String> 년원일 (yyyyMMdd)
 * param <Number> 더할 날짜
 * return YYYYMMDD
 */
common_js.addDay = function(pYmd, offset) {
	var yyyy = pYmd.substr(0, 4);
	var mm = eval(pYmd.substr(4, 2) + "- 1");
	var dd = pYmd.substr(6, 2);

	var dt3 = new Date(yyyy, mm, eval(dd + "+" + offset));

	yyyy = dt3.getFullYear();
	mm = (dt3.getMonth() + 1) < 10 ? "0" + (dt3.getMonth() + 1) : (dt3.getMonth() + 1);
	dd = dt3.getDate() < 10 ? "0" + dt3.getDate() : dt3.getDate();

	return "" + yyyy + "" + mm + "" + dd;
}

common_js.parseQueryString = function(queryString) {
	if (!queryString) {
		return {};
	}
	var queryStringSplit = queryString.replace("?", "").split(/[=?&]/);
	var params = {};
	for (var i = 0; i < queryStringSplit.length; i++) {
		params[queryStringSplit[i]] = queryStringSplit[++i];
	}
	return params;
};

common_js.parseLastUri = function(uri) {
	if (!uri) {
		uri = location.pathname;
	}
	var lastUri = uri.substr(uri.indexOf(commonSettings.getBizUrlPrefix())
		+ commonSettings.getBizUrlPrefix().length).split("/").slice(-1)[0];
	return lastUri;
};

common_js.isMobile = function() {
	var pcFilter = new RegExp("win16|win32|win64|mac");
	var mobileFilter = new RegExp("Android|Mobile|webOS|iPhone|iPad|iPod|BlackBerry|Windows CE|IEMobile|Opera Mini|LG|MOT|SAMSUNG|SonyEricsson");
	if (navigator.platform) {
		return !pcFilter.test(navigator.platform.toLowerCase()) || mobileFilter.test(navigator.userAgent);
	} else {
		return false;
	}
};

common_js.countSpecficChar = function(text, findChar) {
	var count = 0;
	var pos = text.indexOf(findChar);

	while (pos !== -1) {
		count++;
		pos = text.indexOf(findChar, pos + 1);
	}
	return count;
};

common_js.redirectQuery = function() {
	var contextPath = "/";
	var queryString = common_js.parseQueryString(location.search);
	if (queryString["redirect"] && queryString["redirect"] == "login") {
		$p.getComponentById(queryString["redirect"].toUpperCase()).click();
		history.replaceState(null, null, contextPath);
	}
};

common_js.decToHexColor = function(colorNum) {
	var reg = /[^0-9]/g;
	colorNum = colorNum || "";
	colorNum = String(colorNum).replace(reg, "");
	colorNum = Number(colorNum) || "";
	var colorStr = colorNum.toString(16) || "f";
	var colorStrLen = colorStr.length;
	if (colorStr.length < 6) {
		var repetStr = "";
		var repetNum = 6 % colorStr.length;
		if (6 % colorStr.length) {
			repetStr = colorStr.slice(0, 6 % colorStr.length);
		} else {
			repetStr = colorStr;
		}
		while (colorStr.length < 6) {
			colorStr += repetStr;
		}
	}
	if (!colorStr.startsWith("#")) {
		colorStr = "#" + colorStr;
	}

	return colorStr.toUpperCase();
};

common_js.pxPermm = function() {
	let mm = 0;
	var px2mmBox = document.createElement("div");
	px2mmBox.style.width = "100mm";
	document.body.append(px2mmBox);
	mm = px2mmBox.offsetWidth;
	px2mmBox.remove();

	return mm / 100;
};

common_js.mmTopx = function(mm) {
	return common_js.pxPermm() * mm;
};

common_js.colorTable = function(code) {
	var colors = [];
	switch(code) {
		case 0:
			colors = ["#32B92D", "#FF6EB0", "#FFCB00", "#93228D", "#B84B9E", "#F20075"];
			break;
		case 1:
			colors = ["#462066", "#FFB85F", "#FF7A5A", "#00AAA0", "#8ED2C9", "#FCF4D9"];
			break;
		case 2:
			colors = ["#525564", "#74828F", "#96C0CE", "#BEB9B5", "#C25B56", "#FEF6EB"];
			break;
		case 3:
			colors = ["#525564", "#74828F", "#96C0CE", "#BEB9B5", "#C25B56", "#FEF6EB"];
			break;
		case "ms_chart":
			colors = ["#BABABA", "#3264FA", "#FF6EB0"];
			break;
		default:
			colors = ["#0072BB", "#FF4C3B", "#FFD034", "#333333", "#C6C8CA", "#EFEFEF"];
			break;
	}

	return colors;
};

common_js.dataPivot = function(data, tempKeyArr) {
	if (!tempKeyArr) {
		tempKeyArr = ["ZA", "ZB", "ZC", "ZD", "ZE", "ZF", "ZG", "ZH", "ZI"];
	}
	var pivotArr = [];
	var dataKeySet = Object.keys(data[0]);
	var newKeyArr = [...dataKeySet].concat(tempKeyArr);
	for (var row = 0; row < data.length; row++) {
		for (var col = 0; col < dataKeySet.length; col++) {
			if (!pivotArr[col]) {
				pivotArr[col] = {};
			}
			pivotArr[col][newKeyArr[row]] = data[row][dataKeySet[col]];
		}
	}

	return pivotArr;
};

common_js.btnIconCreate = function() {
	var icons = document.querySelectorAll("i.icon-delete-on");
	for(icon of icons) {
		if (!icon.hasChildNodes("svg") && !icon.hasChildNodes("path")) {
			icon.innerHTML = '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 448 512">'
				+ '<!--! Font Awesome Pro 6.1.1 by @fontawesome - https://fontawesome.com License - https://fontawesome.com/license (Commercial License) Copyright 2022 Fonticons, Inc. -->'
				+ '<path d="M160 400C160 408.8 152.8 416 144 416C135.2 416 128 408.8 128 400V192C128 183.2 135.2 176 144 176C152.8 176 160 183.2 160 192V400zM240 400C240 408.8 232.8 416 224 416C215.2 416 208 408.8 208 400V192C208 183.2 215.2 176 224 176C232.8 176 240 183.2 240 192V400zM320 400C320 408.8 312.8 416 304 416C295.2 416 288 408.8 288 400V192C288 183.2 295.2 176 304 176C312.8 176 320 183.2 320 192V400zM317.5 24.94L354.2 80H424C437.3 80 448 90.75 448 104C448 117.3 437.3 128 424 128H416V432C416 476.2 380.2 512 336 512H112C67.82 512 32 476.2 32 432V128H24C10.75 128 0 117.3 0 104C0 90.75 10.75 80 24 80H93.82L130.5 24.94C140.9 9.357 158.4 0 177.1 0H270.9C289.6 0 307.1 9.358 317.5 24.94H317.5zM151.5 80H296.5L277.5 51.56C276 49.34 273.5 48 270.9 48H177.1C174.5 48 171.1 49.34 170.5 51.56L151.5 80zM80 432C80 449.7 94.33 464 112 464H336C353.7 464 368 449.7 368 432V128H80V432z"/>'
				+ '</svg>' + icon.innerHTML;
		}
	}

	var icons = document.querySelectorAll("i.icon-download-on");
	for(icon of icons) {
		if (!icon.hasChildNodes("svg") && !icon.hasChildNodes("path")) {
			icon.innerHTML = '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 448 512">'
				+ '<!--! Font Awesome Pro 6.1.1 by @fontawesome - https://fontawesome.com License - https://fontawesome.com/license (Commercial License) Copyright 2022 Fonticons, Inc. -->'
				+ '<path d="M480 352h-133.5l-45.25 45.25C289.2 409.3 273.1 416 256 416s-33.16-6.656-45.25-18.75L165.5 352H32c-17.67 0-32 14.33-32 32v96c0 17.67 14.33 32 32 32h448c17.67 0 32-14.33 32-32v-96C512 366.3 497.7 352 480 352zM432 456c-13.2 0-24-10.8-24-24c0-13.2 10.8-24 24-24s24 10.8 24 24C456 445.2 445.2 456 432 456zM233.4 374.6C239.6 380.9 247.8 384 256 384s16.38-3.125 22.62-9.375l128-128c12.49-12.5 12.49-32.75 0-45.25c-12.5-12.5-32.76-12.5-45.25 0L288 274.8V32c0-17.67-14.33-32-32-32C238.3 0 224 14.33 224 32v242.8L150.6 201.4c-12.49-12.5-32.75-12.5-45.25 0c-12.49 12.5-12.49 32.75 0 45.25L233.4 374.6z"/>'
				+ '</svg>' + icon.innerHTML;
		}
	}

	var icons = document.querySelectorAll("i.icon-excel-on");
	for(icon of icons) {
		if (!icon.hasChildNodes("svg") && !icon.hasChildNodes("path")) {
			icon.innerHTML = '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 448 512">'
				+ '<!--! Font Awesome Pro 6.1.1 by @fontawesome - https://fontawesome.com License - https://fontawesome.com/license (Commercial License) Copyright 2022 Fonticons, Inc. -->'
				+ '<path d="M224 128L224 0H48C21.49 0 0 21.49 0 48v416C0 490.5 21.49 512 48 512h288c26.51 0 48-21.49 48-48V160h-127.1C238.3 160 224 145.7 224 128zM272.1 264.4L224 344l48.99 79.61C279.6 434.3 271.9 448 259.4 448h-26.43c-5.557 0-10.71-2.883-13.63-7.617L192 396l-27.31 44.38C161.8 445.1 156.6 448 151.1 448H124.6c-12.52 0-20.19-13.73-13.63-24.39L160 344L111 264.4C104.4 253.7 112.1 240 124.6 240h26.43c5.557 0 10.71 2.883 13.63 7.613L192 292l27.31-44.39C222.2 242.9 227.4 240 232.9 240h26.43C271.9 240 279.6 253.7 272.1 264.4zM256 0v128h128L256 0z"/>'
				+ '</svg>' + icon.innerHTML;
		}
	}

	var icons = document.querySelectorAll("i.icon-save-on");
	for(icon of icons) {
		if (!icon.hasChildNodes("svg") && !icon.hasChildNodes("path")) {
			icon.innerHTML = '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 448 512">'
				+ '<!--! Font Awesome Pro 6.1.1 by @fontawesome - https://fontawesome.com License - https://fontawesome.com/license (Commercial License) Copyright 2022 Fonticons, Inc. -->'
				+ '<path d="M480 352h-133.5l-45.25 45.25C289.2 409.3 273.1 416 256 416s-33.16-6.656-45.25-18.75L165.5 352H32c-17.67 0-32 14.33-32 32v96c0 17.67 14.33 32 32 32h448c17.67 0 32-14.33 32-32v-96C512 366.3 497.7 352 480 352zM432 456c-13.2 0-24-10.8-24-24c0-13.2 10.8-24 24-24s24 10.8 24 24C456 445.2 445.2 456 432 456zM233.4 374.6C239.6 380.9 247.8 384 256 384s16.38-3.125 22.62-9.375l128-128c12.49-12.5 12.49-32.75 0-45.25c-12.5-12.5-32.76-12.5-45.25 0L288 274.8V32c0-17.67-14.33-32-32-32C238.3 0 224 14.33 224 32v242.8L150.6 201.4c-12.49-12.5-32.75-12.5-45.25 0c-12.49 12.5-12.49 32.75 0 45.25L233.4 374.6z"/>'
				+ '</svg>' + icon.innerHTML;
		}
	}

	var icons = document.querySelectorAll("i.icon-search-on");
	for(icon of icons) {
		if (!icon.hasChildNodes("svg") && !icon.hasChildNodes("path")) {
			icon.innerHTML = '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 448 512">'
				+ '<!--! Font Awesome Pro 6.1.1 by @fontawesome - https://fontawesome.com License - https://fontawesome.com/license (Commercial License) Copyright 2022 Fonticons, Inc. -->'
				+ '<path d="M500.3 443.7l-119.7-119.7c27.22-40.41 40.65-90.9 33.46-144.7C401.8 87.79 326.8 13.32 235.2 1.723C99.01-15.51-15.51 99.01 1.724 235.2c11.6 91.64 86.08 166.7 177.6 178.9c53.8 7.189 104.3-6.236 144.7-33.46l119.7 119.7c15.62 15.62 40.95 15.62 56.57 0C515.9 484.7 515.9 459.3 500.3 443.7zM79.1 208c0-70.58 57.42-128 128-128s128 57.42 128 128c0 70.58-57.42 128-128 128S79.1 278.6 79.1 208z"/>'
				+ '</svg>' + icon.innerHTML;
			
		}
	}

	var icons = document.querySelectorAll("i.icon-setting-on");
	for(icon of icons) {
		if (!icon.hasChildNodes("svg") && !icon.hasChildNodes("path")) {
			icon.innerHTML = '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 448 512">'
				+ '<!--! Font Awesome Pro 6.1.1 by @fontawesome - https://fontawesome.com License - https://fontawesome.com/license (Commercial License) Copyright 2022 Fonticons, Inc. -->'
				+'<path d="M495.9 166.6C499.2 175.2 496.4 184.9 489.6 191.2L446.3 230.6C447.4 238.9 448 247.4 448 256C448 264.6 447.4 273.1 446.3 281.4L489.6 320.8C496.4 327.1 499.2 336.8 495.9 345.4C491.5 357.3 486.2 368.8 480.2 379.7L475.5 387.8C468.9 398.8 461.5 409.2 453.4 419.1C447.4 426.2 437.7 428.7 428.9 425.9L373.2 408.1C359.8 418.4 344.1 427 329.2 433.6L316.7 490.7C314.7 499.7 307.7 506.1 298.5 508.5C284.7 510.8 270.5 512 255.1 512C241.5 512 227.3 510.8 213.5 508.5C204.3 506.1 197.3 499.7 195.3 490.7L182.8 433.6C167 427 152.2 418.4 138.8 408.1L83.14 425.9C74.3 428.7 64.55 426.2 58.63 419.1C50.52 409.2 43.12 398.8 36.52 387.8L31.84 379.7C25.77 368.8 20.49 357.3 16.06 345.4C12.82 336.8 15.55 327.1 22.41 320.8L65.67 281.4C64.57 273.1 64 264.6 64 256C64 247.4 64.57 238.9 65.67 230.6L22.41 191.2C15.55 184.9 12.82 175.3 16.06 166.6C20.49 154.7 25.78 143.2 31.84 132.3L36.51 124.2C43.12 113.2 50.52 102.8 58.63 92.95C64.55 85.8 74.3 83.32 83.14 86.14L138.8 103.9C152.2 93.56 167 84.96 182.8 78.43L195.3 21.33C197.3 12.25 204.3 5.04 213.5 3.51C227.3 1.201 241.5 0 256 0C270.5 0 284.7 1.201 298.5 3.51C307.7 5.04 314.7 12.25 316.7 21.33L329.2 78.43C344.1 84.96 359.8 93.56 373.2 103.9L428.9 86.14C437.7 83.32 447.4 85.8 453.4 92.95C461.5 102.8 468.9 113.2 475.5 124.2L480.2 132.3C486.2 143.2 491.5 154.7 495.9 166.6V166.6zM256 336C300.2 336 336 300.2 336 255.1C336 211.8 300.2 175.1 256 175.1C211.8 175.1 176 211.8 176 255.1C176 300.2 211.8 336 256 336z"/>'
				+ '</svg>' + icon.innerHTML;
		}
	}

	var icons = document.querySelectorAll("i.icon-regist-on");
	for(icon of icons) {
		if (!icon.hasChildNodes("svg") && !icon.hasChildNodes("path")) {
			icon.innerHTML = '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 448 512">'
				+ '<!--! Font Awesome Pro 6.1.1 by @fontawesome - https://fontawesome.com License - https://fontawesome.com/license (Commercial License) Copyright 2022 Fonticons, Inc. -->'
				+'<path d="M0 64C0 28.65 28.65 0 64 0H224V128C224 145.7 238.3 160 256 160H384V299.6L289.3 394.3C281.1 402.5 275.3 412.8 272.5 424.1L257.4 484.2C255.1 493.6 255.7 503.2 258.8 512H64C28.65 512 0 483.3 0 448V64zM256 128V0L384 128H256zM564.1 250.1C579.8 265.7 579.8 291 564.1 306.7L534.7 336.1L463.8 265.1L493.2 235.7C508.8 220.1 534.1 220.1 549.8 235.7L564.1 250.1zM311.9 416.1L441.1 287.8L512.1 358.7L382.9 487.9C378.8 492 373.6 494.9 368 496.3L307.9 511.4C302.4 512.7 296.7 511.1 292.7 507.2C288.7 503.2 287.1 497.4 288.5 491.1L303.5 431.8C304.9 426.2 307.8 421.1 311.9 416.1V416.1z"/>'
				+ '</svg>' + icon.innerHTML;
		}
	}

	var icons = document.querySelectorAll("i.icon-reset-on");
	for(icon of icons) {
		if (!icon.hasChildNodes("svg") && !icon.hasChildNodes("path")) {
			icon.innerHTML = '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 448 512">'
				+ '<!--! Font Awesome Pro 6.1.1 by @fontawesome - https://fontawesome.com License - https://fontawesome.com/license (Commercial License) Copyright 2022 Fonticons, Inc. -->'
				+'<path d="M480 256c-17.67 0-32 14.31-32 32c0 52.94-43.06 96-96 96H192L192 344c0-9.469-5.578-18.06-14.23-21.94C169.1 318.3 159 319.8 151.9 326.2l-80 72C66.89 402.7 64 409.2 64 416s2.891 13.28 7.938 17.84l80 72C156.4 509.9 162.2 512 168 512c3.312 0 6.615-.6875 9.756-2.062C186.4 506.1 192 497.5 192 488L192 448h160c88.22 0 160-71.78 160-160C512 270.3 497.7 256 480 256zM160 128h159.1L320 168c0 9.469 5.578 18.06 14.23 21.94C337.4 191.3 340.7 192 343.1 192c5.812 0 11.57-2.125 16.07-6.156l80-72C445.1 109.3 448 102.8 448 95.1s-2.891-13.28-7.938-17.84l-80-72c-7.047-6.312-17.19-7.875-25.83-4.094C325.6 5.938 319.1 14.53 319.1 24L320 64H160C71.78 64 0 135.8 0 224c0 17.69 14.33 32 32 32s32-14.31 32-32C64 171.1 107.1 128 160 128z"/>'
				+ '</svg>' + icon.innerHTML;
		}
	}

	var icons = document.querySelectorAll("i.icon-left-on");
	for(icon of icons) {
		if (!icon.hasChildNodes("svg") && !icon.hasChildNodes("path")) {
			icon.innerHTML = '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 448 512">'
				+ '<!--! Font Awesome Pro 6.1.1 by @fontawesome - https://fontawesome.com License - https://fontawesome.com/license (Commercial License) Copyright 2022 Fonticons, Inc. -->'
				+'<path d="M192 448c-8.188 0-16.38-3.125-22.62-9.375l-160-160c-12.5-12.5-12.5-32.75 0-45.25l160-160c12.5-12.5 32.75-12.5 45.25 0s12.5 32.75 0 45.25L77.25 256l137.4 137.4c12.5 12.5 12.5 32.75 0 45.25C208.4 444.9 200.2 448 192 448z"/>'
				+ '</svg>' + icon.innerHTML;
		}
	}

	var icons = document.querySelectorAll("i.icon-right-on");
	for(icon of icons) {
		if (!icon.hasChildNodes("svg") && !icon.hasChildNodes("path")) {
			icon.innerHTML = '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 448 512">'
				+ '<!--! Font Awesome Pro 6.1.1 by @fontawesome - https://fontawesome.com License - https://fontawesome.com/license (Commercial License) Copyright 2022 Fonticons, Inc. -->'
				+'<path d="M64 448c-8.188 0-16.38-3.125-22.62-9.375c-12.5-12.5-12.5-32.75 0-45.25L178.8 256L41.38 118.6c-12.5-12.5-12.5-32.75 0-45.25s32.75-12.5 45.25 0l160 160c12.5 12.5 12.5 32.75 0 45.25l-160 160C80.38 444.9 72.19 448 64 448z"/>'
				+ '</svg>' + icon.innerHTML;
		}
	}

	var icons = document.querySelectorAll("i.icon-memo-on");
	for(icon of icons) {
		if (!icon.hasChildNodes("svg") && !icon.hasChildNodes("path")) {
			icon.innerHTML = '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 448 512">'
				+ '<!--! Font Awesome Pro 6.1.1 by @fontawesome - https://fontawesome.com License - https://fontawesome.com/license (Commercial License) Copyright 2022 Fonticons, Inc. -->'
				+'<path d="M400 32h-352C21.49 32 0 53.49 0 80v352C0 458.5 21.49 480 48 480h245.5c16.97 0 33.25-6.744 45.26-18.75l90.51-90.51C441.3 358.7 448 342.5 448 325.5V80C448 53.49 426.5 32 400 32zM64 96h320l-.001 224H320c-17.67 0-32 14.33-32 32v64H64V96z"/>'
				+ '</svg>' + icon.innerHTML;
		}
	}

	var icons = document.querySelectorAll("i.icon-print-on");
	for(icon of icons) {
		if (!icon.hasChildNodes("svg") && !icon.hasChildNodes("path")) {
			icon.innerHTML = '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 448 512">'
				+ '<!--! Font Awesome Pro 6.1.1 by @fontawesome - https://fontawesome.com License - https://fontawesome.com/license (Commercial License) Copyright 2022 Fonticons, Inc. -->'
				+'<path d="M448 192H64C28.65 192 0 220.7 0 256v96c0 17.67 14.33 32 32 32h32v96c0 17.67 14.33 32 32 32h320c17.67 0 32-14.33 32-32v-96h32c17.67 0 32-14.33 32-32V256C512 220.7 483.3 192 448 192zM384 448H128v-96h256V448zM432 296c-13.25 0-24-10.75-24-24c0-13.27 10.75-24 24-24s24 10.73 24 24C456 285.3 445.3 296 432 296zM128 64h229.5L384 90.51V160h64V77.25c0-8.484-3.375-16.62-9.375-22.62l-45.25-45.25C387.4 3.375 379.2 0 370.8 0H96C78.34 0 64 14.33 64 32v128h64V64z"/>'
				+ '</svg>' + icon.innerHTML;
		}
	}

	var icons = document.querySelectorAll("i.icon-finish-on");
	for(icon of icons) {
		if (!icon.hasChildNodes("svg") && !icon.hasChildNodes("path")) {
			icon.innerHTML = '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 448 512">'
				+ '<!--! Font Awesome Pro 6.1.1 by @fontawesome - https://fontawesome.com License - https://fontawesome.com/license (Commercial License) Copyright 2022 Fonticons, Inc. -->'
				+'<path d="M438.6 105.4C451.1 117.9 451.1 138.1 438.6 150.6L182.6 406.6C170.1 419.1 149.9 419.1 137.4 406.6L9.372 278.6C-3.124 266.1-3.124 245.9 9.372 233.4C21.87 220.9 42.13 220.9 54.63 233.4L159.1 338.7L393.4 105.4C405.9 92.88 426.1 92.88 438.6 105.4H438.6z"/>'
				+ '</svg>' + icon.innerHTML;
		}
	}

	var icons = document.querySelectorAll("i.icon-revise-on");
	for(icon of icons) {
		if (!icon.hasChildNodes("svg") && !icon.hasChildNodes("path")) {
			icon.innerHTML = '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 448 512">'
				+ '<!--! Font Awesome Pro 6.1.1 by @fontawesome - https://fontawesome.com License - https://fontawesome.com/license (Commercial License) Copyright 2022 Fonticons, Inc. -->'
				+'<path d="M362.7 19.32C387.7-5.678 428.3-5.678 453.3 19.32L492.7 58.75C517.7 83.74 517.7 124.3 492.7 149.3L444.3 197.7L314.3 67.72L362.7 19.32zM421.7 220.3L188.5 453.4C178.1 463.8 165.2 471.5 151.1 475.6L30.77 511C22.35 513.5 13.24 511.2 7.03 504.1C.8198 498.8-1.502 489.7 .976 481.2L36.37 360.9C40.53 346.8 48.16 333.9 58.57 323.5L291.7 90.34L421.7 220.3z"/>'
				+ '</svg>' + icon.innerHTML;
		}
	}
};

var globalVariable = {};