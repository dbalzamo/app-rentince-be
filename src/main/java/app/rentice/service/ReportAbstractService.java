package app.rentice.service;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import javax.swing.text.Style;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
public abstract class ReportAbstractService {

    // ----------------------
    // REPORT PDF
    // ----------------------

    public HttpServletResponse initResponseForExportPdf(HttpServletResponse response, String fileName) {
        response.setContentType("application/pdf");
        DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
        String currentDateTime = dateFormatter.format(new Date());
        String headerKey = "Content-Disposition";
        String headerValue = "attachment; filename=pdf_" + fileName + "_" + currentDateTime + ".pdf";
        response.setHeader(headerKey, headerValue);
        return response;
    }

    public void writeInfo(Document document,String customer, String contract){
        Paragraph titleCustomer = new Paragraph(new Phrase("Customer: ",getFontSubtitle()));
        Paragraph valueCustomer = new Paragraph(new Phrase(customer,getFontContent()));
        Paragraph titleContract = new Paragraph(new Phrase("Contract: ",getFontSubtitle()));
        Paragraph valueContract = new Paragraph(new Phrase(contract,getFontContent()));
        document.add(titleCustomer);
        document.add(valueCustomer);
        document.add(titleContract);
        document.add(valueContract);
    }

    public void writeTableHeaderPdf(PdfPTable table, String[] headers) {
        // for auto wide by paper  size
        table.setWidthPercentage(100);
        // cell
        PdfPCell cell = new PdfPCell();
        //  headers
        for (int i = 0; i < headers.length; i++) {
            cell.setPhrase(new Phrase(headers[i], getFontContent()));
            table.addCell(cell);
        }

    }


    public Font getFontTitle() {
        Font font = FontFactory.getFont(FontFactory.HELVETICA_BOLD);
        font.setSize(18);
        return font;
    }

    public Font getFontSubtitle() {
        Font font = FontFactory.getFont(FontFactory.HELVETICA);
        font.setSize(12);
        font.setStyle(Font.BOLD);
        return font;
    }

    public Font getFontContent() {
        Font font = FontFactory.getFont(FontFactory.HELVETICA);
        font.setSize(10);
        font.setStyle(Font.NORMAL);
        return font;
    }

    public void enterSpace(Document document) {
        Paragraph space = new Paragraph(" ", getFontSubtitle());
        space.setAlignment(Paragraph.ALIGN_LEFT);
        document.add(space);
    }


    // ----------------------
    // REPORT EXCEL
    // ----------------------

    public XSSFWorkbook workbook;
    public XSSFSheet sheet;

    public void newReportExcel() {
        workbook = new XSSFWorkbook();
    }

    public void newSheetExcel(String sheetName){
        this.sheet = this.workbook.createSheet(sheetName);
}

    public HttpServletResponse initResponseForExportExcel(HttpServletResponse response, String fileName) {
        response.setContentType("application/octet-stream");
        DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
        String currentDateTime = dateFormatter.format(new Date());
        String headerKey = "Content-Disposition";
        String headerValue = "attachment; filename=" + fileName + "_" + currentDateTime + ".xlsx";
        response.setHeader(headerKey, headerValue);
        return response;
    }
    public void writeInfo(String customer,String contract){

        org.apache.poi.ss.usermodel.Row row = this.sheet.getRow(0);
        CellStyle styleTitle = workbook.createCellStyle();
        XSSFFont title = workbook.createFont();
        title.setBold(true);
        title.setFontHeight(20);
        styleTitle.setFont(title);

        CellStyle styleValue = workbook.createCellStyle();
        XSSFFont value = workbook.createFont();;
        value.setFontHeight(20);
        styleValue.setFont(value);

        createCell(row,0,"Cliente:", styleTitle);
        createCell(row,1,customer, styleValue);
        createCell(row,2,"Contratto:", styleTitle);
        createCell(row,3,contract, styleTitle);


    }

    public void writeTableHeaderExcel(String titleName, String[] headers) {

        // sheet
        org.apache.poi.ss.usermodel.Row row = this.sheet.createRow(0);
        CellStyle style = workbook.createCellStyle();
        XSSFFont font = workbook.createFont();
        font.setBold(true);
        font.setFontHeight(20);
        style.setFont(font);
        style.setAlignment(HorizontalAlignment.CENTER);

        // title
        createCell(row, 0, titleName, style);
        sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, headers.length - 1));
        font.setFontHeightInPoints((short) 10);

        // header
        row = sheet.createRow(1);
        font.setBold(true);
        font.setFontHeight(16);
        style.setFont(font);
        for (int i = 0; i < headers.length; i++) {
            createCell(row, i, headers[i], style);
        }
    }

    public void createCell(org.apache.poi.ss.usermodel.Row row, int columnCount, Object value, CellStyle style) {
        sheet.autoSizeColumn(columnCount);
        org.apache.poi.ss.usermodel.Cell cell = row.createCell(columnCount);
        if (value instanceof Integer) {
            cell.setCellValue((Integer) value);
        } else if (value instanceof Double) {
            cell.setCellValue((Double) value);
        } else if (value instanceof Boolean) {
            cell.setCellValue((Boolean) value);
        } else if (value instanceof Long) {
            cell.setCellValue((Long) value);
        } else if(value instanceof String) {
            cell.setCellValue((String) value);
        }else if(value instanceof Date) {
            cell.setCellValue(value.toString());
        }

        cell.setCellStyle(style);
    }

    public CellStyle getFontContentExcel() {
        CellStyle style = workbook.createCellStyle();
        XSSFFont font = workbook.createFont();
        font.setFontHeight(14);
        style.setFont(font);
        return style;
    }

}


