import java.util.List;
// MIGHT derive from GeneralAIModel
//keine Referenz auf Prompt (weil die Assoziation gerichtet ist → Prompts kennen CodeLLM, nicht umgekehrt).
//ein finales Attribut für die Platform (Whole), da das „1“-Ende fix ist
public class CodeLLM extends GeneralAIModel{
    private final Platform platform;
    private String uniqueName;
    private int version;
    private int tokenLimit;
    private String[] supportedLanguages;


    public CodeLLM(double latency, double model_size, Platform platform, String uniqueName, int version, int tokenLimit, String[] supportedLanguages) {
        super(latency, model_size);
        if (platform == null) {
            throw new IllegalArgumentException("CodeLLM must belong to exactly one Platform.");
        }
        this.platform = platform;
        this.uniqueName= uniqueName;
        this.version=version;
        this.tokenLimit=tokenLimit;
        this.supportedLanguages= supportedLanguages;
    }

}
