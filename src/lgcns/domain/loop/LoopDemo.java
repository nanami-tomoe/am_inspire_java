package lgcns.domain.loop;

public class LoopDemo {
    /*

    반복구문이란? (for~, while~, do ~ while) 
    - 배열 또는 Collection API (List, Set, Map) 
    - 참조타입을 요소로 담는 경우가 대부분

    - 반복도중에 특정 조건에 만족했을 때 반복을 종료(break)하거나
    - 해당 조건만 스킵(continue)하는 작업 

    java - 8 Stream API 
    - lambda expression
    - 함수형 인터페이스(Supplier, Consumer, Function, Predicate) 

    */

    public int sumOneToTen(int start, int end) {
        int result = 0 ;
        for(int value = start ; value <= end ; value++) {
            result += value  ;
        }
        return result ; 
    }

    /*
    Quiz)
    - 1 ~ 100 사이의 난수를 발생시켜서 1 ~ 해당난수까지의 누적합을 계산하여 반환한다면?
    - argument X,
    - return type : int 
    - method name : sumRandom
    hint) Math.random() 참고!! 
    */

    public int sumRandom() {
        int result = 0 ; 

        int nan = (int)(Math.random() * 100) + 1 ; 
        System.out.println( nan ); 
        
        // for(int value = 1 ; value <= nan ; value++) {
        //     result += value  ;
        // }

        int value = 1 ; 
        while( value <= nan ) {
            result += value ;
            value++ ; 
        }

        return result ; 
    }

    public void printGugudan(int dan) {
        
        for(int idx = 1 ; idx <= 9 ; idx++) {
            System.out.printf("%d * %d = %d\t" , dan, idx , (dan*idx) ); 
        }

    }

    /*
    Quiz)
    - 3단까지만 출력하고 싶다면?

    */
    public void gugudan() {
        outer :
        for(int row = 2 ; row <= 9 ; row++) {
            System.out.printf("dan = %d" ,row);
            System.out.println();
            inner :
            for(int col = 1 ; col <=9 ; col++) {

                if( row == 5) {
                    break outer ; 
                }

                System.out.printf("%d * %d = %d\t" , row, col , (row*col) ); 


            }
            System.out.println(); 
        }
    }


    public void popStr(String str) {
        System.out.println(">>> params : "+str); 
        for(int idx = 0 ; idx < str.length() ; idx++) {
            System.out.print( str.charAt(idx)+"\t" );
        }    
    }


}

