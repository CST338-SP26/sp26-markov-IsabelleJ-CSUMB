import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import java.util.Scanner;

/**
 * @title Markov
 * @abstract class which reads files, assigning words to a HashMap including each word and each instance of the word
 *           which follow the first word. Reads HashMap to construct random sentence out of the word, next word pairs.
 * @author Isabelle Johnson
 * @version 1.0.0
 * @Since 3/5/26
 **/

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

    /**
     * Generates sentence using words variable, starts with a random word on the BEGINS_SENTENCE key. Then  randomly generates
     * words using each succeeding word's associated values with it as a key in the words HashMap. This repeats until a
     * word is generated which ends in punctuation, finishing the sentence.
     *
     * @return Randomly generated sentence using words from inputted files.
     */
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

    /**
     * Takes a file and parses through it line by line with a scanner. The lines of text are fed to addLine which splits
     * up the words. Will catch an exception if any errors occur.
     *
     * @param filename name of the file to have data processed for use in the Markov Class.
     */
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

    /**
     * Takes in a word to properly add to the words HashMap data. First checks if the previous word ends with punctuation
     * using endsWithPunctuation method. If true this word is a sentence starter and is added to the BEGINS_SENTENCE key.
     * Otherwise, adds the new word as a value to the key of the previous word in the words HashMap. Also ensures that no
     * errors could occur if the previous word was not a key yet for some reason.
     *
     * @param word parsed text to add to the words HashMap
     */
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

    /**
     * Randomly generates a word from the values paired with the parameter word. Uses a Random object to generate a random
     * number bounded by the size of the ArrayList associated with word in the words HashMap which is used to select the
     * value at that index in the ArrayList which is returned.
     *
     * @param word input to be used to get ArrayList of value to this word as a key in the words HashMap
     * @return a random word in the values of the ArrayList associated with the parameter word in the words HashMap
     */
    String randomWord(String word) {
        Random rand = new Random();
        ArrayList<String> temp = words.get(word);
        return temp.get(rand.nextInt(temp.size()));
    }

    /**
     * @return the string representation of the words HashMap
     */
    public String toString() {
        return words.toString();
    }

    HashMap<String, ArrayList<String>> getWords() {
        return words;
    }

    /**
     * This method sends each word in the line sent by addFromFile to AddWord, filtering out blank spaces and other
     * unnecessary characters. First checks that the line has characters in it. Then iterates through the String. It skips
     * characters that are blank spaces or form breakout codes with the next character. Then checks to ensure that there is
     * more blank space sometime after i. If this is true it cuts out the next word from i to the next blank space, then
     * it sends the cut word to the addWord method and updates i to be the index of the next blank space. If
     * false that means this is the final words, and it cuts out the rest of the string and sends it to addWord. It then
     * breaks from the loop to stop any errors that could arise otherwise.
     *
     * @param words line of text sent in from addFromFile method.
     */
    void addLine(String words) {
        String temp;
        if (!(words.isEmpty())) {
            for (int i = 0; i < words.length(); i++) {
                if (words.charAt(i) != ' ' && !words.substring(i, i + 1).equals("\n") && !words.substring(i, i + 1).equals("\t")) {
                    if(words.indexOf(" ",i) != -1) {
                        temp = (words.substring(i,words.indexOf(" ", i)));
                        addWord(temp);
                        i = words.indexOf(" ", i+1);
                    } else {
                        temp = words.substring(i);
                        addWord(temp);
                        break;
                    }
                }
            }
        }
    }

    /**
     * Checks that the last character in the String does not end with any of the designated punctuation marks by iterating
     * through each character in the PUNCTUATION_MARKS String.
     *
     * @param word String used to check for any punctuation marks.
     * @return true if the word ends with punctuation marks, false if it does not.
     */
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


