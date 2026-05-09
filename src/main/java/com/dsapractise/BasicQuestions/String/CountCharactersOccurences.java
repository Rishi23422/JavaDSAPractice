package com.dsapractise.BasicQuestions.String;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Set;

public class CountCharactersOccurences {

    public static void main(String[] args) {
        String str = "aabcbdd";
        LinkedHashMap<Character, Integer> occurencesMap = characterOccurences(str);
        System.out.println(occurencesMap);
        printCharactersAndOccurences(occurencesMap);
    }

    //Count occurence of characters in a string
    public static LinkedHashMap<Character, Integer> characterOccurences(String str){
        LinkedHashMap<Character, Integer> map = new LinkedHashMap<Character, Integer>();
        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        return map;
    }

    //Iterate over the Map
    public static void printCharactersAndOccurences(LinkedHashMap<Character,Integer> map){
        Set<Entry<Character, Integer>> entriesSet= map.entrySet();
        for(Entry<Character, Integer> entry : entriesSet){
            char key = entry.getKey();
            int value = entry.getValue();
            System.out.print(key);
            System.out.print(value);
        }
        System.out.println();
    }
    
}
