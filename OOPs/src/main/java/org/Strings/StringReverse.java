package org.Strings;

public class StringReverse {
    public static void main(String[] args) {
        //      String str = "Java Programming";
//        String reversedStr="";
//        for(int i= str.length()-1; i>=0; i--){
//            reversedStr += str.charAt(i);
//        }
//        System.out.println(reversedStr);
//    }

        String reversedStr = new StringBuilder("java Programming").reverse().toString();
        System.out.println(reversedStr);
    }
}
