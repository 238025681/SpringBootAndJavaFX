package bg.elkabel.low.listeners;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;
import bg.elkabel.low.events.ChangePageEvent;
import net.rgielen.fxweaver.core.FxWeaver;

@Component
public class ChangePageEventListener implements ApplicationListener<ChangePageEvent> {

    private final FxWeaver fxWeaver;
    private final String pagesHomePackage;

    ChangePageEventListener(FxWeaver fxWeaver, @Value("${pages.home.package}") String pagesHomePackage) {
        this.fxWeaver = fxWeaver;
        this.pagesHomePackage = pagesHomePackage;
    }

    @Override
    public void onApplicationEvent(ChangePageEvent event) {

        try {

            event.getSource().setCenter(fxWeaver.loadView(Class.forName(pagesHomePackage + event.getPage().page())));

        } catch (ClassNotFoundException e) {
            System.out.println(pagesHomePackage + event.getPage().page());
        }

    }

}
