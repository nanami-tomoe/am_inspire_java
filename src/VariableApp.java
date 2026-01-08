import test.variable.Variable;

public class VariableApp {
    
    /*
    변수(Variable)
    - 선언위치 : 멤버변수, 지역변수
    - 타입 : 기본타입, 참조타입
        - 기본 : 값을 담는 그릇 
            - 숫자형
                - 정수 : byte, short, int, long
                - 실수 : float, double
                - 문자 : char('')
            - 문자열 : String("") 
            - 논리형 : boolean 

        - 참조 : 기본타입이 아닌 모든 것 (주소값을 담는 그릇) 
    */

    public static void main(String[] args) {
        System.out.println("2026 화이팅!!!");  

        // 변수 선언
        int      year        = 2026 ;  
        String   msg         = "화이팅!!" ;
        char     gender      = 'm'; 
        boolean  isMarriage  = true ;
        double   height      = 177.8 ;
        
        // 변수 사용
        System.out.println(year);
        System.out.println(msg);
        System.out.println(gender);
        System.out.println(isMarriage);
        System.out.println(height);  

        System.out.println(">>>> 객체 생성 및 구성요소 접근하기"); 
        /*
        - 객체(instance)생성방법
        - new 연산자를 이용한 생성자(Constructor)호출 
        - 생성된 객체는 변수에 담아서 구성요소에 접근할 수 있음. 
        */   
        
        Variable instance = new Variable(); 
        System.out.println("address - "+instance);
        System.out.println("생성된 인스턴스 소유의 변수 => "+instance.memberVar);
        System.out.println("생성된 인스턴스 소유의 메서드 => ");
        instance.play();

        

    }

}
