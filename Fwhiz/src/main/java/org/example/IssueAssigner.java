package org.example;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class IssueAssigner {


    public void assignIssues(List<Record> records, WebDriver driver )  throws InterruptedException, IOException{
        String frame1 = "Sub";
        driver.switchTo().frame(frame1);//switch inside frame 1
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

        WebElement issues = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("atab_5")));
        issues.click();
        String frame2 = "frmMain";
        driver.switchTo().frame(frame2);//switch inside frame2
        WebElement selectProject = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@id='cboProject']")));
        selectProject.click();
        Select selectProjectOptions = new Select(selectProject);
        Info i = new Info();
        selectProjectOptions.selectByVisibleText(i.getProject());//select this option

        List<Record> recordss = readExcel();
        for (Record record : recordss) {
            String ticket = record.getTicketNo();
            if (ticket == null || ticket.trim().isEmpty()) {
                System.out.println("Skipping record with null or empty ticket number");
                continue;
            }
            String assignee = record.getAssignee();
            int hours = record.getHours();
            String hoursS = Integer.toString(hours);

            switchToMainFrames(driver);
            Thread.sleep(4000);
            WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("txtSummary_Search")));


            searchBox.sendKeys(ticket);//send ticketno in searchbox
            System.out.println("ticket: " + ticket);
            Thread.sleep(1000);
            switchToMainFrames(driver);
            Thread.sleep(1000);
            //click on show to find ticket no in the list
            WebElement show = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@href, 'ApplyAdvancedFilter')]")));
            show.click();


//            switchToMainFrames(driver);
//            Thread.sleep(1000);
//            WebElement issueId= wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html[1]/body[1]/form[1]/table[4]/tbody[1]/tr[1]/td[1]/div[1]/table[1]/tbody[1]/tr[1]/td[5]/a[1]")));
//            String textIssueId=issueId.getText();
//            System.out.println(textIssueId);
//
//            issueId.click();

            if (!driver.findElements(By.xpath("//tr[@class='clsTROdd']//td[1]")).isEmpty()) {
                System.out.println("element found");
                switchToMainFrames(driver);
                WebElement searchBox1 = driver.findElement(By.id("txtSummary_Search"));
                searchBox1.clear();
                // searchBox.sendKeys("");
                //skip add new process
                // Perform action on the element
            } else
            {
                System.out.println("Element not found!");
                //add new process
                // searchBox.sendKeys("");
                switchToMainFrames(driver);

                Thread.sleep(1000);
                WebElement addNew = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//td[@align='Right']//a[@title='Add New'][normalize-space()='Add New']")));

                addNew.click();//click on addnew

                switchToMainFrames(driver);
                //enter summary
                WebElement enterSummary = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea[@id='Summary']")));
                enterSummary.sendKeys(ticket + " "+ ":"+ " "+assignee);//input in the ticket and desciption

                //enter description
                switchToMainFrames(driver);
                WebElement description = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea[@id='Description']")));
                description.sendKeys(ticket + " "+ ":"+ " "+assignee);
                //select reporter
                switchToMainFrames(driver);
                String reporter = "Bonprix";
                Select ReportedBy = new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@id='ReportedBy']"))));
                ReportedBy.selectByVisibleText(reporter);



                //reportedDate:
                LocalDate today = LocalDate.now();
                // Get first day of current month
                LocalDate firstDayOfMonth = today.withDayOfMonth(1);
                // Format as DD/MM/yyyy
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                String formattedDate = firstDayOfMonth.format(formatter);

                switchToMainFrames(driver);
                WebElement reportedDate = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='FFE29587WHIZ_ReportedDate']")));

                reportedDate.clear();//clear preseleced date
                reportedDate.sendKeys(formattedDate);//enter first day of curret month

                //select[@id='Type']
                switchToMainFrames(driver);
                Select type= new Select(driver.findElement(By.xpath("//select[@id='Type']")));
                type.selectByVisibleText("Change Request");

                //select[@id='Status']
                switchToMainFrames(driver);
                Select status = new Select(driver.findElement(By.xpath("//select[@id='Status']")));
                status.selectByVisibleText("assigned");

                switchToMainFrames(driver);
                WebDriverWait waitSave= new WebDriverWait(driver,Duration.ofSeconds(10));
                WebElement save = waitSave.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.id("SAVEUP"))));

                save.click();

                //after save new window open (popup)//handle it
                String win1 = driver.getWindowHandle();
                WebDriverWait wait2= new WebDriverWait(driver,Duration.ofSeconds(10));
                wait2.until(ExpectedConditions.numberOfWindowsToBe(2));

                Set<String> winmultiple = driver.getWindowHandles();
                for(String handle: winmultiple)
                {
                    if (!handle.equals(win1))
                    {
                        driver.switchTo().window(handle);
                        driver.close();
                        break;
                    }
                }

                driver.switchTo().window(win1);
                WebDriverWait wait3= new WebDriverWait(driver, Duration.ofSeconds(20));
                Thread.sleep(400);

                switchToMainFrames(driver);

                WebElement back = wait3.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("//td[@align='Right']//a[@title='Back'][normalize-space()='Back']"))));
                Thread.sleep(400);

                back.click();



            }

        }
    }
    static <Cell> List<Record> readExcel() throws IOException {
        String filePath = "C:\\Users\\r.kute\\Desktop\\RkRelease7.07.xlsx";

        FileInputStream fis = null;
        fis = new FileInputStream(new File(filePath));
        XSSFWorkbook xsf = new XSSFWorkbook(fis);
        XSSFSheet sheet = xsf.getSheetAt(0);
        List<Record> valuesList = new ArrayList<>();
        // Check if the row and cell exist to prevent NullPointerException
        int lastRowNum = sheet.getLastRowNum();
        //gettickertno
        for (int i = 1; i <= lastRowNum; i++) {
            Record record = new Record();
            //ticket no
            if (sheet.getRow(i) != null && sheet.getRow(i).getCell(0) != null) {
                String ticketNo = sheet.getRow(i).getCell(0).getStringCellValue();
                record.setTicketNo(ticketNo);
            }
            if (sheet.getRow(i) != null && sheet.getRow(i).getCell(1) != null) {
                String assignee = sheet.getRow(i).getCell(1).getStringCellValue();
                record.setAssignee(assignee);
            }
            DataFormatter formatter = new DataFormatter();

            if (sheet.getRow(i) != null && sheet.getRow(i).getCell(3) != null) {
                String hoursStr = formatter.formatCellValue(sheet.getRow(i).getCell(3));
                try {
                    int hours = Integer.parseInt(hoursStr);
                    record.setHours(hours);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number format in row " + (i + 1) + ": " + hoursStr);
                    record.setHours(0); // or handle however you prefer
                }
            }
            valuesList.add(record);
        }
        System.out.println(valuesList);
        return valuesList;
    }
    public static void switchToMainFrames(WebDriver driver)
    {
        driver.switchTo().defaultContent();
        driver.switchTo().frame("Sub");
        driver.switchTo().frame("frmMain");
    }

}
