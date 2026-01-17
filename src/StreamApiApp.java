import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;

import lgcns.domain.blog.domain.dto.BlogRequestDTO;
import lgcns.domain.blog.domain.dto.BlogResponseDTO;
import lgcns.domain.function.InspireFunction;

public class StreamApiApp {
    
    public static void main(String[] args) {
        /*
        Collection - Java Stream(코드의 가독성, 병렬처리, 유지보수 향상)

        - 함수형 인터페이스 : 가질 수 있는 메서드가 딱 하나인 경우 
            - Supplier  : 매개변수가 없고 반환값만 가지고 있는 형태
            - Function  : 매개변수가 있고 반환값을 가지고 있는 형태
            - Consumer  : 매개변수가 있고 반환값을 가지고 있지않는 형태
            - Predicate : 매개변수가 있고 반환값을 Boolean 형태
        
        - Stream API 
            - 원본데이터의 소스를 변경 X 
            - 일회용(한번 사용하면 재사용 X)
            - 병렬처리가능하여 실행 속도가 빠름
            - 작업을 내부에서 반복처리(람다식 필요함!!) 

        - 람다식
            - 익명의 형태를 가지는 이름없는 메서드 
        (매개변수) -> {실행문} 

        - Optional : NPE 회피하기 위한 목적으로 사용  
            - 어떤 메서드가 null을 반환할지 확신할 수 없거나 
            - null 처리를 놓쳐서 발생하는 예외를 피하고자 할 때 
            주의사항)
            - 메서드의 반환타입으로 사용(전역변수 X, 매개변수 X)
            - 의도에 맞게 사용하시라( null 할당 X)
        */

        InspireFunction lambdaFunc =  (x,y) -> x > y ? x : y ;
        System.out.println( lambdaFunc.max(100, 200) );
        
        InspireFunction lambdaSumFunc =  (x,y) -> x + y;
        System.out.println( lambdaSumFunc.max(100, 200) );

        System.out.println(">>> Supplier "); 
        Supplier<String> supplier = () -> "inspire" ;
        System.out.println( supplier.get() ); 

        System.out.println();
        System.out.println(">>> Consumer "); 
        Consumer<String> consumer = (str) -> System.out.println( str.split(" ")[0] ) ;  
        consumer
            .andThen(x -> System.out.println(x) ) 
            .accept("lgcns inspire"); 
            

        System.out.println();
        System.out.println(">>> Function ");
        Function<String, Integer> function = (str) -> str.length() ; 
        int len = function.apply("jslim lgcns inspire") ;
        System.out.println( len ); 
        
        System.out.println();
        System.out.println(">>> Predicate ");
        Predicate<String> predicate =  (str) -> str.equals("lgcns") ; 
        System.out.println( predicate.test("lgcns") );  

        System.out.println();
        System.out.println(">>> Stream API"); 
        
        List<String> brands = Arrays.asList("samsung", "lg", "python", "java") ;
        /* 
        List<String> result = new ArrayList<>();
        for(String str : brands) {
            if( str.length() > 2 ) {
                result.add(str) ;
            }
        }
        */
        brands.stream()
            .filter(str -> str.length() > 2 ) 
            .sorted()
            .forEach(System.out::println);  


        /* 
        Stream<String> stream = brands.stream();        
        stream.forEach( (str) -> {
            System.out.println(str) ; 
        }); 
        */

        System.out.println();
        brands.stream()
            .forEach(str -> System.out.println(str)); 

        
        System.out.println();

        List<BlogRequestDTO> lst = Arrays.asList(
                                            BlogRequestDTO.builder().writer("jslim").build(),
                                            BlogRequestDTO.builder().writer("lgcns").build(),
                                            BlogRequestDTO.builder().writer("inspire").build());
        System.out.println();
        System.out.println(">>> map ");
        List<String> writers = lst.stream()
                                .map(BlogRequestDTO::getWriter)     
                                .toList() ;
        writers.stream().forEach(System.out::println); 

        System.out.println();    
        System.out.println(">>> filter ");
        List<BlogRequestDTO> filtered = lst.stream()
                                        .filter(obj -> obj.getWriter().length() > 5 )
                                        .toList();

                                        
        filtered.stream().forEach(System.out::println); 

                                
        System.out.println();
        System.out.println(">>> Optional"); 

        Optional<String> op01 = Optional.of("jslim") ;
        if( op01.isPresent() ) {
            System.out.println( op01.get() ); 
        }

        Optional<BlogResponseDTO> op02 = Optional.empty() ;
        if( op02.isPresent() ) {
            System.out.println( op02.get().getTitle() ); 
        } else {
            System.out.println("npe"); 
        }
        System.out.println(">>> end "); 


            
    }
}
