package use_case.resume.import_resume;

import java.time.LocalDate;

/**
 * Stores the output data for importing a resume.
 */
public class ImportResumeOutputData {

    private final String id;
    private final String name;
    private final LocalDate date;

    public ImportResumeOutputData(String id, String name, LocalDate date) {
        this.id = id;
        this.name = name;
        this.date = date;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LocalDate getDate() {
        return date;
    }
}
