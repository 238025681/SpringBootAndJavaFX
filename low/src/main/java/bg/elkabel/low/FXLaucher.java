package bg.elkabel.low;

import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.GenericApplicationContext;

import bg.elkabel.low.events.StartProjectEvent;
import javafx.application.Application;
import javafx.application.HostServices;
import javafx.application.Platform;
import javafx.stage.Stage;

public class FXLaucher extends Application {

    ConfigurableApplicationContext context;

    @Override
    public void init()  {
        ApplicationContextInitializer<GenericApplicationContext> initializer = context -> {
            context.registerBean(Application.class, () -> FXLaucher.this);
            context.registerBean(Parameters.class, this::getParameters);
            context.registerBean(HostServices.class, this::getHostServices);
        };
        this.context = new SpringApplicationBuilder()
                .sources(LowApplication.class)
                .initializers(initializer)
                .run(getParameters().getRaw().toArray(new String[0]));
    }

    @Override
    public void start(Stage stage) throws Exception {
        this.context.publishEvent(new StartProjectEvent(stage));

    }

    @Override
    public void stop() throws Exception {
        this.context.close();
        Platform.exit();
        
    }
}
