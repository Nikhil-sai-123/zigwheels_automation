package utils;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import Base.Base;

public class Excel_Export extends Base {
	public static void writeDataToExcel(String filePath, List<String[]> bikeData, List<String[]> carsList)
			throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();

// ---------------- Bikes Sheet ----------------
		XSSFSheet bikeSheet = workbook.createSheet("Bikes");

		int rowNum = 0;

		Row header = bikeSheet.createRow(rowNum++);
		header.createCell(0).setCellValue("Name");
		header.createCell(1).setCellValue("Price");
		header.createCell(2).setCellValue("Launch Date");

		for (String[] rowData : bikeData) {
			Row row = bikeSheet.createRow(rowNum++);
			row.createCell(0).setCellValue(rowData[0]);
			row.createCell(1).setCellValue(rowData[1]);
			row.createCell(2).setCellValue(rowData[2]);
		}

// ---------------- Cars Sheet ----------------
		XSSFSheet carSheet = workbook.createSheet("Cars");

		rowNum = 0;

		Row carHeader = carSheet.createRow(rowNum++);
		carHeader.createCell(0).setCellValue("Car Name");

		for (String[] rowData : carsList) {
			Row row = carSheet.createRow(rowNum++);
			row.createCell(0).setCellValue(rowData[0]);
		}

// Write file
		FileOutputStream fos = new FileOutputStream(filePath);
		workbook.write(fos);

		workbook.close();
		fos.close();
	}
}
