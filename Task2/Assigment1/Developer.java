import java.util.List;

public class Developer {
    private final List<SoftwareProject> projects;           // 0..*
    private final List<CodingSession> ownedSessions;        // 0..*
    private final List<CodingSession> participatedSessions; // 0..*
    private final List<EvaluationProces> evaluations;             // 0..*

    public Developer(List<SoftwareProject> projects, List<CodingSession> ownedSessions,
                     List<CodingSession> participatedSessions, List<EvaluationProces> evaluations) {
        if (projects == null)
            throw new IllegalArgumentException("Projects list must not be null (0..* allowed).");
        if (ownedSessions == null)
            throw new IllegalArgumentException("Owned sessions list must not be null (0..* allowed).");
        if (participatedSessions == null)
            throw new IllegalArgumentException("Participated sessions list must not be null (0..* allowed).");
        if (evaluations == null)
            throw new IllegalArgumentException("Evaluations list must not be null (0..* allowed).");

        this.projects = projects;
        this.ownedSessions = ownedSessions;
        this.participatedSessions = participatedSessions;
        this.evaluations = evaluations;
    }

    //can evaluate an artifact
    public EvaluationProces evaluate(Artifact artifact, int correctness, int readability, int performance) {
        if (artifact == null)
            throw new IllegalArgumentException("Artifact must not be null.");
        EvaluationProces e = new EvaluationProces(this, artifact, correctness, readability, performance);
        evaluations.add(e);
        return e;
    }
 //can be removed and added to a project
    void addProjectInternal(SoftwareProject p) {
        if (p != null && !projects.contains(p)) projects.add(p);
    }
    void removeProjectInternal(SoftwareProject p) {
        projects.remove(p);
    }

    //can be an owner
    void addOwnedSessionInternal(CodingSession s) {
        if (s != null && !ownedSessions.contains(s)) ownedSessions.add(s);
    }
//can participate
    void addParticipatedSessionInternal(CodingSession s) {
        if (s != null && !participatedSessions.contains(s)) participatedSessions.add(s);
    }

    void removeParticipatedSessionInternal(CodingSession s) {
        participatedSessions.remove(s);
    }
}
