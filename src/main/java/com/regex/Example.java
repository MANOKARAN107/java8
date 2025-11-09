package com.regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Example.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.regex
 * @created Feb 22, 2025
 *
 *
 *
 * Character Class	Description
 * [abc]	Includes any of the contained characters
 * [^abc]	Excludes all of the contained characters
 * [a-z]	Includes any of the contained characters across a range
 * .	Any character except newline
 * \w	Any word character (alphanumeric and underscore)
 * \d	Any digit [0-9]
 * \s	Whitespace (spaces, tabs, line breaks)
 *
 *
 * Capture Group	Description
 * (aab)	Groups tokens together and creates a capture group
 *
 *
 * Escaped Character	Description
 * \.	Escaped period
 * \*	Escaped asterisk
 * \\	Escaped backslash
 * \t	Tab
 * \n	Newline or linefeed
 * \r	Carriage return
 *
 *
 *
 * Quantifier	Description
 * a*	0 or more
 * a+	1 or more
 * a?	0 or 1
 * a{5}	Exactly five
 * a{3,}	Three or more
 * a{1,3}	Between one and three
 * a+?	Match as few as possible
 * a{2,}?	Match as few as possible with a lower bound
 *
 *
 *
 * Alternation	Description
 * ab|cd	Match ab OR cd
 *
 */
public class Example {
    public static void main(String[] args) {

        /*Pattern pattern = Pattern.compile("nap Time", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher("Everyday starts with some nap time!");
        System.out.println(matcher.find());*/

        /*Pattern pattern = Pattern.compile("gr[ae]y");
        Matcher matcher = pattern.matcher("Vibrant light bloomed across the gray sky, illuminating its grey haze in flashes amidst rolling hills of wispy gray clouds. Colors of gold, pink, and purple painted the horizon, the dull grey of the sky overtaken by brief moments of a quiet twilight storm.");

        int count = 0;
        while (matcher.find()) count++;
        System.out.println(count);*/


        /*String[] strings = {"CCQQ", "QQCC", "CQQ", "QUACK", "CCQ", "CQC", "CQQQ", "CCCQQ"};

        Pattern pattern = Pattern.compile("C+Q{2}");

        for(String s: strings){
            Matcher matcher = pattern.matcher(s);
            if (matcher.matches()) {
                System.out.println("true");
            } else {
                System.out.println("false");
            }
        }*/

    }
}
