import lgcns.domain.ary.AryDemo;
import lgcns.domain.user.UserRequestDTO;
import lgcns.domain.user.UserResponseDTO;

public class AryApp {
    
    public static void main(String[] args) {
        /*
        Array(배열) 
        - 고정길이
        - 단일타입만 
        - 참조타입
        - 0 ~ 
        - length 
        - []
        */
        
        String [] ary = new String[10] ;  
        ary[0] = "jslim" ; 
        for(int idx = 0 ; idx < ary.length ; idx++) {
            System.out.println( ary[idx] ); 
        }
        System.out.println(">>> enhanced loop~"); 
        for(String data : ary) {
            System.out.println(data); 
        }
        ////////////////////////////////////////////////////////
        UserResponseDTO user = UserResponseDTO.builder()
                                .email("jslim@naver.com")
                                .password("1234")
                                .name("jslim")
                                .build() ;
        System.out.println(user.getEmail() ); 

        UserResponseDTO [] userAry = new UserResponseDTO[10] ; 
        userAry[0] = user ;  
        
        for(int idx = 0 ; idx < userAry.length ; idx++) {
            if( userAry[idx] == null) {
                break ;
            }
            System.out.println( userAry[idx].getEmail() ); 
        }

        for(UserResponseDTO data : userAry) {
            if( data != null) {
                System.out.println(data.getEmail());     
            }
            
        }

        //////////
        AryDemo demo = new AryDemo() ;
        demo.insertTable("jslim@naver.com", "1234", "jslim");
        demo.insertTable("test@naver.com", "1234", "test");
        demo.insertTable("admin@naver.com", "1234", "admin");
                                
        UserRequestDTO [] resultAry = demo.getUsers() ;    
        System.out.println(">>> result");     
        for(UserRequestDTO data : resultAry) {
            if( data != null) {
                System.out.println( data.getEmail() );         
            }
            
        }
        
    }
}
