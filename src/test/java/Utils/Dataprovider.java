package Utils;

import org.testng.annotations.DataProvider;

public class Dataprovider {

	  @DataProvider(name = "loginData")
	    public Object[][] getLoginData() {
	        String path = System.getProperty("user.dir")+"/testdata/sauce.xlsx";
	        		return Excelutility.getTestData(path, "Sheet1");
	    }
	}

	

