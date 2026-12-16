package org.Strings;

import java.util.StringTokenizer;

public class StringToeknizerExample {
    public static void main(String[] args) {
        String str = "Java is a programming language";
        StringTokenizer stringTokenizer= new StringTokenizer(str);
        while(stringTokenizer.hasMoreTokens()){
            System.out.println(stringTokenizer.nextToken());
        }
    }
}
