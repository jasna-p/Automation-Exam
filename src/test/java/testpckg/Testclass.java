package testpckg;

import java.io.IOException;

import org.testng.annotations.Test;

import pagepckg.Pageclass;




public class Testclass extends Baseclass {
	
	@Test
	public void SantamonicaTest() throws IOException {
		Pageclass p1 = new Pageclass(driver);
		p1.getTitle();
		p1.findAcourse();
		p1.screenshot();
		p1.searchProgram();
		p1.studyAbroad();
		p1.enquireNow();
		p1.contactUs();
		p1.formSubmit();
		
	
	
	
	}
}
