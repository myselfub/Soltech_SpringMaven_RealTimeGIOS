package or.kwater.gios.su.su03.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import egovframework.rte.fdl.property.EgovPropertyService;
import or.kwater.gios.su.dto.Su00DTO;
import or.kwater.gios.su.dto.Su03DTO;
import or.kwater.gios.su.su03.mapper.Su03Mapper;
import or.kwater.gios.web.common.dto.EmailDTO;
import or.kwater.gios.web.utils.CommonUtil;
import or.kwater.gios.web.utils.mapper.EmailMapper;

@Service("su03Service")
public class Su03ServiceImpl extends EgovAbstractServiceImpl implements Su03Service {
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;
	@Resource(name = "su03Mapper")
	private Su03Mapper su03Mapper;
	@Resource(name = "emailMapper")
	private EmailMapper emailMapper;

	public List<Su00DTO> selectSu00CdList(Su00DTO su00dto) throws SQLException {
		return su03Mapper.selectSu00CdList(su00dto);
	}

	@Override
	public List<Su03DTO> selectSu030000List(Su03DTO su03dto) throws SQLException {
		return su03Mapper.selectSu030000List(su03dto);
	}

	@Override
	public List<Su03DTO> selectSu03FaqUsrInfo(Su03DTO su03DTO) throws SQLException {
		return su03Mapper.selectSu03FaqUsrInfo(su03DTO);
	}

	@Override
	public Map<String, Object> selectSu030001Detail(Su03DTO su03dto) throws SQLException {
		Map<String, Object> result = su03Mapper.selectSu030001Detail(su03dto);
		String FAQ_CONT = "";
		String RSLT_CONT = "";

		if (result.get("FAQ_CONT1") != null) {
			for (int i = 1; i <= 10; i++) {
				if (result.get("FAQ_CONT" + Integer.toString(i)) == null) {
					FAQ_CONT += "";
				} else {
					FAQ_CONT += result.get("FAQ_CONT" + Integer.toString(i));
				}
			}
		}

		if (result.get("RSLT_CONT1") != null) {
			for (int i = 1; i <= 10; i++) {
				if (result.get("RSLT_CONT" + Integer.toString(i)) == null) {
					RSLT_CONT += "";
				} else {
					RSLT_CONT += result.get("RSLT_CONT" + Integer.toString(i));
				}
			}
		}
		result.replace("FAQ_CNTS", FAQ_CONT);
		result.replace("RSLT_CNTS", RSLT_CONT);
		return result;
	}

	@Override
	public int insertSu030001Faq(Su03DTO su03dto) throws SQLException {
		int result = 0;
		int faqId = (int) (su03Mapper.selectFaqId());
		su03dto.setFaq_id(String.valueOf(faqId));
		su03dto.setWrk_fnl_gbn_cd("01");
		//su03dto.setWrk_fnl_gbn_cd("00");

		if (!"".equals(StringUtils.defaultString(su03dto.getDefault_code_nm(), ""))) {
			su03Mapper.insertFaqComCode(su03dto);
		}

		// 오아시스 Email 발송 내용 추가 // 추후 오류나는지 확인 
		String contents = CommonUtil.ckEditorTextRemoveHtmlTag(su03dto.getfaq_cont1());
		contents = CommonUtil.ckEditorTextRemoveN(contents);

		if (contents.getBytes().length > 700) {
			contents = contents.substring(0, 300);
		}

		EmailDTO emailDto = new EmailDTO();
		emailDto.setMenu_id(propertiesService.getString("su03MenuID"));
		emailDto.setSender(su03dto.getIns_id());
		emailDto.setReceiver("");
		emailDto.setTitle(propertiesService.getString("su03EmailTitle"));
		emailDto.setContents("(제목) " + su03dto.getFaq_nm() + "</br>(요청 내용) " + contents);

		result += su03Mapper.insertSu030001Faq(su03dto);
		result += su03Mapper.insertFaqStatHistory(su03dto);
		result += su03Mapper.insertFaqAlarm(su03dto);
		result += su03Mapper.insertFaqSmsToManager(su03dto);
		result += emailMapper.insertEmail(emailDto);

		return result;
	}

	@Override
	public int deleteSu030001Faq(Su03DTO su03dto) throws SQLException {
		int result = 0;
		result += su03Mapper.deleteFaqStatHistory(su03dto);
		result += su03Mapper.deleteFaqAlarm(su03dto);
		result += su03Mapper.deleteSu030001Faq(su03dto);

		return result;
	}

