package String;

// import java.util.*;

public class string {

    // public static String stringcompression(String s) {
    // String newstr = "";
    // for (int i = 0; i < s.length(); i++) {
    // Integer counter = 1;
    // while (i < s.length() - 1 && s.charAt(i) == s.charAt(i + 1)) {
    // counter++;
    // i++;
    // }
    // newstr += s.charAt(i);
    // if (counter > 1) {
    // newstr += counter.toString();
    // }
    // }
    // return newstr;
    // }

    // public static void lowarcasevalues(String x) {
    // int counter = 0;
    // for (int i = 0; i < x.length(); i++) {
    // if (x.charAt(i) == Character.toLowerCase(x.charAt(i))) {
    // if (x.charAt(i) == 'a' || x.charAt(i) == 'i' || x.charAt(i) == 'o' ||
    // x.charAt(i) == 'e'
    // || x.charAt(i) == 'u') {
    // counter++;
    // }
    // }

    // }
    // System.out.println(counter);
    // }

    public static void main(String[] args) {

        // Scanner sc = new Scanner(System.in);
        // Declearation of String
        // char arr[] = { 'a', 'b', 'c', 'd', 'e' };
        // String str = "abcd";
        // String str2 = new String("abcd"); //str and str2 are not same
        // beacuse both's memory loaction are not same
        // boolean x = false;

        // print array of character's

        // for(int i=0;i<arr.length;i++){
        // System.out.println(arr[i]);
        // }

        // champare two strings

        // x = str == str2 ? true : false;
        // if(x==true){
        // System.out.println("Both Are Same");
        // }else{
        // System.out.println("Both are not Same");
        // }

        // x=str.equals(str2)?true:false;
        // if(x==true){
        // System.out.println("value are same");

        // }else{
        // System.out.println("both are not same");
        // }

        // System.out.println("Enter any String");
        // String x = sc.nextLine();
        // String y = sc.nextLine();
        // System.out.println(x.length());
        // String z = x + y;//concatination
        // System.out.print(z);

        // Q. Print the latters of String by using charAt() method

        // String name= "Khushalam@2324";
        // System.out.println("Name latters are");

        // for(int i=0;i<name.length();i++){
        // System.out.print(name.charAt(i)+" ");
        // }

        // Q. Check if String is Palindrome or not.

        // String palindrome = "NitiN";
        // boolean str = true;
        // int lenght = palindrome.length();
        // for (int i = 0; i < lenght - 1; i++) {
        // for (int j = i; j < lenght - 1 - i; j++) {
        // if (palindrome.charAt(j) != palindrome.charAt(lenght - 1)) {
        // str = false;
        // }
        // lenght--;
        // }
        // }
        // if (str == true) {
        // System.out.println("String is palindrome");
        // } else {
        // System.out.println("String are not palindrome");
        // }

        // Q. Print the latter from a To z by stringbuilder.

        // StringBuilder sb=new StringBuilder("");
        // for(char ch='a';ch<='z';ch++){
        // sb.append(ch+" ");
        // }
        // System.out.println(sb);

        // Given String convert the first latter into uppercase

        // String word = "the world is round";
        // StringBuilder word1 = new StringBuilder("");
        // char ch = word.charAt(0);
        // word1.append(Character.toUpperCase(ch));
        // for (int i = 1; i < word.length(); i++) {
        // char ch1 = word.charAt(i);
        // if (ch1 == ' ') {
        // word1.append(ch1);
        // word1.append(Character.toUpperCase(word.charAt(i + 1)));
        // i++;
        // } else {
        // word1.append(ch1);
        // }
        // }
        // System.out.println(word1);

        // String Compression

        // String compression = "abc";
        // System.out.println(stringcompression(compression));

        // Q. calulate the how many time lowaercase vowels occured in a string
        // entered by user...
        // System.out.println("enter a string");
        // String word = sc.nextLine();
        // lowarcasevalues(word);

        // Q. Determine if two String is Anagram    V.v.i

        // String str = "mummy";
        // String str1 = "mmmuy";
        // if (str.length() == str1.length()) {

        //     for (int i = 0; i < str.length(); i++) {
        //         int counter = 1;
        //         int counter1 = 1;
        //         char ch = str.charAt(i);

        //         int k = 0;
        //         while (k < str.length() - 1) {
        //             if (str.charAt(k) == ch) {
        //                 counter++;
        //             }
        //             k++;
        //         }

        //         int m = 0;
        //         while (m < str1.length() - 1) {
        //             if (str1.charAt(m) == ch) {
        //                 counter1++;
        //             }
        //             m++;
        //         }

        //         if (counter != counter1) {
        //             System.out.println("Not anagram");
        //             return;
        //         }
        //     }
        //     System.out.println("String is anagram");
        // }
        // sc.close();
    }
}
