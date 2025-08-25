
package com.utility;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;

public class ExcelReader {

	private Workbook workbook;
	private Sheet sheet;

	public ExcelReader(String filePath, String sheetName) {
		try (FileInputStream fis = new FileInputStream(filePath)) {
			workbook = new XSSFWorkbook(fis);
			sheet = workbook.getSheet(sheetName);
		} catch (IOException e) {
			throw new RuntimeException("Could not load Excel file: " + filePath, e);
		}
	}

	// ✅ Read all rows as List of Maps <ColumnName, Value>
	public List<Map<String, String>> getData() {
		List<Map<String, String>> allData = new ArrayList<>();

		Row headerRow = sheet.getRow(0); // header row
		int colCount = headerRow.getLastCellNum();
		int rowCount = sheet.getPhysicalNumberOfRows();

		for (int i = 1; i < rowCount; i++) { // start from row 1 (skip header)
			Row row = sheet.getRow(i);
			Map<String, String> rowData = new HashMap<>();

			for (int j = 0; j < colCount; j++) {
				String columnName = headerRow.getCell(j).getStringCellValue();
				String cellValue = new DataFormatter().formatCellValue(row.getCell(j));
				rowData.put(columnName, cellValue);
			}
			allData.add(rowData);
		}
		return allData;
	}

}
