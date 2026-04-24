package cura

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import org.openqa.selenium.WebDriver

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
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable

public class HomePage {
	
	@Keyword(keywordObject = 'HomePage')
	def verifyAllElements() {
		// Take Screenshot
		WebUI.takeScreenshot()
		
		// H1 - CURA Healthcare Service (heading)
		WebUI.verifyElementPresent(findTestObject('HomePage/h1_cura'), 1)
		WebUI.verifyElementVisible(findTestObject('HomePage/h1_cura'))
		WebUI.verifyElementText(findTestObject('HomePage/h1_cura'), 'CURA Healthcare Service')
		
		// H3 - We Care About Your Health
		WebUI.verifyElementPresent(findTestObject('HomePage/h3_wecare'), 1)
		WebUI.verifyElementVisible(findTestObject('HomePage/h3_wecare'))
		WebUI.verifyElementText(findTestObject('HomePage/h3_wecare'), 'We Care About Your Health')
	
		// Button Make Appointment
		WebUI.verifyElementPresent(findTestObject('HomePage/a_makeappointment'), 1)
		WebUI.verifyElementVisible(findTestObject('HomePage/a_makeappointment'))
		WebUI.verifyElementText(findTestObject('HomePage/a_makeappointment'), 'Make Appointment')
		
		// Footer - Brand name
		WebUI.verifyElementPresent(findTestObject('HomePage/strong_cura'), 1)
		WebUI.verifyElementVisible(findTestObject('HomePage/strong_cura'))
		WebUI.verifyElementText(findTestObject('HomePage/strong_cura'), 'CURA Healthcare Service')
		
		// Footer - Address
		WebUI.verifyElementPresent(findTestObject('HomePage/p_address'), 1)	
		WebUI.verifyElementVisible(findTestObject('HomePage/p_address'))
		WebUI.verifyElementText(findTestObject('HomePage/p_address'), 'Atlanta 550 Pharr Road NE Suite 525\nAtlanta, GA 30305')
		
		// Footer - Phone
		WebUI.verifyElementPresent(findTestObject('HomePage/li_phone'), 1)
		WebUI.verifyElementVisible(findTestObject('HomePage/li_phone'))
		WebUI.verifyElementText(findTestObject('HomePage/li_phone'), '(678) 813-1KMS')
		
		// Footer - Email
		WebUI.verifyElementPresent(findTestObject('HomePage/a_infokatalon.com'), 1)
		WebUI.verifyElementVisible(findTestObject('HomePage/a_infokatalon.com'))
		WebUI.verifyElementText(findTestObject('HomePage/a_infokatalon.com'), 'info@katalon.com')
		
		// Social Media Icons
		WebUI.verifyElementPresent(findTestObject('HomePage/i_facebook'), 1)
		WebUI.verifyElementVisible(findTestObject('HomePage/i_facebook'))
		
		WebUI.verifyElementPresent(findTestObject('HomePage/i_twitter'), 1)
		WebUI.verifyElementVisible(findTestObject('HomePage/i_twitter'))
		
		WebUI.verifyElementPresent(findTestObject('HomePage/i_dribble'), 1)
		WebUI.verifyElementVisible(findTestObject('HomePage/i_dribble'))
		
		// Footer - Copyright
		WebUI.verifyElementPresent(findTestObject('HomePage/p_copyright'), 1)
		WebUI.verifyElementVisible(findTestObject('HomePage/p_copyright'))
		WebUI.verifyElementText(findTestObject('HomePage/p_copyright'), 'Copyright © CURA Healthcare Service 2026')
		
		// Drop Down Side Bar
		WebUI.click(findTestObject('DropDown/a_CURAmenu'))
		WebUI.verifyElementPresent(findTestObject('DropDown/a_CURAmenu'), 1)
		WebUI.verifyElementVisible(findTestObject('DropDown/a_CURAmenu'))
		
		WebUI.takeScreenshot('D:\\Screenshot\\TC001-2.png')
		
		WebUI.verifyElementPresent(findTestObject('DropDown/a_CURA'), 1)
		WebUI.verifyElementVisible(findTestObject('DropDown/a_CURA'))
		WebUI.verifyElementText(findTestObject('DropDown/a_CURA'), 'CURA Healthcare')
		
		WebUI.verifyElementPresent(findTestObject('DropDown/a_Home'), 1)
		WebUI.verifyElementVisible(findTestObject('DropDown/a_Home'))
		WebUI.verifyElementText(findTestObject('DropDown/a_Home'), 'Home')
		
		WebUI.verifyElementPresent(findTestObject('DropDown/a_Login'), 1)
		WebUI.verifyElementVisible(findTestObject('DropDown/a_Login'))
		WebUI.verifyElementText(findTestObject('DropDown/a_Login'), 'Login')
	}
	
	@Keyword(keywordObject = 'HomePage')
	def verifySocialMediaRedirect(String socialMedia, TestObject element) {
		WebUI.takeScreenshot()
		String beforeUrl = WebUI.getUrl()
		WebUI.click(element)
		WebUI.delay(2)
		
		WebDriver driver = DriverFactory.getWebDriver()
		def windowsCount = driver.getWindowHandles()
		
		Helper.log("Jumlah Window : " + windowsCount.size())
		Helper.log("URL Expected mengandung : " + socialMedia)
		Helper.log("URL Sebelum : " + beforeUrl)

		if(windowsCount.size() > 1){
			WebUI.switchToWindowIndex(1)
			String newTabUrl = WebUI.getUrl()

			try{
				WebUI.verifyMatch(newTabUrl, '.*' + socialMedia + '.*', true)
			} catch (Exception e) {
				WebUI.takeScreenshot()
				Helper.log("URL Sesudah : " + newTabUrl)
				
				WebUI.delay(1)
				WebUI.closeBrowser()
				
				KeywordUtil.markFailedAndStop("DEFECT")
			}
			WebUI.closeBrowser()
		} else {
			String afterUrl = WebUI.getUrl()
			
			try {
				WebUI.verifyMatch(afterUrl, '.*' + socialMedia + '.*', true)
			}catch (Exception e) {
				WebUI.takeScreenshot()
				Helper.log("Error : " + e.getMessage())
				Helper.log("URL Sesudah : " + afterUrl)
				
				WebUI.delay(1)
				WebUI.closeBrowser()
				
				KeywordUtil.markFailedAndStop("DEFECT")
			}
			WebUI.closeBrowser()
		} 
	}
}
