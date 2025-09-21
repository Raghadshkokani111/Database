import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MyData {

	WebDriver driver = new EdgeDriver();

	String myWebSite = "https://automationteststore.com/";

	String SignupPage = "https://automationteststore.com/index.php?rt=account/create";

	Connection con;
	Statement stmt;
	ResultSet rs;
		
	String CustomerFirstNameInDataBase;
	String CustomerLastNameInDataBase;
	String email;
	String password;
	String LOGINAME;
	String theCity;
	String country;
	String state;
	int PostalCode;
	String Addressone;
	String ExpectedTextForTheSignUp;
	String TheLogoutMessage;
	String welcomemessage;
	String confiremmsg;

	@BeforeTest
	public void myBeforeTest() throws SQLException {
		con = DriverManager.getConnection("jdbc:mysql://localhost:3306/classicmodels", "root", "root");

		driver.manage().window().maximize();
		driver.get(SignupPage);
	}

	@Test(priority = 1, enabled = false)

	public void AddNewCustomer() throws SQLException {

		String query = "INSERT INTO customers (customerNumber, customerName, contactLastName, contactFirstName, phone, addressLine1, city, country, salesRepEmployeeNumber, creditLimit) VALUES (999, 'Abc Company', 'ali', 'ahmad', '962797700235', '123 Main St', 'Los Angeles', 'USA', 1370, 50000.00)";

		stmt = con.createStatement();

		int rowInserted = stmt.executeUpdate(query);

		System.out.println(rowInserted);

	}

	@Test(priority = 2, enabled = false)

	public void UpdateCustomerInfo() throws SQLException {

		String query = "UPDATE customers SET contactLastName = 'asaad' WHERE customerNumber = 999;";

		stmt = con.createStatement();

		int rowInserted = stmt.executeUpdate(query);

		System.out.println(rowInserted);

	}

	@Test

	(priority = 3, enabled = true)

	public void ReadTheUpdatedData() throws SQLException {
		String query = "select * from customers where customerNumber =114 ";
		stmt = con.createStatement();

		rs = stmt.executeQuery(query);

		while (rs.next()) {
			CustomerFirstNameInDataBase = rs.getString("contactFirstName").toString().trim();
			CustomerLastNameInDataBase = rs.getString("contactLastName");
			Addressone = rs.getString("addressLine1");
			theCity = rs.getString("city");
			country = rs.getString("country");
			state = rs.getString("state");
			email = CustomerFirstNameInDataBase + CustomerLastNameInDataBase + System.currentTimeMillis()
					+ "@gmail.com";
			password = "123!@#P@ssw0rd";
			LOGINAME = CustomerFirstNameInDataBase + CustomerLastNameInDataBase + System.currentTimeMillis();
			PostalCode = rs.getInt("postalCode");
		
		}
		
		ExpectedTextForTheSignUp = "YOUR ACCOUNT HAS BEEN CREATED!";
		TheLogoutMessage = "ACCOUNT LOGOUT";
		welcomemessage = "Welcome back " + CustomerFirstNameInDataBase;
		confiremmsg ="CHECKOUT CONFIRMATION";
	}

	@Test(priority = 4, enabled = false)

	public void DeleteCustomer() throws SQLException {

		String query = "delete from customers where customerNumber =999";

		stmt = con.createStatement();

		int rowInserted = stmt.executeUpdate(query);

		System.out.println(rowInserted);

	}

}
