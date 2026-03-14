package pl.pjatk.artszc;

import org.springframework.stereotype.Component;

@Component
public class DevService  implements HandlerServiceInterface{
    @Override
    public void komunikat() {
        System.out.println( "Hello DevService");
    }

    @Override
    public String key() {
        return "1";
    }
}
