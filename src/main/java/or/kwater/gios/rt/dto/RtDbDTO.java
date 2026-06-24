package or.kwater.gios.rt.dto;

public class RtDbDTO {
	private String kind;
	private String reg_code;

	public String getKind() {
		return kind;
	}

	public void setKind(String kind) {
		this.kind = kind;
	}

	public String getReg_code() {
		return reg_code;
	}

	public void setReg_code(String reg_code) {
		this.reg_code = reg_code;
	}

	@Override
	public String toString() {
		return "RtDbDTO [kind=" + kind + ", reg_code=" + reg_code + "]";
	}
}