package bg.elkabel.low.controller.pages;

import java.net.URL;
import java.util.ResourceBundle;

import org.springframework.stereotype.Component;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextField;
import net.rgielen.fxweaver.core.FxmlView;

@Component
@FxmlView("pageTwo.fxml")

public class PageTwo implements Initializable {

     @FXML
    private Button add_table_add_button;

    @FXML
    private Button add_table_delite_button;

    @FXML
    private TextField add_table_id;

    @FXML
    private TableColumn<?, ?> add_table_id_col;

    @FXML
    private TextField add_table_name;

    @FXML
    private TableColumn<?, ?> add_table_name_col;

    @FXML
    private TextField add_table_search;

    @FXML
    private Button add_table_update_button;

    

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        
    }

}
