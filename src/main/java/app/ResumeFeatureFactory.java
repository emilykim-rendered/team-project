package app;

import data_access.InMemoryResumeDataAccessObject;
import interface_adapter.ViewManagerModel;
import interface_adapter.resume.CompletedResumeViewModel;
import interface_adapter.resume.ResumeBuilderViewModel;
import interface_adapter.resume.SavedResumeViewModel;
import interface_adapter.resume.create_resume.CreateResumeController;
import interface_adapter.resume.create_resume.CreateResumePresenter;
import interface_adapter.resume.delete_resume.DeleteResumeController;
import interface_adapter.resume.delete_resume.DeleteResumePresenter;
import interface_adapter.resume.import_resume.ImportResumeController;
import interface_adapter.resume.import_resume.ImportResumePresenter;
import interface_adapter.resume.view_resume.ViewResumeController;
import interface_adapter.resume.view_resume.ViewResumePresenter;
import use_case.resume.create_resume.CreateResumeInteractor;
import use_case.resume.delete_resume.DeleteResumeInteractor;
import use_case.resume.import_resume.ImportResumeInteractor;
import use_case.resume.view_resume.ViewResumeInteractor;
import view.CompletedResumeView;
import view.ResumeBuilderView;
import view.SavedResumeView;

/**
 * Factory for creating and connecting the Resume feature, including the
 * navigation between its three screens.
 */
public class ResumeFeatureFactory {

  /** CardLayout name for the saved-resumes (home) screen. */
  public static final String SAVED_VIEW = "saved resumes";
  /** CardLayout name for the resume builder screen. */
  public static final String BUILDER_VIEW = "resume builder";
  /** CardLayout name for the completed-resume screen. */
  public static final String COMPLETED_VIEW = "completed resume";

  private final ResumeBuilderView resumeBuilderView;
  private final CompletedResumeView completedResumeView;
  private final SavedResumeView savedResumeView;

  private final ViewResumeController viewResumeController;

  /**
   * Builds the Resume feature and wires its navigation.
   *
   * @param viewManagerModel shared navigation state for the whole app
   */
  public ResumeFeatureFactory(ViewManagerModel viewManagerModel) {

    // 1. Create the shared data access object. The factory (composition
    // root) is the one place allowed to know the concrete DAO type;
    // each interactor below still only sees its own narrow interface.
    InMemoryResumeDataAccessObject resumeDataAccessObject =
        new InMemoryResumeDataAccessObject();

    // 2. Create the ViewModels.
    ResumeBuilderViewModel resumeBuilderViewModel =
        new ResumeBuilderViewModel();

    CompletedResumeViewModel completedResumeViewModel =
        new CompletedResumeViewModel();

    SavedResumeViewModel savedResumeViewModel =
        new SavedResumeViewModel();

    // 3. Create the View presenter and interactor right away: they are
    // each used immediately below to build this.viewResumeController.
    ViewResumePresenter viewResumePresenter =
        new ViewResumePresenter(savedResumeViewModel);

    // 4. Create the View interactor right away: it is used immediately
    // below to build the field this.viewResumeController.
    ViewResumeInteractor viewResumeInteractor =
        new ViewResumeInteractor(
            resumeDataAccessObject,
            viewResumePresenter);

    this.viewResumeController =
        new ViewResumeController(viewResumeInteractor);

    // 5. Create the views.
    resumeBuilderView =
        new ResumeBuilderView(resumeBuilderViewModel);

    completedResumeView =
        new CompletedResumeView(completedResumeViewModel);

    savedResumeView =
        new SavedResumeView(savedResumeViewModel);

    // 6. Create each remaining presenter, interactor and controller
    // right where they are injected, so there is no gap between
    // declaring a variable and using it.
    resumeBuilderView.setCreateResumeController(
        new CreateResumeController(
            new CreateResumeInteractor(
                resumeDataAccessObject,
                new CreateResumePresenter(
                    resumeBuilderViewModel, completedResumeViewModel))));

    resumeBuilderView.setImportResumeController(
        new ImportResumeController(
            new ImportResumeInteractor(
                resumeDataAccessObject,
                new ImportResumePresenter(
                    resumeBuilderViewModel, completedResumeViewModel))));

    savedResumeView.setDeleteResumeController(
        new DeleteResumeController(
            new DeleteResumeInteractor(
                resumeDataAccessObject,
                new DeleteResumePresenter(savedResumeViewModel))));

    // 7. Wire navigation. Views never reference each other directly;
    // they only call back into the app layer through these callbacks
    // and through the ViewManagerModel, which the ViewManager (built
    // in AppBuilder) turns into CardLayout.show(...) calls.
    savedResumeView.setOnOpenBuilder(() ->
        goTo(viewManagerModel, BUILDER_VIEW));

    resumeBuilderView.setOnBack(() ->
        refreshSavedResumesAndGoTo(viewManagerModel));

    completedResumeView.setOnBack(() ->
        refreshSavedResumesAndGoTo(viewManagerModel));

    completedResumeView.setOnSave(() ->
        refreshSavedResumesAndGoTo(viewManagerModel));

    // A successful Create or Import populates CompletedResumeViewModel;
    // when that happens, show the completed-resume screen.
    completedResumeViewModel.addListener(() ->
        goTo(viewManagerModel, COMPLETED_VIEW));
  }

  private void refreshSavedResumesAndGoTo(ViewManagerModel viewManagerModel) {
    viewResumeController.execute();
    goTo(viewManagerModel, SAVED_VIEW);
  }

  private static void goTo(ViewManagerModel viewManagerModel, String viewName) {
    viewManagerModel.setState(viewName);
    viewManagerModel.firePropertyChanged();
  }

  public ResumeBuilderView getResumeBuilderView() {
    return resumeBuilderView;
  }

  public CompletedResumeView getCompletedResumeView() {
    return completedResumeView;
  }

  public SavedResumeView getSavedResumeView() {
    return savedResumeView;
  }

  public ViewResumeController getViewResumeController() {
    return viewResumeController;
  }
}