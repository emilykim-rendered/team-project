package interface_adapter.resume;

import java.util.ArrayList;
import java.util.List;

/**
 * The View Model for the Resume Builder View.
 */
public class ResumeBuilderViewModel {

  public static final String TITLE_LABEL = "Resume Builder";
  public static final String NAME_LABEL = "Resume Name";
  public static final String GENERATE_BUTTON_LABEL = "Generate Resume";
  public static final String IMPORT_BUTTON_LABEL = "Import PDF";

  private final List<ResumeBuilderViewModelListener> listeners =
      new ArrayList<>();

  private ResumeBuilderState state = new ResumeBuilderState();

  public ResumeBuilderState getState() {
    return state;
  }

  public void setState(ResumeBuilderState state) {
    this.state = state;
  }

  public void addListener(ResumeBuilderViewModelListener listener) {
    listeners.add(listener);
  }

  public void notifyListeners() {
    for (ResumeBuilderViewModelListener listener : listeners) {
      listener.stateChanged();
    }
  }
}
