package example;

import java.io.IOException;

/**
 * Class for getting your Grade API token.
 */
public class GetToken {

    /**
     * Run to get your token after you complete the code.
     * @param args unused arguments
     */
    public static void main(String[] args) {
        GetExample example = new GetExample();

        String gradeAPISignUpURL = "https://grade-apis.panchen.ca/signUp";
        // Example call (depending on how run() is defined):
        String response = null; // or run(gradeAPISignUpURL, "POST")
        try {
            response = example.run(gradeAPISignUpURL);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        System.out.println(response);
    }
}
