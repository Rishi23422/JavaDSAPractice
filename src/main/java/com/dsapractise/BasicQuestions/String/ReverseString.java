package com.dsapractise.BasicQuestions.String;

public class ReverseString{

    public static void main(String[] args){
        String str = "Rishi";
        
        System.out.println("Reverse Using reverse() : " + reverseUsingMethod(str));
        System.out.println("Reverse Without Using reverse() : " + reverse(str));
        System.out.println("Is String Palindrome? " + checkPalin(str));

        String sentenceString = "India is a great Country";
        reverseOrderOfWords(sentenceString);
    }

    // Reverse a String using reverse()
    public static String reverseUsingMethod(String s){
        StringBuffer sb = new StringBuffer(s);
        StringBuffer rev = sb.reverse();
        return rev.toString();
    }

    // Reverse a String without using reverse()
    public static String reverse(String str){
        String rev = "";
        for(int i=str.length()-1; i>=0; i--){
            char ch = str.charAt(i);
            rev += ch;
        }
        return rev;
    }
    
    // Check if String is Palindrome or not
    public static boolean checkPalin(String str){
        return str.equals(reverse(str));
    }

    // Reverse the order of words but keep each word's characters intact.
    public static void reverseOrderOfWords(String sentence){
        //Step1: Get an Array of words. Split the sentence String with the space
        String[] words = sentence.split(" ");
        printArray(words);

        //Step2: Reverse characters in each word of words[]
        String[] revWords = new String[words.length];
        for(int i=0; i<words.length; i++){
            String word = words[i];
            String rev = reverse(word);
            revWords[i] = rev;
        }
        System.out.println("Reversed Characters in each word");
        printArray(revWords);

        //Step3: Create a String from the revWords[]
        String str = String.join(" ", revWords);
        System.out.println(str);

        //Step4: Reverse the whole string finally
        String reverseSentence = reverse(str);
        System.out.println(reverseSentence);

    }

    //Print all elements in an array
    public static void printArray(String[] arr){
        for(String a : arr){
            System.out.println(a + ", ");
        }
    }

}