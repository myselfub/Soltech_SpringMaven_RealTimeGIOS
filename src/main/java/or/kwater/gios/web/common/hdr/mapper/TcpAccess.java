package or.kwater.gios.web.common.hdr.mapper;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class TcpAccess {
	private Socket m_socket = null;
	private final int diffTime = -1 * 9 * 60 * 60 * 1000;

	public TcpAccess() {
	}

	public int connect(String ip, int port) {
		int nRet = -1;

		if (m_socket == null) {
			try {
				m_socket = new Socket(ip, port);
				m_socket.setSoTimeout(30 * 1000);
				nRet = 0;
			} catch (IOException ex) {
				nRet = -1;
				System.err.println("Connection fail: IOException");
			}
		}

		return nRet;
	}

	public int disconnect() {
		int nRet = -1;

		if (m_socket != null) {
			try {
				m_socket.close();
				m_socket = null;
				nRet = 0;
			} catch (IOException ex) {
				System.err.println("Disconnection fail: IOException");
			}
		}

		return nRet;
	}

	@SuppressWarnings("unchecked")
	public String exec(String request) {
		JSONParser jp1 = new JSONParser();
		try {
			Object obj = jp1.parse(request);
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			if (obj instanceof JSONArray) {
				JSONArray jsonArr = (JSONArray) obj;
				for (Object obj1 : jsonArr) {
					JSONObject jsonObj = (JSONObject) obj1;
					if ("fetchValues".equals(jsonObj.get("cmd").toString())) {
						JSONObject jsonObjParam = (JSONObject) jsonObj.get("param");

						String startTimeS = (String) jsonObjParam.get("start");
						Date startTime = sdf.parse(startTimeS);
						startTime.setTime(startTime.getTime() + diffTime);
						jsonObjParam.put("start", sdf.format(startTime));

						String endTimeS = (String) jsonObjParam.get("end");
						Date endTime = sdf.parse(endTimeS);
						endTime.setTime(endTime.getTime() + diffTime);
						jsonObjParam.put("end", sdf.format(endTime));
						jsonObj.put("param", jsonObjParam);
						request = jsonObj.toJSONString();
					}
				}
			} else {
				JSONObject jsonObj = (JSONObject) obj;
				if ("fetchValues".equals(jsonObj.get("cmd").toString())) {
					JSONObject jsonObjParam = (JSONObject) jsonObj.get("param");

					String startTimeS = (String) jsonObjParam.get("start");
					Date startTime = sdf.parse(startTimeS);
					startTime.setTime(startTime.getTime() + diffTime);
					jsonObjParam.put("start", sdf.format(startTime));

					String endTimeS = (String) jsonObjParam.get("end");
					Date endTime = sdf.parse(endTimeS);
					endTime.setTime(endTime.getTime() + diffTime);
					jsonObjParam.put("end", sdf.format(endTime));
					jsonObj.put("param", jsonObjParam);
					request = jsonObj.toJSONString();
				}
			}
		} catch (ParseException pe) {
			System.err.println("ParseException");
		} catch (java.text.ParseException e) {
			System.err.println("Date ParseException");
		}

		StringBuffer sb = new StringBuffer();
		OutputStream output = null;
		InputStream input = null;

		if (m_socket != null && m_socket.isConnected() == true) {
			try {
				output = m_socket.getOutputStream();
				byte[] req = request.getBytes();
				output.write(req);

				input = m_socket.getInputStream();

				while (true) {
					byte[] res = new byte[10 * 1024 * 1024];
					int nBytes = input.read(res);

					if (nBytes == -1) {
						break;
					}
					String strBuff = new String(res);
					strBuff = strBuff.substring(0, nBytes);
					sb.append(strBuff);
				}
				JSONParser jp = new JSONParser();

				try {
					@SuppressWarnings("unused")
					JSONObject jb = (JSONObject) jp.parse(sb.toString());
				} catch (ParseException e) {
					System.err.println("ParseException Occured");
				}
			} catch (IOException ex) {
				System.err.println(this.getClass().getName() + " : IOException Occured");
				disconnect();
			} finally {
				try {
					if (input != null) {
						input.close();
					}
					if (output != null) {
						output.close();
					}
				} catch (IOException e) {
					System.err.println("TcpAccess close Exception");
				}
			}
		}
		return sb.toString();
	}
}