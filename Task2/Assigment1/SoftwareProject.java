import java.util.List;

public class SoftwareProject {
    private final Platform platform;
    private final List<Developer> developers;   // 1..*
    private final List<CodingSession> sessions; // 0..*

    public SoftwareProject(Platform platform, List<Developer> developers, List<CodingSession> sessions, List<Artifact> linkedArtifacts) {
        this.platform = platform;
        if (developers.isEmpty())
            throw new IllegalArgumentException("A SoftwareProject must have at least one Developer (1..*).");
        this.developers = developers;
        this.sessions = sessions;
    }
    public void addDeveloper(Developer d) {
        if (!developers.contains(d)) {
            developers.add(d);
            d.addProjectInternal(this);
        }
    }

    public void removeDeveloper(Developer d) {
        developers.remove(d);
        d.removeProjectInternal(this);
    }

    public CodingSession createSession(Developer owner) {
        if (owner == null) throw new IllegalArgumentException("Owner must not be null (1).");
        //this is the instance project, which we use when calling this method
        CodingSession session= new CodingSession(this, owner, new java.util.ArrayList<>(), new java.util.ArrayList<>(), new java.util.ArrayList<>());//constructor call from coding session
        return session;
    }
}
