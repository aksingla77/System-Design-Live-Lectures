package slide22_dry_kiss_yagni.yagni;

import java.util.ArrayList;
import java.util.List;

class Report {
    private final List<String[]> rows = new ArrayList<>();

    void addRow(String... cells) {
        rows.add(cells);
    }

    List<String[]> getRows() {
        return rows;
    }
}
