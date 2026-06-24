/**
 * @target
 */
var ms_js= {}; //This is WebSquare JavaScript Marker. Do not remove this line.

ms_js.renderBiz = function(bizFileName) {
	var frameId = $p.getFrameId();
	var size = common_js.getContentAbleSize(frameId);
	var comWidth = 1912; // size.width;
	var comHeight = 810; //size.height;
	if (bizFileName.startsWith(commonSettings.getBizUrlPrefix())) {
		bizFileName = bizFileName.substr(
				commonSettings.getBizUrlPrefix().length).replace("/", "_");
	}
	var canvas_id = "#" + frameId + "_realtimeGraphics";
	var canvas_id_ = canvas_id.substr("#".length);
	var canvas_new = document.createElement("canvas");
	canvas_new.setAttribute("xmlns", "http://www.w3.org/1999/xhtml");
	canvas_new.id = canvas_id_;
	canvas_new.style.width = comWidth + "px";
	canvas_new.style.height = comHeight + "px";

	var canvas_emt = document.getElementById(canvas_id_);

	if (canvas_emt) {
		var canvas_back = document.getElementById(canvas_id_ + "_back");
		if (canvas_back) {
			canvas_back.remove();
		}
		canvas_emt.replaceWith(canvas_new);
	} else {
		$("#" + frameId + "_realtimeCanvas").append(canvas_new);
	}

	$(canvas_id).bizRender({
		width : comWidth,
		height : comHeight,
		fileName : bizFileName,
		layoutPath : commonSettings.getBizLayoutPath(),
		imagesPath : commonSettings.getBizImagesPath(),
		urlPrefix : commonSettings.getBizUrlPrefix(),
		interval : commonSettings.BIZ_LONG_INTERVAL,
		parentBoxId : frameId + "_realtimeCanvas",
		shapeNameArr : ["BNT_01_HH", "BTN_01_HG", "BTN_01_HY", "BTN_01_HN",
			"BTN_02_ALL", "BTN_02_HH", "BTN_02_HH1", "BTN_02_HG", "BTN_02_HG1",
			"BTN_02_HY", "BTN_02_HY1", "BTN_02_HN", "BTN_02_HN1",
			"BTN_02_BIG", "BTN_02_BO", "BTN_02_JS", "BTN_02_SIN", "BTN_02_SH",
			"BTN_03_HH", "BTN_03_HG", "BTN_03_HY", "BTN_03_HN"
		],

		onTimeChanged : function(time) {
			baseTime = time;
			var strTime = baseTime.format("yyyy-MM-dd HH:mm:ss");
			$("#timestamp").text(strTime);
		},
		onItemClick : function(e) {
			var layoutID = "";
			switch (e) { //shape Name
				case "BTN_01_HH" : // 한강
					globalVariable["ms_gbn"] = "한강";
					scwin.bizRenderCanvasObj.bizRender("reloadScript");
					break;
				case "BTN_01_HG" : // 금강
					globalVariable["ms_gbn"] = "금강";
					scwin.bizRenderCanvasObj.bizRender("reloadScript");
					break;
				case "BTN_01_HY" : // 영섬강
					globalVariable["ms_gbn"] = "영섬";
					scwin.bizRenderCanvasObj.bizRender("reloadScript");
					break;
				case "BTN_01_HN" : // 낙동강
					globalVariable["ms_gbn"] = "낙동강";
					scwin.bizRenderCanvasObj.bizRender("reloadScript");
					break;
				case "BTN_02_ALL" : // 전체 Main 이동
					layoutID = "ms_ms020000";
					break;
				case "BTN_02_HH" : // 한강
					layoutID = "ms_ms020100";
					break;
				case "BTN_02_HG" : // 금강
					layoutID = "ms_ms020200";
					break;
				case "BTN_02_HY" : // 영섬강
					layoutID = "ms_ms020300";
					break;
				case "BTN_02_HN" : // 낙동강
					layoutID = "ms_ms020400";
					break;
				case "BTN_02_BIG" : // 대수력
					layoutID = "ms_ms020001";
					break;
				case "BTN_02_BO" : // 보수력
					layoutID = "ms_ms020002";
					break;
				case "BTN_02_JS" : // 중소규모댐
					layoutID = "ms_ms020003";
					break;
				case "BTN_02_SIN" : // 신재생
					layoutID = "ms_ms020004";
					break;
				case "BTN_02_SH" : // 시화
					layoutID = "ms_ms020005";
					break;
				case "BTN_03_HH" : // 한강유역 상세보기
					layoutID = "ms_ms020101";
					break;
				case "BTN_03_HG" : // 금강유역 상세보기
					layoutID = "ms_ms020201";
					break;
				case "BTN_03_HY" : // 영섬강유역 상세보기
					layoutID = "ms_ms020301";
					break;
				case "BTN_03_HN" : // 낙동강유역 상세보기
					layoutID = "ms_ms020401";
					break;
				default :
					break;
			}
			if (layoutID) {
				if (scwin.bizRenderCanvasObj) {
					scwin.bizRenderCanvasObj.bizRender("setActive", false);
				}
				ms_js.renderBiz(layoutID);
			}
		},
		onValueChanged : function(tagList) {
		}
	});

	if (scwin.bizRenderCanvasObj) {
		scwin.bizRenderCanvasObj.bizRender("setActive", false);
	}
	scwin.bizRenderCanvasObj = $(canvas_id);

	//$(canvas_id).bizRender("addServer", "PHD", "[SERVERIP]");
	//$(canvas_id).bizRender("addServer", "TiGate", "[SERVERIP]");

	//setInterval(function() {
	//	$(canvas_id).bizRender("setTag", "PIC", 5);
	//	$(canvas_id).bizRender("setAttr", "FILLTEXT", "PIC", "OFF");
	//}, 5000);
};

