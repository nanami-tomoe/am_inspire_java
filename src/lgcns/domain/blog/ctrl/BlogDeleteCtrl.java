package lgcns.domain.blog.ctrl;

import lgcns.domain.blog.domain.dto.BlogRequestDTO;
import lgcns.domain.blog.service.BlogService;
import lombok.Builder;

// @Builder
public class BlogDeleteCtrl {

    private BlogService service ; 
    public BlogDeleteCtrl(){
    }
    public BlogDeleteCtrl(BlogService service){
        this.service = service ; 
    }

    public int delete(int id) {
        System.out.println(">>> ctrl delete"); 
        return service.delete(id) ;  
    }
    
}
