package bg.elkabel.low.listeners;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

import bg.elkabel.low.controller.MainController;
import bg.elkabel.low.events.StartProjectEvent;
import bg.elkabel.low.tools.GeometryTool;
import javafx.scene.Parent;
import javafx.stage.Stage;
import net.rgielen.fxweaver.core.FxWeaver;

@Component
public class StartProjectEventListener implements ApplicationListener<StartProjectEvent> {

    private final String projectName;
    private final FxWeaver fxml;
    private final GeometryTool tools;

    StartProjectEventListener(@Value("${project.name}") String projectName, FxWeaver fxml, GeometryTool tools) {

        this.projectName = projectName;
        this.fxml = fxml;
        this.tools = tools;

    }

    @Override
    public void onApplicationEvent(StartProjectEvent event) {
        // Handle the event here

        // Load the FXML file and set it as the scene for the stage
        Stage stage = event.getStage();
        Parent root = fxml.loadView(MainController.class);
        stage.setTitle(projectName);
        tools.shakingRectangle(root, stage);

    }

}
