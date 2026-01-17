package lgcns.domain.blog.ctrl;

import java.util.List;

import lgcns.domain.blog.domain.dto.BlogRequestDTO;
import lgcns.domain.blog.domain.dto.BlogResponseDTO;
import lgcns.domain.blog.service.BlogService;
import lombok.Builder;


public class BlogListCtrl {
    
    private BlogService service ; 
    public BlogListCtrl(){
    }
    public BlogListCtrl(BlogService service){
        this.service = service ; 
    }
    
    public List<BlogResponseDTO> list() {
        System.out.println(">>> ctrl list"); 
        return service.list(); 
    }

}
