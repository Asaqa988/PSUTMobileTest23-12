package sumayaMobile;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import io.appium.java_client.android.AndroidDriver;

public class myTestCases {

	AndroidDriver driver;

	DesiredCapabilities caps = new DesiredCapabilities();

	@BeforeTest

	public void mySetup() {

		caps.setCapability("platformName", "Andorid");
		caps.setCapability("appium:deviceName", "abc");

		File myapplication = new File("src/myapplication/calculator.apk");
		caps.setCapability("appium:app", myapplication.getAbsolutePath());

	}

	@BeforeMethod

	public void helloBefore() throws MalformedURLException {

		driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), caps);

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	}

	@Test(priority = 1, enabled = false)

	public void myTest() throws InterruptedException {

		driver.findElement(By.id("com.google.android.calculator:id/digit_9")).click();

		driver.findElement(By.id("com.google.android.calculator:id/op_mul")).click();

		driver.findElement(By.id("com.google.android.calculator:id/digit_3")).click();

		driver.findElement(By.id("com.google.android.calculator:id/eq")).click();

		;

		Thread.sleep(2000);
		System.out.println();

		Assert.assertEquals(driver.findElement(By.id("com.google.android.calculator:id/result_final")).getText(), "27");

	}

	@Test

	public void ClickOnAllNumbers() {

		List<WebElement> allButtons = driver.findElements(By.className("android.widget.ImageButton"));

		for (int i = 0; i < allButtons.size(); i++) {

			if (allButtons.get(i).getDomAttribute("resource-id").contains("1")
					|| allButtons.get(i).getDomAttribute("resource-id").contains("3")
					|| allButtons.get(i).getDomAttribute("resource-id").contains("5")
					|| allButtons.get(i).getDomAttribute("resource-id").contains("7")
					|| allButtons.get(i).getDomAttribute("resource-id").contains("9")) {
				allButtons.get(i).click();

			}

		}
	}

}
