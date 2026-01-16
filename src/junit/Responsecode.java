package junit;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.junit.Test;

public class Responsecode {
	String baseUrl = "https://www.facebook.com/";
	
	@Test
	public void test() throws URISyntaxException, MalformedURLException, IOException {
		//open connection
		//add throws declaration
		URI con = new URI(baseUrl);
		
		//type casting to HTTPURLCONNECTION
		//HTTPURLCONNECTION contains RESPONSECODE methods
		//add throws declaration
		HttpURLConnection urlcon = (HttpURLConnection)con.toURL().openConnection();
		
		//to get response code
		int responseCode = urlcon.getResponseCode();
		if(responseCode == 200) {
			System.out.println("Success");
		}else {
			System.out.println("Not Success");
		}
		
	}
}
