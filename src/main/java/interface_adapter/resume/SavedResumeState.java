package interface_adapter.resume;

import entity.Resume;

import java.util.ArrayList;
import java.util.List;

/**
 * The State information representing the saved resumes screen.
 */
public class SavedResumeState {

  private List<Resume> resumes = new ArrayList<>();
  private String error = "";

  public SavedResumeState() {
  }

  public SavedResumeState(SavedResumeState copy) {
    this.resumes = new ArrayList<>(copy.resumes);
    this.error = copy.error;
  }

  public List<Resume> getResumes() {
    return new ArrayList<>(resumes);
  }

  public void setResumes(List<Resume> resumes) {
    this.resumes = new ArrayList<>(resumes);
  }

  public String getError() {
    return error;
  }

  public void setError(String error) {
    this.error = error;
  }
}
