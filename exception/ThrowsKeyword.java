package exception;

import java.io.FileReader;
import java.io.IOException;

public class ThrowsKeyword {
    static void readfile(String filename) throws IOException{
        FileReader file = new FileReader(filename);

    }

    static void main() {
        try{
            readfile("test.txt");
        } catch (IOException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    }
}
