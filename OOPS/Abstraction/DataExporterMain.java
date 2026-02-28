import java.util.List;

abstract class DataExporter {
    boolean validate(List<String> data) {
        // Return false and print "Export failed: No data to export." if data is null or empty
        if(data.size() == 0){
            System.out.println("Export failed: No data to export.");
            return false;
        }
        // Return true and print "Validation passed. Exporting N records." otherwise
        else{
            System.out.println("Validation passed. Exporting " + data.size() + " records.");
            return true;
        }
        // return true;
    }

    abstract void export(List<String> data);
}

class CSVExporter extends DataExporter {
    @Override
    void export(List<String> data) {
        // Call validate(data) first. If validation fails, return early.
        if(!validate(data)){
            return;
        }
        else{
            System.out.println("CSV: " + String.join(",", data));
        }
        // Otherwise, print CSV format: "CSV: Alice,Bob,Charlie"
        // Hint: use String.join(",", data)
    }
}

class JSONExporter extends DataExporter {
    @Override
    void export(List<String> data) {
        // Call validate(data) first. If validation fails, return early.
        // Otherwise, print JSON array format: JSON: ["Alice", "Bob", "Charlie"]
        if(!validate(data)){
            return;
        }
        else{
            System.out.println("JSON: [\"" + String.join("\", \"", data) + "\"]");
        }
    }
}

public class DataExporterMain {
    public static void main(String[] args) {
        DataExporter csv = new CSVExporter();
        csv.export(List.of("Alice", "Bob", "Charlie"));

        System.out.println();

        DataExporter json = new JSONExporter();
        json.export(List.of("Alice", "Bob", "Charlie"));

        System.out.println();

        csv.export(List.of()); // Should fail validation
    }
}