import java.io.IOException;

import lgcns.domain.exception.ExceptionDemo;

public class ExceptionApp {
    
    public static void main(String[] args) {
        /*
        예외를 만날 수 있는 시점
        - 컴파일 시점(checked exception) - IOException
        - 런타임 시점(unchecked exception)  - RuntimeExcption

        Exception : 예기치 못한 상황
        Exception Handling 
        try {
        
        }catch() {
        
        }finally {
        
        }
        >>> 실무
        Try.of(함수형 인테페이스) 
        */

        ExceptionDemo demo = new ExceptionDemo();
        System.out.println(">>> main start");
        try{
            
            // demo.printAry();
            // System.out.println("inner try block"); 

            // demo.readString();
            demo.tryOf();

        } catch(Exception e) {
            e.printStackTrace();
        } finally {
            System.out.println("예외 여부와 상관없이 실행되는 블럭");
        }

        System.out.println(">>> main end"); 
    }
}
