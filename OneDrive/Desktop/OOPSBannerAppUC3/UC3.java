public class UC3 {

    public static void main(String[] args) {
        printOOPS();
    }

    public static void printOOPS() {

        String line1 = String.join(" ", "*", "O", "O", "P", "S", "*");
        String border = String.join("", "********************");

        System.out.println(border);
        System.out.println(line1);
        System.out.println(border);
    }
}