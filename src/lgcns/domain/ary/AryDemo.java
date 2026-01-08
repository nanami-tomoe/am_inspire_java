package lgcns.domain.ary;

import lgcns.domain.user.UserRequestDTO;

public class AryDemo {
    
    private UserRequestDTO [] userAry ; 
    private int idx; 

    public AryDemo(){
        userAry = new UserRequestDTO[10]; 
        idx = 0 ;
    }
    
    /*
    Quiz)
    - 매개변수로 전달된 데이터를 활용해서 UserRequestDTO 객체를 생성하고 
    - 생성된 객체를 배열에 담는 코드 구현!!
    */
    public void insertTable(String email, String password, String name) {
        UserRequestDTO user = new UserRequestDTO(email, password, name);
        userAry[idx++] = user ;

    }

    /* 
    Quiz)
    - 생성된 배열 정보를 반환하는 메서드 구현
    */
    public UserRequestDTO[] getUsers() {
        return userAry ;
    }
}
