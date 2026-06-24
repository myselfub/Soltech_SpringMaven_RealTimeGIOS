/**
 * @target
 */
var grCommon_js = {

}; // This is WebSquare JavaScript Marker. Do not remove this line.
scwin.initPlantCode = function(mnId, componentId) {
	$.ajax({
		url : "/gr/gr-plant-code",
		// commons.getContextPath() + " /gr/gr-plant-code";
		type : "GET",
		data : {
			menuId : mnId,
		},
		dataType : "json",
		async : false,
	}).done(
			function(data) {
				for (var i in data.grPlantCode) {
					scwin.$w.getComponentById(componentId).addItem(
							data.grPlantCode[i].plant_code_char,
							data.grPlantCode[i].plant_name);
				}
			});
};

scwin.initGbnCode = function(mnId, componentId) {
	$.ajax({
		url : "/gr/gr-gbn-code",
		type : "GET",
		data : {
			menuId : mnId,
		},
		dataType : "json",
		async : false,
	}).done(
			function(data) {
				for (var i in data.grGbnCode) {
					scwin.$w.getComponentById(componentId).addItem(
							data.grGbnCode[i].gbn_code,
							data.grGbnCode[i].big_gbn);
				}
			});
};

scwin.initGbnCodeDetail = function(mnId, gbnCode, componentId) {
	$.ajax({
		url : "/gr/gr-gbn-code-detail",
		type : "GET",
		data : {
			menuId : mnId,
			gbnCode : gbnCode
		},
		dataType : "json",
		async : false,
	}).done(
			function(data) {
				for (var i in data.grGbnCodeDetail) {
					scwin.$w.getComponentById(componentId).addItem(
							data.grGbnCodeDetail[i].plant_code_char,
							data.grGbnCodeDetail[i].plant_name);
				}
			});
};

scwin.initWorker = function(componentId, wkLoc) {
	scwin.$w.getComponentById(componentId).addItem("", "이름");
	scwin.$w.getComponentById(componentId).setSelectedIndex(0);
	$.ajax({
		url : "/gr/gr-worker",
		type : "GET",
		data : {
			searchWkLoc : wkLoc
		},
		dataType : "json",
		async : false,
	}).done(
			function(data) {
				for (var i in data.grWorker) {
					scwin.$w.getComponentById(componentId).addItem(
							data.grWorker[i].f_worker_no,
							data.grWorker[i].f_worker_name);
				}
			});
};

scwin.selectGbList = function(type, componentId) {
	
	var searchType = "";

	if (type == "1" || type == "2" || type == "4") {
		// 장비 테이블에서 조회
		searchType = "1";
	} else if (type == "3") {
		// 예비품 테이블에서 조회
		searchType = "2";
	} else if (type == "5") {
		// 설비 테이블에서 조회
		searchType = "3";
	}

	$.ajax({
		url : "/gr/gr-site-gbn",
		type : "GET",
		data : {
			searchType : searchType
		},
		dataType : "json",
		async : false,
	}).done(
			function(data) {
				if (type == "1" || type == "3" || type == "5") {
					scwin.$w.getComponentById(componentId).addItem("", "전체");
				} else if (type == "2" || type == "4") {
					scwin.$w.getComponentById(componentId).addItem("", "선택");
				}

				for (var i in data.grSiteGbn) {
					scwin.$w.getComponentById(componentId).addItem(
							data.grSiteGbn[i].f_site_gbn,
							data.grSiteGbn[i].f_site_gbn_name);
				}

				if (type == "4") {
					// 점검정보 일보 화면
					scwin.$w.getComponentById(componentId)
							.addItem("04", "공통작업");
					scwin.$w.getComponentById(componentId)
							.addItem("05", "특이사항");
				}
			});
};

