package org.Strings;

import java.util.HashMap;
import java.util.Map;

public class DuplicateChars {
    public static void main(String[] args) {
        String str= "java programming";
        Map<Character,Integer> map = new HashMap<>();
        for(char ch: str.toCharArray()){
            map.put(ch, map.getOrDefault(ch,0)+1);

        }
//        map.forEach((ch,count)->{
//            if(count>1){
//                System.out.println(ch+" : "+count);
//            }
//        });
        for (Map.Entry<Character,Integer> entry : map.entrySet()){
            if (entry.getValue()>1){
                System.out.println(entry.getKey()+" : "+entry.getValue());
            }
        }

    }
}
