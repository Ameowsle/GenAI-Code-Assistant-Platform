import java.util.ArrayList;
import java.util.List;


public class Platform {
    private final List<CodeLLM> codeLLMs;
    private final List<SoftwareProject> projects;
    private final List<ToolIntegration> toolIntegrations;

    public Platform() {
        this.codeLLMs = new ArrayList<>();
        this.projects = new ArrayList<>();
        this.toolIntegrations = new ArrayList<>();
    }

    public Platform(List<CodeLLM> codeLLMs, List<SoftwareProject> projects, List<ToolIntegration> toolIntegrations) {
        if (codeLLMs == null || codeLLMs.size() < 2)  throw new IllegalArgumentException("Platform must have at least two CodeLLMs.");
        this.codeLLMs = codeLLMs;
        if (projects == null) throw new IllegalArgumentException("Projects list must not be null (0..* allowed).");
        if (toolIntegrations == null) throw new IllegalArgumentException("ToolIntegrations list must not be null (0..* allowed).");
        this.projects = projects;
        this.toolIntegrations = toolIntegrations;
    }

    public void addCodeLLM(CodeLLM m) {
        if (m == null) throw new IllegalArgumentException("CodeLLM must not be null.");
        this.codeLLMs.add(m);
    }

    public void addProject(SoftwareProject p) {
        if (p == null) throw new IllegalArgumentException("Project must not be null.");
        this.projects.add(p);
    }

}
