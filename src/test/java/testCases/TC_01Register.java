package testCases;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegisterPage;
import testBase.BaseClass;

public class TC_01Register extends BaseClass {
@Test(groups = {"Smoke"})
public void register() {
	logger.info("strating of home page");
	HomePage homepage=new HomePage(driver);
	homepage.clickonregister();
	logger.info("starting of register page");
	RegisterPage registepage=new RegisterPage(driver);
	registepage.firstName("Rohit");
	registepage.lastName("Chauhan");
	registepage.addressName("new ashok nagar");
	registepage.cityName("Noida");
	registepage.stateName("UttarPradesh");
	registepage.zipcodeNum("123345");
	registepage.phoneNum("9922762345");
	registepage.ssnName("sgg123");
	registepage.usernameName("rohit1234");
	registepage.custPass("rohit123");
	registepage.confPass("rohit123");
	registepage.clickRegister();
	logger.info("end of register test case");
}
}
