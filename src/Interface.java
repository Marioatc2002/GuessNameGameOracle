import java.util.Scanner;

public class Interface {

    private static String user_name;
    private static int score;
    public static void main(String[] args) {

        if(args.length > 0){
            System.out.println("Args recibidos: " + java.util.Arrays.toString(args));

            try {
              Game.listWords(args);
            }catch (Exception e){
                System.out.println(e.getMessage());
                System.exit(0);
            }
            Game.words = args;
            Game game = new Game();
            //Solves the game
            //game.solveGame();
            char carac = '0';
            Scanner sc = new Scanner(System.in);
            do {
                try {
                    System.out.println("Insert the letter:");
                    carac = sc.next().charAt(0);
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
                int result = game.processGuess(carac);
                if(result > 0){
                    System.out.println("Good guess: " + carac +" \n Game State: "+game.toString() );
                } else if (result < 0) {
                    System.out.println("Bad guess: " + carac +" \n Game State: "+game.toString());
                }else {
                    System.out.println("You already guessed this letter: " + carac+" \n Game State: "+game.toString());
                }
                System.out.println("-------------------------------------------");
                if(game.word_guessed.equals(game.toString()) ){
                    System.out.println("Congrats, you solved the word");
                    System.out.println("Do you want to guess another word?");
                    carac = sc.next().charAt(0);
                    if(carac == 's' || carac == 'S'){
                        game.choseAnotherWord();
                    }
                    else{
                        break;
                    }
                }
            }while(Character.isLetter(carac));
            System.out.println("Game it's over");


        }
        else {
            Game game = new Game();
            //Solves the game
            //game.solveGame();
            char carac = '0';
            System.out.println("Insert the your user name:");
            Scanner sc = new Scanner(System.in);
            user_name = sc.nextLine();

            do {
                try {
                    System.out.println("Insert the letter:");
                    carac = sc.next().charAt(0);
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
                int result = game.processGuess(carac);
                if(result > 0){
                    System.out.println("Good guess: " + carac +" \n Game State: "+game.toString() );
                } else if (result < 0) {
                    System.out.println("Bad guess: " + carac +" \n Game State: "+game.toString());
                }else {
                    System.out.println("You already guessed this letter: " + carac+" \n Game State: "+game.toString());
                }
                System.out.println("-------------------------------------------");
                if(game.word_guessed.equals(game.toString()) ){
                    System.out.println("Congrats, you solved the word");
                    System.out.println("Do you want to guess another word?");

                    carac = sc.next().charAt(0);
                    if(carac == 's' || carac == 'S'){
                        game.choseAnotherWord();
                        score += 100;
                        System.out.println("Player name: " + user_name);
                        System.out.println("Player score: " + score + "\n");
                    }
                    else{
                        break;
                    }
                }
            }while(Character.isLetter(carac));
            System.out.println("Game it's over");
        }

    }

}
