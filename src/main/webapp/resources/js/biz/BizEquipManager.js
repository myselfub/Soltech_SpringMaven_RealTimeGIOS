var type = opener.open_type;
var data = opener.selected_data;
var user_team = opener.user_team;
var Grid = opener.Grid;
var winName = window.name.replace(":", "");
var opener_team;
var opener_line;

$(function(){
	switch(user_team){
		case "아라윈" : user_team = "아라윈";	break;
		case "중합1배치" : user_team = "중합1배치";	break;
		case "중합1연중" : user_team = "중합1연중";	break;
		case "중합2연중" : user_team = "중합2연중";	break;
	}
	
	if(data == undefined || data.length == 0){
		//우클릭
		if(winName != "pop"){
			//$("#btn_area").append("<button class='btn' onclick='updateEquipData()' style='margin-right: 10px'>저장</button>");
			$("#team_area").append("<input type='text' id='team' style='width:100px;'></input>");
			$("#line_area").append("<input type='text' id='process' style='width:100px;'></input>");
			$("#tagName").val(winName);
			$("#team").attr("readonly", true);
			$("#process").attr("readonly", true);
			$("#tagName").attr("readonly", true);
			getEquipInfo();
		//추가
		}else{
			opener_team = opener.team.value;
			opener_line = opener.line.value;
			//$("#team_area").append("<select id='team' onchange='getEquipLine()'></select>");
			$("#team_area").append("<select id='team'></select>");
			//$("#line_area").append("<select id='process'></select>");
			$("#line_area").append("<input type='text' id='process' style='width:100px;'></input>");
			$("#btn_area").append("<button class='btn' onclick='addEquipData()' style='margin-right: 10px'><img src='/images/button/b_save.png'/></button>");
			if(user_team == "아라윈"){
				$("#team").append("<option value='아라윈'>아라윈</option>");
			}else if(user_team == "원사"){
				$("#team").append("<option value='원사'>원사</option>");
			}else if(user_team == "원면"){
				$("#team").append("<option value='원면'>원면</option>");
			}else{
				$("#team").append("<option value='중합1배치'>중합1배치</option>");
				$("#team").append("<option value='중합1연중'>중합1연중</option>");
				$("#team").append("<option value='중합2연중'>중합2연중</option>");
			}
			$("#team").val(opener_team);
			getEquipLine();
			$("#process").val(opener_line);
		}
	//수정
	}else{
		$("#btn_area").append("<button class='btn' onclick='updateEquipData()' style='margin-right: 10px'><img src='/images/button/b_save.png'/></button>");
		$("#btn_area").append("<button class='btn' id='del' onclick='deleteEquipData()'><img src='/images/button/b_del.png'/></button>");
		$("#team_area").append("<input type='text' id='team' style='width:100px;'></input>");
		$("#line_area").append("<input type='text' id='process' style='width:100px;'></input>");
		$("#team").attr("readonly", true);
		$("#process").attr("readonly", true);
		$("#tagName").attr("readonly", true);
		getEquipLine();
		if(winName == "pop"){
			$("#team").val(data.teamname);
			$("#process").val(data.linename);
			$("#tagName").val(data.tagname);
			getEquipData();
			/*$("#tag_desc").val(data.tag_desc);
			$("#spec_n01").val(data.spec_n01);
			$("#spec_n02").val(data.spec_n02);
			$("#spec_n03").val(data.spec_n03);
			$("#spec_n04").val(data.spec_n04);
			$("#spec_n05").val(data.spec_n05);
			$("#spec_n06").val(data.spec_n06);
			$("#spec_n07").val(data.spec_n07);
			$("#spec_n08").val(data.spec_n08);
			$("#spec_n09").val(data.spec_n09);
			$("#spec_n10").val(data.spec_n10);*/
		}
	}
	
});

