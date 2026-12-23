public class LogLevels {
    
    public static String message(String logLine) {
        int spaceIndex=logLine.indexOf(" ");
        System.out.println(spaceIndex);
        String message=logLine.substring(spaceIndex+1,logLine.length());
        return message.strip();
    }

    public static String logLevel(String logLine) {
        int openingBracketIndex=logLine.indexOf("[");
        int closingBracketIndex=logLine.indexOf("]");
        String logLevel=logLine.substring(openingBracketIndex+1,closingBracketIndex);
        return logLevel.toLowerCase();
    }

    public static String reformat(String logLine) {
        return message(logLine)+" "+"("+logLevel(logLine)+")";
    }

    public static void main(String[] args){
        String result = reformat("[ERROR]: Invalid operation");
        System.out.println(result);
    }
}
