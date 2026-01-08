import lgcns.domain.oop.service.OopService;
import lgcns.domain.oop.sup.PersonDTO;
import lgcns.domain.oop.util.DivisionFlag;

public class OopFrontApp {
    
    public static void main(String[] args) {
        OopService service = new OopService();
        
        System.out.println(">>> 객체 생성");
        service.makePer(DivisionFlag.STU, "jslim", 20, "seoul", "2026");
        service.makePer(DivisionFlag.TEA, "admin", 20, "seoul", "java");

        System.out.println(); 
        System.out.println(">>> 전체 출력");
        PersonDTO [] ary = service.getAry() ;
        for(PersonDTO per : ary) {
            if(per == null) {
                break ;
            }
            System.out.println( per.personInfo() ); 
        }

        System.out.println(); 
        System.out.println(">>> 찾기"); 
        PersonDTO findPer = service.findPer("test");
        if( findPer != null) {
            System.out.println( findPer.personInfo() );
        } else {
            System.out.println(">>> Error!! Not Found"); 
        }
        


        
    }
}
