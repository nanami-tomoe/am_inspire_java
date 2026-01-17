package lgcns.domain.blog.factory;

import java.util.HashMap;
import java.util.Map;

import lgcns.domain.blog.ctrl.BlogDeleteCtrl;
import lgcns.domain.blog.ctrl.BlogInsertCtrl;
import lgcns.domain.blog.ctrl.BlogListCtrl;
import lgcns.domain.blog.ctrl.BlogReadCtrl;
import lgcns.domain.blog.ctrl.BlogSearchCtrl;
import lgcns.domain.blog.ctrl.BlogUpdateCtrl;
import lgcns.domain.blog.service.BlogService;

/*
Singleton 
- 무분별한 인스턴스 생성을 방지
- 문법
    - 생성자의 접근제어자를 private 
    - 자기 자신의 타입을 반환하는 메서드를 static
- 각 컨트롤러 객체를 생성하고 키, 값으로 Map 관리
*/
public class BlogFactory {
    
    private static BlogFactory  instance ; 
    private Map<String, Object> map ;
    private BlogService         service ; 

    private BlogFactory() {
        map = new HashMap<>();
        service = new BlogService();
        map.put("insert",   new BlogInsertCtrl(service) ) ; 

        // 추후 가각의 컨트롤러를 추가
        map.put("list",     new BlogListCtrl(service) ) ; 
        map.put("search",   new BlogSearchCtrl(service) ) ; 
        map.put("read",     new BlogReadCtrl(service) ) ; 
        map.put("delete",   new BlogDeleteCtrl(service) ) ; 
        map.put("update",   new BlogUpdateCtrl(service) ) ; 
        

    }

    public static BlogFactory getInstance() {
        if(instance == null) {
            instance = new BlogFactory() ; 
        }
        return instance ;
    }

    public Object getBlogBean(String requestPath){
        return map.get(requestPath);
    }
}
