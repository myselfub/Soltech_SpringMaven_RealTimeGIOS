package or.kwater.gios.web.common.hdr.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import or.kwater.gios.web.common.hdr.mapper.TcpAccess;

@Service("hdrService")
public class HdrServiceImpl implements HdrService {
	@Value("${historian.host}")
	private String historianHost;
	@Value("${historian.port}")
	private int historianPort;

	@Override
	public String exec(String request) throws Exception {
		TcpAccess tcpAccess = new TcpAccess();
		int nRet = tcpAccess.connect(historianHost, historianPort);
		String res = "";

		if (nRet == 0) {
			res = tcpAccess.exec(request);
			tcpAccess.disconnect();
		} else {
			res = "{}";
		}

		return res;
	}
}