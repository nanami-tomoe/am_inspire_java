import lgcns.domain.oop.LgTV;
import lgcns.domain.oop.SamsungTV;
import lgcns.domain.oop.factory.BeanFactory;
import lgcns.domain.oop.util.Tv;

public class TvApp {
    
    public static void main(String[] args) {

        BeanFactory factory = BeanFactory.getInstance();
        Tv tv = factory.getBrand("lg");
        
        tv.powerOn(); 
        tv.powerOff();
        
    }
}
