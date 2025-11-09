package com.file;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

/**
 * FileReadingExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.file
 * @created Feb 08, 2025
 */
public class FileReadingExample {
    public static void main(String[] args) {
        try {
            File file = new File("/home/manokarane/Learning/JAVA8/src/main/java/com/file/input.txt");
            /*FileReader fileReader = new FileReader(file);

            while (fileReader.ready()) {
                char c = (char) fileReader.read();
                System.out.print(c);
            }
            fileReader.close();
            */

            FileWriter fileWriter = new FileWriter(file);
            fileWriter.write("Hello Manokaran!\nHow u doing?");
            fileWriter.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
