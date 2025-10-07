public class EvaluationProces {
    private final Developer evaluator;  // von einem Developer manuell vergeben
    private final Artifact artifact;// genau ein Artifact
    private int correctness;
    private int readability;
    private int performance;


    // weil 1 artifact zu 1 developer gehört
    public EvaluationProces(Developer evaluator, Artifact artifact,
                      int correctness, int readability, int performance) {
        if (evaluator == null || artifact == null) throw new IllegalArgumentException();
        this.evaluator = evaluator;
        this.artifact = artifact;
        this.correctness = correctness;
        this.readability = readability;
        this.performance = performance;
    }
}