//팀 select 변경할 때 해당 팀 공정 목록 불러옴
function getEquipLine(){
	var teamname;
	if(data.length == 0){
		teamname = $("#team").val();
	}else{
		teamname = data.teamname;
	}
	
	$.ajax({
		type: "GET", 
		url: "/getEquipLine", 
		data: {
			teamname : teamname
		}, 
		async : false
	}).done(function(res) {
		$("#process").children("option").remove();
		for(var i = 0; i < res.length; i++){
			$("#process").append("<option value=" + res[i].linename + ">" + res[i].linename + "</option>");
		}
		
	});
}

//등록
function addEquipData(){
	
	if($("#process").val() == "" || $("#tagName").val() == ""){
		MsgBox_nonFunc("Message", "정보를 입력해주세요.");
		return false;
	}
		
	$.ajax({
		type: "GET", 
		url: "/addEquipData", 
		data: {
			teamname : $("#team").val(),
			linename : $("#process").val(),
			tagname : $("#tagName").val().replace(/(\s*)/g,""),
			sp_desc_1 : $("#sp_desc_1").val(),
			sp_desc_2 : $("#sp_desc_2").val(),
			sp_desc_3 : $("#sp_desc_3").val(),
			sp_desc_4 : $("#sp_desc_4").val(),
			sp_dimension_1 : $("#sp_dimension_1").val(),
			sp_dimension_2 : $("#sp_dimension_2").val(),
			sp_dimension_3 : $("#sp_dimension_3").val(),
			sp_dimension_4 : $("#sp_dimension_4").val(),
			sp_material_1 : $("#sp_material_1").val(),
			sp_material_2 : $("#sp_material_2").val(),
			sp_material_3 : $("#sp_material_3").val(),
			sp_material_4 : $("#sp_material_4").val(),
			sp_cap_1 : $("#sp_cap_1").val(),
			sp_cap_2 : $("#sp_cap_2").val(),
			sp_cap_3 : $("#sp_cap_3").val(),
			sp_cap_4 : $("#sp_cap_4").val(),
			sp_temp_des_1 : $("#sp_temp_des_1").val(),
			sp_temp_des_2 : $("#sp_temp_des_2").val(),
			sp_temp_des_3 : $("#sp_temp_des_3").val(),
			sp_temp_des_4 : $("#sp_temp_des_4").val(),
			sp_temp_opr_1 : $("#sp_temp_opr_1").val(),
			sp_temp_opr_2 : $("#sp_temp_opr_2").val(),
			sp_temp_opr_3 : $("#sp_temp_opr_3").val(),
			sp_temp_opr_4 : $("#sp_temp_opr_4").val(),
			sp_press_des_1 : $("#sp_press_des_1").val(),
			sp_press_des_2 : $("#sp_press_des_2").val(),
			sp_press_des_3 : $("#sp_press_des_3").val(),
			sp_press_des_4 : $("#sp_press_des_4").val(),
			sp_press_opr_1 : $("#sp_press_opr_1").val(),
			sp_press_opr_2 : $("#sp_press_opr_2").val(),
			sp_press_opr_3 : $("#sp_press_opr_3").val(),
			sp_press_opr_4 : $("#sp_press_opr_4").val(),
			sp_ins_thic_1 : $("#sp_ins_thic_1").val(),
			sp_ins_thic_2 : $("#sp_ins_thic_2").val(),
			sp_ins_thic_3 : $("#sp_ins_thic_3").val(),
			sp_ins_thic_4 : $("#sp_ins_thic_4").val(),
			sp_ref_spec_1 : $("#sp_ref_spec_1").val(),
			sp_ref_spec_2 : $("#sp_ref_spec_2").val(),
			sp_ref_spec_3 : $("#sp_ref_spec_3").val(),
			sp_ref_spec_4 : $("#sp_ref_spec_4").val(),
			sp_weight_1 : $("#sp_weight_1").val(),
			sp_weight_2 : $("#sp_weight_2").val(),
			sp_weight_3 : $("#sp_weight_3").val(),
			sp_weight_4 : $("#sp_weight_4").val()
		}, 
		async : false
	}).done(function(data) {
		if(data.result == "200"){
			MsgBox("Message", "설비 사양이 저장되었습니다.", MsgAlertBox_close);
			if(winName == "pop")	opener.search();
		}
	});
}

