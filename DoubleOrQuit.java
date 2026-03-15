/* ***************************************
@author Shannon De Cruz
@SID 251072313
@date 8 December 2025
@version 1
Miniproject Level 8
****************************************/
import java.io.*;
import java.util.Random;
import java.util.Scanner;

class doubleOrQuit
{
    static Scanner scan = new Scanner(System.in);

    public static void main(String[] a)
    {
        menu();
    }

    public static void playQuiz(Question[] qs)
    {
        if (qs.length == 0)
        {
            System.out.println("No questions loaded");
            return;
        }

        final int numberOfUsers = 5;

        for (int i = 1; i <= numberOfUsers; i++)
        {
            for (int q = 0; q < qs.length; q++)
            {
                qs[q].used = false;
            }

            int prize = 500;
            System.out.println("User " + i + " :");
            System.out.println("Current winnings: " + prize);

            int newPrize = prize;

            for (int j = 0; j < qs.length; j++)
            {
                newPrize = quiz(qs, newPrize);
                System.out.println();
            }
        }
    }

    public static int quiz(Question[] qs, int prize)
    {
        int index = getRandomQ(qs);
        Question q = qs[index];
        boolean nextQuestion = false;

        while (!nextQuestion)
        {
            String answer = questionAnswer(getQuestion(q));
            System.out.println("Your answer was " + answer);

            if (marking(answer, getAns(q)))
            {
                prize = 2 * prize;
                nextQuestion = true;
            }
            else
            {
                prize = prize / 2;
            }

            System.out.println("Current winnings: " + prize);
        }

        markUsed(q);
        return prize;
    }

    public static void menu()
    {
        Question[] currentSet = new Question[0];
        boolean quit = false;

        while (!quit)
        {
            System.out.println("Menu: ");
            System.out.println("1. Load question set from file");
            System.out.println("2. Create new question set");
            System.out.println("3. Save question set");
            System.out.println("4. Play Double or Quit quiz");
            System.out.println("5. Exit");

            String choice = getString("Choose an option (1-5): ");

            if (choice.equals("1"))
            {
                currentSet = loadQfile();
            }
            else if (choice.equals("2"))
            {
                currentSet = createQSet();
            }
            else if (choice.equals("3"))
            {
                saveQ(currentSet);
            }
            else if (choice.equals("4"))
            {
                playQuiz(currentSet);
            }
            else if (choice.equals("5"))
            {
                quit = true;
            }
            else
            {
                System.out.println("Invalid choice");
            }
        }
    }

    public static Question[] createQSet()
    {
        int n = getInt("How many questions? ");
        Question[] qs = new Question[n];

        for (int i = 0; i < n; i++)
        {
            String q = getString("Enter question: ");
            String a = getString("Enter answer: ");
            qs[i] = createQuestion(q, a);
        }

        return qs;
    }

    public static Question[] loadQfile()
    {
        String filename = getString("Enter filename to load: ");

        try
        {
            Scanner fileScan = new Scanner(new File(filename));
            int count = Integer.parseInt(fileScan.nextLine());
            Question[] qs = new Question[count];

            for (int i = 0; i < count; i++)
            {
                String q = fileScan.nextLine();
                String a = fileScan.nextLine();
                qs[i] = createQuestion(q, a);
            }

            fileScan.close();
            System.out.println("Loaded Successfully");
            return qs;
        }
        catch (Exception e)
        {
            System.out.println("Error loading file");
            return new Question[0];
        }
    }

    public static void saveQ(Question[] qs)
    {
        if (qs.length == 0)
        {
            System.out.println("Question set is empty");
            return;
        }

        String filename = getString("Enter filename to save: ");

        try
        {
            FileWriter fw = new FileWriter(filename);
            fw.write(qs.length + "\n");

            for (int i = 0; i < qs.length; i++)
            {
                fw.write(qs[i].question + "\n");
                fw.write(qs[i].answer + "\n");
            }

            fw.close();
            System.out.println("Saved");
        }
        catch (IOException e)
        {
            System.out.println("Error while saving");
        }
    }

    public static int getRandomQ(Question[] qs)
    {
        Random rand = new Random();
        int index = rand.nextInt(qs.length);

        while (getUsed(qs[index]))
        {
            index = rand.nextInt(qs.length);
        }

        return index;
    }

    public static Question createQuestion(String qText, String aText)
    {
        Question q = new Question();
        q.question = qText;
        q.answer = aText;
        q.used = false;
        return q;
    }

    public static String getQuestion(Question q)
    {
        return q.question;
    }

    public static String getAns(Question q)
    {
        return q.answer;
    }

    public static boolean getUsed(Question q)
    {
        return q.used;
    }

    public static void markUsed(Question q)
    {
        q.used = true;
    }

    public static String questionAnswer(String question)
    {
        System.out.println(question);
        return scan.nextLine();
    }

    public static boolean marking(String answer, String correctAnswer)
    {
        return answer.equals(correctAnswer);
    }

    public static String getString(String message)
    {
        System.out.println(message);
        return scan.nextLine();
    }

    public static int getInt(String message)
    {
        return Integer.parseInt(getString(message));
    }
}

class Question
{
    String question;
    String answer;
    boolean used;
}