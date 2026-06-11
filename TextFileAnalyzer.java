

import java.io.*;
import java.util.Scanner;

public class TextFileAnalyzer {

    public static void main(String[] args) {

        try {

            File file = new File("sample.txt");

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader(file));

            String line;

            int lines = 0;
            int words = 0;
            int characters = 0;

            StringBuilder content =
                    new StringBuilder();

            while ((line = reader.readLine()) != null) {

                lines++;

                characters += line.length();

                String[] wordArray =
                        line.split("\\s+");

                words += wordArray.length;

                content.append(line).append(" ");
            }

            reader.close();

            System.out.println("📄 File Analysis");
            System.out.println("----------------");
            System.out.println("Lines: " + lines);
            System.out.println("Words: " + words);
            System.out.println("Characters: " + characters);

            Scanner sc = new Scanner(System.in);

            System.out.print("\n🔍 Enter word to search: ");

            String search =
                    sc.nextLine();

            int count = 0;

            String[] allWords =
                    content.toString().split("\\s+");

            for (String word : allWords) {

                if (word.equalsIgnoreCase(search)) {

                    count++;
                }
            }

            System.out.println(
                    "Occurrences of '" +
                            search +
                            "' : " +
                            count);

        }

        catch (IOException e) {

            System.out.println(
                    "❌ Error reading file.");
        }
    }
}