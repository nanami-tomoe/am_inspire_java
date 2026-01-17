package lgcns.domain.blog.service;

import java.util.List;
import java.util.Optional;

import lgcns.domain.blog.dao.BlogMapper;
import lgcns.domain.blog.domain.dto.BlogRequestDTO;
import lgcns.domain.blog.domain.dto.BlogResponseDTO;
import lombok.Builder;


public class BlogService {
    
    private BlogMapper dao ; 
    public BlogService(){
        dao = new BlogMapper();
    }
    
    public int insert(BlogRequestDTO request) {
        System.out.println(">>> service insert"); 
        return dao.insert(request) ;
    }
    public List<BlogResponseDTO> list() {
        System.out.println(">>> service list"); 
        return dao.list();
    }
    public List<BlogResponseDTO> search(String writer) {
        System.out.println(">>> service search"); 
        return dao.search(writer);  
    }

    public Optional<BlogResponseDTO> read(int id) {
        System.out.println(">>> service read"); 
        return  dao.findById(id) ;  
    }

    public int delete(int id) {
        System.out.println(">>> service delete"); 
        return dao.delete(id) ; 
    }

    public int update(BlogRequestDTO request) {
        System.out.println(">>> service update"); 
        return dao.update(request) ;  
    }
}
