import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String [] args){

        String pathFile = "//Users//zemskx//Desktop//uni//Untitled3.txt";
        String text;
        int lines = 0;
        int wordsCount = 0;

        try(BufferedReader reader = new BufferedReader(new FileReader(pathFile))){
            while((text = reader.readLine()) != null){
                wordsCount += text.split(" ").length;
                lines++;
                System.out.println(text);
            }
            System.out.println("***************************");
            System.out.println("number of lines: " + lines +
                    "\nand number of words: " + wordsCount);

        }
        catch(FileNotFoundException e){
            System.out.println("Couldnt locate file");
        }
        catch(IOException d){
            System.out.println("Something went wrong");
        }





    }
}
