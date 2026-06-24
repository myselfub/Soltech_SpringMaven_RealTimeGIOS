package or.kwater.gios.gr.gr09.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import or.kwater.gios.gr.dto.Gr09DTO;

public interface Gr09Service {
	public List<Gr09DTO> selectGr090000WorkReqList(Gr09DTO gr09dto) throws SQLException;

	public Gr09DTO selectGr090001WorkReqWorkNo(Gr09DTO gr09dto) throws SQLException;

	public Map<String, Object> selectGr090002WorkReqDetail(Gr09DTO gr09dto) throws SQLException;

	public int insertGr090001WorkReq(Gr09DTO gr09dto) throws SQLException;

	public int updateGr090002WorkReq(Gr09DTO gr09dto) throws SQLException;

	public int deleteGr090002WorkReq(Gr09DTO gr09dto) throws SQLException;
}