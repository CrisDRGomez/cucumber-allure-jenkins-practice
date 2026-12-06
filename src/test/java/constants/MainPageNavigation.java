package constants;

import lombok.Getter;

@Getter
public enum MainPageNavigation {
    SAMPLE_APP("Sample App");


    public final String label;

    MainPageNavigation(String label) {
        this.label = label;
    }
}
