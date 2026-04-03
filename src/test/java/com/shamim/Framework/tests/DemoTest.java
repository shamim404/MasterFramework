package com.shamim.Framework.tests;

import com.shamim.Framework.config.ConfigFactory;
import org.testng.annotations.Test;

public class DemoTest {

    @Test
    public void testLogin(){

        System.out.println(ConfigFactory.getConfig().browser());

        if(ConfigFactory.getConfig().snipRequired()){
            System.out.println("good");
        }

//        WebDriver driver= new ChromeDriver();
//        driver.get("https://rst-tickets.st-a.webtis.net/rst/en/account/Login.aspx");
//        driver.quit();

    }
}
