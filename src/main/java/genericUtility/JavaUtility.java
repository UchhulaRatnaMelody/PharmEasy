package genericUtility;

import java.util.Date;

public class JavaUtility {
	public String dateForScreenshot() {
		Date d= new Date();
		String sysDate = d.toString().replace(" ", "_").replace(":", "_");
		return sysDate;
	}


}
