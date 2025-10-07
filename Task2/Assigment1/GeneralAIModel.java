import java.util.LinkedList;
import java.util.List;

public abstract class GeneralAIModel {
    private double latency;
    private double model_size;

    public GeneralAIModel(double latency, double model_size){
        this.latency=latency;
        this.model_size=model_size;
    }
}
