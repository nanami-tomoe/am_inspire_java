package lgcns.domain.blog.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import lgcns.domain.blog.domain.dto.BlogRequestDTO;
import lgcns.domain.blog.domain.dto.BlogResponseDTO;
import lombok.Builder;

/* 
Mybatis 이용한 DB 작업을 전담하는 객체 
@Mapper 
*/

public class BlogMapper {

    /*
    DAO(Data Access Object) : dbms와 CRUD 작업을 전담하는 역할
    매개변수로 전달되는 객체정보를 꺼내서 테이블에 입력하는 구문 
    SQL(Structure Query Language): DDL, DML, DCL, Select~ 
    - insert into table_name values(id, ?,?,?); 
    */

    private List<BlogRequestDTO> blogs ; 
    public BlogMapper() {
        blogs = new ArrayList<>();
    }

    public int  insert(BlogRequestDTO request) {
        System.out.println(">>> mapper insert"); 
        int result = 1 ; 
        
        request.setId(blogs.size()+1); 
        blogs.add(request);

        System.out.println(">>> list size : "+blogs.size() ); 
        return result ; 
    }

    public List<BlogResponseDTO> list() {
        System.out.println(">>> mapper list");  
        List<BlogResponseDTO> result = 
            blogs.stream()
                .map(BlogRequestDTO::toResponseDTO)
                .toList() ; 

        return result ; 
    }
    public List<BlogResponseDTO> search(String writer) {
        System.out.println(">>> mapper search"); 
        List<BlogResponseDTO> result = 
            blogs.stream()
                .filter(dto -> dto.getWriter().equals(writer) ) 
                .map(BlogRequestDTO::toResponseDTO)
                .toList() ; 
        return result ;
    }

    public Optional<BlogResponseDTO> findById(int id) {
        System.out.println(">>> mapper findById"); 
        // SQL : select * from table where id = ?   
        // stream.filter 
        Optional<BlogResponseDTO> result = 
            blogs.stream()
                .filter(obj -> obj.getId() == id ) 
                .map(BlogRequestDTO::toResponseDTO)
                .findFirst();   
        return result ; 
    }

    // 삭제
    public int delete(int id) {
        System.out.println(">>> mapper delete");
        boolean flag = blogs.removeIf(obj -> obj.getId() == id) ;
        if(flag) {
            return 1 ;
        }else {
            return 0 ;
        }
    }

    // 수정
    public int update(BlogRequestDTO request) {
        System.out.println(">>> mapper update"); 
        return blogs.stream()
                    .filter(obj -> obj.getId() == request.getId() )
                    .findFirst()
                    .map(obj -> {
                        obj.setTitle(request.getTitle());
                        obj.setContent(request.getContent());
                        return 1 ;
                    })
                    .orElse(0) ;
          
    }

}
