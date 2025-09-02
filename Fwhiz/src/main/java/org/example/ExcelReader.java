package org.example;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ExcelReader {
    private final String filepath;

    public ExcelReader(String filepath) {
        this.filepath = filepath;
    }


    public List<Record> readRecords() throws IOException {
        List<Record> valuesList = new ArrayList<>();
        DataFormatter formatter = new DataFormatter();

        try (FileInputStream fis = new FileInputStream(filepath);
             XSSFWorkbook workbook = new XSSFWorkbook(fis)) {

            XSSFSheet sheet = workbook.getSheetAt(0);
            int lastRowNum = sheet.getLastRowNum();

            for (int i = 1; i <= lastRowNum; i++) {
                Record record = new Record();

                if (sheet.getRow(i) != null) {
                    if (sheet.getRow(i).getCell(0) != null) {
                        record.setTicketNo(sheet.getRow(i).getCell(0).getStringCellValue().trim());
                    }

                    if (sheet.getRow(i).getCell(2) != null) {
                        record.setAssignee(sheet.getRow(i).getCell(2).getStringCellValue().trim());
                    }

                    if (sheet.getRow(i).getCell(3) != null) {
                        String hoursStr = formatter.formatCellValue(sheet.getRow(i).getCell(3)).trim();
                        try {
                            record.setHours(Integer.parseInt(hoursStr));
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid number format in row " + (i + 1) + ": " + hoursStr);
                            record.setHours(0);
                        }
                    }
                }

                valuesList.add(record);
            }
        }

        return valuesList;
    }

}

