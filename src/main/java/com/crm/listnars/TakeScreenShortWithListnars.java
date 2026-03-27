package com.crm.listnars;

import java.io.File;
import java.sql.Driver;
import java.time.LocalDate;
import java.util.logging.FileHandler;

import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.selenium.BaseClass.DwsLogin;

import Assertion.BaseClass;

public class TakeScreenShortWithListnars extends DwsLogin implements ITestListener
{
	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("onTestStart");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("onTestSuccess");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("onTestFailure");
		TakesScreenshot ts =(TakesScreenshot)driver;
		String date =LocalDate.now().toString().replaceAll(":", "-");
		File ts1=new File("/com.crm.advanced_A14/src/test/resources/ScreenShort"+date+".png");
		try {
			File to = null;
			File from = null;
			org.openqa.selenium.io.FileHandler.copy(from, to);
			Thread.sleep(2000);
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("onTestSkipped");
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		System.out.println("onTestFailesd");
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("onStart");
	}
	

}
