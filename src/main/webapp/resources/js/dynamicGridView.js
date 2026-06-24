/**
 * @target
 */
var dynamicGridView_js = {}; // This is WebSquare JavaScript Marker. Do not
								// remove this line.
/*******************************************************************************
 * GridView 동적생성 클래스
 * 
 * @author SoltechSystem 김유빈
 * @since 2021-12-27
 * @param initJson:
 *            JSON형태의 초기 셋팅값 { columnWidth: 컬럼의 단위 포함 너비(default: 275px),
 *            columnHeight: 컬럼의 단위 포함 높이(default: 45px), tableWidth: 테이블의 단위 포함
 *            너비(default: 100%), tableHeight: 테이블의 단위 포함 높이(default: 100%),
 *            tableClass: GridView에 추가할 클래스명,
 *            mergeException: Merge 제외 화면,
 *            mergeColumn: TABLE_NAME의 머지 대상 배열,
 *            columnWidthSettings: 컬럼의 개별 넓이 설정 배열(JS에서 직접 설정) {menuId_tableIndex : {columnIdex : width}},
 *            menuId: 메뉴 아이디(Merge 제외에 필요),
 *            isAutoMakeDataList: DataList 자동생성 활성화 여부(default: true),
 *            dataListId: 웹스퀘어 데이터리스트의 ID(default: "grdDynamicDataList"),
 *            gridViewId: 웹스퀘어 그리드뷰의 ID(default: "grdDynamic"), groupId:
 *            웹스퀘어 그리드뷰를 담을 그룹 ID(default: "grdDynamicGroup"),
 *            dataColumnInfo: 컬럼명 맵핑 커스텀시 필요한 맵핑 컬럼명(default: 운영자료 테이블 기준의 맵핑),
 *            dataColumnList: 컬럼명 데이터 리스트(*필수), dataBodyList: 데이터 리스트(*필수) }
 * @version 1.0.0
 * @contents
 * @example var dynamicGridView = new DynamicGridView({ "dataColumnList":
 *          dataColumnList,"dataBodyList": dataBodyList}); 예시가 필요하면
 *          DynamicGridViewTestJson.js의 데이터를 이용.
 */
function DynamicGridView(initJson) {
	this.columnWidth = initJson["columnWidth"] ? initJson["columnWidth"] : "150px";
	this.columnHeight = initJson["columnHeight"] ? initJson["columnHeight"] : "35px";
	this.tableWidth = initJson["tableWidth"] ? initJson["tableWidth"] : "100%";
	this.tableHeight = initJson["tableHeight"] ? initJson["tableHeight"] : "100%";
	this.tableClass = initJson["tableClass"] ? initJson["tableClass"] : "";
	this.autoFitWidth = "1700";
	this.rowHeaderPrefix = "rh_";
	this.rowHeaderXList = [];
	this.isRowHeader = false;
	this.mergeException = initJson["mergeException"] &&
		typeof initJson["mergeException"] == "object" ? initJson["mergeException"] :
			["GI010200", "GI010400", "GI020209", "GI020210", "GI020308", "GI020808"];
	this.mergeColumn = initJson["mergeColumn"] &&
		typeof initJson["mergeColumn"] == "object" ? initJson["mergeColumn"] : [];
	this.columnWidthSettings = {
		"GI010200_0" : {
			"0" : 85,
			"1" : 100
		},
		"GI010400_0" : {
			"0" : 65,
			"1" : 80,
			"2" : 80,
			"3" : 35,
			"4" : 80,
			"5" : 700,
			"6" : 80,
			"7" : 80
		},
		"GI020206_0" : {
			"18" : 100,
			"23" : 85
		},
		"GI020209_2" : {
			"0" : 70
		},
		"GI020209_4" : {
			"4" : 120
		}
	};
	this.menuId = initJson["menuId"] ? initJson["menuId"] : "";
	this.isNullBody = true;
	this.createGroup = false;
	this.columnTitle = "";
	this.excludedDataString = [null, 0, "0", "", "-"];
	this.excludedDataRegex = ["^[0-9]{1,2}:[0-9]{1,2}$"];
	this.isAutoMakeDataList = (initJson["isAutoMakeDataList"] || typeof initJson["isAutoMakeDataList"] == 'undefined') ? true : false;
	this.dataListId = initJson["dataListId"] ? initJson["dataListId"] : "grdDynamicDataList";
	this.gridViewId = initJson["gridViewId"] ? initJson["gridViewId"] : "grdDynamic";
	this._groupId = initJson["groupId"] ? initJson["groupId"] : "grdDynamicGroup";
	this.groupId = (WebSquare.util.getComponentById(this._groupId) == undefined) ?
			WebSquare.getBody() : $p.getComponentById(this._groupId);
	this.dataColumnInfo = {
		"id" : "column_id",
		"name" : "dsp_name",
		"colSpan" : "col_span",
		"rowSpan" : "row_span",
		"columnY" : "column_srt_y",
		"columnX" : "column_srt_x",
		"rowHeader" : "rowheader_yn"
	};
	if (initJson["dataColumnInfo"]) {
		this.dataColumnInfo.id = initJson["dataColumnInfo"]["id"] ? initJson["dataColumnInfo"]["id"] : "column_id";
		this.dataColumnInfo.name = initJson["dataColumnInfo"]["name"] ? initJson["dataColumnInfo"]["name"] : "dsp_name";
		this.dataColumnInfo.colSpan = initJson["dataColumnInfo"]["colSpan"] ? initJson["dataColumnInfo"]["colSpan"] : "col_span";
		this.dataColumnInfo.rowSpan = initJson["dataColumnInfo"]["rowSpan"] ? initJson["dataColumnInfo"]["rowSpan"] : "row_span";
		this.dataColumnInfo.columnY = initJson["dataColumnInfo"]["columnY"] ? initJson["dataColumnInfo"]["columnY"] : "column_srt_y";
		this.dataColumnInfo.columnX = initJson["dataColumnInfo"]["columnX"] ? initJson["dataColumnInfo"]["columnX"] : "column_srt_x";
		this.dataColumnInfo.rowHeader = initJson["dataColumnInfo"]["rowHeader"] ? initJson["dataColumnInfo"]["rowHeader"] : "rowheader_yn";
	}
	this.dataColumnList = initJson["dataColumnList"] ? initJson["dataColumnList"] : null;
	this.dataBodyList = initJson["dataBodyList"] ? initJson["dataBodyList"] : [];
};

