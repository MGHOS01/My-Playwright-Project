package com.madhurima.stepDefinitions;//Find the most frequent word in a file

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class javacodepractice {
    public static void main(String[] args) throws IOException {
        String path = "C:\\Playwright_project\\MyPlaywrightProject1\\src\\test\\java\\java.txt";
        BufferedReader br = new BufferedReader(new FileReader(path));
        HashMap<String, Integer> map = new HashMap<>();
        String line;
        String[] words;
        int value = 0;
        String max = "";

        while ((line = br.readLine()) != null) {
            line = line.toLowerCase();
            words = line.split(" ");


            {
                for (String word : words)
                    if (map.containsKey(word))
                        map.put(word, map.get(word) + 1);
                    else
                        map.put(word, 1);


            }
        }

        for (Map.Entry<String, Integer> e : map.entrySet()) {
           // if (e.getKey()=='a')
            System.out.println(e.getKey()+"--->"+e.getValue());
            if (e.getValue() > value)
            {
                value = e.getValue();
                max = e.getKey();
               // System.out.print("the maximum frequent word is "+max);
            }
            

        }

        System.out.print("the maximum frequent word is "+max+" "+value);
    }
}





    