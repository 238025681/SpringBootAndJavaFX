package bg.elkabel.low.events;

import org.springframework.context.ApplicationEvent;

import bg.elkabel.low.services.Pages;
import javafx.scene.layout.BorderPane;
import lombok.Getter;

public class ChangePageEvent extends ApplicationEvent {

    @Getter 
    private Pages page;
    @Getter 
    private BorderPane source;

    public ChangePageEvent(Pages page, BorderPane source) {
        super(source);
        this.page = page;
        this.source = source;
    }

    

}
