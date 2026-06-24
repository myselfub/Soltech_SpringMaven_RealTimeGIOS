package or.kwater.gios.as.as01.service;

import java.nio.charset.Charset;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriUtils;

import com.fasterxml.jackson.databind.ObjectMapper;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import egovframework.rte.fdl.property.EgovPropertyService;
import or.kwater.gios.as.as01.mapper.As01Mapper;
import or.kwater.gios.su.dto.Su02DTO;

@Service("as01Service")
public class As01ServiceImpl extends EgovAbstractServiceImpl implements As01Service {
	@Resource(name = "propertiesService")
	private EgovPropertyService propertiesService;

	@Resource(name = "as01Mapper")
	private As01Mapper as01Mapper;

	@Override
	public List<Su02DTO> selectWLPDataList(Su02DTO su02dto) throws SQLException {
		return as01Mapper.selectWLPDataList(su02dto);
	}

	/***
	 * WLP RestAPI GET 호출
	 */
	@SuppressWarnings("unchecked")
	@Override
	public Map<String, Object> callWlpApiGet(Map<String, String> params) throws Exception {
		SimpleClientHttpRequestFactory simpleClientHttpRequestFactory = new SimpleClientHttpRequestFactory();
		simpleClientHttpRequestFactory.setConnectTimeout(20000);
		simpleClientHttpRequestFactory.setReadTimeout(20000);
		RestTemplate restTemplate = new RestTemplate(simpleClientHttpRequestFactory);
		ObjectMapper objectMapper = new ObjectMapper();

		String destinationUrl = propertiesService.getString("as01WlpApiUrlRoot");
		String urlPath = params.get("url");
		if (!ObjectUtils.isEmpty(urlPath)) {
			destinationUrl = destinationUrl + "/" + urlPath;
		}
		params.remove("url");

		if (!ObjectUtils.isEmpty(params)) {
			String urlParam = "";
			for (String key : params.keySet()) {
				urlParam += (key + "=" + UriUtils.encode(params.get(key), "UTF-8"));
			}
			destinationUrl += ("?" + urlParam);
		}

		ResponseEntity<String> response = restTemplate.getForEntity(destinationUrl, null, String.class);

		if (response.getStatusCode().is2xxSuccessful()) {
			String resultStr = response.getBody();
			Map<String, Object> resultMap = objectMapper.readValue(resultStr, Map.class);

			return resultMap;
		} else {
			throw new HttpClientErrorException(response.getStatusCode(),
					"EAI RestAPI Failed: " + response.getStatusCode());
		}
	}

	/***
	 * WLP RestAPI POST 호출
	 */
	@SuppressWarnings("unchecked")
	@Override
	public Map<String, Object> callWlpApiPost(Map<String, Object> bodys) throws Exception {
		SimpleClientHttpRequestFactory simpleClientHttpRequestFactory = new SimpleClientHttpRequestFactory();
		simpleClientHttpRequestFactory.setConnectTimeout(20000);
		simpleClientHttpRequestFactory.setReadTimeout(20000);
		RestTemplate restTemplate = new RestTemplate(simpleClientHttpRequestFactory);
		ObjectMapper objectMapper = new ObjectMapper();

		String destinationUrl = propertiesService.getString("as01WlpApiUrlRoot");
		String urlPath = (String) bodys.get("url");
		if (!ObjectUtils.isEmpty(urlPath)) {
			destinationUrl = destinationUrl + "/" + urlPath;
		}
		bodys.remove("url");

		HttpHeaders httpHeaders = new HttpHeaders();
		Object headers = bodys.getOrDefault("headers", null);
		if (!ObjectUtils.isEmpty(headers)) {
			if (headers instanceof Map) {
				Map<String, Object> headerMap = (Map<String, Object>) headers;
				headerMap.keySet().forEach(key -> {
					if (headerMap.get(key) instanceof String)
						httpHeaders.set(key, (String) headerMap.get(key));
				});
			}
		}
		bodys.remove("headers");
		if (httpHeaders.getContentType() == null) {
			httpHeaders.setContentType(new MediaType("application", "json", Charset.forName("UTF-8")));
		}
		String data = objectMapper.writeValueAsString(bodys);
		HttpEntity<String> entity = new HttpEntity<String>(data, httpHeaders);

		ResponseEntity<String> response = restTemplate.postForEntity(destinationUrl, entity, String.class);

		if (response.getStatusCode().is2xxSuccessful()) {
			String resultStr = response.getBody();
			Map<String, Object> resultMap = objectMapper.readValue(resultStr, Map.class);

			return resultMap;
		} else {
			throw new HttpClientErrorException(response.getStatusCode(),
					"WLP RestAPI Failed: " + response.getStatusCode());
		}
	}

}