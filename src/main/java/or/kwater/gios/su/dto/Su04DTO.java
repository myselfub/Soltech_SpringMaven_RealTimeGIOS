package or.kwater.gios.su.dto;

import or.kwater.gios.web.common.dto.QueryBizDTO;

public class Su04DTO extends QueryBizDTO {
	private Integer no;
	private String usr_name;
	private String usr_emp_no;
	private String title;
	private String notice;
	private String content;
	private String add_file1;
	private String add_file2;
	private String add_file3;
	private String file_yn;
	private String ins_date;
	private String notice_date;
	private Integer views;

	public Integer getNo() {
		return no;
	}

	public void setNo(Integer no) {
		this.no = no;
	}

	public String getUsr_name() {
		return usr_name;
	}

	public void setUsr_name(String usr_name) {
		this.usr_name = usr_name;
	}

	public String getUsr_emp_no() {
		return usr_emp_no;
	}

	public void setUsr_emp_no(String usr_emp_no) {
		this.usr_emp_no = usr_emp_no;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getNotice() {
		return notice;
	}

	public void setNotice(String notice) {
		this.notice = notice;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getAdd_file1() {
		return add_file1;
	}

	public void setAdd_file1(String add_file1) {
		this.add_file1 = add_file1;
	}

	public String getAdd_file2() {
		return add_file2;
	}

	public void setAdd_file2(String add_file2) {
		this.add_file2 = add_file2;
	}

	public String getAdd_file3() {
		return add_file3;
	}

	public void setAdd_file3(String add_file3) {
		this.add_file3 = add_file3;
	}

	public String getFile_yn() {
		return file_yn;
	}

	public void setFile_yn(String file_yn) {
		this.file_yn = file_yn;
	}

	public String getIns_date() {
		return ins_date;
	}

	public void setIns_date(String ins_date) {
		this.ins_date = ins_date;
	}

	public String getNotice_date() {
		return notice_date;
	}

	public void setNotice_date(String notice_date) {
		this.notice_date = notice_date;
	}

	public Integer getViews() {
		return views;
	}

	public void setViews(Integer views) {
		this.views = views;
	}

	@Override
	public String toString() {
		return "Su04DTO [no=" + no + ", usr_name=" + usr_name + ", usr_emp_no=" + usr_emp_no + ", title=" + title
				+ ", notice=" + notice + ", content=" + content + ", add_file1=" + add_file1 + ", add_file2="
				+ add_file2 + ", add_file3=" + add_file3 + ", file_yn=" + file_yn + ", ins_date=" + ins_date
				+ ", notice_date=" + notice_date + ", views=" + views + "]";
	}
}