/*******************************************************************************
 * GridView 동적생성 호출 함수
 * 
 * @author SoltechSystem 김유빈
 * @since 2021-12-27
 * @see DynamicGridView
 * @version 1.0.0
 * @contents
 * @example dynamicGridView.createGridView();
 */
DynamicGridView.prototype.createGridView = function() {
	let madeDynamicDataList = this.makeDataList();
	let dynamicGridHeader = madeDynamicDataList.dynamicGridHeader;
	let dynamicGridBody = madeDynamicDataList.dynamicGridBody;
	let componentDynamicDataList = $p.getComponentById(this.dataListId);
	let rowHeaderStr = ""; 
	if (this.dataBodyList.length != 0) {
		componentDynamicDataList.setJSON(this.dataBodyList);
	}
	if (this.isRowHeader || this.mergeColumn.length) {
		if (!this.mergeException.includes(this.menuId)) {
			rowHeaderStr += ' mergeCells="bycolrec" mergeCol="';
			var minNum = -1;
			for (rowHeaderX of this.rowHeaderXList) {
				var dataList = componentDynamicDataList.getAllJSON();
				var emptyCount = 0;
				if (minNum < 0) {
					for (data of dataList) {
						if (data[this.rowHeaderPrefix + rowHeaderX] == null || data[this.rowHeaderPrefix + rowHeaderX] == " ") {
							emptyCount++;
						}
					}
					if (emptyCount == dataList.length) {
						minNum = rowHeaderX;
					}
				}
				if (minNum >= 0 && rowHeaderX >= minNum) {
					break;
				}
				rowHeaderStr += (this.rowHeaderPrefix + rowHeaderX + ",");
			}
		}
		if (this.mergeColumn.length) {
			if (!rowHeaderStr || rowHeaderStr == "") {
				rowHeaderStr += ' mergeCells="bycolrec" mergeCol="';
			}
			for (var item of this.mergeColumn) {
				var mergeColumnSplit = item.split("_");
				if (mergeColumnSplit.length <= "3") {
					rowHeaderStr += (item + ",");
				}
			}
			if (rowHeaderStr.slice(-1) != ",") {
				rowHeaderStr = "";
			}
		}
		if (rowHeaderStr && rowHeaderStr.length) {
			rowHeaderStr = rowHeaderStr.slice(-1) == '"' ?
				(rowHeaderStr + '"') : (rowHeaderStr.substr(0, rowHeaderStr.length - 1) + '"');
		}
	}
	//syncScroll
	//다수의 grid를 동시에 세로로 scroll시키기 위한 옵션. grid의 row의 갯수가 동일할 경우에만 동작.
	//syncScrollId
	//scroll을 동기화 시킬 grid의 id
	var groupId = this.groupId;
	if (this.createGroup) {
		$p.dynamicCreate(this.gridViewId + "_group", "group", {}, this.groupId);
		groupId = $p.getComponentById(this.gridViewId + "_group");
		groupId.addClass("small-grid");
		groupId.setStyle("width", this.tableWidth);
		groupId.setStyle("height", "100%");
	}
	let dynamicGridStr = '<w2:gridView xmlns:w2="http://www.inswave.com/websquare" xmlns:ev="http://www.w3.org/2001/xml-events" '
			+ 'dataList="data:'
			+ this.dataListId
			+ '" id="'
			+ this.gridViewId
			+ '" class="'
			+ this.tableClass
			+ '" style="width: '
			+ (!this.createGroup ? this.tableWidth : "100%")
			+ '; height: '
			+ (!this.createGroup ? this.tableHeight : "90vh")
			+ ';" scrollByColumn="true" fixedColumnWithHidden="true" useShiftKey="false" useCtrlKey="false" readOnly="true" '
			+ 'evenRowBackgroundColor="#FDFDFD" oddRowBackgroundColor="#FDFDFD" rowMouseOverColor="#F5FAFF" '
			+ 'focusMode="row" selectedCellColor="#EBF0FA" selectedRowColor="#EBF0FA" '
			//+ 'ev:onscrolly="scwin.grdDynamic_onscrolly" '
			// + ' autoFit="allColumn" autoFitMinWidth="' + this.autoFitWidth +
			// '"'
			+ rowHeaderStr
			+ '>'
			+ '<w2:header>'
			+ dynamicGridHeader
			+ '</w2:row></w2:header><w2:gBody id="dynamicBody"><w2:row id="dynamicBodyRow">'
			+ dynamicGridBody + '</w2:row></w2:gBody></w2:gridView>';

	$p.dynamicCreate(this.gridViewId, "gridView", dynamicGridStr, groupId);
	if (this.columnTitle.trim()) {
		var title = document.createElement("div");
		title.id = this.gridViewId + "_title";
		title.classList.add("gridview-title");
		title.innerHTML = this.columnTitle.replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("&amp;", "&");
		document.getElementById(this.gridViewId).before(title);
	}
	this.columnWidthSetting();
};

