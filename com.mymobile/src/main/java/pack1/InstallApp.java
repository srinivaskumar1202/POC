package pack1;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.android.AndroidDriver;


public class InstallApp {
		
			 
		public static void main(String[] args) throws MalformedURLException, InterruptedException 
		{
		DesiredCapabilities dc = new DesiredCapabilities();
		 dc.setCapability("automationName", "Appium");
		 dc.setCapability("platformName", "Android");
		 dc.setCapability("platformVersion", "11");
		 dc.setCapability("deviceName", "9ceaa344");
		 dc.setCapability("app", "C:\\Users\\Suhansh\\Downloads\\com.xiaomi.wearable-3.9.1i-APK4Fun.com.apk");
		 
		 URL url = new URL("http://127.0.0.1:4723/wd/hub");
		 
		AndroidDriver d = new AndroidDriver(url,dc);
		
		Thread.sleep(10000);
		d.quit();
	}

}
