import lgcns.domain.oop.sub.StudentDTO;
import lgcns.domain.oop.sub.TeacherDTO;
import lgcns.domain.oop.sup.PersonDTO;

public class OopApp {
    
    public static void main(String[] args) {

        
        PersonDTO stu = StudentDTO.builder()
                            .ssn("2026")
                            .name("jslim")
                            .age(20)
                            .address("seoul")
                            .build() ;
        System.out.println( stu.personInfo() ); 
        // System.out.println( stu.stuInfo() ) ; 

        PersonDTO tea = TeacherDTO.builder()
                            .subject("java")
                            .name("jslim")
                            .age(20)
                            .address("seoul")
                            .build() ;
        System.out.println( tea.personInfo() ); 
        // System.out.println( tea.teaInfo() ) ; 

        PersonDTO [] perAry = new PersonDTO[10] ; 
        // 자동 형변환으로 자식타입 -> 부모타입으로 변환되어서 가능
        // 런타임시점에 타입체크를 도와주는 논리연산자 : instanceof
        perAry[0] = stu ;
        perAry[1] = tea ;
        for(PersonDTO per : perAry) {
            if(per == null) {
                break ;
            }
            if( per instanceof StudentDTO ) {
                System.out.println( ((StudentDTO)per).stuInfo() ); 
            } else {
                System.out.println( ((TeacherDTO)per).teaInfo() ); 
            }
        }

        System.out.println();
        System.out.println(">>>> overriding "); 
        for(PersonDTO per : perAry) {
            if(per == null) {
                break ;
            }
            System.out.println( per.personInfo() ); 
        }

        

    }
}
