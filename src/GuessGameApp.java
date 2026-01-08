import lgcns.domain.game.GuessGame;

public class GuessGameApp {
    

    public static void main(String[] args) {
        int answer = (int)(Math.random() * 100)+1 ;
        System.out.println("answer = "+answer); 
        
        GuessGame game = new GuessGame();
        String result = game.gameFor(answer);
        System.out.println( result ); 

    }

}
