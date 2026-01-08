import java.util.Scanner;

import lgcns.domain.control.ControlDemo;
import lgcns.domain.user.UserRequestDTO;

public class ControlApp {
    

    public static void main(String[] args) {

        ControlDemo instance = new ControlDemo();
        instance.operator(); 

        // System.out.println(">>> 회원가입 폼"); 
        // Scanner scan = new Scanner(System.in); 
        // System.out.print(">>> 이메일 입력 : ");
        // String email = scan.nextLine();

        // System.out.print(">>> 패스워드 입력 : ");
        // String password = scan.nextLine();

        // System.out.print(">>> 이름 입력 : ");
        // String name = scan.nextLine();

        // case 01. 
        // boolean flag = instance.register(email, password, name);

        // case 02. : dto 
        // UserRequestDTO user = new UserRequestDTO(email, password, name);
        // boolean flag = instance.register(user); 
        // if(flag) {
        //     System.out.println(">>> 정상적으로 가입되었습니다.");
        // }else {
        //     System.out.println(">>> 문제발생!!");
        // }

        // String result = instance.woodMan(4);
        // System.out.println( result ); 

        String result = instance.passOrNonPass(100, 100, 50) ; 
        System.out.println( result );         
    }

}
