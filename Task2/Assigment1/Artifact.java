import java.util.ArrayList;
import java.util.List;

public class Artifact {
    private  String programmingLanguage;
    private  int qualityScore;
    private  double timeStamp;
    private final Prompt prompt; // Komposition: existiert nicht ohne Prompt
    private final List<SoftwareProject> linkedProjects = new ArrayList<>();

    public Artifact(Prompt prompt, String programmingLanguage, int qualityScore, double timeStamp) {
        this.prompt = prompt;
        this.programmingLanguage = programmingLanguage;
        this.qualityScore = qualityScore;
        this.timeStamp = timeStamp;
    }
    //artifact can be linked to projects
    public void linkToProject(SoftwareProject project) {
        if (!linkedProjects.contains(project)) {
            linkedProjects.add(project);
        }
    }

}