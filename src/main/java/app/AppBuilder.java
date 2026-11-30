package app;

import interface_adapter.ViewManagerModel;
import java.awt.CardLayout;
import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import view.CompletedResumeView;
import view.ResumeBuilderView;
import view.SavedResumeView;
import view.ViewManager;

/**
 * Composition root for the Resume feature: wires the three resume
 * screens into one window, sharing navigation through a ViewManagerModel
 * and CardLayout instead of each view knowing about the others. (incomplete)
 */
public final class AppBuilder {

  private final JPanel views = new JPanel();
  private final CardLayout cardLayout = new CardLayout();
  private final ViewManagerModel viewManagerModel = new ViewManagerModel();

  /**
   * Constructs the builder and prepares the shared CardLayout panel.
   * */
  public AppBuilder() {
    views.setLayout(cardLayout);
    views.setPreferredSize(new Dimension(900, 650));
  }

  /**
   * Assembles the Resume feature and returns a ready-to-show window.
   */
  public JFrame build() {
    ResumeFeatureFactory resumeFeatureFactory =
        new ResumeFeatureFactory(viewManagerModel);

    SavedResumeView savedResumeView = resumeFeatureFactory.getSavedResumeView();
    ResumeBuilderView resumeBuilderView = resumeFeatureFactory.getResumeBuilderView();
    CompletedResumeView completedResumeView = resumeFeatureFactory.getCompletedResumeView();

    views.add(savedResumeView, ResumeFeatureFactory.SAVED_VIEW);
    views.add(resumeBuilderView, ResumeFeatureFactory.BUILDER_VIEW);
    views.add(completedResumeView, ResumeFeatureFactory.COMPLETED_VIEW);

    // Listens to viewManagerModel and calls cardLayout.show(...).
    new ViewManager(views, cardLayout, viewManagerModel);

    viewManagerModel.setState(ResumeFeatureFactory.SAVED_VIEW);
    viewManagerModel.firePropertyChanged();

    // Load any previously saved resumes before the home screen is shown.
    resumeFeatureFactory.getViewResumeController().execute();

    JFrame frame = new JFrame("Resume Manager");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setContentPane(views);
    frame.pack();
    frame.setLocationRelativeTo(null);
    return frame;
  }

  /**
   * Launches the Resume Manager application.
   *
   * @param args unused command-line arguments
   */
  public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> new AppBuilder().build().setVisible(true));
  }
}