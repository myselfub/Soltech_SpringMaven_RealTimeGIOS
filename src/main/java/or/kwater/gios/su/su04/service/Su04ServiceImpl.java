package or.kwater.gios.su.su04.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import egovframework.rte.fdl.property.EgovPropertyService;
import or.kwater.gios.su.dto.Su04DTO;
import or.kwater.gios.su.su04.mapper.Su04Mapper;
import or.kwater.gios.web.common.dto.EmailDTO;
import or.kwater.gios.web.utils.mapper.EmailMapper;

@Service("su04Service")
public class Su04ServiceImpl extends EgovAbstractServiceImpl implements Su04Service {
	@Resource(name = "su04Mapper")
	private Su04Mapper su04Mapper;
	@Resource(name = "emailMapper")
	private EmailMapper emailMapper;
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	@Override
	public List<Su04DTO> selectSu04List(Su04DTO su04DTO) throws Exception {
		su04DTO.setRowPerPage(propertiesService.getInt("rowPerPage25"));
		su04DTO.setPagePerPage(propertiesService.getInt("pagePerPage"));

		return su04Mapper.selectSu04List(su04DTO);
	}

	@Override
	public Su04DTO selectSu04(Su04DTO su04DTO) throws SQLException {
		return su04Mapper.selectSu04(su04DTO);
	}

	@Override
	public int insertSu04(Su04DTO su04DTO) throws Exception {
		int result = 0;
		result = su04Mapper.insertSu04(su04DTO);
		EmailDTO emailDTO = new EmailDTO();
		emailDTO.setMenu_id(propertiesService.getString("su04MenuID"));
		emailDTO.setSender(su04DTO.getUsr_emp_no());
		emailDTO.setReceiver("");
		emailDTO.setTitle(propertiesService.getString("su04EmailTitle"));
		emailDTO.setContents(emailDTO.getReplaceHtmlCode(propertiesService.getString("su04EmailPrefix"),
				su04DTO.getTitle(), propertiesService.getString("su04EmailSuffix")));
		emailMapper.insertEmail(emailDTO);

		return result;
	}

	@Override
	public int updateViewsSu04(Su04DTO su04DTO) throws SQLException {
		return su04Mapper.updateViewsSu04(su04DTO);
	}

	@Override
	public int updateSu04(Su04DTO su04DTO) throws SQLException {
		return su04Mapper.updateSu04(su04DTO);
	}

	@Override
	public int deleteSu04(Su04DTO su04DTO) throws SQLException {
		return su04Mapper.deleteSu04(su04DTO);
	}

	@Override
	public List<Su04DTO> selectSuCount(Su04DTO su04DTO) throws Exception {
		su04DTO.setRowPerPage(propertiesService.getInt("rowPerPage25"));
		su04DTO.setPagePerPage(propertiesService.getInt("pagePerPage"));

		return su04Mapper.selectSuCount(su04DTO);
	}
}