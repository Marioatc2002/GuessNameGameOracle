import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class Game {

    public static String[] words = {"comer", "dormir", "jugar"};
    public String word_guessed;
    public char[] game_state;
//    private Map<Character, Integer> letters = new HashMap<Character, Integer>();

    public Game() {
        choseAnotherWord();
    }

    @Override
    public String toString(){
        return String.valueOf(this.game_state);

    }

    public int processGuess(char letter) {
        String game_state_string = toString();
        int letter_counter = 0;
        int letter_index = 0;

        if( game_state_string.indexOf(letter) != -1 ){
            //Indica un que la letra ya fuye adivinada
            return 0;
        }
        int i = 0;
        letter = Character.toLowerCase(letter);

        while( i < word_guessed.length()){
            letter_index = word_guessed.indexOf(letter, letter_index);
            if(letter_index == -1){
                break;
            } else{
                game_state[letter_index] = letter;
                letter_index = letter_index+ + 1;
                letter_counter++;
            }
            i++;
        }

        if(letter_counter == 0){
            return -1;
        }

        return letter_counter;

    }

    public void  solveGame() {
      char carac = 'a';
      int i = 0;

      while(!(word_guessed.equals(toString())) ){
          processGuess(carac);
          System.out.println(toString());
          carac = (char) (carac + i);
          i++;
      }


    }

    static void validateUserWord(String word){
        try {
            char[] user_word = word.toCharArray();
            for(char letter : user_word){

                if(!(Character.isLetter(letter)))
                {
                    throw new Exception("Contains a nonalphabetic character");
                }

            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }


    public static void listWords(String[] words){

        try {

            for(int i = 0; i < words.length; i++){

                String word = words[i].toLowerCase();
                validateUserWord(word);
                words[i] = word;

            }

        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }

    public void choseAnotherWord(){
        if (word_guessed != null){
            String[] newWords = new String[words.length - 1];
            for (int i = 0; i < words.length; i ++)
            {
                if(!(words[i].equals(word_guessed))){
                    for(int j = 0; j < newWords.length; j++){
                        if (newWords[j] == null){
                            newWords[j] = words[i];
                            break;
                        }
                    }
                }
            }
            words = newWords;
        }
        int index = (int)(Math.random() * words.length);
        word_guessed = words[index];
        this.game_state = new char[word_guessed.length()];

        for (int i = 0; i < word_guessed.length(); i++){
            this.game_state[i] = '*';
        }
    }
}

//    public int processGuess(char letter){
//
//        if (letters.containsKey(letter)){
//            return -1;
//        }
//
//        int found_times = 0;
//        for(char letter_array : game_state){
//            if (letter_array == letter){
//                found_times++;
//            }
//        }
//
//        if(found_times > 0){
//            letters.put(letter,found_times);
//            return found_times;
//        }
//        else{
//            return 0;
//        }
//
//    }
