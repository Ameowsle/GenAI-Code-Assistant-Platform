import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<CodeLLM> llms = new ArrayList<>();
        llms.add(null);
        llms.add(null);


        List<SoftwareProject> projects = new ArrayList<>();
        List<ToolIntegration> toolIntegrations = new ArrayList<>();

        Platform platform = new Platform(llms, projects, toolIntegrations);

        String[] langsA = new String[] { "Java", "Python" };
        String[] langsB = new String[] { "JavaScript", "TypeScript" };

        CodeLLM llmA = new CodeLLM(120.0, 7000.0, platform, "CodeLLM-A", 1, 8192, langsA);

        CodeLLM llmB = new CodeLLM(90.0, 13000.0, platform, "CodeLLM-B", 2, 16384, langsB);

        llms.set(0, llmA);
        llms.set(1, llmB);

        List<SoftwareProject> devProjects = new ArrayList<>();
        List<CodingSession> ownedSessions = new ArrayList<>();
        List<CodingSession> participatedSessions = new ArrayList<>();
        List<EvaluationProces> evaluations = new ArrayList<>();
        Developer dev = new Developer(devProjects, ownedSessions, participatedSessions, evaluations);

        //add develooper
        List<Developer> projectDevelopers = new ArrayList<>();
        projectDevelopers.add(dev);
        List<CodingSession> projectSessions = new ArrayList<>();


        List<Artifact> linkedArtifactsPlaceholder = new ArrayList<>();

        SoftwareProject project = new SoftwareProject(platform, projectDevelopers, projectSessions, linkedArtifactsPlaceholder);

        projects.add(project);

        // create a session
        CodingSession session = project.createSession(dev);

        Prompt prompt = session.createPrompt(llmA, "java", 0,100.0);
        System.out.println("OK: Platform with 2 CodeLLMs, 1 Project, 1 Session, 1 Prompt (Artifact generated).");
        System.out.println(platform);
    }

}