package pl.pjatk.artszc;

import org.springframework.stereotype.Component;

@Component
public class ProdService implements HandlerServiceInterface {
    @Override
    public void komunikat() {
        System.out.println( "Hello ProdService");
    }

    @Override
    public String key() {
        return "2";
    }
}
