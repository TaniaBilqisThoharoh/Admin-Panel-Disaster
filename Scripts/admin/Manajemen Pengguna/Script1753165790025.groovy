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

WebUI.setText(findTestObject('Admin/Page_Login/input__username'), 'admin1')

WebUI.setEncryptedText(findTestObject('Admin/Page_Login/input__password'), 'p4y+y39Ir5PJb2ispxT0Ew==')

WebUI.click(findTestObject('Admin/Page_Login/button_Log In'))

WebUI.delay(3)

WebUI.click(findTestObject('Admin/Manajemen pengguna_ Multiplayer VR Disaster/span_Manajemen Pengguna'))

WebUI.delay(3)

WebUI.verifyElementPresent(findTestObject('Admin/Manajemen pengguna_ Multiplayer VR Disaster/Page_User Management  Multiplayer VR Disaster/h2_Pengguna'), 
    0)

WebUI.click(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/tambah pengguna'))

WebUI.click(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/input__name'))

WebUI.setText(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/input__name'), 'TaniaT')

WebUI.click(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/input__username'))

WebUI.setText(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/input__username'), 'trainee76')

WebUI.click(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/input_password'))

WebUI.setText(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/input_password'), 'Password123')

WebUI.click(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/input_konfirmasi pw'))

WebUI.setText(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/input_konfirmasi pw'), 'Password123')

WebUI.click(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/input__yearRegistered'))

WebUI.click(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/2024'))

WebUI.click(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/siswa'))

WebUI.click(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/simpan'))

WebUI.click(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/editss'))

WebUI.doubleClick(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/noaktif'))

WebUI.click(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/button save'))

WebUI.delay(2)

WebUI.click(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/pengguna'))

WebUI.click(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/sampel'))

WebUI.uploadFile(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/Klik dokumen'), 'C:\\Users\\FIT219-TANIA-PC\\Downloads\\Sample User (10).xlsx')

WebUI.click(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/simpan'))

WebUI.verifyElementText(findTestObject('Disaster dan skenario/Page_User Management  Multiplayer VR Disaster/sukses'), 'Successfully imported User')

WebUI.click(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/filter'))

WebUI.click(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/siswaaa'))

WebUI.click(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/aktif'))

WebUI.click(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/terapkan'))

WebUI.click(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/klik hapus'))

WebUI.click(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/pushapus'))

WebUI.click(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/filter'))

WebUI.click(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/siswaaa'))

WebUI.click(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/inaktif'))

WebUI.click(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/terapkan'))

WebUI.click(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/klik search'))

WebUI.setText(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/klik search'), 'TaniaT')

WebUI.click(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/but delete'))

WebUI.click(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/yoi hapus'))

WebUI.click(findTestObject('User manajemen/Page_User Management  Multiplayer VR Disaster/klik x'))

WebUI.closeBrowser()

