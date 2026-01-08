package lgcns.domain.user;

public class Teacher {

    public String   name ;
    public int      age ;
    public String   mbti ;
    public String   birthPlace ;
    public boolean  isMarriage ;

    // overloading => 
    // 매개변수의 갯수와 타입을 달리해서 여러개 정의되는 것     

    // Default Constructor
    public Teacher(){
    }
    
    // Special Constructor 
    public Teacher(String name, int age, String mbti, String birthPlace, boolean isMarriage){
        this.name       = name ;
        this.age        = age ;
        this.mbti       = mbti ;
        this.birthPlace = birthPlace ;
        this.isMarriage = isMarriage ;
    }

}

