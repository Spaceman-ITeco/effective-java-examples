package forwork.aft.ispringlearn.task5;

public class Main {
    public static void main(String[] args){

        PdfReport pdfReport = new MyPdfReport("Отчет за март: ");
        pdfReport.generatePdf();
        ExcelReport excelReport = new MyExcelReport("Отчет о выполнении: ");
        excelReport.generateExcel();

    }
}
