import java.util.Scanner;

import lgcns.domain.blog.view.BlogView;

public class BlogApp {
    
    public static void main(String[] args) {

        // @Builder 방식의 참조타입 멤버변수 주입방식
        // BlogView view = BlogView.builder()
        //                 .scan(new Scanner(System.in))
        //                 .build();

        // new 객체생성 방법
        BlogView view = new BlogView();
        view.mainMenu() ; 

    }
}
