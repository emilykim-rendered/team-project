package use_case.resume.view_resume;

import entity.Resume;
import java.util.List;

/**
 * Interactor for the View Resume use case.
 */
public class ViewResumeInteractor implements ViewResumeInputBoundary {

  private final ViewResumeDataAccessInterface resumeDataAccessObject;
  private final ViewResumeOutputBoundary outputBoundary;

  /**
   * Constructs the interactor.
   *
   * @param resumeDataAccessObject the DAO used to fetch the resumes
   * @param outputBoundary the presenter to notify of the result
   */
  public ViewResumeInteractor(
      ViewResumeDataAccessInterface resumeDataAccessObject,
      ViewResumeOutputBoundary outputBoundary) {
    this.resumeDataAccessObject = resumeDataAccessObject;
    this.outputBoundary = outputBoundary;
  }

  @Override
  public void execute() {
    List<Resume> resumes = resumeDataAccessObject.findAll();

    ViewResumeOutputData outputData =
        new ViewResumeOutputData(resumes);

    outputBoundary.prepareSuccessView(outputData);
  }
}
