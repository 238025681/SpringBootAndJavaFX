package bg.elkabel.low.controller;

import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import bg.elkabel.low.events.ChangePageEvent;
import bg.elkabel.low.services.Pages;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import net.rgielen.fxweaver.core.FxmlView;

@Component
@FxmlView("container.fxml")
public class TableViewController {

@FXML
    private Button calculatorBtn;

    @FXML
    private BorderPane container;

    @FXML
    private Button data_btn;

    @FXML
    private Button home_btn;

    @FXML
    private Button tableViewCloseBtn;



    private final ApplicationContext applicationContext;

    public TableViewController(ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }

    @FXML
    public void initialize() {
        tableViewCloseBtn.setOnAction(e -> {
            close();
        });
        calculatorBtn
                .setOnAction(e -> {
                    applicationContext.publishEvent(new ChangePageEvent(Pages.PAGE_ONE, container));
                });
        data_btn.setOnAction(e -> {
            applicationContext.publishEvent(new ChangePageEvent(Pages.PAGE_TWO, container));
        });
        home_btn.setOnAction(e -> {
            applicationContext.publishEvent(new ChangePageEvent(Pages.PAGE_THREE, container));
        });
    }

    public void close() {
        System.exit(0);
    }

}