package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FetchDataFromPropertyFile {

	public static void main(String[] args) throws IOException {

		//step1: Convert physical file to java object
		FileInputStream fis=new FileInputStream("./src/test/resources/data.properties");
		
		//step2: create an object of properties
		Properties p = new Properties();
		
		//step3: Load the data from java object to properties object
		p.load(fis);
		
		//step4: Fetch the data using key
		String data = p.getProperty("url");
		System.out.println(data);
		System.out.println(p.getProperty("browser"));
		System.out.println(p.getProperty("username"));
		System.out.println(p.getProperty("password"));
		System.out.println(p.getProperty("timeouts"));

	}

}
