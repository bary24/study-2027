public class Array {

    public void printArray() {
        String[] numbersArray = { "2", "3", "4" };

        for (String element : numbersArray) {
            System.out.println(element);
        }
    }

    public static void main(String[] args) {
        Array array = new Array();
        array.printArray();
    }
}