scwin.grdDynamic_onscrolly = function(e) {
	/*
	var targetSplit = e.target.id.split("_");
	var gridViewTableId = targetSplit[0] + "_" + targetSplit[1] + "_" + targetSplit[2] + "_body_table";
	var gridViewTable = document.getElementById(gridViewTableId);
	var gridViewTrs = gridViewTable.getElementsByTagName("tbody")[0].getElementsByTagName("tr");
	var index = 0;
	for (gridViewTr of gridViewTrs) {
		index++;
		var borderTop = gridViewTr.style.borderTop;
		if (index >= 8) {
			if (!borderTop && borderTop == "") {
				gridViewTr.style.borderTop = "2px solid #454545";
			}
			index = 0;
		} else {
			if (borderTop && borderTop != "") {
				gridViewTr.style.borderTop = "";
			}
		}
	} */
};

/*******************************************************************************
 * GridView Data Binding
 * 
 * @author SoltechSystem 김유빈
 * @since 2022-04-26
 * @param datas:
 *            GridView에 Binding 시킬 Data
 * @see DynamicGridView
 * @version 1.0.0
 * @contents
 * @example dynamicGridView.setData([{"gi_0_0":"0", "gi_0_1":"1", ...}]);
 */
DynamicGridView.prototype.setData = function(datas) {
	var mergeColObj = {};
	var point = 4;
	if (this.dataBodyList == null || this.dataBodyList.length == 0) {
		if (datas && Object.keys(datas).length > 0) {
			for (data of datas) {
				for (dataKey of Object.keys(data)) {
					/** 소수점 이하 2자리 반올림 */
					var dataItem = data[dataKey];
					if (dataItem != null && dataItem && dataItem != "") {
						dataItem = dataItem.replaceAll(",", "");
						if (Number(dataItem) && String(dataItem).includes(".")) {
							var splitDot = String(dataItem).split(".");
							if (splitDot[splitDot.length - 1].length > point) {
								data[dataKey] = String(Number(dataItem).toFixed(point).toLocaleString("ko-KR"));
							}
						} else if (Number(dataItem) ? false : true && Number(dataItem) != 0 && !this.excludedDataString.includes(dataItem)) {
							var isRegex = false;
							for (regex of this.excludedDataRegex) {
								if (new RegExp(regex).test(dataItem)) {
									isRegex = true;
									break;
								}
							}
							if (isRegex) {
								continue;
							}
							if (mergeColObj[dataKey] && mergeColObj[dataKey][dataItem]) {
								mergeColObj[dataKey][dataItem] = mergeColObj[dataKey][dataItem] + 1;
							} else {
								if (mergeColObj[dataKey]) {
									if (mergeColObj[dataKey][dataItem]) {
										mergeColObj[dataKey][dataItem] = mergeColObj[dataKey][dataItem] + 1;
									} else {
										mergeColObj[dataKey][dataItem] = 1;
									}
								} else {
									mergeColObj[dataKey] = {};
									mergeColObj[dataKey][dataItem] = 1;
								}
							}
						}
					}
				}
			}
		}
		this.dataBodyList = datas;
	} else {
		if (this.isNullBody) {
			var isAllrh = true;
			for (dataBody of this.dataBodyList) {
				for (keys of Object.keys(dataBody)) {
					if (!keys.startsWith("rh")) {
						isAllrh = false;
						break;
					}
				}
				if (!isAllrh) {
					break;
				}
			}
			/** Column Header가 없으면 전부 rh(RowHeader) 처리 */
			if (isAllrh) {
				if (datas && Object.keys(datas).length > 0) {
					for (data of datas) {
						for (keys of Object.keys(data)) {
							var originKey = keys;
							keys = keys.replaceAll("gi", "rh");
							var keysSplit = keys.split("_");
							keys = keysSplit[0] + "_" + keysSplit[keysSplit.length - 1];
							data[keys] = data[originKey];
							delete data[originKey];
						}
					}
				}
			}
		}
		if (datas) {
			var maxLength = this.dataBodyList.length > Object.keys(datas).length ? this.dataBodyList.length : datas.length;
			var mergeBodyList = [];
			/** Data 병합 */
			for (i = 0; i < maxLength; i++) {
				/*
				 * var mergeObj = Object.assign({}, this.dataBodyList[i] ?
				 * this.dataBodyList[i] : {}, datas[i] ? datas[i] : {});
				 */
				var mergeObj = {};
				var dataBodyListKeys = Object.keys(this.dataBodyList[i] ? this.dataBodyList[i] : {});
				var datasKeys = Object.keys(datas[i] ? datas[i] : {});
				var keysSet = new Set(dataBodyListKeys.concat(datasKeys));
				for (key of keysSet) {
					mergeObj[key] = datas[i] && datas[i][key] ? (datas[i][key].trim() ? datas[i][key] : (this.dataBodyList[i] && this.dataBodyList[i][key] ? this.dataBodyList[i][key] : "")) : (this.dataBodyList[i] && this.dataBodyList[i][key] ? this.dataBodyList[i][key] : "");
					/** 소수점 이하 2자리 반올림 */
					var mergeObjItem = mergeObj[key];
					if (mergeObjItem != null && mergeObjItem && mergeObjItem != "") {
						mergeObjItem = mergeObjItem.replaceAll(",", "");
						if (Number(mergeObjItem) && String(mergeObjItem).includes(".")) {
							var splitDot = String(mergeObjItem).split(".");
							if (splitDot[splitDot.length - 1].length > point) {
								mergeObj[key] = String(Number(mergeObjItem).toFixed(point));
							}
						} else if (Number(mergeObjItem) ? false : true && Number(mergeObjItem) != 0 && !this.excludedDataString.includes(mergeObjItem)) {
							var isRegex = false;
							for (regex of this.excludedDataRegex) {
								if (new RegExp(regex).test(mergeObjItem)) {
									isRegex = true;
									break;
								}
							}
							if (isRegex) {
								continue;
							}
							if (mergeColObj[key] && mergeColObj[key][mergeObjItem]) {
								mergeColObj[key][mergeObjItem] = mergeColObj[key][mergeObjItem] + 1;
							} else {
								if (mergeColObj[key]) {
									if (mergeColObj[key][mergeObjItem]) {
										mergeColObj[key][mergeObjItem] = mergeColObj[key][mergeObjItem] + 1;
									} else {
										mergeColObj[key][mergeObjItem] = 1;
									}
								} else {
									mergeColObj[key] = {};
									mergeColObj[key][mergeObjItem] = 1;
								}
							}
						}
					}
				}
				mergeBodyList.push(mergeObj);
			}
			if (mergeBodyList.length > 0) {
				this.dataBodyList = mergeBodyList;
			}
		}
	}
	if (this.dataBodyList.length != null && this.dataBodyList.length != 0) {
		$p.getComponentById(this.dataListId).setJSON(this.dataBodyList);
	}
	var isMergeByColRec = false;
	if (!this.mergeException.includes(this.menuId)) {
		for (colObj of Object.keys(mergeColObj)) {
			for (colObjInner of Object.keys(mergeColObj[colObj])) {
				if (mergeColObj[colObj][colObjInner] >= 2 || this.isNullBody) {
					$p.getComponentById(this.gridViewId).mergeCol(Number(colObj.split("_")[colObj.split("_").length - 1]), true);
					isMergeByColRec = true;
				}
			}
		}
	}
	if (!isMergeByColRec && this.mergeColumn.length) {
		isMergeByColRec = true;
	}
	if (isMergeByColRec) {
		var isMerge = false;
		var mergeCellList = [];
		if (this.mergeColumn.length) {
			for (var item of this.mergeColumn) {
				var mergeColumnSplit = item.split("_");
				if (mergeColumnSplit.length <= "3") {
					$p.getComponentById(this.gridViewId).mergeCol(mergeColumnSplit.slice(-1)[0], false);
					isMerge = true;
				} else {
					var rowIndex = mergeColumnSplit[1];
					var colIndex = mergeColumnSplit[2];
					var rowSpan = mergeColumnSplit[3];
					rowSpan = !rowSpan || rowSpan == "0" ? 1 : rowSpan;
					var colSpan = mergeColumnSplit[4];
					colSpan = !colSpan || colSpan == "0" ? 1 : colSpan;
					mergeCellList.push({
						"rowIndex":rowIndex,
						"colIndex":colIndex,
						"rowSpan":rowSpan,
						"colSpan":colSpan
					});
				}
			}
		}
		if (!this.mergeException.includes(this.menuId)) {
			for (var i = 0; i < $p.getComponentById(this.gridViewId).colIndexes.bodyColInfo.colIndexArr.length; i++) {
				if (!$p.getComponentById(this.gridViewId).mergeColObj[i]) {
					$p.getComponentById(this.gridViewId).mergeCol(i, false);
					isMerge = true;
				}
			}
		}
		if (isMerge) {
			$p.getComponentById(this.gridViewId).mergeByColRec();
		}
		for (var item of mergeCellList) {
			$p.getComponentById(this.gridViewId).mergeCell(item);
		}
	}

	/* Cell Header Merge(공백이면 전 컬럼명을 따라감) */
	var emtsBlank = [...document.querySelectorAll("div#" + this.gridViewId + ' th[id^="grdDynamic_"] nobr')].filter(emt => emt.textContent == " ");
	for (var emtBlank of emtsBlank) {
		var emtCount = 2;
		var emtRemoveArr = [emtBlank.parentElement];
		var emtTarget = null;
		var emtBlankSibling = emtBlank.parentElement.previousSibling;
		while(emtBlankSibling) {
			if (emtBlankSibling.getAttribute("value").trim() == "") {
				emtCount++;
				emtRemoveArr.push(emtBlankSibling);
			} else {
				emtTarget = emtBlankSibling;
			}
			if (emtTarget) {
				break;
			}
			emtBlankSibling = emtBlankSibling.previousSibling;
		}
		if (emtTarget) {
			emtTarget.setAttribute("colspan", emtCount);
			for (var emtRemove of emtRemoveArr) {
				emtRemove.remove();
			}
		}
	}

	/* 구분 시간이고 스크롤이 없으면 8시간마다 구분 */
	var targetGrd = $p.getComponentById(this.gridViewId);
	if (targetGrd) {
		var grdHead = targetGrd.head_table;
		var grdHeadFirstTr = grdHead ? grdHead.firstChild : null;
		var grdHeadFirstTh = grdHeadFirstTr ? (grdHeadFirstTr.firstChild ? grdHeadFirstTr.firstChild : null) : null;
		var nobrValue = grdHeadFirstTh ? grdHeadFirstTh.getAttribute("value") : null;
		if (nobrValue) {
			var firstColRegs = [/(.*)구분(.*)시간/, /(.*)구분(.*)일/];
			for (var firstColReg of firstColRegs) {
				if (firstColReg.test(nobrValue) && !this.columnTitle) {
					var scrollWidth = targetGrd.render.querySelector('[id$="_scrollY_div"]') ? 
							targetGrd.render.querySelector('[id$="_scrollY_div"]').style.width : null;
					if (scrollWidth && scrollWidth == "0px") {
						targetGrd.addClass("gi-grid-tr-color");
					}
				}
			}
		}
	}
	this.columnWidthSetting();
};