scwin.changeGbCd = function(type, gbComponent, component1, component2,
		component3, component4, component5, seq) {
	var gbComp = scwin.$w.getComponentById(gbComponent);
	var comp1 = scwin.$w.getComponentById(component1);
	var comp2 = scwin.$w.getComponentById(component2);
	var comp3 = scwin.$w.getComponentById(component3);
	var comp4 = scwin.$w.getComponentById(component4);
	var comp5 = scwin.$w.getComponentById(component5);
	var delYn = "";

	if (type == "4" && (gbComp.getValue() == "04" || gbComp.getValue() == "05")) {
		comp1.setSelectedIndex(0);
		comp2.setSelectedIndex(0);
		comp3.setSelectedIndex(0);
		comp4.setSelectedIndex(0);
		comp5.setSelectedIndex(0);

		comp1.setDisabled(true);
		comp2.setDisabled(true);
		comp3.setDisabled(true);
		comp4.setDisabled(true);
		comp5.setDisabled(true);
	} else {

		comp1.setDisabled(false);
		comp2.setDisabled(false);
		comp3.setDisabled(false);
		comp4.setDisabled(false);
		comp5.setDisabled(false);

		if (type == "1" || type == "2" || type == "4") {
			delYn = "1";
		} else if (type == "3") {
			delYn = "2";
		} else if (type == "5") {
			// 22.11.30 신규 추가 장비 안나와서 수정
			//delYn = "3";
			delYn = "1";
		}
		
		if (seq < 2) {
			// 권역 삭제
			comp1.removeAll();
		}
		if (seq < 3) {
			// 발전소 삭제
			comp2.removeAll();
		}
		if (seq < 4) {
			// 대분류 삭제
			comp3.removeAll();
		}
		if (seq < 5) {
			// 소분류 삭제
			comp4.removeAll();
		}
		if (seq < 6) {
			// 호스트 삭제
			comp5.removeAll();
		}

		$.ajax({
			url : "/gr/gr-changed-gbn-code",
			type : "GET",
			data : {
				searchGbn : gbComp.getValue(),
				searchArea : comp1.getValue(),
				searchPwPlant : comp2.getValue(),
				searchMjCategory : comp3.getValue(),
				searchSbCategory : comp4.getValue(),
				searchHost : comp5.getValue(),
				searchType : delYn
			},
			dataType : "json",
			async : false,
		})
		.done(
			function(data) {
				if (seq < 2) {
					if (type == "1" || type == "3" || type == "5") {
						comp1.addItem("", "전체");
					} else if (type == "2" || type == "4") {
						comp1.addItem("", "선택");
					}
					for (var i in data.grChangedGbnAreaCode) {
						if (data.grChangedGbnAreaCode[i]) {
							comp1.addItem(data.grChangedGbnAreaCode[i].f_site_area,
								data.grChangedGbnAreaCode[i].f_site_area_name);
						}
					}
					comp1.setSelectedIndex(0);
				}
				if (seq < 3) {
					if (type == "1" || type == "3" || type == "5") {
						comp2.addItem("", "전체");
					} else if (type == "2" || type == "4") {
						comp2.addItem("", "선택");
					}
					for (var i in data.grChangedGbnPwPltCode) {
						if (data.grChangedGbnPwPltCode[i]) {
							comp2.addItem(data.grChangedGbnPwPltCode[i].f_site_plant,
								data.grChangedGbnPwPltCode[i].f_site_plant_name);
						}
					}
					comp2.setSelectedIndex(0);
				}
				if (seq < 4) {
					if (type == "1" || type == "3" || type == "5") {
						comp3.addItem("", "전체");
					} else if (type == "2" || type == "4") {
						comp3.addItem("", "선택");
					}
					for (var i in data.grChangedGbnMjCatCode) {
						if (data.grChangedGbnMjCatCode[i]) {
							comp3.addItem(data.grChangedGbnMjCatCode[i].f_equip_major_category,
								data.grChangedGbnMjCatCode[i].f_equip_major_category_name);
						}
					}
					comp3.setSelectedIndex(0);
				}
				if (seq < 5) {
					if (type == "1" || type == "3" || type == "5") {
						comp4.addItem("", "전체");
					} else if (type == "2" || type == "4") {
						comp4.addItem("", "선택");
					}
					for (var i in data.grChangedGbnSbCatCode) {
						if (data.grChangedGbnSbCatCode[i]) {
							comp4.addItem(data.grChangedGbnSbCatCode[i].f_equip_sub_category,
								data.grChangedGbnSbCatCode[i].f_equip_sub_category_name);
						}
					}
					comp4.setSelectedIndex(0);
				}
				if (seq < 6) {
					if (type == "1" || type == "3" || type == "5") {
						comp5.addItem("", "전체");
					} else if (type == "2" || type == "4") {
						comp5.addItem("", "선택");
					}
					for (var i in data.grChangedGbnHostCode) {
						if (data.grChangedGbnHostCode[i]) {
							comp5.addItem(data.grChangedGbnHostCode[i].f_equip_host,
								data.grChangedGbnHostCode[i].f_equip_host);
						}
					}
					comp5.setSelectedIndex(0);
				}
			}
		);
	}
};

