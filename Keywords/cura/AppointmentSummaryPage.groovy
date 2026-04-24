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
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable

public class AppointmentSummaryPage {

	@Keyword(keywordObject = 'AppointmentSummaryPage')
	def verifyAllElements() {
		WebUI.takeScreenshot()
		
		WebUI.verifyMatch(WebUI.getUrl(), '.*appointment.*', true)
		WebUI.verifyMatch(WebUI.getWindowTitle(), '.*CURA.*', true)
		
		WebUI.verifyElementVisible(findTestObject('AppointmentPage/AppointmentSummary/h2_AppointmentConfirmation'))
		WebUI.verifyElementText(findTestObject('AppointmentPage/AppointmentSummary/h2_AppointmentConfirmation'), 'Appointment Confirmation')
		
		WebUI.verifyElementVisible(findTestObject('AppointmentPage/AppointmentSummary/p_Pleasebe'))
		WebUI.verifyElementText(findTestObject('AppointmentPage/AppointmentSummary/p_Pleasebe'), 'Please be informed that your appointment has been booked as following:')
		
		WebUI.verifyElementVisible(findTestObject('AppointmentPage/AppointmentSummary/label_Facility'))
		WebUI.verifyElementText(findTestObject('AppointmentPage/AppointmentSummary/label_Facility'), 'Facility')
		
		WebUI.verifyElementVisible(findTestObject('AppointmentPage/AppointmentSummary/label_Applyfor'))
		WebUI.verifyElementText(findTestObject('AppointmentPage/AppointmentSummary/label_Applyfor'), 'Apply for hospital readmission')
		
		WebUI.verifyElementVisible(findTestObject('AppointmentPage/AppointmentSummary/label_HealthcareProgram'))
		WebUI.verifyElementText(findTestObject('AppointmentPage/AppointmentSummary/label_HealthcareProgram'), 'Healthcare Program')
		
		WebUI.verifyElementVisible(findTestObject('AppointmentPage/AppointmentSummary/label_VisitDate'))
		WebUI.verifyElementText(findTestObject('AppointmentPage/AppointmentSummary/label_VisitDate'), 'Visit Date')
		
		WebUI.verifyElementVisible(findTestObject('AppointmentPage/AppointmentSummary/label_Comment'))
		WebUI.verifyElementText(findTestObject('AppointmentPage/AppointmentSummary/label_Comment'), 'Comment')
		
		WebUI.verifyElementVisible(findTestObject('AppointmentPage/AppointmentSummary/a_GoToHomepage'))
		WebUI.verifyElementText(findTestObject('AppointmentPage/AppointmentSummary/a_GoToHomepage'), 'Go to Homepage')
		WebUI.verifyElementClickable(findTestObject('AppointmentPage/AppointmentSummary/a_GoToHomepage'))
	}
}
