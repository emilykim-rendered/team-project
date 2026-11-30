package use_case.resume.create_resume;

import entity.Resume;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Interactor for the Create Resume use case.
 */
public class CreateResumeInteractor implements CreateResumeInputBoundary {

  private final CreateResumeDataAccessInterface resumeDataAccessObject;
  private final CreateResumeOutputBoundary outputBoundary;

  /**
   * Constructs the interactor.
   *
   * @param resumeDataAccessObject the DAO used to persist the resume
   * @param outputBoundary the presenter to notify of the result
   */
  public CreateResumeInteractor(
      CreateResumeDataAccessInterface resumeDataAccessObject,
      CreateResumeOutputBoundary outputBoundary) {
    this.resumeDataAccessObject = resumeDataAccessObject;
    this.outputBoundary = outputBoundary;
  }

  @Override
  public void execute(CreateResumeInputData inputData) {

    if (inputData.getName() == null || inputData.getName().isBlank()) {
      outputBoundary.prepareFailView("Resume name cannot be empty.");
      return;
    }

    byte[] pdf = inputData.getPdf();

    if (pdf.length < 5
        || pdf[0] != '%'
        || pdf[1] != 'P'
        || pdf[2] != 'D'
        || pdf[3] != 'F'
        || pdf[4] != '-') {
      outputBoundary.prepareFailView("Invalid PDF file.");
      return;
    }

    String id = UUID.randomUUID().toString();
    String name = inputData.getName();
    LocalDate date = LocalDate.now();

    Resume resume = new Resume(id, name, date, pdf);

    resumeDataAccessObject.save(resume);

    CreateResumeOutputData outputData =
        new CreateResumeOutputData(id, name, date);

    outputBoundary.prepareSuccessView(outputData);
  }
}
