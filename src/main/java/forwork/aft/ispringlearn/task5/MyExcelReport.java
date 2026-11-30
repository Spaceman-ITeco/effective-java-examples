package forwork.aft.ispringlearn.task5;

public class MyExcelReport implements ExcelReport{
    private final String reportName;
    public String getReportName() {
        return reportName;
    }

    MyExcelReport(String reportName)
    {this.reportName=reportName;}
    @Override
    public void generateExcel() {System.out.println("Excel report " + getReportName() + " is printed");}
}
