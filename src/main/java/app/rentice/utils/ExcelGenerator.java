package app.rentice.utils;
import java.io.IOException;
import java.util.List;

import app.rentice.model.Invoice;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelGenerator {
        private List<Invoice> invoiceList;
        private XSSFWorkbook workbook;
        private XSSFSheet sheet;

        public ExcelGenerator(List <Invoice> invoiceList) {
            this.invoiceList = invoiceList;
            workbook = new XSSFWorkbook();
        }
        private void writeHeader() {
            sheet = workbook.createSheet("Invoice");
            Row row = sheet.createRow(0);
            CellStyle style = workbook.createCellStyle();
            XSSFFont font = workbook.createFont();
            font.setBold(true);
            font.setFontHeight(16);
            style.setFont(font);
            createCell(row, 0, "ID", style);
            createCell(row, 1, "NOME", style);
            createCell(row, 2, "DATE", style);
            createCell(row, 3, "VAT", style);
            createCell(row, 4, "DESCRIPTION", style);
            createCell(row, 5, "NOTE", style);
            createCell(row, 6, "TAXABLE", style);
            createCell(row, 7, "VAT TAX", style);
            createCell(row, 8, "TOTAL", style);
            createCell(row, 9, "PAYMENT", style);
        }
        private void createCell(Row row, int columnCount, Object valueOfCell, CellStyle style) {
            sheet.autoSizeColumn(columnCount);
            Cell cell = row.createCell(columnCount);
            if (valueOfCell instanceof Integer) {
                cell.setCellValue((Integer) valueOfCell);
            } else if (valueOfCell instanceof Long) {
                cell.setCellValue((Long) valueOfCell);
            } else if (valueOfCell instanceof String) {
                cell.setCellValue((String) valueOfCell);
            } else if (valueOfCell instanceof Boolean){
                cell.setCellValue((Boolean) valueOfCell);
            }
            cell.setCellStyle(style);
        }
        private void write() {
            int rowCount = 1;
            CellStyle style = workbook.createCellStyle();
            XSSFFont font = workbook.createFont();
            font.setFontHeight(14);
            style.setFont(font);
            for (Invoice record: invoiceList) {
                Row row = sheet.createRow(rowCount++);
                int columnCount = 0;
                createCell(row, columnCount++, record.getIdInvoice(), style);
                createCell(row, columnCount++, record.getInvoiceName(), style);
                createCell(row, columnCount++, record.getDateOfIssue(), style);
                createCell(row, columnCount++, record.getVatNumber(), style);
                createCell(row, columnCount++, record.getDescription(), style);
                createCell(row, columnCount++, record.getNote(), style);
                createCell(row, columnCount++, record.getTaxable(), style);
                createCell(row, columnCount++, record.getVatTax(), style);
                createCell(row, columnCount++, record.getTotalInvoice(), style);
                createCell(row, columnCount++, record.getMethodOfPayment(), style);
            }
        }
        public void generateExcelFile(HttpServletResponse response) throws IOException {
            this.writeHeader();
            this.write();
            ServletOutputStream outputStream = response.getOutputStream();
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
        }
    }