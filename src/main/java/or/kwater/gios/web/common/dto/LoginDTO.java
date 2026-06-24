package or.kwater.gios.web.common.dto;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

public class LoginDTO implements UserDetails {
	private static final long serialVersionUID = 6949358511049586737L;
	private String usr_id;
	private String usr_nm;
	private String usr_pw;
	private String emp_no;
	private String mobile_phone;
	private String duty;
	private String roll_grp_id;
	private boolean isactive;
	private String usr_pw_date;
	private String login_status;
	private String login_otp_code;
	private String session_id;
	private String session_time;

	public String getSession_id() {
		return session_id;
	}

	public void setSession_id(String session_id) {
		this.session_id = session_id;
	}

	public String getSession_time() {
		return session_time;
	}

	public void setSession_time(String session_time) {
		this.session_time = session_time;
	}

	enum LoginEnum {
		// 01:일반, 02:운영자, 03:관리자
		ROLE00("00", "GUEST"), ROLE01("01", "USER"), ROLE02("02", "MANAGER"), ROLE03("03", "ADMIN");
		private String code;
		private String name;

		LoginEnum(String code, String name) {
			this.code = code;
			this.name = name;
		}

		public String getCode() {
			return code;
		}

		public String getName() {
			return name;
		}

		public static LoginEnum valueOfCode(String code) {
			LoginEnum[] enumArr = LoginEnum.values();
			for (LoginEnum tsEnum : enumArr) {
				if (code.contains(tsEnum.getCode())) {
					return tsEnum;
				}
			}

			return LoginEnum.ROLE01;
		}

		public static LoginEnum valueOfName(String name) {
			LoginEnum[] enumArr = LoginEnum.values();
			for (LoginEnum tsEnum : enumArr) {
				if (name.contains(tsEnum.getName())) {
					return tsEnum;
				}
			}

			return LoginEnum.ROLE01;
		}

		public static LoginEnum valueOfIndex(int index) {
			LoginEnum[] enumArr = LoginEnum.values();
			for (LoginEnum tsEnum : enumArr) {
				if ((tsEnum.ordinal() + 1) == index) {
					return tsEnum;
				}
			}

			return LoginEnum.ROLE01;
		}
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		String roll_cd = "";
		if (roll_grp_id == null) {
			roll_cd = LoginEnum.ROLE01.name;
		} else {
			roll_cd = LoginEnum.valueOfCode(roll_grp_id).name;
		}
		List<GrantedAuthority> auth = new ArrayList<GrantedAuthority>();
		auth.add(new SimpleGrantedAuthority(roll_cd));

		return auth;
	}

	public String getAuthoritiesCode(String authName) {
		return LoginEnum.valueOfName(authName).code;
	}

	@Override
	public String getPassword() {
		return usr_pw;
	}

	@Override
	public String getUsername() {
		return usr_id;
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}

	@Override
	public boolean isEnabled() {
		return isactive;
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

	public String getUsr_pw() {
		return usr_pw;
	}

	public void setUsr_pw(String usr_pw) {
		this.usr_pw = usr_pw;
	}

	public String getEmp_no() {
		return emp_no;
	}

	public void setEmp_no(String emp_no) {
		this.emp_no = emp_no;
	}

	public String getMobile_phone() {
		return mobile_phone;
	}

	public void setMobile_phone(String mobile_phone) {
		this.mobile_phone = mobile_phone;
	}

	public String getDuty() {
		return duty;
	}

	public void setDuty(String duty) {
		this.duty = duty;
	}

	public String getRoll_grp_id() {
		return roll_grp_id;
	}

	public void setRoll_grp_id(String roll_grp_id) {
		this.roll_grp_id = roll_grp_id;
	}

	public boolean isIsactive() {
		return isactive;
	}

	public void setIsactive(boolean isactive) {
		this.isactive = isactive;
	}

	public String getUsr_pw_date() {
		return usr_pw_date;
	}

	public void setUsr_pw_date(String usr_pw_date) {
		this.usr_pw_date = usr_pw_date;
	}

	public String getLogin_status() {
		return login_status;
	}

	public void setLogin_status(String login_status) {
		this.login_status = login_status;
	}

	public String getLogin_otp_code() {
		return login_otp_code;
	}

	public void setLogin_otp_code(String login_otp_code) {
		this.login_otp_code = login_otp_code;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public String toString() {
		return "LoginDTO [usr_id=" + usr_id + ", usr_nm=" + usr_nm + ", usr_pw=" + usr_pw + ", emp_no=" + emp_no
				+ ", mobile_phone=" + mobile_phone + ", duty=" + duty + ", roll_grp_id=" + roll_grp_id + ", isactive="
				+ isactive + ", usr_pw_date=" + usr_pw_date + ", login_status=" + login_status + ", login_otp_code="
				+ login_otp_code + ", session_id=" + session_id + ", session_time=" + session_time + "]";
	}
}