package pl.pjatk.artszc;

import org.springframework.stereotype.Component;

@Component
public class QaService implements HandlerServiceInterface{
    @Override
    public void komunikat() {
        System.out.println("Hello QaService");
    }
    @Override
    public String key() {
        return "3";
    }
}
