import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Markov {

    private static final String BEGINS_SENTENCE = "__$";
    private String prevWord;
    private HashMap<String, ArrayList<String>> words;
    private static final String PUNCTUATION_MARKS = ".!?$";

    public Markov() {
        words = new HashMap<String, ArrayList<String>>();
        words.put(BEGINS_SENTENCE, new ArrayList<String>());
        prevWord = BEGINS_SENTENCE;
    }

    public String getSentence() {
        return null;
    }

    public void addFromFile(String filename) {
        try {
            File input = new File(filename);
            Scanner sc  = new Scanner(input);
            String currentLine;
            while (sc.hasNext()) {
                currentLine = (sc.nextLine());
                addLine(currentLine);
            }
        } catch(Exception e) {
            System.out.println("woopsie!");
        }
    }

    void addWord(String word) {
        ArrayList<String> temp = new ArrayList<>();
        if(endsWithPunctuation(prevWord)) {
            temp = words.get(BEGINS_SENTENCE);
            temp.add(word);
            words.put(BEGINS_SENTENCE,temp);
        }
    }

    String randomWord(String word) {
        return null;
    }

    public String toString() {
        return null;
    }

    HashMap<String, ArrayList<String>> getWords() {
        return words;
    }

    void addLine(String words) {
        StringBuilder sb = new StringBuilder();
        if (!(words.isEmpty())) {
            for (int i = 0; i < words.length(); i++) {
                if (words.charAt(i) != ' ') {
                    sb.append(words.substring(i,words.indexOf(" ", i+1)+1));
                    addWord(sb.toString());
                    i = words.indexOf(" ", i+1);
                }
            }
        }
    }

    public static boolean endsWithPunctuation(String word) {
        return false;
    }

        }


