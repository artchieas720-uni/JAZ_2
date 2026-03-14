package pl.pjatk.artszc;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

@Service
public class FacadeService {


    private final List<HandlerServiceInterface> handlerServiceInterfaces;


    @Value("${app.environment}")
    private String environment;

    public FacadeService(
            List<HandlerServiceInterface> handlerServiceInterfaces) {

        this.handlerServiceInterfaces = handlerServiceInterfaces;
    }

    public void wybierz() {
        handlerServiceInterfaces.stream()
                .filter(e -> e.key().equals(environment))
                .findFirst()
                .ifPresent(h -> h.komunikat());

    }


}
