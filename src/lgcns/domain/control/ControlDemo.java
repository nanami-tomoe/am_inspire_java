package lgcns.domain.control;

import lgcns.domain.user.UserRequestDTO;

public class ControlDemo {
    

    public void operator() {
        System.out.println(">>> 반환 X, 매개변수 X");
        System.out.println(">>> 산술연산자 +, -, *, /, %, +=, -=, *=, /= etc...");
        System.out.println(">>> 증감연산자 ++, --");
        System.out.println(">>> 삼항연산자 (조건식) ? true : false"); 
        System.out.println(">>> 논리연산자 &, |, !, &&, ||"); 
        System.out.println(">>> 관계연산자 >, >=, <, <=, ==, !="); 
    }

    public boolean register(String email, String password, String name) {
        System.out.println(">>> 회원가입 요청 /register"); 
        System.out.println(">>> params eamil    = "+email);
        System.out.println(">>> params password = "+password);
        System.out.println(">>> params name     = "+name);
        return false ;
    }
    public boolean register(UserRequestDTO user) {
        System.out.println(">>> 회워가입 요청 /register"); 
        System.out.println(">>> params eamil    = "+user.getEmail());
        System.out.println(">>> params password = "+user.getPassword());
        System.out.println(">>> params name     = "+user.getName()); 
        return false ;
    }
    /*
    Quiz)
    - 매개변수 값의 범위는 1 ~ 3
    - 1 : 금도끼, 2: 은도끼, 3: 쇠도끼
    - 나무꾼이 자기의 도끼를 1번이라고 한다면? -> '거짓말 하는구나' 메시지 반환
    - 나무꾼이 자기의 도끼를 2번이라고 한다면? -> '또 거짓말 하는구나' 메시지 반환
    - 나무꾼이 자기의 도끼를 3번이라고 한다면? -> '정직하구나 너에게 모든 도끼를 주겠다' 메시지 반환
    */
    public String woodMan(int number) {
        String str = null ;
        if( number >= 1 && number <= 3 ) {
            System.out.println(">>> 산신령이 나타나서 네 도끼가 몇번이냐라고 묻는다."); 
            if( number == 1) {
                System.out.println(">>> 나무꾼의 대답은 1번");
                str = "거짓말 하는구나"; 
            }else if(number == 2) {
                System.out.println(">>> 나무꾼의 대답은 2번");
                str = "또 거짓말 하는구나"; 
            }else {
                System.out.println(">>> 나무꾼의 대답은 3번");
                str = "정직하구나 너에게 모든 도끼를 주겠다";     
            }
        } else {
            str = "정확한 숫자를 입력하세요(1 ~ 3)" ;
        }
        return str ; 
    }
    public String woodManSwitch(int number) {
        String str = null ;
        if( number >= 1 && number <= 3 ) {
            System.out.println(">>> 산신령이 나타나서 네 도끼가 몇번이냐라고 묻는다."); 
            
            // switch ~ case 
            // byte, short, int, String ,Enum 
            switch( number ) {
                case 1 : 
                    System.out.println(">>> 나무꾼의 대답은 1번");
                    str = "거짓말 하는구나"; 
                    break ; 
                case 2 :
                    System.out.println(">>> 나무꾼의 대답은 2번");
                    str = "또 거짓말 하는구나"; 
                    break ;
                case 3 : 
                    System.out.println(">>> 나무꾼의 대답은 3번");
                    str = "정직하구나 너에게 모든 도끼를 주겠다";     
                    break ;
                default :
                    break ;
            }

        } else {
            str = "정확한 숫자를 입력하세요(1 ~ 3)" ;
        }
        return str ; 
    }

    public String woodManTernary(int number) {
        String str = null ;
        if( number >= 1 && number <= 3 ) {
            System.out.println(">>> 산신령이 나타나서 네 도끼가 몇번이냐라고 묻는다."); 
            
            str = (number == 1) ? "거짓말을 하는구나" 
                : (number == 2) ? "또 거짓말을 하는구나" 
                : "정직하구나 너에게 모든 도끼를 주겠다" ; 

            
        } else {
            str = "정확한 숫자를 입력하세요(1 ~ 3)" ;
        }

        return str ; 
    }

    /*
    Quiz)
    - 합격의 조건?
    - 세 과목의 점수가 각각 40점이상이면서(&&)
    - 평균 60점 이상이면 '합격' 아니면 '불합격'
    */
    public String passOrNonPass(int kor, int eng, int math) {

        String str = null ;  

        double avg = (kor+eng+math) / 3 ;
        str =   ((avg >= 60) && (kor>=40 && eng>=40 && math>=40)) ?  
                "합격" : "불합격" ; 

        return str ;
        
    }

}
