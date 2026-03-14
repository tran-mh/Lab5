import java.util.Scanner;
import java.io.*;

/**
 * This is the Grade Processing challenge of Lab 5.
 * 1) 
 * 
 * @author Megan Tran
 * @since 3/14/26
 * @version v1.0
 */
public class Grades
{
    public static void main (String[] args) throws IOException
    {
        // String vars inFile, outFIle for the file names
        String inFile, outFile;
        inFile = getInFile();
        outFile = getOutFile();
        processFile(inFile, outFile);
    }

    /**
     * Uses Scanner to get and return input file name
     * @return name of file from Scanner  //NOTE - Description only for return
     */
    public static String getInFile()
    {
        // Create Scanner object to read keyboard.
        Scanner keyboard = new Scanner(System.in);

        // Create vars
        File file;
        String fileName;

        // Assign to String var from above via keyboard.nextLine()
        System.out.println("INPUT");
        System.out.print("Enter the name of the input file (ie input.txt): ");
        fileName = keyboard.nextLine();

        // Create a new File object with String var from above as argument and assign to File var from above
        file = new File(fileName);
        while (!file.exists()){
            System.out.print("Enter the name of the input file (ie input.txt): ");
            fileName = keyboard.nextLine();
            file = new File(fileName);
        }
        return fileName;
    }

    /** 
     * Uses Scanner to get and return output file name
     * @return name of file from Scanner  //NOTE - Description only for return
     */
    public static String getOutFile()
    {
        // Create Scanner object to read keyboard.
        Scanner keyboard = new Scanner(System.in);

        // Create vars
        String fileName;

        // Assign to String var from above via keyboard.nextLine()
        System.out.print("Enter the name of the output file (ie output.txt): ");
        fileName = keyboard.nextLine();

        return fileName;
    }

    /**
     * 
     */
    public static void processFile(String inInFile, String inOutFile) throws IOException
    {
        // Create vars
        int number,As,Bs,Cs,Ds,Fs,min,max,total,count;
        double avg;
        int set = 1;

        // Scanner and PrintWriter streams section
        File file = new File(inInFile);
        Scanner inStream = new Scanner(file);
        PrintWriter outStream = new PrintWriter(inOutFile);
        while (inStream.hasNextLine()){
            number = inStream.nextInt();
            As=Bs=Cs=Ds=Fs=0;
            avg = 0.0;
            min=max=number;
            total=count=0;
            while (number!=-1){
                if (number<min)
                    min = number;
                if (number>max)
                    max = number;
                total+=number;
                count++; 

                // If-else if section to set increment the proper letter grade
                if (number>=90)
                    As++;
                else if (number>=80)
                    Bs++;
                else if (number>=70)
                    Cs++;
                else if (number>=60)
                    Ds++;
                else
                    Fs++;
                number = inStream.nextInt();
            }
            outStream.println("Set " + set + " of grades calculated");
            set++;
            if (count==0)
                outStream.println("No grades to average\n");
            else
                outStream.println("Number of As: " + As);
            outStream.println("Number of Bs: " + Bs);
            outStream.println("Number of Cs: " + Cs);
            outStream.println("Number of Ds: " + Ds);
            outStream.println("Number of Fs: " + Fs);
            outStream.println("The high score was: " + max);
            outStream.println("The low score was: " + min);
            avg = (double)total/count;
            outStream.printf("The average score is: %.1f\n\n", avg);
        }
        System.out.println("Grade processing completed");
        System.out.println("You can retrieve the output file at, " + inOutFile);
        inStream.close();
        outStream.close();
    }
}