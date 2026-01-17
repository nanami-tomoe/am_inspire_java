package lgcns.domain.blog.ctrl;

import lgcns.domain.blog.domain.dto.BlogRequestDTO;
import lgcns.domain.blog.service.BlogService;
import lombok.Builder;

// @Builder
public class BlogUpdateCtrl {
    
    private BlogService service ; 
    public BlogUpdateCtrl(){
    }
    public BlogUpdateCtrl(BlogService service){
        this.service = service ; 
    }

    public int update(BlogRequestDTO request) {
        System.out.println(">>> ctrl update"); 
        return service.update(request) ;  
    }
}
