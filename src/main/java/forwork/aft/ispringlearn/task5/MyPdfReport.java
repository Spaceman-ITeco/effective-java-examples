package forwork.aft.ispringlearn.task5;

public class MyPdfReport implements PdfReport {

    private final String reportName;
    public String getReportName() {
        return reportName;
    }
    MyPdfReport (String reportName)
    {this.reportName=reportName;}


    @Override
    public void generatePdf() {
        System.out.println("PDF report " + getReportName() + " is printed");
    }
}
