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

public class AppointmentPage {

	@Keyword(keywordObject = 'AppointmentPage')
	def verifyAllElements() {
		WebUI.takeScreenshot()
		
		WebUI.verifyMatch(WebUI.getUrl(), '.*appointment.*', true)
		WebUI.verifyMatch(WebUI.getWindowTitle(), '.*CURA.*', true)
		
		WebUI.verifyElementVisible(findTestObject('AppointmentPage/h2_MakeAppointment'))
		WebUI.verifyElementText(findTestObject('AppointmentPage/h2_MakeAppointment'), 'Make Appointment')
		
		WebUI.verifyElementVisible(findTestObject('AppointmentPage/label_Facility'))
		WebUI.verifyElementText(findTestObject('AppointmentPage/label_Facility'), 'Facility')
		
		WebUI.verifyElementVisible(findTestObject('AppointmentPage/select_Facility'))
		WebUI.verifyElementClickable(findTestObject('AppointmentPage/select_Facility'))
		
		WebUI.verifyElementVisible(findTestObject('AppointmentPage/label_Apply'))
		WebUI.verifyElementText(findTestObject('AppointmentPage/label_Apply'), 'Apply for hospital readmission')
		
		WebUI.verifyElementVisible(findTestObject('AppointmentPage/label_HealthcareProgram'))
		WebUI.verifyElementText(findTestObject('AppointmentPage/label_HealthcareProgram'), 'Healthcare Program')
		
		WebUI.verifyElementVisible(findTestObject('AppointmentPage/label_Medicare'))
		WebUI.verifyElementText(findTestObject('AppointmentPage/label_Medicare'), 'Medicare')
		
		WebUI.verifyElementVisible(findTestObject('AppointmentPage/label_Medicaid'))
		WebUI.verifyElementText(findTestObject('AppointmentPage/label_Medicaid'), 'Medicaid')
		
		WebUI.verifyElementVisible(findTestObject('AppointmentPage/label_None'))
		WebUI.verifyElementText(findTestObject('AppointmentPage/label_None'), 'None')
		
		WebUI.verifyElementVisible(findTestObject('AppointmentPage/label_VisitDate'))
		WebUI.verifyElementText(findTestObject('AppointmentPage/label_VisitDate'), 'Visit Date (Required)')
		
		WebUI.verifyElementVisible(findTestObject('AppointmentPage/input_VisitDate'))
		WebUI.verifyElementClickable(findTestObject('AppointmentPage/input_VisitDate'))
		
		WebUI.verifyElementVisible(findTestObject('AppointmentPage/label_Comment'))
		WebUI.verifyElementText(findTestObject('AppointmentPage/label_Comment'), 'Comment')
		
		WebUI.verifyElementVisible(findTestObject('AppointmentPage/textarea_Comment'))
		
		WebUI.verifyElementVisible(findTestObject('AppointmentPage/button_Book'))
		WebUI.verifyElementClickable(findTestObject('AppointmentPage/button_Book'))
	}
	
	@Keyword(keywordObject = 'AppointmentPage')
	def fillingAppointmentFormSuccess() {
		WebUI.selectOptionByValue(findTestObject('AppointmentPage/select_Facility'), 'Tokyo CURA Healthcare Center', false)
		WebUI.click(findTestObject('AppointmentPage/input_Applyfor'))
		WebUI.click(findTestObject('AppointmentPage/input_Medicare'))
		WebUI.click(findTestObject('AppointmentPage/input_VisitDate'))
		WebUI.click(findTestObject('AppointmentPage/td_30'))
		WebUI.setText(findTestObject('AppointmentPage/textarea_Comment'), 'This is a comment')
		WebUI.click(findTestObject('AppointmentPage/button_Book'))
		
		WebUI.waitForPageLoad(5)
		WebUI.takeScreenshot()
		
		WebUI.verifyMatch(WebUI.getUrl(), '.*summary.*', true)
	}
	
	@Keyword(keywordObject = 'AppointmentPage')
	def fillingAppointmentFormFailed() {
		WebUI.selectOptionByValue(findTestObject('AppointmentPage/select_Facility'), 'Tokyo CURA Healthcare Center', false)
		WebUI.click(findTestObject('AppointmentPage/input_Applyfor'))
		WebUI.click(findTestObject('AppointmentPage/input_Medicare'))
		WebUI.setText(findTestObject('AppointmentPage/textarea_Comment'), 'This is a comment')
		WebUI.click(findTestObject('AppointmentPage/button_Book'))
		
		WebUI.waitForPageLoad(5)
		WebUI.takeScreenshot()
		
		WebUI.delay(2)
		
		WebUI.verifyMatch(WebUI.getUrl(), '.*appointment.*', true)
		String msg = WebUI.executeJavaScript('return document.getElementById("txt_visit_date").validationMessage', null)
		WebUI.comment(msg)
		assert msg.contains('Please fill out this field.')
	}
	
	@Keyword(keywordObject = 'AppointmentPage')
	def fillingAppointmentFormFailedInvalidDate() {
		WebUI.selectOptionByValue(findTestObject('AppointmentPage/select_Facility'), 'Tokyo CURA Healthcare Center', false)
		WebUI.click(findTestObject('AppointmentPage/input_Applyfor'))
		WebUI.click(findTestObject('AppointmentPage/input_Medicare'))
		WebUI.click(findTestObject('AppointmentPage/input_VisitDate'))
		WebUI.click(findTestObject('AppointmentPage/td_1'))
		WebUI.setText(findTestObject('AppointmentPage/textarea_Comment'), 'This is a comment')
		WebUI.click(findTestObject('AppointmentPage/button_Book'))
		
		WebUI.waitForPageLoad(5)
		WebUI.takeScreenshot()
		
		String currentUrl = WebUI.getUrl()
		if(currentUrl.contains('summary')) {
			WebUI.takeScreenshot()
			KeywordUtil.markFailedAndStop("Expected stay at appointment page, but got: " + currentUrl)
		}else {
			WebUI.takeScreenshot()
			WebUI.verifyMatch(WebUI.getUrl(), '.*appointment.*', true)
		}
	}
}
