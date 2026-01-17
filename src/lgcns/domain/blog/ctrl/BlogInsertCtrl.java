package lgcns.domain.blog.ctrl;

import lgcns.domain.blog.domain.dto.BlogRequestDTO;
import lgcns.domain.blog.service.BlogService;
import lombok.Builder;

public class BlogInsertCtrl {
    
    private BlogService service ; 
    public BlogInsertCtrl(){
    }
    public BlogInsertCtrl(BlogService service){
        this.service = service ; 
    }
    
    public int insert(BlogRequestDTO request) {
        System.out.println(">>> ctrl insert"); 
        return service.insert(request);
    }

}
