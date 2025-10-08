
package tancontian_secondexamination;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;


public class Tancontian_SecondExamination {

   
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        BinaryTrees tr = new BinaryTrees();
        
        System.out.println("Enter a passage: ");
        String phrase = scan.nextLine();
        
        phrase = phrase.replaceAll("[.,?!]", " ");
        String [] word = phrase.split(" ");
        
        Set<String> WORDS = new HashSet<>();
        for (String Word : word) {
            if (!Word.isEmpty()){
                WORDS.add(Word.toLowerCase());
            }
        }
        for (String words : word) {
            tr.INSERT(words);
        }
       
        tr.PREORDER();
        tr.INORDER();
        tr.POSTORDER();
        
    }
    
}
    
    

