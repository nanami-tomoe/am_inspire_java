package lgcns.domain.oop.sup;

import lombok.Getter;
import lombok.experimental.SuperBuilder;


// public > protected > default > private
@SuperBuilder
@Getter
public class PersonDTO {
    ///////////////////////////////////////////////////
    private String  name ;
    private int     age  ; 
    private String  address ;

    public String personInfo() {
        return "name = "+name+", age = "+age+", address = "+address ;
    }
   
}
