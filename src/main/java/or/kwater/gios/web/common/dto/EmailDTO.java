package or.kwater.gios.web.common.dto;

import org.springframework.web.util.HtmlUtils;

public class EmailDTO {
	private String menu_id;
	private String sender;
	private String receiver;
	private String title;
	private String contents;

	public String getReplaceHtmlCode(String... arr) {
		String result = "";
		if (arr != null) {
			for (String str : arr) {
				if (str != null) {
					str = str.replaceAll("&amp;", "&");
					str = HtmlUtils.htmlUnescape(str);
					result += str;
				}
			}
		}

		return result;
	}

	public String getMenu_id() {
		return menu_id;
	}

	public void setMenu_id(String menu_id) {
		this.menu_id = menu_id;
	}

	public String getSender() {
		return sender;
	}

	public void setSender(String sender) {
		this.sender = sender;
	}

	public String getReceiver() {
		return receiver;
	}

	public void setReceiver(String receiver) {
		this.receiver = receiver;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getContents() {
		return contents;
	}

	public void setContents(String contents) {
		this.contents = contents;
	}

	@Override
	public String toString() {
		return "EmailDTO [menu_id=" + menu_id + ", sender=" + sender + ", receiver=" + receiver + ", title=" + title
				+ ", contents=" + contents + "]";
	}
}