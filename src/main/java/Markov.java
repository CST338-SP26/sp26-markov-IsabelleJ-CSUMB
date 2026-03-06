import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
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
        StringBuilder sb = new StringBuilder();
        String currentWord = randomWord(BEGINS_SENTENCE);
        while (!endsWithPunctuation(currentWord)) {
            sb.append(currentWord).append(" ");
            currentWord = randomWord(currentWord);
        }
        sb.append(currentWord);
        return sb.toString();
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
        } else {
            if (words.get(prevWord) != null) {
                temp = words.get(prevWord);
                temp.add(word);
                words.put(prevWord, temp);
            } else {
                temp = new ArrayList<>();
                temp.add(word);
                words.put(prevWord, temp);
            }
        }
        prevWord = word;
    }

    String randomWord(String word) {
        Random rand = new Random();
        ArrayList<String> temp = words.get(word);
        return temp.get(Math.abs(rand.nextInt(temp.size())));
    }

    public String toString() {
        return words.toString();
    }

    HashMap<String, ArrayList<String>> getWords() {
        return words;
    }

    void addLine(String words) {
        String temp;
        if (!(words.isEmpty())) {
            for (int i = 0; i < words.length(); i++) {
                if (words.charAt(i) != ' ' && !words.substring(i, i + 1).equals("\n") && !words.substring(i, i + 1).equals("\t")) {
                    if(words.indexOf(" ",i) != -1) {
                        temp = (words.substring(i,words.indexOf(" ", i)));
                    } else {
                        temp = words.substring(i);
                        addWord(temp);
                        break;
                    }

                    addWord(temp);
                    i = words.indexOf(" ", i+1);
                }
            }
        }
    }

    public static boolean endsWithPunctuation(String word) {
        try {
            for(int i = 0; i < PUNCTUATION_MARKS.length(); i++) {
                if (word.endsWith(String.valueOf(PUNCTUATION_MARKS.charAt(i)))) {
                    return true;
                }
            }
            return false;
        } catch ( Exception e) {
            System.out.println(word + "\nerror!!!");
            return false;
        }
    }

        }


