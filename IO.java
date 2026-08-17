import java.io.*;

public class IO {
    public static void setup() {
        try {
            // VS Code usually runs Java from the workspace root.
            // This checks the current folder, and if not found, checks the parent folder.
            File inputFile = new File("input.txt");
            if (!inputFile.exists()) {
                inputFile = new File("../input.txt");
            }
            
            if (inputFile.exists()) {
                System.setIn(new FileInputStream(inputFile));
                
                // Creates output.txt in the same folder where input.txt was found
                String outPath = inputFile.getParent() == null ? "output.txt" : inputFile.getParent() + "/output.txt";
                System.setOut(new PrintStream(new FileOutputStream(outPath)));
            }
        } catch (Exception e) {
            System.err.println("I/O Setup Error.");
        }
    }
}