
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MyTestcases extends MyData {

	String LogoutPage = "https://automationteststore.com/index.php?rt=account/logout";

	@Test(priority = 5, enabled = true)
	public void SignupTest() throws InterruptedException {

		// Webelements
		WebElement FirstName = driver.findElement(By.id("AccountFrm_firstname"));
		WebElement LastName = driver.findElement(By.id("AccountFrm_lastname"));
		WebElement Email = driver.findElement(By.id("AccountFrm_email"));
		WebElement AddressOne = driver.findElement(By.id("AccountFrm_address_1"));
		WebElement Thecountry = driver.findElement(By.id("AccountFrm_country_id"));
		WebElement TheState = driver.findElement(By.id("AccountFrm_zone_id"));

		Select mySelectElementForcountry = new Select(Thecountry);
		Select mySelectElementForState = new Select(TheState);

		WebElement TheCityInput = driver.findElement(By.id("AccountFrm_city"));
		WebElement ThePostalCode = driver.findElement(By.id("AccountFrm_postcode"));
		WebElement LoginName = driver.findElement(By.id("AccountFrm_loginname"));
		WebElement ThePassword = driver.findElement(By.id("AccountFrm_password"));
		WebElement TheConfirmPassword = driver.findElement(By.id("AccountFrm_confirm"));
		WebElement AgreeCheckBox = driver.findElement(By.id("AccountFrm_agree"));
		WebElement CountinueButton = driver.findElement(By.xpath("//button[@title='Continue']"));

		System.out.println(CustomerFirstNameInDataBase);
		System.out.println(country);

		// -- Actions --
		FirstName.sendKeys(CustomerFirstNameInDataBase);
		LastName.sendKeys(CustomerLastNameInDataBase);
		Email.sendKeys(email);
		AddressOne.sendKeys(Addressone);
		TheCityInput.sendKeys(theCity);
		mySelectElementForcountry.selectByVisibleText(country);
		Thread.sleep(2000);
		mySelectElementForState.selectByVisibleText(state);
		ThePostalCode.sendKeys(String.valueOf(PostalCode));
		LoginName.sendKeys(LOGINAME);
		ThePassword.sendKeys(password);
		TheConfirmPassword.sendKeys(password);
		AgreeCheckBox.click();
		CountinueButton.click();

		Thread.sleep(2000);
		String ActualSignUpMessage = driver.findElement(By.className("maintext")).getText();

		// test case ( بتقارن القيمة الحقيقة بالمتوقعة وبتشتغل زي ال if )
		Assert.assertEquals(ActualSignUpMessage, ExpectedTextForTheSignUp);

	}

	@Test(priority = 6, enabled = true)
	public void LogoutTest() throws InterruptedException {

		driver.navigate().to(LogoutPage);
		String ActualLogoutMessage = driver.findElement(By.className("maintext")).getText();
		Thread.sleep(5000);
		Assert.assertEquals(ActualLogoutMessage, TheLogoutMessage);
	}

	@Test(priority = 7, enabled = true)

	public void Login() throws InterruptedException {
		WebElement loginorRegister = driver.findElement(By.cssSelector("ul[id='customer_menu_top'] li a"));
		loginorRegister.click();

		WebElement LoginNameInput = driver.findElement(By.id("loginFrm_loginname"));
		WebElement LoginPasswordInput = driver.findElement(By.id("loginFrm_password"));
		WebElement LoginButton = driver.findElement(By.cssSelector("button[title='Login']"));

		LoginNameInput.sendKeys(LOGINAME);
		LoginPasswordInput.sendKeys(password);

		Thread.sleep(5000);
		LoginButton.click();

		boolean ActualVlaue = driver.getPageSource().contains(welcomemessage);
		boolean Expectedvalue = true;
		Assert.assertEquals(ActualVlaue, Expectedvalue);

	}

	@Test(priority = 8, enabled = true)

	public void AddItemToThecart() throws InterruptedException {
		driver.navigate().to(myWebSite);
		Random rand = new Random();

		List<WebElement> AllItems = driver.findElements(By.className("prdocutname"));
		int RandomIndexForTheItem = rand.nextInt(AllItems.size());

		int maxAttempts = 10; // حد أقصى للمحاولات
		int attempts = 0;

		// أول اختيار عشوائي
		AllItems.get(RandomIndexForTheItem).click();

		// بينما المنتج Out of Stock
		while ((driver.getPageSource().contains("Out of Stock") || driver.getCurrentUrl().contains("product_id=116"))
				&& attempts < maxAttempts) {

			System.out.println("Item out of stock, trying another one...");
			driver.navigate().back();

			// لازم نعيد تحميل القائمة بعد الرجوع
			AllItems = driver.findElements(By.className("prdocutname"));
//
//	        // جرب عنصر عشوائي جديد 
			// هو إنك بعد ما تعمل driver.navigate().back() لسه بتحاول تستخدم عناصر قديمة من
			// الـ DOM. أي عنصر انوجد قبل ما ترجع بالصفحة ما رح يضل صالح.
			RandomIndexForTheItem = rand.nextInt(AllItems.size());
			AllItems.get(RandomIndexForTheItem).click();

			attempts++;
		}

		if (attempts == maxAttempts) {
			System.out.println("No available items found after " + maxAttempts + " attempts.");
			return; // نخرج من الميثود إذا ما لقى ولا منتج
		}

		// لو لقى منتج متوفر → أضفه للسلة
		WebElement addToCartButton = driver.findElement(By.cssSelector(".cart"));
		addToCartButton.click();

		System.out.println("Item added successfully: " + driver.getCurrentUrl());
		WebElement checkout = driver.findElement(By.id("cart_checkout1"));
		checkout.click();
		WebElement confirem = driver.findElement(By.id("checkout_btn"));
		confirem.click();
		String ActualVlaue = driver.findElement(By.className("maintext")).getText();
		Assert.assertEquals(ActualVlaue, confiremmsg);

	}

	@AfterTest
	public void AfterMyTest() {

		// driver.close(); only the current tap

		// driver.quit(); all taps
	}
}