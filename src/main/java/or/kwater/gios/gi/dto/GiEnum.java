package or.kwater.gios.gi.dto;

@Deprecated
public enum GiEnum {
	GI01("00", "공통"),
	GI02("09", "9개댐"),
	GI03("04", "16개보"),
	GI04("06", "중소규모댐"),
	GI05("01", "시화조력"),
	DAM01("01", "소양강댐댐"),
	DAM02("02", "충주댐"),
	DAM03("03", "안동댐"),
	DAM04("04", "합천댐"),
	DAM05("05", "임하댐"),
	DAM06("06", "남강댐"),
	DAM07("07", "대청댐"),
	DAM08("08", "용담댐"),
	DAM09("09", "주암댐"),
	BO01("01", "여주보"),
	BO02("02", "이포보"),
	BO03("03", "강천보"),
	BO04("04", "백제보"),
	BO05("05", "공주보"),
	BO06("06", "세종보"),
	BO07( "07", "승촌보"),
	BO08("08", "죽산보"),
	BO09("09", "상주보"),
	BO10("10", "낙단보"),
	BO11("11", "구미보"),
	BO12("12", "칠곡보"),
	BO13("13", "강정고령보"),
	BO14("14", "달성보"),
	BO15("15", "합천창녕보"),
	BO16("16", "창년함안보"),
	sDAM01("01", "김천부항댐"),
	sDAM02("02", "보현산댐"),
	sDAM03("03", "섬진강댐"),
	sDAM04("04", "성덕댐"),
	sDAM05("05", "군위댐"),
	sDAM06("06", "영주");

	private String code;
	private String name;

	GiEnum(String code, String name) {
		this.code = code;
		this.name = name;
	}

	public String getCode() {
		return code;
	}

	public String getName() {
		return name;
	}

	public static GiEnum valueOfCode(String code) {
		GiEnum[] enumArr = GiEnum.values();
		for (GiEnum tsEnum : enumArr) {
			if (tsEnum.getCode().equals(code)) {
				return tsEnum;
			}
		}

		return null;
	}

	public static GiEnum valueOfName(String name) {
		GiEnum[] enumArr = GiEnum.values();
		for (GiEnum tsEnum : enumArr) {
			if (tsEnum.getName().equals(name)) {
				return tsEnum;
			}
		}

		return null;
	}

	public static GiEnum valueOfIndex(int index) {
		GiEnum[] enumArr = GiEnum.values();
		for (GiEnum tsEnum : enumArr) {
			if ((tsEnum.ordinal() + 1) == index) {
				return tsEnum;
			}
		}

		return null;
	}
}