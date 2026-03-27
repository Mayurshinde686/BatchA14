package DataProvider;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class properties
{
	@Test
	public void properties1()  throws IOException
	{
		Properties prop=new Properties();
		
		FileInputStream file=new FileInputStream("C:\\Selenium\\com.crm.advanced_A14\\src\\test\\resources\\Configration.properties");
		
		prop.load(file);
		
		String browser =prop.getProperty("browser");
		System.out.println(browser);
		String url =prop.getProperty("url");
		System.out.println(url);
		String username =prop.getProperty("username");
		System.out.println(username);
		String password =prop.getProperty("password");
		System.out.println(password);
		
	}

}