//수정
function updateEquipData(){
	$.ajax({
		type: "GET", 
		url: "/updateEquipData", 
		data: {
			teamname : $("#team").val(),
			linename : $("#process").val(),
			tagname : $("#tagName").val().replace(/(\s*)/g,""),
			sp_desc_1 : $("#sp_desc_1").val(),
			sp_desc_2 : $("#sp_desc_2").val(),
			sp_desc_3 : $("#sp_desc_3").val(),
			sp_desc_4 : $("#sp_desc_4").val(),
			sp_dimension_1 : $("#sp_dimension_1").val(),
			sp_dimension_2 : $("#sp_dimension_2").val(),
			sp_dimension_3 : $("#sp_dimension_3").val(),
			sp_dimension_4 : $("#sp_dimension_4").val(),
			sp_material_1 : $("#sp_material_1").val(),
			sp_material_2 : $("#sp_material_2").val(),
			sp_material_3 : $("#sp_material_3").val(),
			sp_material_4 : $("#sp_material_4").val(),
			sp_cap_1 : $("#sp_cap_1").val(),
			sp_cap_2 : $("#sp_cap_2").val(),
			sp_cap_3 : $("#sp_cap_3").val(),
			sp_cap_4 : $("#sp_cap_4").val(),
			sp_temp_des_1 : $("#sp_temp_des_1").val(),
			sp_temp_des_2 : $("#sp_temp_des_2").val(),
			sp_temp_des_3 : $("#sp_temp_des_3").val(),
			sp_temp_des_4 : $("#sp_temp_des_4").val(),
			sp_temp_opr_1 : $("#sp_temp_opr_1").val(),
			sp_temp_opr_2 : $("#sp_temp_opr_2").val(),
			sp_temp_opr_3 : $("#sp_temp_opr_3").val(),
			sp_temp_opr_4 : $("#sp_temp_opr_4").val(),
			sp_press_des_1 : $("#sp_press_des_1").val(),
			sp_press_des_2 : $("#sp_press_des_2").val(),
			sp_press_des_3 : $("#sp_press_des_3").val(),
			sp_press_des_4 : $("#sp_press_des_4").val(),
			sp_press_opr_1 : $("#sp_press_opr_1").val(),
			sp_press_opr_2 : $("#sp_press_opr_2").val(),
			sp_press_opr_3 : $("#sp_press_opr_3").val(),
			sp_press_opr_4 : $("#sp_press_opr_4").val(),
			sp_ins_thic_1 : $("#sp_ins_thic_1").val(),
			sp_ins_thic_2 : $("#sp_ins_thic_2").val(),
			sp_ins_thic_3 : $("#sp_ins_thic_3").val(),
			sp_ins_thic_4 : $("#sp_ins_thic_4").val(),
			sp_ref_spec_1 : $("#sp_ref_spec_1").val(),
			sp_ref_spec_2 : $("#sp_ref_spec_2").val(),
			sp_ref_spec_3 : $("#sp_ref_spec_3").val(),
			sp_ref_spec_4 : $("#sp_ref_spec_4").val(),
			sp_weight_1 : $("#sp_weight_1").val(),
			sp_weight_2 : $("#sp_weight_2").val(),
			sp_weight_3 : $("#sp_weight_3").val(),
			sp_weight_4 : $("#sp_weight_4").val()
		}, 
		async : false
	}).done(function(data) {
		if(data.result == "200"){
			MsgBox("Message", "설비 사양이 수정되었습니다.", MsgAlertBox_close);
			if(winName == "pop")	opener.search();
		}
	});
}

