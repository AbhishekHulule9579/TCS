package demo1;

public class ReplaceSpaces {

    public static String replaceSpaceWithSymbol(String input) {
        return input.replace(" ", "%?");
    }

    public static void main(String[] args) {
        String str = "Hello World Java";
        String result = replaceSpaceWithSymbol(str);
        System.out.println("Modified string: " + result);
    }
}
