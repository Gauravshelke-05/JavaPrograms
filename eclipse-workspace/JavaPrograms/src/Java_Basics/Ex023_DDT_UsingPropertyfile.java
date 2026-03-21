package s5_Data_Driven_Testing;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Ex023_DDT_UsingPropertyfile {

	public static void main(String[] args) throws IOException 
	{
		Properties propertiesobj = new Properties();
		FileInputStream file =new FileInputStream(System.getProperty("user.dir")+"\\TestData\\config.properties");
		
		propertiesobj.load(file);
		
		String url = propertiesobj.getProperty("url");
		String user=propertiesobj.getProperty("username");
		String pwd=propertiesobj.getProperty("password");
		String ordid=propertiesobj.getProperty("orderid");
		String emid=propertiesobj.getProperty("emailid");
		
		System.out.println(url+"   "+user+"   "+pwd+"   "+ordid+"   "+emid);
		
	}

}
	