function getEquipData(){
	$.ajax({
		type: "GET", 
		url: "/getEquipData", 
		data: {
			type : "pop",
			teamname : $("#team").val(),
			linename : $("#process").val(),
			tagname : $("#tagName").val().replace(/(\s*)/g,"")
		}, 
		async : false
	}).done(function(res) {
//		console.log(res);
		if(res.length != 0){
			for(var i = 0; i < res.length; i++){
				$("#sp_desc_"+(i+1)).val(res[i].sp_desc);
				$("#sp_dimension_"+(i+1)).val(res[i].sp_dimension);
				$("#sp_material_"+(i+1)).val(res[i].sp_material);
				$("#sp_cap_"+(i+1)).val(res[i].sp_cap);
				$("#sp_temp_des_"+(i+1)).val(res[i].sp_temp_des);
				$("#sp_temp_opr_"+(i+1)).val(res[i].sp_temp_opr);
				$("#sp_press_des_"+(i+1)).val(res[i].sp_press_des);
				$("#sp_press_opr_"+(i+1)).val(res[i].sp_press_opr);
				$("#sp_ins_thic_"+(i+1)).val(res[i].sp_ins_thic);
				$("#sp_ref_spec_"+(i+1)).val(res[i].sp_ref_spec);
				$("#sp_weight_"+(i+1)).val(res[i].sp_weight);
			}
		}
		
	});
}

//우클릭일때 태그 이름으로 팀이랑 공정 검색
function getEquipInfo(){
	$.ajax({
		type: "GET", 
		url: "/getEquipInfo", 
		data: {
			teamname : user_team,
			tagname : $("#tagName").val().replace(/(\s*)/g,"") 
		}
	}).done(function(res) {
		if(res.teamname == undefined){
			MsgBox_nonFunc("Message", "해당 태그에 대한 설비 사양이 없습니다.");
		}else{
			//$("#btn_area").append("<button class='btn' onclick='updateEquipData()' style='margin-right: 10px'><img src='/images/button/b_save.png'/></button>");
			//$("#btn_area").append("<button class='btn' id='del' onclick='deleteEquipData()'><img src='/images/button/b_del.png'/></button>");
			$("#team").val(res.teamname);
			$("#process").val(res.linename);
			$("#EquipGrid").find("input").attr("readonly", true);
			$("input[type='text']").css("cursor", "default");
			$("#EquipGrid").find("th").css("cursor", "default");
		}
		
		//팀이랑 공정 값 있으면 data 검색해서 가져옴
		getEquipData();
	});
}

//삭제
function deleteEquipData(){
	MsgConfirmBox2("Message","설비 사양을 삭제하시겠습니까?",MsgConfirmBox_Delete);
}

function MsgConfirmBox_Delete(returnval){
	if(returnval){
		$.ajax({
			type: "GET", 
			url: "/deleteEquipData", 
			data: {
				teamname : $("#team").val(),
				linename : $("#process").val(),
				tagname : $("#tagName").val().replace(/(\s*)/g,"")
			}, 
			async : false
		}).done(function(data) {
			if(data.result == "200"){
				MsgBox("Message", "설비 사양이 삭제되었습니다.", MsgAlertBox_close);
				//설비사양 화면일때는 부모창 재검색해서 grid 새로고침
				if(winName == "pop") opener.search();
			}
		});
	}
}

function MsgAlertBox_close(returnval){
	window.close();
}

function MsgBox(txtHeader,txtContent, functionName){
	Sexy.alert('<h1>'+txtHeader+'</h1><p>'+txtContent+'</p>', {
		onComplete : function(returnvalue) {
			functionName(returnvalue);
		}
	});
}

function MsgBox_nonFunc(txtHeader,txtContent){
	Sexy.alert('<h1>'+txtHeader+'</h1><p>'+txtContent+'</p>');
}

function MsgConfirmBox2(txtHeader,txtContent , functionName){
	Sexy.confirm2('<h1>'+txtHeader+'</h1><p>'+txtContent+'</p>',{
		onComplete : function(returnvalue) {
			functionName(returnvalue);
		}
	});
}
