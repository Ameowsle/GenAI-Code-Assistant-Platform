public class Prompt {
    private final CodingSession session;// belongs to 1 session ->final
    private final CodeLLM codeLLM;// directed Assoziation: 1 model->final, but codeLLM doesnt know him ->no prompt in CodeLLM class
    private final Artifact artifact; // produces 1 artifact, at beginning 0->final

    // Voll-Konstruktor (falls das Artifact bereits existiert)
    public Prompt(CodingSession session, CodeLLM codeLLM, String programmingLanguage, int qualityScore, double timeStamp) {
        if (session == null) throw new IllegalArgumentException("Prompt must belong to exactly one CodingSession.");
        if (codeLLM == null) throw new IllegalArgumentException("Prompt must have exactly one CodeLLM.");
        this.session = session;
        this.codeLLM = codeLLM;
        this.artifact =  new Artifact(this, programmingLanguage, qualityScore, timeStamp); //artifact
    }
    //to get the artifact over the coding session
    Artifact getArtifact() {
        return artifact;
    }

}