var grComm = {
	initPlantCode : function(mnId, componentId) {
		$.ajax({
			url : "/gr/gr-plant-code",
			// commons.getContextPath() + " /gr/gr-plant-code";
			type : "GET",
			data : {
				menuId : mnId,
			},
			dataType : "json",
			async : false,
		}).done(
				function(data) {
					for (var i in data.grPlantCode) {
						scwin.$w.getComponentById(componentId).addItem(
								data.grPlantCode[i].plant_code_char,
								data.grPlantCode[i].plant_name);
					}
				});
	},
	initGbnCode : function(mnId, componentId) {
		$.ajax({
			url : "/gr/gr-gbn-code",
			type : "GET",
			data : {
				menuId : mnId,
			},
			dataType : "json",
			async : false,
		}).done(
				function(data) {
					for (var i in data.grGbnCode) {
						scwin.$w.getComponentById(componentId).addItem(
								data.grGbnCode[i].gbn_code,
								data.grGbnCode[i].big_gbn);
					}
				});
	},

	initGbnCodeDetail : function(mnId, gbnCode, componentId) {
		$.ajax({
			url : "/gr/gr-gbn-code-detail",
			type : "GET",
			data : {
				menuId : mnId,
				gbnCode : gbnCode
			},
			dataType : "json",
			async : false,
		}).done(
				function(data) {
					for (var i in data.grGbnCodeDetail) {
						scwin.$w.getComponentById(componentId).addItem(
								data.grGbnCodeDetail[i].plant_code_char,
								data.grGbnCodeDetail[i].plant_name);
					}
				});
	},
	initWorker : function(componentId, wkLoc) {
		scwin.$w.getComponentById(componentId).addItem("", "이름");
		scwin.$w.getComponentById(componentId).setSelectedIndex(0);
		$.ajax({
			url : "/gr/gr-worker",
			type : "GET",
			data : {
				searchWkLoc : wkLoc
			},
			dataType : "json",
			async : false,
		}).done(
				function(data) {
					for (var i in data.grWorker) {
						scwin.$w.getComponentById(componentId).addItem(
								data.grWorker[i].f_worker_no,
								data.grWorker[i].f_worker_name);
					}
				});
	},

	selectGbList : function(type, componentId) {
		var searchType = "";
		var resultJsonArr = {};

		if (type == "1" || type == "2" || type == "4") {
			// 장비 테이블에서 조회
			searchType = "1";
		} else if (type == "3") {
			// 예비품 테이블에서 조회
			searchType = "2";
		} else if (type == "5") {
			// 설비 테이블에서 조회
			searchType = "3";
		}

		$.ajax({
			url : "/gr/gr-site-gbn",
			type : "GET",
			data : {
				searchType : searchType
			},
			dataType : "json",
			async : false,
		}).done(
				function(data) {
					if (type == "1" || type == "3" || type == "5") {
						scwin.$w.getComponentById(componentId)
								.addItem("", "전체");
					} else if (type == "2" || type == "4") {
						scwin.$w.getComponentById(componentId)
								.addItem("", "선택");
					}

					for (var i in data.grSiteGbn) {
						scwin.$w.getComponentById(componentId).addItem(
								data.grSiteGbn[i].f_site_gbn,
								data.grSiteGbn[i].f_site_gbn_name);
					}

					if (type == "4") {
						// 점검정보 일보 화면
						scwin.$w.getComponentById(componentId).addItem("04",
								"공통작업");
						scwin.$w.getComponentById(componentId).addItem("05",
								"특이사항");
					}
					// resultJsonArr = data.grSiteGbn;
				});
		// return resultJsonArr;
	},

	changeGbCd : function(type, gbComponent, component1, component2,
			component3, component4, component5, seq) {
		var gbComp = scwin.$w.getComponentById(gbComponent);
		var comp1 = scwin.$w.getComponentById(component1);
		var comp2 = scwin.$w.getComponentById(component2);
		var comp3 = scwin.$w.getComponentById(component3);
		var comp4 = scwin.$w.getComponentById(component4);
		var comp5 = scwin.$w.getComponentById(component5);
		var delYn = "";

		if (type == "4"
				&& (gbComp.getValue() == "04" || gbComp.getValue() == "05")) {
			comp1.setSelectedIndex(0);
			comp2.setSelectedIndex(0);
			comp3.setSelectedIndex(0);
			comp4.setSelectedIndex(0);
			comp5.setSelectedIndex(0);

			comp1.setDisabled(true);
			comp2.setDisabled(true);
			comp3.setDisabled(true);
			comp4.setDisabled(true);
			comp5.setDisabled(true);
		} else {
			comp1.setDisabled(false);
			comp2.setDisabled(false);
			comp3.setDisabled(false);
			comp4.setDisabled(false);
			comp5.setDisabled(false);

			if (type == "1" || type == "2" || type == "4") {
				delYn = "1";
			} else if (type == "3") {
				delYn = "2";
			} else if (type == "5") {
				// 22.11.30 신규 추가 장비 안나와서 수정
				//delYn = "3";
				delYn = "1";
			}

			if (seq < 2) {
				comp1.removeAll();
			}
			if (seq < 3) {
				comp2.removeAll();
			}
			if (seq < 4) {
				comp3.removeAll();
			}
			if (seq < 5) {
				comp4.removeAll();
			}
			if (seq < 6) {
				comp5.removeAll();
			}

			$.ajax({
						url : "/gr/gr-changed-gbn-code",
						type : "GET",
						data : {
							searchGbn : gbComp.getValue(),
							searchArea : comp1.getValue(),
							searchPwPlant : comp2.getValue(),
							searchMjCategory : comp3.getValue(),
							searchSbCategory : comp4.getValue(),
							searchHost : comp5.getValue(),
							searchType : delYn
						},
						dataType : "json",
						async : false,
					})
					.done(
							function(data) {
								if (seq < 2) {
									if (type == "1" || type == "3"
											|| type == "5") {
										comp1.addItem("", "전체");
									} else if (type == "2" || type == "4") {
										comp1.addItem("", "선택");
									}
									for (var i in data.grChangedGbnAreaCode) {
										if (data.grChangedGbnAreaCode[i]) {
											comp1.addItem(data.grChangedGbnAreaCode[i].f_site_area,
												data.grChangedGbnAreaCode[i].f_site_area_name);
										}
									}
									comp1.setSelectedIndex(0);
								}
								if (seq < 3) {
									if (type == "1" || type == "3"
											|| type == "5") {
										comp2.addItem("", "전체");
									} else if (type == "2" || type == "4") {
										comp2.addItem("", "선택");
									}
									for (var i in data.grChangedGbnPwPltCode) {
										if (data.grChangedGbnPwPltCode[i]) {
											comp2.addItem(data.grChangedGbnPwPltCode[i].f_site_plant,
												data.grChangedGbnPwPltCode[i].f_site_plant_name);
										}
									}
									comp2.setSelectedIndex(0);
								}
								if (seq < 4) {
									if (type == "1" || type == "3"
											|| type == "5") {
										comp3.addItem("", "전체");
									} else if (type == "2" || type == "4") {
										comp3.addItem("", "선택");
									}
									for (var i in data.grChangedGbnMjCatCode) {
										if (data.grChangedGbnMjCatCode[i]) {
											comp3.addItem(data.grChangedGbnMjCatCode[i].f_equip_major_category,
												data.grChangedGbnMjCatCode[i].f_equip_major_category_name);
										}
									}
									comp3.setSelectedIndex(0);
								}
								if (seq < 5) {
									if (type == "1" || type == "3"
											|| type == "5") {
										comp4.addItem("", "전체");
									} else if (type == "2" || type == "4") {
										comp4.addItem("", "선택");
									}
									for (var i in data.grChangedGbnSbCatCode) {
										if (data.grChangedGbnSbCatCode[i]) {
											comp4.addItem(data.grChangedGbnSbCatCode[i].f_equip_sub_category,
												data.grChangedGbnSbCatCode[i].f_equip_sub_category_name);
										}
									}
									comp4.setSelectedIndex(0);
								}
								if (seq < 6) {
									if (type == "1" || type == "3"
											|| type == "5") {
										comp5.addItem("", "전체");
									} else if (type == "2" || type == "4") {
										comp5.addItem("", "선택");
									}
									for (var i in data.grChangedGbnHostCode) {
										if (data.grChangedGbnHostCode[i]) {
											comp5.addItem(data.grChangedGbnHostCode[i].f_equip_host,
												data.grChangedGbnHostCode[i].f_equip_host);
										}
									}
									comp5.setSelectedIndex(0);
								}
							});
		}
	},
	fileDownload : function(fileName) {
		$.ajax({
			url : "/gr/gr-file-down",
			// commons.getContextPath() + " /gr/gr-plant-code";
			type : "GET",
			data : {
				fileName : fileName,
			},
			dataType : "json",
			async : false
		}).done(function(data) {
			alert("test");
		});
	}
}