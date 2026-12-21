package bg.elkabel.low.tools;

import org.springframework.stereotype.Component;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

@Component 
public class GeometryTool {

    public void shakingRectangle(Parent root,  Stage stage) {
        root.setOnMousePressed(event -> {
            stage.setOpacity(0.65);
            root.setOnMouseDragged(dragEvent -> {
                stage.setX(dragEvent.getScreenX() - event.getSceneX());
                stage.setY(dragEvent.getScreenY() - event.getSceneY());
            });

        });
        root.setOnMouseReleased(ev -> {
            stage.setOpacity(1);
        });
        stage.initStyle(StageStyle.TRANSPARENT);
        stage.setScene(new Scene(root));
        stage.show();
    }
}
