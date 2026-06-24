package or.kwater.gios.web.common.dto;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PaymentDTO {
	private String lvl;
	private String dept_id;
	private String dept_name;
	private String seq;
	private String prelvl;

	private String usr_id;
	private String usr_nm;
	private String emp_no;

	private String payment_key;
	private String payment_type;
	private String payment_sender;
	private String payment_receiver;
	private String payment_seq;
	private String payment_status;
	private String payment_target_date;
	private String payment_date;
	private String ins_date;

	public String getLvl() {
		return lvl;
	}

	public void setLvl(String lvl) {
		this.lvl = lvl;
	}

	public String getDept_id() {
		return dept_id;
	}

	public void setDept_id(String dept_id) {
		this.dept_id = dept_id;
	}

	public String getDept_name() {
		return dept_name;
	}

	public void setDept_name(String dept_name) {
		this.dept_name = dept_name;
	}

	public String getSeq() {
		return seq;
	}

	public void setSeq(String seq) {
		this.seq = seq;
	}

	public String getPrelvl() {
		return prelvl;
	}

	public void setPrelvl(String prelvl) {
		this.prelvl = prelvl;
	}

	public String getUsr_id() {
		return usr_id;
	}

	public void setUsr_id(String usr_id) {
		this.usr_id = usr_id;
	}

	public String getUsr_nm() {
		return usr_nm;
	}

	public void setUsr_nm(String usr_nm) {
		this.usr_nm = usr_nm;
	}

	public String getEmp_no() {
		return emp_no;
	}

	public void setEmp_no(String emp_no) {
		this.emp_no = emp_no;
	}

	public String getPayment_key() {
		return payment_key;
	}

	public void setPayment_key(String payment_key) {
		this.payment_key = payment_key;
	}

	public String getPayment_type() {
		return payment_type;
	}

	public void setPayment_type(String payment_type) {
		this.payment_type = payment_type;
	}

	public String getPayment_sender() {
		return payment_sender;
	}

	public void setPayment_sender(String payment_sender) {
		this.payment_sender = payment_sender;
	}

	public String getPayment_receiver() {
		return payment_receiver;
	}

	public void setPayment_receiver(String payment_receiver) {
		this.payment_receiver = payment_receiver;
	}

	public String getPayment_seq() {
		return payment_seq;
	}

	public void setPayment_seq(String payment_seq) {
		this.payment_seq = payment_seq;
	}

	public String getPayment_status() {
		return payment_status;
	}

	public void setPayment_status(String payment_status) {
		this.payment_status = payment_status;
	}

	public String getPayment_target_date() {
		return payment_target_date;
	}

	public void setPayment_target_date(String payment_target_date) {
		this.payment_target_date = payment_target_date;
	}

	public String getPayment_date() {
		return payment_date;
	}

	public void setPayment_date(String payment_date) {
		this.payment_date = payment_date;
	}

	public String getIns_date() {
		return ins_date;
	}

	public void setIns_date(String ins_date) {
		this.ins_date = ins_date;
	}

	@Override
	public String toString() {
		return "PaymentDTO [lvl=" + lvl + ", dept_id=" + dept_id + ", dept_name=" + dept_name + ", seq=" + seq
				+ ", prelvl=" + prelvl + ", usr_id=" + usr_id + ", usr_nm=" + usr_nm + ", emp_no=" + emp_no
				+ ", payment_key=" + payment_key + ", payment_type=" + payment_type + ", payment_sender="
				+ payment_sender + ", payment_receiver=" + payment_receiver + ", payment_seq=" + payment_seq
				+ ", payment_status=" + payment_status + ", payment_target_date=" + payment_target_date
				+ ", payment_date=" + payment_date + ", ins_date=" + ins_date + "]";
	}
}