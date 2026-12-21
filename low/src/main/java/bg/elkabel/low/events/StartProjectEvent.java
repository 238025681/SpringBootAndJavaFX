package bg.elkabel.low.events;

import org.springframework.context.ApplicationEvent;

import javafx.stage.Stage;
import lombok.Getter;

public class StartProjectEvent extends ApplicationEvent {

    @Getter
    private final Stage stage;

    public StartProjectEvent(Stage stage) {
        super(stage);
        this.stage = stage;
    }

}
