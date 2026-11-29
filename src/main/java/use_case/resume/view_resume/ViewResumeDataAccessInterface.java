package use_case.resume.view_resume;

import entity.Resume;
import java.util.List;

/**
 * The DAO interface for the View Resume Use Case.
 */
public interface ViewResumeDataAccessInterface {

    /**
     * Returns the list of all Resumes.
     */
    List<Resume> findAll();
}