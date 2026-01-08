package lgcns.domain.oop.factory;

import lgcns.domain.oop.LgTV;
import lgcns.domain.oop.SamsungTV;
import lgcns.domain.oop.util.Tv;

public class BeanFactory {
    /*
    Singleton Pattern
    - 인스턴스를 1개로 유지하기 위한 문법
    - 생성자의 접근지정자를 private
    - 팩토리 내부에서 자기 자신의 객체를 생성하고 
    - 참조할 수 있도록 반환 
    */
    private static BeanFactory instance ;
    private Tv samsung ; 
    private Tv lg ; 

    private BeanFactory() {
        samsung = SamsungTV.getInstance() ; 
        lg = LgTV.getInstance() ;
    }

    public static BeanFactory getInstance() {
        if(instance == null) {
            instance = new BeanFactory();
        }
        return instance ;
     }
    
    public Tv getBrand(String brand) {
        if( brand.equalsIgnoreCase("lg")) {
            return lg ; 
        }else {
            return samsung;
        }
    }

}
