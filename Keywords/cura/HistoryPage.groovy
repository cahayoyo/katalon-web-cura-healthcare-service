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

public class HistoryPage {

	@Keyword(keywordObject = 'HistoryPage')
	def verifyAllElements() {
		WebUI.takeScreenshot()
		
		WebUI.verifyMatch(WebUI.getUrl(), '.*history.*', true)
		WebUI.verifyMatch(WebUI.getWindowTitle(), '.*CURA.*', true)
		
		WebUI.verifyElementVisible(findTestObject('HistoryPage/h2_History'))
		WebUI.verifyElementText(findTestObject('HistoryPage/h2_History'), 'History')
		
		WebUI.verifyElementVisible(findTestObject('HistoryPage/a_Goto'))
		WebUI.verifyElementText(findTestObject('HistoryPage/a_Goto'), 'Go to Homepage')
		WebUI.verifyElementClickable(findTestObject('HistoryPage/a_Goto'))
	}
	
	@Keyword(keywordObject = 'HistoryPage')
	def verifyAllElementsAfterAppointmentSuccess() {
		WebUI.takeScreenshot()
		
		WebUI.verifyMatch(WebUI.getUrl(), '.*history.*', true)
		WebUI.verifyMatch(WebUI.getWindowTitle(), '.*CURA.*', true)
		
		WebUI.verifyElementVisible(findTestObject('HistoryPage/h2_History'))
		WebUI.verifyElementText(findTestObject('HistoryPage/h2_History'), 'History')
		
		WebUI.verifyElementVisible(findTestObject('HistoryPage/div_30042026'))
		WebUI.verifyElementText(findTestObject('HistoryPage/div_30042026'), '30/04/2026')
		
		WebUI.verifyElementVisible(findTestObject('HistoryPage/label_Facility'))
		WebUI.verifyElementText(findTestObject('HistoryPage/label_Facility'), 'Facility')
		
		WebUI.verifyElementVisible(findTestObject('HistoryPage/p_TokyoCURA'))
		WebUI.verifyElementText(findTestObject('HistoryPage/p_TokyoCURA'), 'Tokyo CURA Healthcare Center')
		
		WebUI.verifyElementVisible(findTestObject('HistoryPage/label_Applyfor'))
		WebUI.verifyElementText(findTestObject('HistoryPage/label_Applyfor'), 'Apply for hospital readmission')
		
		WebUI.verifyElementVisible(findTestObject('HistoryPage/p_Yes'))
		WebUI.verifyElementText(findTestObject('HistoryPage/p_Yes'), 'Yes')
		
		WebUI.verifyElementVisible(findTestObject('HistoryPage/label_HealthcareProgram'))
		WebUI.verifyElementText(findTestObject('HistoryPage/label_HealthcareProgram'), 'Healthcare Program')
		
		WebUI.verifyElementVisible(findTestObject('HistoryPage/label_Comment'))
		WebUI.verifyElementText(findTestObject('HistoryPage/label_Comment'), 'Comment')
		
		WebUI.verifyElementVisible(findTestObject('HistoryPage/p_comments'))
		WebUI.verifyElementText(findTestObject('HistoryPage/p_comments'), 'This is a comment')
		
		WebUI.verifyElementVisible(findTestObject('HistoryPage/h2_History'))
		WebUI.verifyElementText(findTestObject('HistoryPage/h2_History'), 'History')
		
		WebUI.verifyElementVisible(findTestObject('HistoryPage/a_Goto'))
		WebUI.verifyElementText(findTestObject('HistoryPage/a_Goto'), 'Go to Homepage')
		WebUI.verifyElementClickable(findTestObject('HistoryPage/a_Goto'))
	}
}
