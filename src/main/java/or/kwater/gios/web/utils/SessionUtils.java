package or.kwater.gios.web.utils;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSession;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

import org.springframework.web.context.ContextLoader;
import org.springframework.web.context.WebApplicationContext;

@WebListener
public class SessionUtils implements HttpSessionListener {

	@Override
	public void sessionCreated(HttpSessionEvent se) {
	}

	@Override
	public void sessionDestroyed(HttpSessionEvent se) {
		WebApplicationContext context = ContextLoader.getCurrentWebApplicationContext();
		LogAop logAop = (LogAop) context.getBean("logAop");
		HttpSession session = se.getSession();
		String usr_id = (String) session.getAttribute("usr_id");
		if (usr_id != null && !"".equals(usr_id)) {
			long diff = (System.currentTimeMillis() - session.getLastAccessedTime());
			long notWorkSessionTime = diff / 1000L;
			long sessionInterval = Long.valueOf(session.getMaxInactiveInterval());
			if (notWorkSessionTime >= sessionInterval) {
				try {
					Map<String, Object> param = new HashMap<String, Object>();
					param.put("point", this.getClass().getSimpleName() + ".sessionDestroyed");
					param.put("usr_id", usr_id);
					param.put("session_time", session.getCreationTime());
					param.put("session_id", session.getId());
					param.put("usr_device", session.getAttribute("usr_device"));
					param.put("usr_ip", session.getAttribute("usr_ip"));
					param.put("usr_agent", session.getAttribute("usr_agent"));
					param.put("uri", "/logout");
					param.put("http_method", "GET");
					param.put("request_data", "");
					logAop.insertLog(null, param);
				} catch (Exception e) {
					System.err.println(this.getClass().getName() + " : Log Insert Exception");
				}
				session.invalidate();
			}
		}
	}
}