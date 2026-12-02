package slide22_dry_kiss_yagni.yagni;

public class Main {
    public static void main(String[] args) {
        Report report = new Report();
        report.addRow("Name", "Sales");
        report.addRow("Asha", "12000");
        report.addRow("Ravi", "9500");
        System.out.print(new CsvExporter().export(report));
    }
}
