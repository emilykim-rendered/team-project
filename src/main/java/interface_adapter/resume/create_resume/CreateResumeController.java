package interface_adapter.resume.create_resume;

import use_case.resume.create_resume.CreateResumeInputBoundary;
import use_case.resume.create_resume.CreateResumeInputData;

/**
 * Controller for the Create Resume use case.
 */
public class CreateResumeController {

  private final CreateResumeInputBoundary createResumeUseCase;

  public CreateResumeController(
      CreateResumeInputBoundary createResumeUseCase) {
    this.createResumeUseCase = createResumeUseCase;
  }

  /**
   * Executes the Create Resume use case.
   * @param name the name of the resume being generated
   * @param pdf the generated PDF bytes
   */
  public void createResume(String name, byte[] pdf) {
    CreateResumeInputData inputData =
        new CreateResumeInputData(name, pdf);

    createResumeUseCase.execute(inputData);
  }
}