/*******************************************************************************
 * GridView 동적생성을 위한 DataList 동적생성 함수(createGridView 내부에서 쓰인다.)
 * 
 * @author SoltechSystem 김유빈
 * @since 2021-12-27
 * @see DynamicGridView
 * @return { dynamicGridHeader : 그리드뷰 헤더 String, dynamicGridBody : 그리드뷰 바디
 *         String }
 * @version 1.0.0
 * @contents
 * @example dynamicGridView.makeDataList();
 */
DynamicGridView.prototype.makeDataList = function() {
	if ($p.getComponentById(this.gridViewId) != undefined) {
		$p.getComponentById(this.gridViewId).remove();
	}

	let gridHeader = '<w2:row id="dynamicHeaderRow">', gridBody = "";
	let dataListColumnInfos = [];
	let columnY = 1;
	let gridBodySorted = [];
	let gridRowHeaderSorted = [];

	this.dataColumnList.forEach(columnData => {
		if (columnData[this.dataColumnInfo["id"]].trim().toUpperCase() == "TABLE_NAME") {
			this.columnTitle = columnData[this.dataColumnInfo["name"]];
			var mergeColumn = columnData[this.dataColumnInfo["colSpan"]];
			for (var item of mergeColumn.split(",")) {
				if (item.trim() && item != "0") {
					this.mergeColumn.push(item);
				}
			}
			if (!common_js.isMobile()) {
				var unitArr = ["px", "rem", "%", "em"];
				var widthUnit = "";
				var tableWidth = columnData[this.dataColumnInfo["columnX"]];
				for (var item of unitArr) {
					if (tableWidth.includes(item)) {
						widthUnit = item;
						tableWidth = tableWidth.replaceAll(item, "");
						break;
					}
				}
				if (Number(tableWidth)) {
					this.tableWidth = tableWidth + (widthUnit ? widthUnit : "%");
					this.createGroup = true;
				}
				var heightUnit = "";
				var tableHeight = columnData[this.dataColumnInfo["columnY"]];
				for (item of unitArr) {
					if (tableHeight.includes(item)) {
						heightUnit = item;
						tableHeight = tableHeight.replaceAll(item, "");
						break;
					}
				}
				if (Number(tableHeight)) {
					this.tableHeight = tableHeight + (heightUnit ? heightUnit : "%");
				}
			}
			return true;
		}
		if (!this.isRowHeader && columnData[this.dataColumnInfo["rowHeader"]] && columnData[this.dataColumnInfo["rowHeader"]].toUpperCase() == "Y") {
			this.isRowHeader = true;
		}

		let colSpanStr = columnData[this.dataColumnInfo["colSpan"]] > 1 ?
				'colspan="' + columnData[this.dataColumnInfo["colSpan"]] + '" ' : "";
		let rowSpanStr = columnData[this.dataColumnInfo["rowSpan"]] > 1 ?
				'rowspan="' + columnData[this.dataColumnInfo["rowSpan"]] + '" ' : "";

		if (columnData[this.dataColumnInfo["id"]].trim()) {
			var columnInfos = {};
			if (columnData[this.dataColumnInfo["name"]]) {
				columnData[this.dataColumnInfo["name"]] = columnData[this.dataColumnInfo["name"]].replaceAll('"', "&quot;");
			}
			if (columnData[this.dataColumnInfo["rowHeader"]] && columnData[this.dataColumnInfo["rowHeader"]].toUpperCase() == "Y") {
				if (!columnData[this.dataColumnInfo["id"]].startsWith(this.rowHeaderPrefix)) {
					columnData[this.dataColumnInfo["id"]] = this.rowHeaderPrefix + columnData[this.dataColumnInfo["id"]];
				}
				var rowHeaderX = parseInt(columnData[this.dataColumnInfo["columnX"]]);
				var rowHeaderColSpan = columnData[this.dataColumnInfo["colSpan"]] > 1 ? parseInt(columnData[this.dataColumnInfo["colSpan"]]) : 1;
				for (i = rowHeaderX; i < (rowHeaderColSpan + rowHeaderX); i++) {
					if (!this.rowHeaderXList.includes(i)) {
						columnInfos["id"] = this.rowHeaderPrefix + i;
						columnInfos["dataType"] = "text";
						dataListColumnInfos.push(columnInfos);
						this.rowHeaderXList.push(i);
					}
					columnInfos = {};
				}
				gridRowHeaderSorted.push(columnData);
			} else {
				if (columnY == columnData[this.dataColumnInfo["columnY"]]) {
					columnY++;
					gridHeader += '</w2:row><w2:row id="dynamicHeaderRow">';
				}

				columnInfos["id"] = columnData[this.dataColumnInfo["id"]];
				columnInfos["name"] = columnData[this.dataColumnInfo["name"]];
				columnInfos["dataType"] = "text";
				dataListColumnInfos.push(columnInfos);
				var columnHeaderClass = "";
				if (columnInfos["name"].includes("구분") && columnInfos["name"].includes("br")) {
					columnHeaderClass += "backslash ";
				}
				gridHeader += '<w2:column blockSelect="false" inputType="text" '
					+ 'id="h'
					+ columnInfos["id"]
					+ '" class="'
					+ columnHeaderClass 
					+ '" width="'
					+ this.columnWidth
					+ '" height="'
					+ this.columnHeight
					+ '" value="'
					+ columnInfos["name"]
					+ '" '
					+ colSpanStr + rowSpanStr + '></w2:column>';
				gridBodySorted.push(columnData);
			}
		} else {
			if (columnY == columnData[this.dataColumnInfo["columnY"]]) {
				columnY++;
				gridHeader += '</w2:row><w2:row id="dynamicHeaderRow">';
			}

			gridHeader += '<w2:column blockSelect="false" inputType="text" '
					+ 'width="'
					+ this.columnWidth
					+ '" height="'
					+ this.columnHeight
					+ '" value="'
					+ columnData[this.dataColumnInfo["name"]]
					+ '" '
					+ colSpanStr + rowSpanStr + '></w2:column>';
		}
		this.isNullBody = (this.isNullBody && columnData[this.dataColumnInfo["id"]].startsWith(this.rowHeaderPrefix)) ? true : false;
	});

	gridRowHeaderSorted.sort((a, b) => { return a[this.dataColumnInfo["columnX"]] - b[this.dataColumnInfo["columnX"]]; });
	gridRowHeaderSorted.forEach((columnData) => {
		var columnYNum = parseInt(columnData[this.dataColumnInfo["columnY"]]);
		var rowSpanNum = columnData[this.dataColumnInfo["rowSpan"]] > 1 ? parseInt(columnData[this.dataColumnInfo["rowSpan"]]) : 1;
		var columnXNum = parseInt(columnData[this.dataColumnInfo["columnX"]]);
		var colSpanNum = columnData[this.dataColumnInfo["colSpan"]] > 1 ? parseInt(columnData[this.dataColumnInfo["colSpan"]]) : 1;
		for (var y = columnYNum; y < columnYNum + rowSpanNum; y++) {
			for (var x = columnXNum; x < columnXNum + colSpanNum; x++) {
				columnData[this.dataColumnInfo["name"]] = columnData[this.dataColumnInfo["name"]].replaceAll("&lt;", "<").replaceAll("&gt;", ">");
				if (this.dataBodyList[y]) {
					this.dataBodyList[y][this.rowHeaderPrefix + x] = columnData[this.dataColumnInfo["name"]];
				} else {
					this.dataBodyList.push({[this.rowHeaderPrefix + x] : columnData[this.dataColumnInfo["name"]]});
				}
			}
		}
	});

	if (this.isNullBody) {
		for (rowHeaderX of this.rowHeaderXList) {
			gridBody += '<w2:column blockSelect="false" inputType="text" '
				+ 'id="'
				+ this.rowHeaderPrefix
				+ rowHeaderX
				+ '" width="'
				+ this.columnWidth
				+ '" height="'
				+ this.columnHeight
				+ '"></w2:column>';
		}

		let dataBodyIdList = [];
		this.dataBodyList.forEach((datas) => {
			dataBodyIdList = dataBodyIdList.concat(Object.keys(datas));
		});
		let dataBodyIdSet = new Set(dataBodyIdList);
		for (var bodyId of dataBodyIdSet) {
			if (bodyId.startsWith(this.rowHeaderPrefix)) {
				dataBodyIdSet.delete(bodyId);
			}
		};
		dataBodyIdList = Array.from(dataBodyIdSet);
		dataBodyIdList.forEach(bodyId => {
			var columnInfos = {};
			columnInfos["id"] = bodyId;
			columnInfos["dataType"] = "text";
			dataListColumnInfos.push(columnInfos);
			gridBody += '<w2:column blockSelect="false" inputType="text" '
				+ 'id="'
				+ bodyId
				+ '" width="'
				+ this.columnWidth
				+ '" height="'
				+ this.columnHeight
				+ '"></w2:column>';
		});
	} else {
		gridBodySorted.sort((a, b) => { return a[this.dataColumnInfo["columnX"]] - b[this.dataColumnInfo["columnX"]]; });
		gridBodySorted.forEach((columnData) => {
			var columnDataX = columnData[this.dataColumnInfo["columnX"]];
			var columnDataColSpan = columnData[this.dataColumnInfo["colSpan"]];
			if (this.rowHeaderXList.length > 0 && this.rowHeaderXList.includes(parseInt(columnDataX))) {
				var maxX = parseInt(this.rowHeaderXList[this.rowHeaderXList.indexOf(columnDataX) + 1])
					> parseInt(columnDataColSpan) - 1
					? parseInt(this.rowHeaderXList[this.rowHeaderXList.indexOf(columnDataX) + 1])
					: parseInt(columnDataColSpan) - 1;
				for (i = columnDataX; i <= maxX; i++) {
					gridBody += '<w2:column blockSelect="false" inputType="text" '
						+ 'id="'
						+ this.rowHeaderPrefix
						+ i
						+ '" class="grid-row-header'
						+ '" width="'
						+ this.columnWidth
						+ '" height="'
						+ this.columnHeight
						+ '"></w2:column>';
				}
			} else {
				gridBody += '<w2:column blockSelect="false" inputType="text" '
					+ 'id="'
					+ columnData[this.dataColumnInfo["id"]];
				gridBody += columnData[this.dataColumnInfo["name"]].indexOf("구분") >= 0 ? '" class="grid-row-header' : "";
				gridBody += '" width="'
					+ this.columnWidth
					+ '" height="'
					+ this.columnHeight
					+ '"></w2:column>';
			}
		});
	}

	if (this.isAutoMakeDataList) {
		if ($p.getComponentById(this.dataListId) != undefined) {
			$p.data.remove(this.dataListId);
		}

		$p.data.create({
			"id" : this.dataListId,
			"type" : "dataList",
			"option" : {
				"useData" : false
			},
			"columnInfo" : dataListColumnInfos
		});
	}

	return {
		dynamicGridHeader : gridHeader,
		dynamicGridBody : gridBody
	};
};

DynamicGridView.prototype.columnWidthSetting = function() {
	var gridView = $p.getComponentById(this.gridViewId);
	if (!gridView) {
		return false;
	}
	var menuIdArr = Object.keys(this.columnWidthSettings);
	var menuIdKey = this.menuId + "_" + this.gridViewId.split("_")[1];
	if (menuIdArr.includes(menuIdKey)) {
		var indexArr = Object.keys(this.columnWidthSettings[menuIdKey]);
		for (var indexKey of indexArr) {
			gridView.setColumnWidth(Number(indexKey), this.columnWidthSettings[menuIdKey][indexKey]);
		}
	}
};