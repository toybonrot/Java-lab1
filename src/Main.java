import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Main
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введіть рядок:");
        String input = scanner.nextLine();

        String[] inputWords = input.split("\\s+");
        List<String> sortedWords = new ArrayList<>();

        for (String word : inputWords)
        {
            if (word.matches("[a-zA-Z]+") && equalLetters(word))
            {
                sortedWords.add(word);
            }
        }
        String[] result = sortedWords.toArray(new String[0]);
        System.out.println("Слова на латицниці з рівною кількістю голосних і приголосних:");
        for (String word : result)
        {
            System.out.println(word);
        }

    }

    public static boolean equalLetters(String word)
    {
        String vowels = "aeiouAEIOU";
        int vowelsCount = 0;
        int consonantsCount = 0;

        for (char letter : word.toCharArray())
        {
            if (vowels.indexOf(letter) == -1)
            {
                vowelsCount++;
            }
            else
            {
                consonantsCount++;
            }
        }
        return vowelsCount == consonantsCount;
    }
}

