package lgcns.domain.game;

import java.util.Scanner;

/*
Scanner 이용해서 사용자 입력값을 전달
1 ~ 100 사이의 난수를 발생시켜서 해당 값을 맞추는 게임
주어진 기회 10번(up, down)
반환값
-- 성공) xx번째 정답을 맞췄습니다
-- 실패) 10번의 기회를 모두 사용하였습니다
*/
public class GuessGame {

    private Scanner scan ;
    public GuessGame() {
        scan = new Scanner(System.in) ;
    }

    public String gameFor(int answer) {
        String result = null ;
        int cnt = 0 ; 
        boolean isFlag = false ;
        for(int idx = 1 ; idx <= 10 ; idx++) {
            cnt++ ; 
            System.out.print("생각하는 숫자를 입력하세요 : "); 
            
            int guessNumber = scan.nextInt(); 
            if( answer > guessNumber ) {
                System.out.println(">>> Up");
            } else if(answer < guessNumber ) {
                System.out.println(">>> Down");
            } else {
                isFlag = true ;
                break;
            }
        }
        if(isFlag) {
            result = cnt+"번에 맞췄습니다.";
        } else {
            result = "10번의 기회를 모두 사용하였습니다";
        }
        return result ; 
    }

    public String gameWhile(int answer) {
        String result = null ;

        return result ; 
    }
}
