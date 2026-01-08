package test.variable;

public class Variable {

    /*
    - 생성자 == constructor
    - like a method(반환타입 X, 메서드이름이 반드시 클래스이름)  
    - 객체 생성시 호출되는 메서드로 멤버를 초기화하는 역할이 대부분 
    */
    public Variable() {
    }

    /*
    - 변수선언 문법
    [접근지정자] [타입] [변수명] = literal value ; 
    - public, private
    */
    public String memberVar = "클래스 전역에서 사용할 수 있는 변수" ; 

    /*
    - 메서드선언 문법
    [접근지정자] [반환타입] [메서드명] ([매개변수]) {
    
    }
    */
    public void play() {
        System.out.println("[debug] >>>> play() "); 
    }

}
