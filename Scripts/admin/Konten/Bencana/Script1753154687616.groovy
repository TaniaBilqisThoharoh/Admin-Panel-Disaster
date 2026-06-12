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

WebUI.click(findTestObject('Admin/Page_Dashboard  Multiplayer VR Disaster/menu Content'))

WebUI.delay(3)

WebUI.click(findTestObject('Admin/Page_Dashboard  Multiplayer VR Disaster/iconn'))

WebUI.delay(3)

not_run: WebUI.verifyElementPresent(findTestObject('Disaster dan skenario/Page_Scenario  Multiplayer VR Disaster/disassterr'), 
    0)

WebUI.click(findTestObject('Disaster dan skenario/Page_Disaster  Multiplayer VR Disaster/input_Disaster_flex smh-48px h-10 w-full border border-transparent bg-white text-primary px-4 py-2 smtext-lg text-base fileborder-0 filebg-transparent filetext-sm filefont-medium placeholdertext-muted-foreground focus-vi'))

WebUI.setText(findTestObject('Disaster dan skenario/Page_Disaster  Multiplayer VR Disaster/input_Disaster_flex smh-48px h-10 w-full border border-transparent bg-white text-primary px-4 py-2 smtext-lg text-base fileborder-0 filebg-transparent filetext-sm filefont-medium placeholdertext-muted-foreground focus-vi'), 
    'Banjir')

WebUI.click(findTestObject('Disaster dan skenario/Page_Disaster  Multiplayer VR Disaster/div'))

WebUI.click(findTestObject('Disaster dan skenario/Page_Scenario  Multiplayer VR Disaster/klik skenariio dlm banjir'))

WebUI.click(findTestObject('Disaster dan skenario/Page_Scenario  Multiplayer VR Disaster/edit'))

WebUI.sendKeys(findTestObject('Disaster dan skenario/Page_Scenario  Multiplayer VR Disaster/60score'), Keys.chord(Keys.CONTROL, 
        'a', Keys.DELETE))

WebUI.setText(findTestObject('Disaster dan skenario/Page_Scenario  Multiplayer VR Disaster/60score'), '60')

WebUI.click(findTestObject('Disaster dan skenario/Page_Scenario  Multiplayer VR Disaster/save'))

WebUI.closeBrowser()

