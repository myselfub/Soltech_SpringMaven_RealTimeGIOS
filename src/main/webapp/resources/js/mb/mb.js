/**
 * @target
 */
var mb_js= {}; //This is WebSquare JavaScript Marker. Do not remove this line.

mb_js.renderBiz = function(bizFileName, frameId, cvWidth, cvHeight) {
	if (!frameId) {
		frameId = "mf_wfContentGrp";
	}
	if (!cvWidth) {
		if (bizFileName.startsWith("mb")) {
			cvWidth = "809px";
		} else {
			cvWidth = "1682px";
		}
	} else if (Number(cvWidth)) {
		cvWidth += "px";
	}
	if (!cvHeight) {
		if (bizFileName.startsWith("mb")) {
			cvHeight = "2160px";
		} else {
			cvHeight = "800px";
		}
	} else if (Number(cvHeight)) {
		cvHeight += "px";
	}

	if (bizFileName.startsWith(commonSettings.getBizUrlPrefix())) {
		bizFileName = bizFileName.substr(
				commonSettings.getBizUrlPrefix().length).replace("/", "_");
	}

	if (bizFileName == "mb_mb010205") {
		cvWidth = "809px";
		cvHeight = "1770px";
	}

	var canvas_id = "#" + frameId + "_realtimeGraphics";
	var canvas_id_ = canvas_id.substr("#".length);
	var canvas_new = document.createElement("canvas");
	canvas_new.setAttribute("xmlns", "http://www.w3.org/1999/xhtml");
	canvas_new.id = canvas_id_;
	if (cvWidth && cvWidth != "0px") {
		canvas_new.style.width = cvWidth;
	}
	if (cvWidth && cvWidth != "0px") {
		canvas_new.style.height = cvHeight;
	}
	//canvas_new.style.width = "100vw";
	//canvas_new.style.height = "calc(100vw * 2.67)";

	var bizWidth = cvWidth && cvWidth != "0px" ? cvWidth : null;
	var bizHeight = cvHeight && cvHeight != "0px" ? cvHeight : null;

	$("#" + frameId + "_realtimeCanvas").append(canvas_new);

	$(canvas_id).bizRender({
		width : bizWidth,
		height : bizHeight,
		fileName : bizFileName,
		layoutPath : commonSettings.getBizLayoutPath(),
		imagesPath : commonSettings.getBizImagesPath(),
		urlPrefix : commonSettings.getBizUrlPrefix(),
		interval : commonSettings.BIZ_LONG_INTERVAL,
		parentBoxId : frameId + "_realtimeCanvas",
		reqUrl : commonSettings.getBizRequestUrl(),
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
			var url = commonSettings.getContextPath() + "/m/";
			switch (e) { //shape Name
				case "BTN_01_HH" : // 한강
					globalVariable["ms_gbn"] = "한강";
					break;
				case "BTN_01_HG" : // 금강
					globalVariable["ms_gbn"] = "금강";
					break;
				case "BTN_01_HY" : // 영섬강
					globalVariable["ms_gbn"] = "영섬";
					break;
				case "BTN_01_HN" : // 낙동강
					globalVariable["ms_gbn"] = "낙동강";
					break;
				case "BTN_02_ALL" : // 전체 Main 이동
					url += "mb010210";
					break;
				case "BTN_02_HH" : // 한강
				case "BTN_02_HH1" :
					url += "mb010220";
					break;
				case "BTN_02_HG" : // 금강
				case "BTN_02_HG1" :
					url += "mb010230";
					break;
				case "BTN_02_HY" : // 영섬강
				case "BTN_02_HY1" :
					url += "mb010240";
					break;
				case "BTN_02_HN" : // 낙동강
				case "BTN_02_HN1" :
					url += "mb010250";
					break;
				case "BTN_02_BIG" : // 대수력
					url += "mb010201";
					break;
				case "BTN_02_BO" : // 보수력
					url += "mb010202";
					break;
				case "BTN_02_JS" : // 중소규모댐
					url += "mb010203";
					break;
				case "BTN_02_SIN" : // 신재생
					url += "mb010204";
					break;
				case "BTN_02_SH" : // 시화
					url += "mb010205";
					break;
				case "BTN_03_HH" : // 한강유역 상세보기
					//url += "mb010211";
					break;
				case "BTN_03_HG" : // 금강유역 상세보기
					//url += "mb010221";
					break;
				case "BTN_03_HY" : // 영섬강유역 상세보기
					//url += "mb010231";
					break;
				case "BTN_03_HN" : // 낙동강유역 상세보기
					//url += "mb0102401";
					break;
				default :
					url = "";
					break;
			}
			if (url) {
				location.href = url;
			}
		},
		onValueChanged : function(tagList) {
		}
	});
	var calcLeft = (window.innerWidth - (809 + 9 * 2)) / 2;
	var mbContentBox = $p.getComponentById(mb_js.frameId + "_mbContentBox");
	if (calcLeft > 0) {
		mbContentBox.setStyle("left", calcLeft + "px");
	} else {
		mbContentBox.setStyle("left", "0px");
	}
};

