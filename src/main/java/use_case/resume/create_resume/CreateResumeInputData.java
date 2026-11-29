package use_case.resume.create_resume;

/**
 * Stores the input data for creating a resume.
 */
public class CreateResumeInputData {

    private final String name;
    private final byte[] pdf;

    public CreateResumeInputData(String name, byte[] pdf) {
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