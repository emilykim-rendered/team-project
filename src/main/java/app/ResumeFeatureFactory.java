package app;

import data_access.InMemoryResumeDataAccessObject;

import interface_adapter.ViewManagerModel;
import interface_adapter.resume.ResumeBuilderViewModel;
import interface_adapter.resume.CompletedResumeViewModel;
import interface_adapter.resume.SavedResumeViewModel;

import interface_adapter.resume.create_resume.CreateResumeController;
import interface_adapter.resume.create_resume.CreateResumePresenter;

import interface_adapter.resume.import_resume.ImportResumeController;
import interface_adapter.resume.import_resume.ImportResumePresenter;

import interface_adapter.resume.view_resume.ViewResumeController;
import interface_adapter.resume.view_resume.ViewResumePresenter;

import interface_adapter.resume.delete_resume.DeleteResumeController;
import interface_adapter.resume.delete_resume.DeleteResumePresenter;

import use_case.resume.create_resume.CreateResumeInteractor;
import use_case.resume.import_resume.ImportResumeInteractor;
import use_case.resume.view_resume.ViewResumeInteractor;
import use_case.resume.delete_resume.DeleteResumeInteractor;

import view.ResumeBuilderView;
import view.CompletedResumeView;
import view.SavedResumeView;

/**
 * Factory for creating and connecting the Resume feature, including the
 * navigation between its three screens.
 */
public class ResumeFeatureFactory {

  /**
   * CardLayout name for the saved-resumes (home) screen.
   */
  public static final String SAVED_VIEW = "saved resumes";
  /**
   * CardLayout name for the resume builder screen.
   */
  public static final String BUILDER_VIEW = "resume builder";
  /**
   * CardLayout name for the completed-resume screen.
   */
  public static final String COMPLETED_VIEW = "completed resume";

  private final ResumeBuilderView resumeBuilderView;
  private final CompletedResumeView completedResumeView;
  private final SavedResumeView savedResumeView;

  private final ViewResumeController viewResumeController;

  public ResumeFeatureFactory(ViewManagerModel viewManagerModel) {

    // 1. Create the shared data access object.
    InMemoryResumeDataAccessObject resumeDataAccessObject =
        new InMemoryResumeDataAccessObject();

    // 2. Create the ViewModels.
    ResumeBuilderViewModel resumeBuilderViewModel =
        new ResumeBuilderViewModel();

    CompletedResumeViewModel completedResumeViewModel =
        new CompletedResumeViewModel();

    SavedResumeViewModel savedResumeViewModel =
        new SavedResumeViewModel();

    // 3. Create the presenters.
    CreateResumePresenter createResumePresenter =
        new CreateResumePresenter(
            resumeBuilderViewModel,
            completedResumeViewModel);

    ImportResumePresenter importResumePresenter =
        new ImportResumePresenter(
            resumeBuilderViewModel,
            completedResumeViewModel);

    ViewResumePresenter viewResumePresenter =
        new ViewResumePresenter(savedResumeViewModel);

    DeleteResumePresenter deleteResumePresenter =
        new DeleteResumePresenter(savedResumeViewModel);

    // 4. Create the interactors.
    CreateResumeInteractor createResumeInteractor =
        new CreateResumeInteractor(
            resumeDataAccessObject,
            createResumePresenter);

    ImportResumeInteractor importResumeInteractor =
        new ImportResumeInteractor(
            resumeDataAccessObject,
            importResumePresenter);

    ViewResumeInteractor viewResumeInteractor =
        new ViewResumeInteractor(
            resumeDataAccessObject,
            viewResumePresenter);

    DeleteResumeInteractor deleteResumeInteractor =
        new DeleteResumeInteractor(
            resumeDataAccessObject,
            deleteResumePresenter);

    // 5. Create the controllers.
    CreateResumeController createResumeController =
        new CreateResumeController(createResumeInteractor);

    ImportResumeController importResumeController =
        new ImportResumeController(importResumeInteractor);

    this.viewResumeController =
        new ViewResumeController(viewResumeInteractor);

    DeleteResumeController deleteResumeController =
        new DeleteResumeController(deleteResumeInteractor);

    // 6. Create the views.
    resumeBuilderView =
        new ResumeBuilderView(resumeBuilderViewModel);

    completedResumeView =
        new CompletedResumeView(completedResumeViewModel);

    savedResumeView =
        new SavedResumeView(savedResumeViewModel);

    // 7. Inject controllers into the views.
    resumeBuilderView.setCreateResumeController(
        createResumeController);

    resumeBuilderView.setImportResumeController(
        importResumeController);

    savedResumeView.setDeleteResumeController(
        deleteResumeController);

    // 8. Wire navigation. Views never reference each other directly;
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