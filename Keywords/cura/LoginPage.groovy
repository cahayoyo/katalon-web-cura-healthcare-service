package cura

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable

public class LoginPage {

	@Keyword(keywordObject = 'LoginPage')
	def verifyAllElements() {
		WebUI.verifyElementPresent(findTestObject('LoginPage/h2_Login'), 1)
		WebUI.verifyElementVisible(findTestObject('LoginPage/h2_Login'))
		WebUI.verifyElementText(findTestObject('LoginPage/h2_Login'), 'Login')
		
		WebUI.verifyElementPresent(findTestObject('LoginPage/p_PleaseLogin'), 1)
		WebUI.verifyElementVisible(findTestObject('LoginPage/p_PleaseLogin'))
		WebUI.verifyElementText(findTestObject('LoginPage/p_PleaseLogin'), 'Please login to make appointment.')
		
		WebUI.verifyElementPresent(findTestObject('LoginPage/label_Username'), 1)
		WebUI.verifyElementVisible(findTestObject('LoginPage/label_Username'))
		WebUI.verifyElementText(findTestObject('LoginPage/label_Username'), 'Username')
		
		WebUI.verifyElementPresent(findTestObject('LoginPage/label_Password'), 1)
		WebUI.verifyElementVisible(findTestObject('LoginPage/label_Password'))
		WebUI.verifyElementText(findTestObject('LoginPage/label_Password'), 'Password')
		
		WebUI.verifyElementPresent(findTestObject('LoginPage/input_Username'), 1)
		WebUI.verifyElementVisible(findTestObject('LoginPage/input_Username'))
		
		WebUI.verifyElementPresent(findTestObject('LoginPage/input_Password'), 1)
		WebUI.verifyElementVisible(findTestObject('LoginPage/input_Password'))
		
		WebUI.verifyElementPresent(findTestObject('LoginPage/button_Login'), 1)
		WebUI.verifyElementVisible(findTestObject('LoginPage/button_Login'))
	}
	
	@Keyword(keywordObject = 'LoginPage')
	def fillLoginForm(String username, String password) {
		WebUI.setText(findTestObject('LoginPage/input_Username'), username)
		WebUI.setEncryptedText(findTestObject('LoginPage/input_Password'), password)
		WebUI.click(findTestObject('LoginPage/button_Login'))
		
		WebUI.waitForPageLoad(5)
	}
	
	@Keyword(keywordObject = 'LoginPage')
	def loginSuccess(String username, String password) {
		Helper.log("=== POSITIVE LOGIN START ===")
		
		fillLoginForm(username, password)
		
		WebUI.delay(2)
		
		String currentUrl = WebUI.getUrl()
		
		if(currentUrl.contains("appointment")) {
			WebUI.takeScreenshot()
			KeywordUtil.markPassed("Login berhasil | URL: " + currentUrl)
		}else {
			WebUI.takeScreenshot()
			KeywordUtil.markFailedAndStop("Expected appointment page, but got: " + currentUrl)
		}
	}
	
	@Keyword(keywordObject = 'LoginPage')
	def loginFailed(String username, String password) {
		Helper.log("=== POSITIVE LOGIN START ===")
		
		fillLoginForm(username, password)
		
		String currentUrl = WebUI.getUrl()
		
		if(currentUrl.contains("login")) {
			WebUI.takeScreenshot()
			WebUI.verifyElementText(findTestObject("LoginPage/p_LoginFailed"), "Login failed! Please ensure the username and password are valid.")
			KeywordUtil.markPassed("Login Gagal | URL: " + currentUrl)
		}else {
			WebUI.takeScreenshot()
			KeywordUtil.markFailedAndStop("Expected login page, but got: " + currentUrl)
		}
	}
	
	@Keyword(keywordObject = 'LoginPage')
	def logout() {
		WebUI.click(findTestObject('DropDown/a_CURAmenu'))
		WebUI.click(findTestObject('DropDown/a_Logout'))
		
		String currentUrl = WebUI.getUrl()
		
		try {
			assert !currentUrl.contains("appointment")
			WebUI.verifyMatch(currentUrl, '.*katalon-demo-cura.herokuapp.com*.', true)
			WebUI.takeScreenshot()
			KeywordUtil.markPassed("URL valid")
		} catch (Exception e) {
			WebUI.takeScreenshot()
			
			throw e
		}
	}

}
