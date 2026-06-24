// BizTagManager.js

var TagManager = (function(){
	//var m_TagList = new Array();
	var m_AllTags = new Array();

	var m_TagValues = new Array();		// 태그의 현재 값 정보를 처리하기 위한 변수
	var m_TagTrend = new Array();		// 태그의 트렌드값을 관리하기 위한 변수
	var m_TagList = new Array();		// CHART 처리를 위한 태그 리스트
	var m_Refresh = new Array();		// 태그 값이 변경되었는지 검사
	var m_RequestQueue = new Array();	// History데이터 요청을 위한 큐
	var m_nElaspedTime = -31536000 * 2; //0;

	var addSeconds = function(time, nSec)
	{
		time.setSeconds(time.getSeconds() + nSec);
		return time;
	}

	var getBasetime = function()
	{
		var time = new Date();
		
		return addSeconds(time, m_nElaspedTime);
		return time;
	}

	var requestAllTag = function(req)
	{	
		return new Promise((resolve, reject) => 
		{
			var reqObj = new Object();
			reqObj.tagList = req.tagList;

			$.ajax (
			{
				type: 'POST',
				contentType: 'application/json; charset=utf-8',
				url: '/KHNP/PHD/getTagList',
				dataType: 'json',
				cache : false,
				success: function (obj) 
				{
					if(obj.length > 0)
					{
						m_AllTags = obj;
						req.onData(obj);
					}
					resolve();
				},
				error: function (request, status, error) 
				{
					console.log('code: '+request.status+"\n"+'message: '+request.responseText+"\n"+'error: '+error);
					reject();
				}
			});
		});
	}

	var requestTagsInfo = function(req)
	{
		return new Promise((resolve, reject) => 
		{
			var reqObj = new Object();
			reqObj.tagList = req.tagList;

			$.ajax (
			{
				type: 'POST',
				contentType: 'application/json; charset=utf-8',
				url: '/KHNP/PHD/getTag',
				// url: '/getTags',
				dataType: 'json',
				cache : false,
				data: JSON.stringify(reqObj),
				success: function (obj) 
				{
					if(obj.length > 0) req.onData(obj);
					resolve();
				},
				error: function (request, status, error) 
				{
					console.log('code: '+request.status+"\n"+'message: '+request.responseText+"\n"+'error: '+error);
					reject();
				}
			});
		});
	}

	var requestValues = function(req)
	{
		return new Promise((resolve, reject) => 
		{
			var reqObj = new Object();
			reqObj.tagList = new Array();
			reqObj.datetime = req.time.format("yyyy-MM-dd HH:mm:ss");

			for(var idx in req.tagList)
			{
				var tag = req.tagList[idx];
				reqObj.tagList.push(tag);
			}

			$.ajax (
			{
				type: 'POST',
				contentType: 'application/json; charset=utf-8',
				url: '/getValues',
				dataType: 'json',
				cache : false,
				data: JSON.stringify(reqObj),
				success: function (obj) 
				{
					req.onData(obj);
					resolve();
				},
				error: function (request, status, error) 
				{
					console.log('code: '+request.status+"\n"+'message: '+request.responseText+"\n"+'error: '+error);
					reject();
				}
			});
		});
	}

	var getValues = function(tagName)
	{
		var tag = null;
		if(tagName in m_TagValues)
		{
			tag = m_TagValues[tagName];
			tag.name = tagName;
		}
		else
		{
			if(tagName in m_TagList == false)
				m_TagList[tagName] = addSeconds(getBasetime(), -1);
		}
		return tag;
	}

	return {
			requestTagsInfo	: function(req) { return requestTagsInfo(req); },
			requestValues	: function(req) { return requestValues(req)},
			requestAllTag	: function(req) { return requestAllTag(req); },
			getBasetime		: function() { return getBasetime(); }
	}

	})();

	function StringToDate(strDate)
	{
		var strDateTime = strDate.replace(/-|:/g, " ");
		var p = strDateTime.split(" ");
		var dateTime = new Date(Number(p[0]), Number(p[1]) - 1, Number(p[2]), Number(p[3]), Number(p[4]), Number(p[5]));
		
		return dateTime;
	}

	function isNumber(s) 
	{
		s += ''; 
		s = s.replace(/^\s*|\s*$/g, ''); 
		if (s == '' || isNaN(s)) return false;
		return true;
	}
	