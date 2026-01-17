import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Vector;

import lgcns.domain.generic.Status;
import lgcns.domain.oop.sub.StudentDTO;
import lgcns.domain.oop.sub.TeacherDTO;
import lgcns.domain.oop.sup.PersonDTO;
import lgcns.domain.user.UserRequestDTO;

public class CollectionApp {
    
    public static void main(String[] args) {
        /*
        Collection API
        - List(중복허용, 순서존재, 객체를 요소로 갖는다, 가변길이)
        - Set(중복 X , 순서 X , 객체를 요소로 갖는다, 가변길이)

        - Map( {key : value} ) 

        Wrapper Class : (Boxing , UnBoxing) 
        8 primitive type : int -> Integer
        */

        System.out.println(">>> Array "); 
        int [] ary = new int[5] ; 
        ary[0]=10;ary[1]=20;ary[2]=30;ary[3]=40;ary[4]=50;
        // ary[5]=60;
        System.out.println(">>> length : "+ary.length ); 
        ary[2] = 0 ;
        System.out.println( Arrays.toString(ary) ); 

        System.out.println();
        System.out.println(">>> Collection API"); 
        
        // add(), get(), remove(), size() 
        List<Integer> list = new Vector<Integer>() ;  
        list.add(10) ; list.add(20) ; list.add(30) ; 
        System.out.println( list.toString() ); 
        for(int idx=0 ; idx < list.size() ; idx++) {
            int data = list.get(idx) ;
            System.out.println( data ); 
        }

        System.out.println(">>> dto "); 
        List<PersonDTO> perList = new ArrayList<>();
        TeacherDTO tea = TeacherDTO.builder()
                            .name("임정섭")
                            .age(20)
                            .address("seoul")
                            .subject("java")
                            .build() ;

        StudentDTO stu = StudentDTO.builder()
                            .name("나혜빈")
                            .age(20)
                            .address("seoul")
                            .ssn("2025")
                            .build() ;
        perList.add(tea);
        perList.add(stu);
        for(PersonDTO per : perList) {
            System.out.println( per.personInfo() ); 
        }
        
        System.out.println(">>> set "); 
        Set<String> set = new HashSet<>();
        set.add("jslim"); set.add("inspire"); set.add("lgcns");
        set.add("jslim");
        System.out.println( set );  

        Object [] setAry = set.toArray();
        for(Object obj : setAry) {
            System.out.println( obj ); 
        }

        System.out.println();
        System.out.println(">>> Map "); 
        Map<String, List<? extends PersonDTO>> map = new HashMap<>();

        List<PersonDTO> stuList = new ArrayList<>();
        stuList.add(stu);
        List<PersonDTO> teaList = new ArrayList<>();
        stuList.add(tea); 

        map.put("users", stuList);
        map.put("comments", teaList);

        System.out.println();
        System.out.println(">>>> 사용자 정의 Generics 문법"); 
        Status<Integer> errCode = new Status<>();
        errCode.setCode(200);
        System.out.println( errCode.getCode() ); 

        Status<String> errMsg = new Status<>();
        errMsg.setCode("리소스 생성완료");
        System.out.println( errCode.getCode() ); 
    }    
}