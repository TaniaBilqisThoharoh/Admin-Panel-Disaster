import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('')

WebUI.maximizeWindow()

WebUI.navigateToUrl('http://vr-disaster-frontend.10.70.0.45.nip.io/login')

WebUI.click(findTestObject('Admin/Page_Login/input__username'))

WebUI.setText(findTestObject('Admin/Page_Login/input__username'), 'admin1')

WebUI.click(findTestObject('Admin/Page_Login/input__password'))

WebUI.setEncryptedText(findTestObject('Admin/Page_Login/input__password'), 'p4y+y39Ir5PJb2ispxT0Ew==')

WebUI.setText(findTestObject('Admin/Page_Login/input__password'), 'Password123')

WebUI.click(findTestObject('Admin/Page_Login/button_Log In'))

WebUI.delay(3)

WebUI.click(findTestObject('Admin/Page_Disaster  Multiplayer VR Disaster/Konten'))

WebUI.delay(3)

WebUI.click(findTestObject('Admin/Page_Dashboard  Multiplayer VR Disaster/iconn'))

WebUI.click(findTestObject('Admin/Manajemen pengguna_ Multiplayer VR Disaster/div_Disaster Scenario'))

WebUI.verifyElementPresent(findTestObject('Admin/Manajemen pengguna_ Multiplayer VR Disaster/h2_Scenario'), 0)

WebUI.click(findTestObject('Disaster dan skenario/Page_Scenario  Multiplayer VR Disaster/search skenario'))

WebUI.setText(findTestObject('Disaster dan skenario/Page_Scenario  Multiplayer VR Disaster/search skenario'), 'Kesiagaan Awal terhadap Banjir saat Berada di Permukiman Dekat Sungai')

WebUI.click(findTestObject('Disaster dan skenario/Page_Scenario  Multiplayer VR Disaster/filter'))

WebUI.click(findTestObject('Disaster dan skenario/Page_Scenario  Multiplayer VR Disaster/banjir'))

WebUI.click(findTestObject('Disaster dan skenario/Page_Scenario  Multiplayer VR Disaster/apply filter'))

WebUI.closeBrowser()

