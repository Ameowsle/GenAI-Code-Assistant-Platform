import java.util.List;

public class CodingSession {

    private final SoftwareProject project; //1 COMPOSITION!
    private final Developer owner; //1 owner
    private final List<Developer> participants;//0..*
    private final List<Prompt> prompts; //0..* Komposition on side of session
    private final List<ToolIntegration> tools; //0..*

    public CodingSession(SoftwareProject project, Developer owner, List<Developer> participants, List<Prompt> prompts, List<ToolIntegration> tools) {
        if (project == null) //compostion!
            throw new IllegalArgumentException("CodingSession must belong to exactly one SoftwareProject (1).");
        if (owner == null) //must have an owner
            throw new IllegalArgumentException("CodingSession must have exactly one owner (1).");
        this.project = project;
        this.owner = owner;
        this.participants = participants; // darf leer sein
        this.prompts = prompts;           // darf leer sein
        this.tools = tools;               // darf leer sein

        // Spiegeln der Beziehungen auf Developer-Seite (nur intern, nötig für Konsistenz)
        owner.addOwnedSessionInternal(this);
        for (Developer d : participants) {
            if (d != null) d.addParticipatedSessionInternal(this);
        }
    }
    public Prompt createPrompt(CodeLLM model, String programmingLanguage, int qualityScore, double timeStamp) {
        if (model == null) throw new IllegalArgumentException("CodeLLM must not be null (1).");
        Prompt p = new Prompt(this, model, programmingLanguage, qualityScore, timeStamp);
        prompts.add(p); // 0..* Liste
        return p;
    }
    //to generate the artifact function
    public Artifact generateArtifact(CodeLLM model, String programmingLanguage, int qualityScore, double timeStamp) {
        Prompt p = createPrompt(model, programmingLanguage, qualityScore, timeStamp);
        return p.getArtifact();
    }
}