	@Override
	public int updateSu030001State(HttpSession session, Su03DTO su03dto) throws SQLException {
		int result = 0;
		result += su03Mapper.insertFaqStatHistory(su03dto);
		result += su03Mapper.updateSu030001FaqState(su03dto);

		/*
		if ("02".equals(su03dto.getWrk_fnl_gbn_cd())) {
			// 완료예정일 업데이트
			result += su03Mapper.updateSu030001FaqDt(su03dto);
		}
		*/

		//if (su03dto.getWrk_fnl_gbn_cd() != "02") {
		if (!"02".equals(su03dto.getWrk_fnl_gbn_cd()) && !"03".equals(su03dto.getWrk_fnl_gbn_cd())) {
			//SMS 문자 메시지 전송
			result += su03Mapper.insertFaqSmsToReqUser(su03dto);
		}

		//완료 Email 발송
		if ("03".equals(su03dto.getWrk_fnl_gbn_cd())) {
			//완료한 사용자가 요청자가 아니라면  Email 날림. 
			String usr_id = (String) session.getAttribute("usr_id");
			if (!su03dto.getFaq_usr_id().equals(usr_id)) {
				EmailDTO emailDto = new EmailDTO();
				emailDto.setMenu_id(propertiesService.getString("su0301MenuID"));
				emailDto.setSender("");
				//emailDto.setReceiver(su03dto.getFaq_usr_id());
				emailDto.setReceiver(su03dto.getFaq_usr_no());
				emailDto.setTitle("기술지원 요청 [완료] 되었습니다.");

				if (su03dto.getFaq_nm() != null && su03dto.getFaq_nm().length() >= 40) {
					su03dto.setFaq_nm(su03dto.getFaq_nm().substring(0, 40) + "(...)");
				}

				// 오아시스 Email 발송 내용 추가 // 추후 오류나는지 확인 
				String contents = CommonUtil.ckEditorTextRemoveHtmlTag(su03dto.getRslt_cont1());
				contents = CommonUtil.ckEditorTextRemoveN(contents);

				if (contents.getBytes().length > 700) {
					contents = contents.substring(0, 300);
				}

//				emailDto.setContents(emailDto.getReplaceHtmlCode(propertiesService.getString("su0301EmailPrefix"),
//						su03dto.getFaq_nm() +  "' [완료] 되었습니다. RealtimeGIOS 에서 내용을 확인해 주십시요."));
				emailDto.setContents("(제목) " + su03dto.getFaq_nm() +  "' [완료] 되었습니다.<br>(처리 결과) " + contents);

				//SMS, Email 발송
				result += emailMapper.insertCompleteEmail(emailDto);
				result += su03Mapper.insertFaqSmsToReqUser(su03dto);
			}
		}

		return result;
	}

	@Override
	public int updateSu030001Faq(Su03DTO su03dto) throws SQLException {
		int result = 0;
		if (!"".equals(StringUtils.defaultString(su03dto.getDefault_code_nm(), ""))) {
			su03Mapper.insertFaqComCode(su03dto);
		}
		result += su03Mapper.updateSu030001FaqState(su03dto);
		result += su03Mapper.updateSu030001Faq(su03dto);
		return result;
	}

	@Override
	public int insertSu030001FaqConfirm(Su03DTO su03dto) throws SQLException {
		int result = 0;

		if (su03dto.getFaq_nm() != null && su03dto.getFaq_nm().length() >= 40) {
			su03dto.setFaq_nm(su03dto.getFaq_nm().substring(0, 40) + "(...)");
		}

		// 오아시스 Email 발송 내용 추가 // 추후 오류나는지 확인 
		String contents = CommonUtil.ckEditorTextRemoveHtmlTag(su03dto.getRslt_cont1());
		contents = CommonUtil.ckEditorTextRemoveN(contents);

		if (contents.getBytes().length > 700) {
			contents = contents.substring(0, 300);
		}

		//관리자들에게 완료 요청 메시지
		EmailDTO emailDto = new EmailDTO();
		// 2024.09.01 관리자 완료 메시지 해제
		//emailDto.setMenu_id(propertiesService.getString("su0301MenuID"));
		//emailDto.setSender(su03dto.getUsr_id());
		//emailDto.setReceiver("");
		//emailDto.setTitle(propertiesService.getString("su0301EmailTitle"));
//		emailDto.setContents(emailDto.getReplaceHtmlCode(propertiesService.getString("su0301EmailPrefix"),
//				su03dto.getFaq_nm(), propertiesService.getString("su0301EmailSuffix")));
		//emailDto.setContents(emailDto.getReplaceHtmlCode(propertiesService.getString("su0301EmailPrefix"),
		//	su03dto.getFaq_nm(), propertiesService.getString("su0301EmailSuffix")) + "<br><br>(처리 결과) " + contents
		//);

		//result += emailMapper.insertEmail(emailDto);

		//요청자에게 완료 요청 메시지
		emailDto.setMenu_id("SU030002");
		emailDto.setSender(su03dto.getUsr_id());
		//emailDto.setReceiver(su03dto.getFaq_usr_id());
		emailDto.setReceiver(su03dto.getFaq_usr_no());
		//emailDto.setTitle("기술지원 요청 [완료 요청 처리] 되었습니다.");
		//emailDto.setContents(emailDto.getReplaceHtmlCode(propertiesService.getString("su0301EmailPrefix"),
		//		su03dto.getFaq_nm() +  "' [완료 요청 처리] 되었습니다. RealtimeGIOS 에서 내용을 확인해 주시고, [완료 처리] 요청 드립니다."));
		emailDto.setTitle(propertiesService.getString("su0301EmailTitle"));
		emailDto.setContents(emailDto.getReplaceHtmlCode(propertiesService.getString("su0301EmailPrefix"),
			su03dto.getFaq_nm(), propertiesService.getString("su0301EmailSuffix")) + "<br><br>(처리 결과) " + contents
		);

		result += emailMapper.insertCompleteEmail(emailDto);

		return result;
	}

	@Override
	public int updateSu030001FaqFile(Su03DTO su03dto) throws SQLException {
		return su03Mapper.updateSu030001FaqFile(su03dto);
	}
}