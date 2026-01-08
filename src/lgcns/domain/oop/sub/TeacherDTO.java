package lgcns.domain.oop.sub;

import lgcns.domain.oop.sup.PersonDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@Setter
@Getter
public class TeacherDTO extends PersonDTO{
    
    private String  subject ;
    
    public String teaInfo() {
        return super.personInfo()+", subject = "+subject ;
    }

    @Override
    public String personInfo() {
        return super.personInfo()+", subject = "+subject ;
    }
}
