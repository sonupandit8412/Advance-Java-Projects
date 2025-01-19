package demo;

import java.io.Serializable;

public class MassageBean implements Serializable {
   
	private String massage;

	public String getMassage() {
		return massage;
	}

	public void setMassage(String massage) {
		this.massage = massage;
	}
	 @Override
		public String toString() {
			return "MassageBean [massage=" + massage + "]";
		}

}
