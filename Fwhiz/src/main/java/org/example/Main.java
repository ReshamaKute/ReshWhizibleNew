package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.util.List;

import static java.awt.SystemColor.info;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException , IOException {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            Info credentials = new Info();
            LoginService.login(driver, credentials);

            String excelPath = "C:/Users/r.kute/Desktop/RkRelease7.07.xlsx";
            ExcelReader reader = new ExcelReader(excelPath);
            List<Record> records = reader.readRecords();

            IssueAssigner assigner = new IssueAssigner();
            assigner.assignIssues(records, driver);

//            AssignHours assignH= new AssignHours();
//            assignH.assignHours(driver);
        }
        catch (IOException e) {
            System.err.println("Failed to read the Excel file: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
            e.printStackTrace();
        }
        finally {
            // Always close the browser
            if (driver != null) {
                driver.quit();
            }
        }
    }
}