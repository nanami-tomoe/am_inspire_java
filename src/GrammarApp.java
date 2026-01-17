import java.util.ArrayList;
import java.util.List;

public class GrammarApp {
    
    
    public static void main(String[] args) {
        /*
        casting(형변환)
        - 묵시적 형변환(upCasting), 명시적 형변환(downCasting)
        - 정수형 : int , 실수형 : double 
        */

        // byte x = 10 , y = 10 , result = 0 ; 
        // result = (byte)(x+y) ; 
        // System.out.println( result ); 

        // char letterA = 'A' , letterB = 'B' ; 
        // System.out.println((char)65);
        // System.out.println((char)66);
        // System.out.println((char) (letterA + letterB) ); 
        
        // float floatValue = (float)3.12 ;  
        // System.out.println( floatValue ); 

        // char [] charAry = new char[10] ; 
        // charAry[0] = 65 ; 
        // System.out.println( charAry[0] );  


        // String str01 = "jslim" ; 
        // String str02 = "jslim" ; 
        // if( str01 == str02) {
        //     System.out.println("str01 == str02");
        // }
        // if( str01.equals(str02) ) {
        //     System.out.println("str01.equals(str02)");
        // }

        // Stream API 
        List<String> list = new ArrayList<>();
        list.add("jslim"); list.add("lgncs"); list.add("inspire"); 
        List<String> result = list.stream()
                                .filter(str -> str.length() > 5)
                                .map(String::toUpperCase)
                                .toList() ; 
        System.out.println(">>> stream print ");
        result.stream()
            .forEach( System.out::println );


    }
}
