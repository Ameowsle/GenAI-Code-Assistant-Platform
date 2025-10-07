import java.util.List;

public class ToolIntegration {
    private final Platform tracker;
    private List<CodingSession> codingsession;

    public ToolIntegration(Platform platform, List<CodingSession> codingsession) {
        if (platform == null)
            throw new IllegalArgumentException("ToolIntegration must be tracked by exactly one Platform (1).");
        this.tracker = platform;
        this.codingsession = codingsession;
    }
}
