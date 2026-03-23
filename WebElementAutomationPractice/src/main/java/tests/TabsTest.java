package tests;

import org.testng.annotations.Test;
import base.BaseTest;
import pages.TabsPage;

public class TabsTest extends BaseTest {

    @Test
    public void verifyTabsOption() throws InterruptedException {
       
    	TabsPage tab = new TabsPage(driver);
    	tab.enterFirstName();
    	Thread.sleep(3000);
    	tab.enterLastName();
    	Thread.sleep(3000);
    	tab.enterAddress() ;
    	Thread.sleep(3000);
    	tab.enterEmail();
    	Thread.sleep(3000);
    	tab.enterTelephone();
    	Thread.sleep(3000);
    	tab.enterGender();
    	Thread.sleep(3000);
    	tab.enterhoobie1();
    	Thread.sleep(3000);
    	tab.enterhoobie2();
    	Thread.sleep(3000);
    	tab.enterhoobie2();
    	Thread.sleep(3000);
    	tab.enterSelectLang();
    	Thread.sleep(3000);
    
    }
    
    
}
