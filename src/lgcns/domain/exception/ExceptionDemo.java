package lgcns.domain.exception;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import io.vavr.control.Try;

public class ExceptionDemo {
    
    private String [] strAry = {"jslim", "admin", "test"} ; 

    public void printAry() throws ArrayIndexOutOfBoundsException {
        for(int idx=0 ; idx <= strAry.length ; idx++) {
            System.out.println( strAry[idx] ) ;
        }
    }

    public void readString() throws IOException { 
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in)); 
        System.out.print("숫자를 입력하세요 : "); 

        int number = Integer.parseInt(br.readLine()) ;  
        System.out.println( number ); 

    }

    public void tryOf() { 
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in)); 
        System.out.print("숫자를 입력하세요 : "); 
        
        String input = null ;
        try{
            input = br.readLine();
        }catch(Exception e) {
            e.printStackTrace();
        }
        
        // Vavr (value + variance) : Try
        int number = Try.of(() -> Integer.parseInt("123"))
                        .onFailure(e -> System.out.println("error"))
                        .getOrElse(-1) ; 

        // int number = Integer.parseInt(input);
        System.out.println( number ); 

    }
}
