package use_case.resume.import_resume;

/**
 * Stores the input data for importing a resume.
 */
public class ImportResumeInputData {

    private final String name;
    private final byte[] pdf;

    public ImportResumeInputData(String name, byte[] pdf) {
        this.name = name;
        this.pdf = pdf.clone();
    }

    public String getName() {
        return name;
    }

    public byte[] getPdf() {
        return pdf.clone();
    }
}
