package Runnerscript;

import org.testng.annotations.Test;

import Generic_scripts.Base_page;



public class Testcase_01 extends Base_page
{
     @Test
     public void runMyTestcase()
     {
    	System.out.println(driver.getTitle()); 
    	System.out.println(driver.getCurrentUrl());
    	
    	
    	
    
     }
}
