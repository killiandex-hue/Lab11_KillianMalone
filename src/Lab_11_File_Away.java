import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import javax.swing.JFileChooser;

public class Lab_11_File_Away
{


    public static void main(String[] args)
    {
        JFileChooser chooser = new JFileChooser();

        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;




        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION)
        {
            File selectedFile = chooser.getSelectedFile();

            try
            {
                Scanner in = new Scanner(selectedFile);


                while (in.hasNextLine())
                {
                    String line = in.nextLine();
                    lineCount++;
                    charCount += line.length();





                    if (!line.trim().isEmpty())
                    {
                        String[] words = line.trim().split("\\s+");
                        wordCount += words.length;
                    }
                }
                in.close();
                System.out.println("File Summary Report");
                System.out.println("---------------------------");
                System.out.println("File Name: " + selectedFile.getName());
                System.out.println("Number of Lines: " + lineCount);
                System.out.println("Number of Words: " + wordCount);
                System.out.println("Number of Characters: " + charCount);
            }




            
            catch (FileNotFoundException e)
            {
                System.out.println("Error: File not found.");
            }
        }
        else
        {
            System.out.println("No file was selected.");
        }
    }
}