mb_js.chartConfigArr = {};
mb_js.chartArr = {};
mb_js.createChart = function(layoutId, frameId) {
	if (!frameId) {
		frameId = "mf_wfContentGrp";
	}
	var data = [];
	var mbContentBox = $p.getComponentById(mb_js.frameId + "_mbContentBox");
	if (layoutId == "mb010210") {
		var mbChartBoxEmt0 = $p.getComponentById(mb_js.frameId + "_mbChartBox0");
		if (!mbChartBoxEmt0) {
			$p.dynamicCreate(mb_js.frameId + "_mbChartBox0", "group", {}, mbContentBox);
			var mbChartBox0 = $p.getComponentById(mb_js.frameId + "_mbChartBox0");
			mbChartBox0.addClass("mb-chart-box-0");
			mbChartBox0.addClass("mb-chart-0");
		}

		var chtMb010210_0Emt = $p.getComponentById(mb_js.frameId + "_chtMb010210_0");
		if (!chtMb010210_0Emt) {
			$p.dynamicCreate(mb_js.frameId + "_chtMb010210_0", "group", {
				tagname : "canvas"
			}, mbChartBox0);
			var chtMb010210_0 = $p.getComponentById(mb_js.frameId + "_chtMb010210_0");
			chtMb010210_0.addClass("cht");
		}

		if (!mb_js.chartArr["mbChart010210_0"]) {
			var colors = common_js.colorTable("ms_chart");
			var mbChart010210_0 = document.getElementById($p.getComponentById(mb_js.frameId + "_chtMb010210_0").getID());
			var mbChart010210_0_config = {
				data : {
					labels : [],
					datasets : [{
						type : "line",
						label : "달성율",
						yAxisID : "Per",
						data : [],
						backgroundColor : colors[2],
						borderColor : colors[2],
						borderWidth : 1
					}, {
						type : "bar",
						label : "계획",
						yAxisID : "MWh",
						data : [],
						backgroundColor : colors[0],
						borderColor : colors[0],
						borderWidth : 1
					}, {
						type : "bar",
						label : "실적",
						yAxisID : "MWh",
						data : [],
						backgroundColor : colors[1],
						borderColor : colors[1],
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
							text : "월별발전량 실적",
							color : "#222222"
						}
					},
					scales : {
						MWh : {
							display: true,
							position: "left",
							title : {
								display : true,
								text : "MWh",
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

			mb_js.chartConfigArr["mbChart010210_0"] = mbChart010210_0_config;
			mb_js.chartArr["mbChart010210_0"] = new Chart(mbChart010210_0, mbChart010210_0_config);
			data.push("mbChart010210_0");
			mb_js.chart0Size(mb_js.frameId);
		}

		if (!mb_js.chartArr["mbChart010210_1"]) {
			var mbChartBoxEmt1 = $p.getComponentById(mb_js.frameId + "_mbChartBox1");
			if (!mbChartBoxEmt1) {
				$p.dynamicCreate(mb_js.frameId + "_mbChartBox1", "group", {}, mbContentBox);
				var mbChartBox1 = $p.getComponentById(mb_js.frameId + "_mbChartBox1");
				mbChartBox1.addClass("mb-chart-box-0");
				mbChartBox1.addClass("mb-chart-1");
			}

			var chtMb010210_1Emt = $p.getComponentById(mb_js.frameId + "_chtMb010210_1");
			if (!chtMb010210_1Emt) {
				$p.dynamicCreate(mb_js.frameId + "_chtMb010210_1", "group", {
					tagname : "canvas"
				}, mbChartBox1);
				var chtMb010210_1 = $p.getComponentById(mb_js.frameId + "_chtMb010210_1");
				chtMb010210_1.addClass("cht");
			}
	
			var colors = common_js.colorTable("ms_chart");
			var mbChart010210_1 = document.getElementById($p.getComponentById(mb_js.frameId + "_chtMb010210_1").getID());
			var mbChart010210_1_config = {
				data : {
					labels : [],
					datasets : [{
						type : "line",
						label : "달성율",
						yAxisID : "Per",
						data : [],
						backgroundColor : colors[2],
						borderColor : colors[2],
						borderWidth : 1
					},
					{
						type : "bar",
						label : "계획",
						yAxisID : "MWh",
						data : [],
						backgroundColor : colors[0],
						borderColor : colors[0],
						borderWidth : 1
					}, {
						type : "bar",
						label : "실적",
						yAxisID : "MWh",
						data : [],
						backgroundColor : colors[1],
						borderColor : colors[1],
						borderWidth : 1
					}]
				},
				options : {
					responsive: true,
					maintainAspectRatio : false,
					plugins : {
						title : {
							display : true,
							text : "발전소별 연간 실적",
							color : "#222222"
						}
					},
					scales : {
						MWh : {
							display: true,
							position: "left",
							title : {
								display : true,
								text : "MWh",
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

			mb_js.chartConfigArr["mbChart010210_1"] = mbChart010210_1_config;
			mb_js.chartArr["mbChart010210_1"] = new Chart(mbChart010210_1, mbChart010210_1_config);
			data.push("mbChart010210_1");
			mb_js.chart1Size(mb_js.frameId);
		}
	} else if (layoutId == "mb010205") {
		var mbChartBoxEmt2 = $p.getComponentById(mb_js.frameId + "_mbChartBox2");
		if (!mbChartBoxEmt2) {
			$p.dynamicCreate(mb_js.frameId + "_mbChartBox2", "group", {}, mbContentBox);
			var mbChartBox2 = $p.getComponentById(mb_js.frameId + "_mbChartBox2");
			mbChartBox2.addClass("mb-chart-box-2");
			mbChartBox2.addClass("mb-chart-2");
		}

		var chtMb010205_0Emt = $p.getComponentById(mb_js.frameId + "_chtMb010205_0");
		if (!chtMb010205_0Emt) {
			$p.dynamicCreate(mb_js.frameId + "_chtMb010205_0", "group", {
				tagname : "canvas"
			}, mbChartBox2);
			var chtMb010205_0 = $p.getComponentById(mb_js.frameId + "_chtMb010205_0");
			chtMb010205_0.addClass("cht");
		}

		if (!mb_js.chartArr["mbChart010205_0"]) {
			var colors = common_js.colorTable(1);
			var mbChart010205_0 = document.getElementById($p.getComponentById(mb_js.frameId + "_chtMb010205_0").getID());
			var mbChart010205_0_config = {
				data : {
					labels : [],
					datasets : [{
						type : "line",
						label : "해수위",
						data : [],
						backgroundColor : colors[0],
						borderColor : colors[0],
						borderWidth : 1,
						pointRadius : 1
					}, {
						type : "line",
						label : "호수위",
						data : [],
						backgroundColor : colors[1],
						borderColor : colors[1],
						borderWidth : 1,
						pointRadius : 1
					}]
				},
				options : {
					responsive: true,
					maintainAspectRatio : false,
					plugins : {
						title : {
							display : true,
							text : "조력 수위 정보",
							color : "#222222"
						}
					},
					scales : {
						x : {
							title : {
								display : true,
								text : "시간",
								align : "start"
							}
						},
						y : {
							title : {
								display : true,
								text : "수위",
								align : "end"
							}
						}
					},
				}
			};

			mb_js.chartConfigArr["mbChart010205_0"] = mbChart010205_0_config;
			mb_js.chartArr["mbChart010205_0"] = new Chart(mbChart010205_0, mbChart010205_0_config);
			data.push("mbChart010205_0");
			mb_js.chart2Size(mb_js.frameId);
		}
	}
	if (data && data.length > 0) {
		mb_js.mk_sbmChartData("ms020000", frameId, data);
	}
};

mb_js.chartSize = {};
mb_js.chart0Size = function(frameId) {
	var chartBox0 = document.getElementById(frameId + "_mbChartBox0");
	if (chartBox0) {
		mb_js.chartSize["mbChartBox0"] = {"startX": 0, "startY": 0, "drag": false, "range": 20, 
				"emt": chartBox0, "minWidth": chartBox0.clientWidth, "minHeight": chartBox0.clientHeight,
				"maxWidth": window.innerWidth - 20 * 1.5,
				"maxHeight": (window.innerWidth - 20 * 1.5) * (chartBox0.clientHeight / chartBox0.clientWidth)};
		chartBox0.addEventListener("touchstart", function(e) {
			mb_js.chartSize["mbChartBox0"]["emt"].style.zIndex = "59";
			mb_js.chartSize["mbChartBox1"]["emt"].style.zIndex = "58";
			mb_js.chartSize["mbChartBox0"]["startX"] = e.changedTouches[0].clientX;
			mb_js.chartSize["mbChartBox0"]["startY"] = e.changedTouches[0].clientY;
			mb_js.chartSize["mbChartBox0"]["drag"] = true;
			return false;
		});
		chartBox0.addEventListener("touchend", function(e) {
			mb_js.chartSize["mbChartBox0"]["drag"] = false;
			return false;
		});
		chartBox0.addEventListener("touchmove", function(e) {
			event.preventDefault();
			event.stopPropagation();
			if (mb_js.chartSize["mbChartBox0"]["drag"]) {
				var range = mb_js.chartSize["mbChartBox0"]["range"];
				var endX = e.changedTouches[0].clientX;
				var diffX = -(mb_js.chartSize["mbChartBox0"]["startX"] - endX);
				var rangeX = Math.floor(diffX / range);
				var boxWidth = mb_js.chartSize["mbChartBox0"]["emt"].clientWidth + (rangeX * range);

				var endY = e.changedTouches[0].clientY;
				var diffY = mb_js.chartSize["mbChartBox0"]["startY"] - endY;
				var rangeY = Math.floor(diffY / range);
				var boxHeight = mb_js.chartSize["mbChartBox0"]["emt"].clientHeight + (rangeY * range);
				if (mb_js.chartSize["mbChartBox0"]["minWidth"] < boxWidth
					&& mb_js.chartSize["mbChartBox0"]["maxWidth"] > boxWidth
					&& rangeX != 0) {
					mb_js.chartSize["mbChartBox0"]["emt"].style.width = boxWidth + "px";
				} else if (mb_js.chartSize["mbChartBox0"]["minWidth"] > boxWidth) {
					mb_js.chartSize["mbChartBox0"]["emt"].style.width = mb_js.chartSize["mbChartBox0"]["minWidth"] + "px";
				} else if (mb_js.chartSize["mbChartBox0"]["maxWidth"] > boxWidth) {
					mb_js.chartSize["mbChartBox0"]["emt"].style.width = mb_js.chartSize["mbChartBox0"]["maxWidth"] + "px";
				}
				if (mb_js.chartSize["mbChartBox0"]["minHeight"] < boxHeight
					&& mb_js.chartSize["mbChartBox0"]["maxHeight"] > boxHeight
					&& rangeY != 0) {
					mb_js.chartSize["mbChartBox0"]["emt"].style.height = boxHeight + "px";
				} else if (mb_js.chartSize["mbChartBox0"]["minHeight"] > boxHeight) {
					mb_js.chartSize["mbChartBox0"]["emt"].style.height = mb_js.chartSize["mbChartBox0"]["minHeight"] + "px";
				} else if (mb_js.chartSize["mbChartBox0"]["maxHeight"] > boxHeight) {
					mb_js.chartSize["mbChartBox0"]["emt"].style.height = mb_js.chartSize["mbChartBox0"]["maxHeight"] + "px";
				}
			}
		});
	}
};

mb_js.chart1Size = function(frameId) {
	var chartBox1 = document.getElementById(frameId + "_mbChartBox1");
	if (chartBox1) {
		mb_js.chartSize["mbChartBox1"] = {"startX": 0, "startY": 0, "drag": false, "range": 20, 
				"emt": chartBox1, "minWidth": chartBox1.clientWidth, "minHeight": chartBox1.clientHeight,
				"maxWidth": window.innerWidth - 20 * 1.5,
				"maxHeight": (window.innerWidth - 20 * 1.5) * (chartBox1.clientHeight / chartBox1.clientWidth)};
		chartBox1.addEventListener("touchstart", function(e) {
			mb_js.chartSize["mbChartBox1"]["emt"].style.zIndex = "59";
			mb_js.chartSize["mbChartBox0"]["emt"].style.zIndex = "58";
			mb_js.chartSize["mbChartBox1"]["startX"] = e.changedTouches[0].clientX;
			mb_js.chartSize["mbChartBox1"]["startY"] = e.changedTouches[0].clientY;
			mb_js.chartSize["mbChartBox1"]["drag"] = true;
			return false;
		});
		chartBox1.addEventListener("touchend", function(e) {
			mb_js.chartSize["mbChartBox1"]["drag"] = false;
			return false;
		});
		chartBox1.addEventListener("touchmove", function(e) {
			event.preventDefault();
			event.stopPropagation();
			if (mb_js.chartSize["mbChartBox1"]["drag"]) {
				var range = mb_js.chartSize["mbChartBox1"]["range"];
				var endX = e.changedTouches[0].clientX;
				var diffX = mb_js.chartSize["mbChartBox1"]["startX"] - endX;
				var rangeX = Math.floor(diffX / range);
				var boxWidth = mb_js.chartSize["mbChartBox1"]["emt"].clientWidth + (rangeX * range);

				var endY = e.changedTouches[0].clientY;
				var diffY = mb_js.chartSize["mbChartBox1"]["startY"] - endY;
				var rangeY = Math.floor(diffY / range);
				var boxHeight = mb_js.chartSize["mbChartBox1"]["emt"].clientHeight + (rangeY * range);
				if (mb_js.chartSize["mbChartBox1"]["minWidth"] < boxWidth
					&& mb_js.chartSize["mbChartBox1"]["maxWidth"] > boxWidth
					&& rangeX != 0) {
					mb_js.chartSize["mbChartBox1"]["emt"].style.width = boxWidth + "px";
				} else if (mb_js.chartSize["mbChartBox1"]["minWidth"] > boxWidth) {
					mb_js.chartSize["mbChartBox1"]["emt"].style.width = mb_js.chartSize["mbChartBox1"]["minWidth"] + "px";
				} else if (mb_js.chartSize["mbChartBox1"]["maxWidth"] > boxWidth) {
					mb_js.chartSize["mbChartBox1"]["emt"].style.width = mb_js.chartSize["mbChartBox1"]["maxWidth"] + "px";
				}
				if (mb_js.chartSize["mbChartBox1"]["minHeight"] < boxHeight
					&& mb_js.chartSize["mbChartBox1"]["maxHeight"] > boxHeight
					&& rangeY != 0) {
					mb_js.chartSize["mbChartBox1"]["emt"].style.height = boxHeight + "px";
				} else if (mb_js.chartSize["mbChartBox1"]["minHeight"] > boxHeight) {
					mb_js.chartSize["mbChartBox1"]["emt"].style.height = mb_js.chartSize["mbChartBox1"]["minHeight"] + "px";
				} else if (mb_js.chartSize["mbChartBox1"]["maxHeight"] > boxHeight) {
					mb_js.chartSize["mbChartBox1"]["emt"].style.height = mb_js.chartSize["mbChartBox1"]["maxHeight"] + "px";
				}
			}
		});
	}
};

mb_js.chart2Size = function(frameId) {
	var chartBox2 = document.getElementById(frameId + "_mbChartBox2");
	if (chartBox2) {
		mb_js.chartSize["mbChartBox2"] = {"startX": 0, "startY": 0, "drag": false, "range": 20, 
				"emt": chartBox2, "minWidth": chartBox2.clientWidth, "minHeight": chartBox2.clientHeight,
				"maxWidth": window.innerWidth,
				"maxHeight": (window.innerHeight * 0.35) > (chartBox2.clientHeight * 1.8) ?
					(window.innerHeight * 0.35) : (chartBox2.clientHeight * 1.8)};
		chartBox2.addEventListener("touchstart", function(e) {
			mb_js.chartSize["mbChartBox2"]["startX"] = e.changedTouches[0].clientX;
			mb_js.chartSize["mbChartBox2"]["startY"] = e.changedTouches[0].clientY;
			mb_js.chartSize["mbChartBox2"]["drag"] = true;
			return false;
		});
		chartBox2.addEventListener("touchend", function(e) {
			mb_js.chartSize["mbChartBox2"]["drag"] = false;
			return false;
		});
		chartBox2.addEventListener("touchmove", function(e) {
			event.preventDefault();
			event.stopPropagation();
			if (mb_js.chartSize["mbChartBox2"]["drag"]) {
				var range = mb_js.chartSize["mbChartBox2"]["range"];
				var endY = e.changedTouches[0].clientY;
				var diffY = mb_js.chartSize["mbChartBox2"]["startY"] - endY;
				var rangeY = Math.floor(diffY / range);
				var boxHeight = mb_js.chartSize["mbChartBox2"]["emt"].clientHeight + (rangeY * range);
				if (mb_js.chartSize["mbChartBox2"]["minHeight"] < boxHeight
					&& mb_js.chartSize["mbChartBox2"]["maxHeight"] > boxHeight
					&& rangeY != 0) {
					mb_js.chartSize["mbChartBox2"]["emt"].style.height = boxHeight + "px";
				} else if (mb_js.chartSize["mbChartBox2"]["minHeight"] > boxHeight) {
					mb_js.chartSize["mbChartBox2"]["emt"].style.height = mb_js.chartSize["mbChartBox2"]["minHeight"] + "px";
				} else if (mb_js.chartSize["mbChartBox2"]["maxHeight"] > boxHeight) {
					mb_js.chartSize["mbChartBox2"]["emt"].style.height = mb_js.chartSize["mbChartBox2"]["maxHeight"] + "px";
				}
			}
		});
	}
};

mb_js.mk_sbmChartData = function(url, frameId, data) {
	var chartData = $p.getComponentById(frameId + "_chartData");
	chartData.setEmptyValue();
	var queryString = "?";
	data.forEach(item => {
		queryString = queryString + "data=" + item + "&";
	});
	queryString = queryString.substr(0, queryString.length - 1);
	var submissionObj = {
		id : "sbmChartData",
		target : "data:json,chartData",
		action : "/ms/" + url + "-chart" + queryString,
		method : "get",
		mediatype : commonSettings.DEFAULT_OPTIONS_MEDIATYPE,
		encoding : commonSettings.DEFAULT_ENCODING,
		mode : commonSettings.DEFAULT_OPTIONS_MODE,
		processMsg : commonSettings.DEFAULT_PROCESSMSG,
		submitDoneHandler : function(e) {
			chartData.setJSON(e.responseJSON.chartData);
			var datas = chartData.getJSON();
			if (datas["mbChart010210_0"]) {
				for (var item of datas["mbChart010210_0"]) {
					mb_js.chartConfigArr["mbChart010210_0"].data.labels.push(item.ymd);
					mb_js.chartConfigArr["mbChart010210_0"].data.datasets[0].data.push(item.rate);
					mb_js.chartConfigArr["mbChart010210_0"].data.datasets[1].data.push(item.plan);
					mb_js.chartConfigArr["mbChart010210_0"].data.datasets[2].data.push(item.monthsum);
				}
				mb_js.chartArr["mbChart010210_0"].update();
			}

			if (datas["mbChart010210_1"]) {
				for (var item of datas["mbChart010210_1"]) {
					mb_js.chartConfigArr["mbChart010210_1"].data.labels.push(item.damnm);
					mb_js.chartConfigArr["mbChart010210_1"].data.datasets[0].data.push(item.rate);
					mb_js.chartConfigArr["mbChart010210_1"].data.datasets[1].data.push(item.plan);
					mb_js.chartConfigArr["mbChart010210_1"].data.datasets[2].data.push(item.val);
				}
				mb_js.chartArr["mbChart010210_1"].update();
			}

			if (datas["mbChart010205_0"]) {
				for (var item of datas["mbChart010205_0"]) {
					mb_js.chartConfigArr["mbChart010205_0"].data.labels.push(item.dh24);
					mb_js.chartConfigArr["mbChart010205_0"].data.datasets[0].data.push(item.seawWal);
					mb_js.chartConfigArr["mbChart010205_0"].data.datasets[1].data.push(item.lkeWal);
				}
				mb_js.chartArr["mbChart010205_0"].update();
			}
		},
		submitErrorHandler : function(e) {
			com.win.alert(WebSquare.WebSquareLang["MSG_ERR_00" + e.responseStatusCode] || WebSquare.WebSquareLang["MSG_ERR_00000"]);
		}
	};
	$p.createSubmission(submissionObj);
	$p.executeSubmission($p.getComponentById("sbmChartData"));
};

mb_js.reportBoxVisible = function(layoutId) {
	var grpGJReportBox = $p.getComponentById(mb_js.frameId + "_grpGJReportBox");
	switch (layoutId) {
		case "mb010201":
		case "mb010202":
		case "mb010203":
		case "mb010205":
		case "mb010210":
			mb_js.mk_sbmGjRecord();
			grpGJReportBox.removeClass("display-none");
			break;
		default:
			grpGJReportBox.addClass("display-none");
			break;
	}
};

mb_js.mk_sbmGjRecord = function() {
	var gjRecord = $p.getComponentById(mb_js.frameId + "_gjRecord");
	var submissionObj = {
		id : "sbmGjRecord",
		target : "data:json,gjRecord",
		action : "/ms/ms-gj-record",
		method : "get",
		mediatype : commonSettings.DEFAULT_OPTIONS_MEDIATYPE,
		encoding : commonSettings.DEFAULT_ENCODING,
		mode : commonSettings.DEFAULT_OPTIONS_MODE,
		processMsg : commonSettings.DEFAULT_PROCESSMSG,
		submitDoneHandler : function(e) {
			gjRecord.setJSON(e.responseJSON.gjRecord);
			var datas = e.responseJSON.gjRecord;
			var marqueeText = "";
			var separate = "&emsp;&ensp;";
			for (var item of datas) {
				var str = item["plant_name"] + "-"
					+ item["power_name"] + "-"
					+ item["gen_name"] + "("
					+ common_js.parseDateFormat(common_js.parseDate(item["start_date"], "yyyyMMdd"), "yyyy-MM-dd")
					+ " ~ "
					+ common_js.parseDateFormat(common_js.parseDate(item["end_date"], "yyyyMMdd"), "yyyy-MM-dd")
					+ ") "
					+ item["contents"];
				marqueeText += str + separate;
			}
			if (marqueeText.slice(-(separate.length)) == separate) {
				marqueeText = marqueeText.slice(0, marqueeText.length - (separate.length));
			}
			var mrqGJReport = $p.getComponentById(mb_js.frameId + "_mrqGJReport");
			document.getElementById(mrqGJReport.getID()).innerHTML = marqueeText;
		},
		submitErrorHandler : function(e) {
			com.win.alert(WebSquare.WebSquareLang["MSG_ERR_00" + e.responseStatusCode] || WebSquare.WebSquareLang["MSG_ERR_00000"]);
		}
	};
	$p.createSubmission(submissionObj);
	$p.executeSubmission($p.getComponentById("sbmGjRecord"));
};