ms_js.createChart = function() {
	var msChart02_0 = document.getElementById("chtMs02_0");
	var msChart02_0_config = {
		data : {
			labels : [],
			datasets : [{
				type : "bar",
				label : "계획",
				yAxisID : "GWh",
				data : [],
				backgroundColor : "#F79546",
				borderColor : "F79546",
				borderWidth : 1
			}, {
				type : "bar",
				label : "실적",
				yAxisID : "GWh",
				data : [],
				backgroundColor : "#AA77FF",
				borderColor : "#AA77FF",
				borderWidth : 1
			}, {
				type : "line",
				label : "달성율",
				yAxisID : "Per",
				data : [],
				backgroundColor : "#FF77AA",
				borderColor : "#FF77AA",
				borderWidth : 1
			}
			]
		},
		options : {
			responsive: true,
			maintainAspectRatio : false,
			plugins : {
				title : {
					display : true,
					text : "월별발전량 실적"
				}
			},
			scales : {
				GWh : {
					display: true,
					position: "left",
					title : {
						display : true,
						text : "GWh",
						align : "end"
					}
				},
				Per : {
					display: true,
					position: "right",
					ticks: {
						callback: function(value, index, values) {
							return value + " %";
						}
					}
				}
			},
		}
	};

	scwin.chartConfigArr.push(msChart02_0_config);
	scwin.chartArr.push(new Chart(msChart02_0, msChart02_0_config));
	var testData = [
	{"data1":"170","data2":"06"},
	{"data1":"139","data2":"07"},
	{"data1":"143","data2":"08"},
	{"data1":"157","data2":"09"},
	{"data1":"134","data2":"10"},
	{"data1":"235","data2":"11"},
	{"data1":"188","data2":"12"},
	{"data1":"181","data2":"01"},
	{"data1":"176","data2":"02"},
	{"data1":"110","data2":"03"},
	{"data1":"128","data2":"04"},
	{"data1":"159","data2":"05"}];
	for (var item of testData) {
		msChart02_0_config.data.labels.push(item.data2);
		msChart02_0_config.data.datasets[0].data.push(item.data1);
		msChart02_0_config.data.datasets[1].data.push(item.data1);
		msChart02_0_config.data.datasets[2].data.push(item.data1);
	}
	scwin.chartArr[0].update();
};

ms_js.btnFullMode_onclick = function(e) {
	// ToDo: 삭제예정
	scwin.bizRenderCanvasObj.bizRender("setActive", false);
	//$("#topMenu").toggleClass("display-none");
	$p.main().topMenu.toggleClass("display-none");
	$p.main().subMenu.toggleClass("display-none");
	//$("#tabContainer").toggleClass("height-100");
	$p.main().tabContainer.toggleClass("height-100");
	if ($("#topMenu").hasClass("display-none")) {
		$("html").css("overflow", "hidden");
		btnFullMode.setValue("초기화");
	} else {
		$("html").css("overflow", "auto");
		btnFullMode.setValue("전체모드");
	}
};