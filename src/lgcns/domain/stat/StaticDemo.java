package lgcns.domain.stat;

public class StaticDemo {

    private int x = 0 ; 
    private static int y = 0 ;

    public static void commonUtils() {
        System.out.println(">>> 공통 기능구현");
        
        // error
        // x = 10 ;
    }

    public void instanceParts() {
        System.out.println(">>> 인스턴스 기능구현");

        // access ok 
        // y = 10 ;
    }

}
