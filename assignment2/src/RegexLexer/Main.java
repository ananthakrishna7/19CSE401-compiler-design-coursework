
import org.antlr.v4.runtime.*;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Usage: java assignment2.Main <inputfile>");
            return;
        }

        String filename = args[0];

        try (InputStream inputStream = new FileInputStream(filename)) {
            // Create ANTLR input stream from file
            CharStream charStream = CharStreams.fromStream(inputStream);

            // Use your ANTLR-generated lexer (e.g., AmritaLexer)
            RegexLexer lexer = new RegexLexer(charStream);

            // Retrieve all tokens
            Token token;
            while ((token = lexer.nextToken()).getType() != Token.EOF) {
                String tokenType = lexer.getVocabulary().getSymbolicName(token.getType());
                System.out.printf("Token: %-15s | Text: %-15s | Line: %d, Column: %d%n",
                        tokenType,
                        token.getText(),
                        token.getLine(),
                        token.getCharPositionInLine());
            }

        } catch (IOException e) {
            System.err.println("Failed to read input file: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected error during tokenization:");
            e.printStackTrace();
        }
    }
}
