<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html; charset=utf-8" language="java" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" lang="ko" xml:lang="ko">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<meta http-equiv="X-UA-Compatible" content="ie=edge" />
<title></title>
<link href="${pageContext.request.contextPath}/favicon.ico_" rel="icon" type="image/x-icon" />
<style>
.icon {
	height: 72px;
	margin: 0 0 40px;
	width: 72px;
}
</style>
</head>
<body style="font-family: 'Segoe UI',Arial,'Malgun Gothic',Gulim,sans-serif;font-size: 75%;">
<!-- 
<div id="main-frame-error" class="interstitial-wrapper" jstcache="0" style="box-sizing: border-box;font-size: 1em;line-height: 1.6em;margin: 14vh auto 0;max-width: 600px;width: 100%;">
	<div id="main-content" jstcache="0">
		<div class="icon icon-generic" jseval="updateIconClass(this.classList, iconClass)" alt="" jstcache="1" style="content: -webkit-image-set( url(data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAEgAAABIAQMAAABvIyEEAAAABlBMVEUAAABTU1OoaSf/AAAAAXRSTlMAQObYZgAAAENJREFUeF7tzbEJACEQRNGBLeAasBCza2lLEGx0CxFGG9hBMDDxRy/72O9FMnIFapGylsu1fgoBdkXfUHLrQgdfrlJN1BdYBjQQm3UAAAAASUVORK5CYII=) 1x, url(data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAJAAAACQAQMAAADdiHD7AAAABlBMVEUAAABTU1OoaSf/AAAAAXRSTlMAQObYZgAAAFJJREFUeF7t0cENgDAMQ9FwYgxG6WjpaIzCCAxQxVggFuDiCvlLOeRdHR9yzjncHVoq3npu+wQUrUuJHylSTmBaespJyJQoObUeyxDQb3bEm5Au81c0pSCD8HYAAAAASUVORK5CYII=) 2x);"></div>
		<div id="main-message" jstcache="0">
			<h1 jstcache="0" style="color: var(--heading-color);font-size: 1.6em;font-weight: normal;line-height: 1.25em;margin-bottom: 16px;">
				<span jsselect="heading" jsvalues=".innerHTML:msg" jstcache="10">사이트에 연결할 수 없음</span>
				<a id="error-information-button" class="hidden" onclick="toggleErrorInformationPopup();" jstcache="0"></a>
			</h1>
			<p jsselect="summary" jsvalues=".innerHTML:msg" jstcache="2">서버 IP 주소를 찾을 수 없습니다.</p>
			<!--The suggestion list and error code are normally presented inline,
				in which case error-information-popup-* divs have no effect. When
				error-information-popup-container has the use-popup-container class, this
				information is provided in a popup instead. ->
			<div id="error-information-popup-container" jstcache="0">
				<div id="error-information-popup" jstcache="0">
					<div id="error-information-popup-box" jstcache="0">
						<div id="error-information-popup-content" jstcache="0">
							<div id="suggestions-list" style="" jsdisplay="(suggestionsSummaryList &amp;&amp; suggestionsSummaryList.length)" jstcache="17">
								<p jsvalues=".innerHTML:suggestionsSummaryListHeader" jstcache="19">다음 방법을 시도해 보세요.</p>
								<ul jsvalues=".className:suggestionsSummaryList.length == 1 ? 'single-suggestion' : ''" jstcache="20" class="">
									<li jsselect="suggestionsSummaryList" jsvalues=".innerHTML:summary" jstcache="22" jsinstance="0">연결 확인</li><li jsselect="suggestionsSummaryList" jsvalues=".innerHTML:summary" jstcache="22" jsinstance="1"><a href="#buttons" onclick="toggleHelpBox()" jstcache="0">프록시, 방화벽, DNS 설정 확인</a></li><li jsselect="suggestionsSummaryList" jsvalues=".innerHTML:summary" jstcache="22" jsinstance="*2"><a href="javascript:diagnoseErrors()" id="diagnose-link" jstcache="0">Windows 네트워크 진단 프로그램 실행</a></li>
								</ul>
							</div>
							<div class="error-code" jscontent="errorCode" jstcache="18" style="display: block;font-size: .8em;">ERR_NAME_NOT_RESOLVED</div>
								<p id="error-information-popup-close" jstcache="0">
									<a class="link-button" jscontent="closeDescriptionPopup" onclick="toggleErrorInformationPopup();" jstcache="21">null</a>
								</p>
							</div>
						</div>
					</div>
				</div>
				<div id="diagnose-frame" class="hidden" jstcache="0"></div>
				<div id="download-links-wrapper" class="hidden" jstcache="0">
					<div id="download-link-wrapper" jstcache="0">
						<a id="download-link" class="link-button" onclick="downloadButtonClick()" jsselect="downloadButton" jscontent="msg" jsvalues=".disabledText:disabledMsg" jstcache="7" style="display: none;">
						</a>
					</div>
					<div id="download-link-clicked-wrapper" class="hidden" jstcache="0">
						<div id="download-link-clicked" class="link-button" jsselect="downloadButton" jscontent="disabledMsg" jstcache="12" style="display: none;">
						</div>
					</div>
				</div>
				<div id="save-page-for-later-button" class="hidden" jstcache="0">
					<a class="link-button" onclick="savePageLaterClick()" jsselect="savePageLater" jscontent="savePageMsg" jstcache="11" style="display: none;">
					</a>
				</div>
				<div id="cancel-save-page-button" class="hidden" onclick="cancelSavePageClick()" jsselect="savePageLater" jsvalues=".innerHTML:cancelMsg" jstcache="5" style="display: none;">
				</div>
				<div id="offline-content-list" class="list-hidden" hidden="" jstcache="0">
					<div id="offline-content-list-visibility-card" onclick="toggleOfflineContentListVisibility(true)" jstcache="0">
						<div id="offline-content-list-title" jsselect="offlineContentList" jscontent="title" jstcache="13" style="display: none;">
						</div>
					<div jstcache="0">
						<div id="offline-content-list-show-text" jsselect="offlineContentList" jscontent="showText" jstcache="15" style="display: none;">
						</div>
						<div id="offline-content-list-hide-text" jsselect="offlineContentList" jscontent="hideText" jstcache="16" style="display: none;">
						</div>
					</div>
				</div>
				<div id="offline-content-suggestions" jstcache="0"></div>
				<div id="offline-content-list-action" jstcache="0">
					<a class="link-button" onclick="launchDownloadsPage()" jsselect="offlineContentList" jscontent="actionText" jstcache="14" style="display: none;">
					</a>
				</div>
			</div>
		</div>
	</div>
	<div id="buttons" class="nav-wrapper suggested-left" jstcache="0">
		<div id="control-buttons" jstcache="0">
			<button id="reload-button" class="blue-button text-button" onclick="reloadButtonClick(this.url);" jsselect="reloadButton" jsvalues=".url:reloadUrl" jscontent="msg" jstcache="6">새로고침</button>
			<button id="download-button" class="blue-button text-button" onclick="downloadButtonClick()" jsselect="downloadButton" jscontent="msg" jsvalues=".disabledText:disabledMsg" jstcache="7" style="display: none;"></button>
		</div>
		<button id="details-button" class="secondary-button text-button small-link" onclick="detailsButtonClick(); toggleHelpBox()" jscontent="details" jsdisplay="(suggestionsDetails &amp;&amp; suggestionsDetails.length > 0) || diagnose" jsvalues=".detailsText:details; .hideDetailsText:hideDetails;" jstcache="3" style="">세부정보</button>
	</div>
	<div id="details" class="hidden" jstcache="0">
		<div class="suggestions" jsselect="suggestionsDetails" jstcache="4" jsinstance="0" style="">
			<div class="suggestion-header" jsvalues=".innerHTML:header" jstcache="8">인터넷 연결을 확인하세요.</div>
			<div class="suggestion-body" jsvalues=".innerHTML:body" jstcache="9">케이블을 확인하고 사용 중인 라우터, 모뎀 또는 기타 네트워크 기기를
				재부팅하시기 바랍니다.
			</div>
		</div>
		<div class="suggestions" jsselect="suggestionsDetails" jstcache="4" jsinstance="1" style="">
			<div class="suggestion-header" jsvalues=".innerHTML:header" jstcache="8">DNS 설정 확인</div>
			<div class="suggestion-body" jsvalues=".innerHTML:body" jstcache="9">잘 모르는 경우 네트워크 관리자에게 문의하시기 바랍니다.</div>
		</div>
		<div class="suggestions" jsselect="suggestionsDetails" jstcache="4" jsinstance="2" style="">
			<div class="suggestion-header" jsvalues=".innerHTML:header" jstcache="8">네트워크 예측을 사용 중지해 보세요.</div>
			<div class="suggestion-body" jsvalues=".innerHTML:body" jstcache="9">Chrome 메뉴 &gt;
				<span jscontent="settingsTitle" jstcache="24">설정</span>
				&gt;
				<span jscontent="advancedTitle" jstcache="25">고급 설정 표시</span>
				(으)로 이동하고 '<span jscontent="noNetworkPredictionTitle" jstcache="26">빠른 페이지 로드를 위해 예상 검색어 서비스 사용</span>'을(를) 선택 취소합니다.
				그래도 문제가 해결되지 않으면 이 옵션을 다시 선택하여
				성능을 개선해 보시기 바랍니다.
			</div>
		</div>
		<div class="suggestions" jsselect="suggestionsDetails" jstcache="4" jsinstance="3" style="">
			<div class="suggestion-header" jsvalues=".innerHTML:header" jstcache="8">Chrome이 방화벽이나 백신 프로그램이 설정된
				네트워크에 액세스할 수 있도록 허용합니다.
			</div>
			<div class="suggestion-body" jsvalues=".innerHTML:body" jstcache="9">이미 네트워크 액세스가 허용된 프로그램으로 되어 있는 경우
				목록에서 삭제한 뒤 다시 추가합니다.
			</div>
		</div>
		<div class="suggestions" jsselect="suggestionsDetails" jstcache="4" jsinstance="*4" style="">
			<div class="suggestion-header" jsvalues=".innerHTML:header" jstcache="8">프록시 서버를 사용하는 경우</div>
			<div class="suggestion-body" jsvalues=".innerHTML:body" jstcache="9">프록시 설정을 확인하거나 네트워크 관리자에게 문의하여
				프록시 서버가 작동하는지 확인하세요. 프록시 서버를 사용하지 않으려면
				다음 단계를 따르세요.
				Chrome 메뉴 &gt;
				<span jscontent="settingsTitle" jstcache="24">설정</span>
				&gt;
				<span jscontent="advancedTitle" jstcache="25">고급 설정 표시</span>
				&gt;
				<span jscontent="proxyTitle" jstcache="27">프록시 설정 변경…</span>
				&gt;
				LAN 설정으로 이동하여
				'사용자 LAN에 프록시 서버 사용'을 선택 취소합니다.
			</div>
		</div>
	</div>
</div>
-->
</body>
</html>