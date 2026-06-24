//강제 그리드 변경 (데이터, span 등)
function giDataChange(plant, menu, map) {




	//중소규모댐 - 김천부항댐
	if (menu == "gi040101") {
		//가동시간 값 넣기
		var data = map.get("dataList01");
		if (data[0].gi_1_16 != ' ') {
			var genTime = data[0].gi_1_16.split(",");
			for (var i = 0; i < 25; i++) {
				data[i].gi_1_16 = genTime[i];
			}
			$p.getComponentById(grdDynamic_0_GI040100.getDataList()).setJSON(data);
		}
	}

	//중소규모댐 - 보현산댐
	if (menu == "gi040201") {
		//가동시간 값 넣기
		var data = map.get("dataList01");
		if (data[0].gi_1_18 != ' ') {
			var genTime = data[0].gi_1_18.split(",");
			for (var i = 0; i < 25; i++) {
				data[i].gi_1_18 = genTime[i];
			}
			$p.getComponentById(grdDynamic_0_GI040200.getDataList()).setJSON(data);
		}
	}

	//중소규모댐 - 성덕댐
	if (menu == "gi040401") {
		//가동시간 값 넣기
		var data = map.get("dataList01");
		if (data[0].gi_1_16 != ' ') {
			var genTime = data[0].gi_1_16.split(",");
			for (var i = 0; i < 25; i++) {
				data[i].gi_1_16 = genTime[i];
			}
			$p.getComponentById(grdDynamic_0_GI040400.getDataList()).setJSON(data);
		}
	}

	//중소규모댐 - 군위댐
	if (menu == "gi040501") {
		//가동시간 값 넣기
		var data = map.get("dataList01");
		if (data[0].gi_1_16 != ' ') {
			var genTime = data[0].gi_1_16.split(",");
			for (var i = 0; i < 25; i++) {
				data[i].gi_1_16 = genTime[i];
			}
			$p.getComponentById(grdDynamic_0_GI040500.getDataList()).setJSON(data);
		}
	}

	//중소규모댐 - 영주댐
	if (menu == "gi040601") {
		//가동시간 값 넣기
		var data = map.get("dataList01");
		if (data[0].gi_1_16 != ' ') {
			var genTime1 = data[0].gi_1_11.split(",");
			var genTime2 = data[0].gi_1_23.split(",");
			var genTime3 = data[0].gi_1_35.split(",");
			for (var i = 0; i < 25; i++) {
				data[i].gi_1_11 = genTime1[i];
				data[i].gi_1_23 = genTime2[i];
				data[i].gi_1_35 = genTime3[i];
			}
			$p.getComponentById(grdDynamic_0_GI040600.getDataList()).setJSON(data);
		}
	}

	//중소규모댐 - 섬진강댐
	if (menu == "gi040301") {
		//가동시간 값 넣기
		var data = map.get("dataList01");
		if (data[0].gi_1_17 != ' ') {
			var genTime = data[0].gi_1_17.split(",");
			for (var i = 0; i < 25; i++) {
				data[i].gi_1_17 = genTime[i];
			}
			$p.getComponentById(grdDynamic_0_GI040300.getDataList()).setJSON(data);
		}
	}

}
