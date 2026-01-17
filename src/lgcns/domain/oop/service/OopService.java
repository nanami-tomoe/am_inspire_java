package lgcns.domain.oop.service;

import lgcns.domain.oop.sub.StudentDTO;
import lgcns.domain.oop.sub.TeacherDTO;
import lgcns.domain.oop.sup.PersonDTO;
import lgcns.domain.oop.util.DivisionFlag;

/*
배열 : PersonDTO []
- 해당 배열에 사용자가 요구하는 StudentDTO, TeacherDTO 객체를 담을 것 
*/
public class OopService {

    private PersonDTO[] perAry ; 
    private int idx ; 

    public OopService() {
        perAry = new PersonDTO[10];
    }

    // flag : 1 -> stu , flag : 2 -> tea
    public void makePer(DivisionFlag flag, String name, int age, String address, String comm){
        PersonDTO per = null ; 
        per = (flag.getDivision().equals("학생")) ? 
                StudentDTO.builder()
                .name(name).age(age).address(address).ssn(comm)
                .build() : 
                TeacherDTO.builder()
                .name(name).age(age).address(address).subject(comm)
                .build() ; 
        setAry(per) ; 
    }

    

    public void setAry(PersonDTO per) {
        perAry[idx++] = per ;  
    }
    public PersonDTO[] getAry() {
        return perAry ;
    }

    public PersonDTO findPer(String name) { 
        PersonDTO per = null ; 
        for(PersonDTO data : perAry) {
            if(data == null) {
                break ;
            } else {
                if( data.getName().equals(name) ) {
                    per = data ; 
                }
            }
        }
        return per ;
    }
}

