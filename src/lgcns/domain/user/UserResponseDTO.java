package lgcns.domain.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/*
Annotation
- @
- 코드에 설명을 정의하는 메타정보로 프로그램 실행에 영향을 미치지는 않는다.
- target : 클래스, 메서드, 필드, 생성자, 매개변수 
*/
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class UserResponseDTO {
    private String email, password, name ;        
}

