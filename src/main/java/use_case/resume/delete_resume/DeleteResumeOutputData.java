package use_case.resume.delete_resume;

/**
 * Stores the output data for deleting a resume.
 */
public class DeleteResumeOutputData {

    private final String id;

    public DeleteResumeOutputData(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}
