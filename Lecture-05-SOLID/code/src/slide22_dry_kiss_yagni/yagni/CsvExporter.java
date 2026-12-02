package slide22_dry_kiss_yagni.yagni;

// Asked for: export to CSV. That's all we build.
// No Exporter interface, no PdfExporter, XmlExporter or ExcelExporter until someone asks.
class CsvExporter {
    String export(Report report) {
        StringBuilder csv = new StringBuilder();
        for (String[] row : report.getRows()) {
            csv.append(String.join(",", row)).append("\n");
        }
        return csv.toString();
    }
}
