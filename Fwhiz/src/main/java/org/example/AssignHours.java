//package org.example;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.Select;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import java.time.Duration;
//import java.time.LocalDate;
//import java.time.format.DateTimeFormatter;
//import java.util.List;
//import java.util.Set;
//
//import static org.example.IssueAssigner.readExcel;
//import static org.example.IssueAssigner.switchToMainFrames;
//
//public class AssignHours {
//
//    public void assignHours(WebDriver driver)
//    {
//        List<Record> recordss = readExcel();
//        for (Record record : recordss) {
//            String ticket = record.getTicketNo();
//            if (ticket == null || ticket.trim().isEmpty()) {
//                System.out.println("Skipping record with null or empty ticket number");
//                continue;
//            }
//            String assignee = record.getAssignee();
//            int hours = record.getHours();
//            String hoursS = Integer.toString(hours);
//            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
//            switchToMainFrames(driver);
//            Thread.sleep(4000);
//            WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("txtSummary_Search")));
//
//
//            searchBox.sendKeys(ticket);//send ticketno in searchbox
//            System.out.println("ticket: " + ticket);
//            Thread.sleep(1000);
//            switchToMainFrames(driver);
//            Thread.sleep(1000);
//            //click on show to find ticket no in the list
//            WebElement show = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@href, 'ApplyAdvancedFilter')]")));
//            show.click();
//
//
////            switchToMainFrames(driver);
////            Thread.sleep(1000);
////            WebElement issueId= wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html[1]/body[1]/form[1]/table[4]/tbody[1]/tr[1]/td[1]/div[1]/table[1]/tbody[1]/tr[1]/td[5]/a[1]")));
////            String textIssueId=issueId.getText();
////            System.out.println(textIssueId);
////
////            issueId.click();
//
//            if (!driver.findElements(By.xpath("//tr[@class='clsTROdd']//td[1]")).isEmpty()) {
//                System.out.println("element found");
//                switchToMainFrames(driver);
//                WebElement searchBox1 = driver.findElement(By.id("txtSummary_Search"));
//                searchBox1.clear();
//                // searchBox.sendKeys("");
//                //skip add new process
//                // Perform action on the element
//            } else
//            {
//                System.out.println("Element not found!");
//                //add new process
//                // searchBox.sendKeys("");
//                switchToMainFrames(driver);
//
//                Thread.sleep(1000);
//                WebElement addNew = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//td[@align='Right']//a[@title='Add New'][normalize-space()='Add New']")));
//
//                addNew.click();//click on addnew
//
//                switchToMainFrames(driver);
//                //enter summary
//                WebElement enterSummary = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea[@id='Summary']")));
//                enterSummary.sendKeys(ticket + " "+ ":"+ " "+assignee);//input in the ticket and desciption
//
//                //enter description
//                switchToMainFrames(driver);
//                WebElement description = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea[@id='Description']")));
//                description.sendKeys(ticket + " "+ ":"+ " "+assignee);
//                //select reporter
//                switchToMainFrames(driver);
//                String reporter = "Bonprix";
//                Select ReportedBy = new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@id='ReportedBy']"))));
//                ReportedBy.selectByVisibleText(reporter);
//
//
//
//                //reportedDate:
//                LocalDate today = LocalDate.now();
//                // Get first day of current month
//                LocalDate firstDayOfMonth = today.withDayOfMonth(1);
//                // Format as DD/MM/yyyy
//                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//                String formattedDate = firstDayOfMonth.format(formatter);
//
//                switchToMainFrames(driver);
//                WebElement reportedDate = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='FFE29587WHIZ_ReportedDate']")));
//
//                reportedDate.clear();//clear preseleced date
//                reportedDate.sendKeys(formattedDate);//enter first day of curret month
//
//                //select[@id='Type']
//                switchToMainFrames(driver);
//                Select type= new Select(driver.findElement(By.xpath("//select[@id='Type']")));
//                type.selectByVisibleText("Change Request");
//
//                //select[@id='Status']
//                switchToMainFrames(driver);
//                Select status = new Select(driver.findElement(By.xpath("//select[@id='Status']")));
//                status.selectByVisibleText("assigned");
//
//                switchToMainFrames(driver);
//                WebDriverWait waitSave= new WebDriverWait(driver, Duration.ofSeconds(10));
//                WebElement save = waitSave.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.id("SAVEUP"))));
//
//                save.click();
//
//                //after save new window open (popup)//handle it
//                String win1 = driver.getWindowHandle();
//                WebDriverWait wait2= new WebDriverWait(driver,Duration.ofSeconds(10));
//                wait2.until(ExpectedConditions.numberOfWindowsToBe(2));
//
//                Set<String> winmultiple = driver.getWindowHandles();
//                for(String handle: winmultiple)
//                {
//                    if (!handle.equals(win1))
//                    {
//                        driver.switchTo().window(handle);
//                        driver.close();
//                        break;
//                    }
//                }
//
//                driver.switchTo().window(win1);
//                WebDriverWait wait3= new WebDriverWait(driver, Duration.ofSeconds(20));
//                Thread.sleep(400);
//
//                switchToMainFrames(driver);
//
//                WebElement back = wait3.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("//td[@align='Right']//a[@title='Back'][normalize-space()='Back']"))));
//                Thread.sleep(400);
//
//                back.click();
//
//
//
//            }
//
//        }
//    }
//
//    }
//
