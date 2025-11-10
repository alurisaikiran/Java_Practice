public class SwitchStatementRunner {
    public static void main(String[] args) {
        puzzle1();
    }
    public static void puzzle1() {
        int value = 4;
        switch (value) {
            case 1:
                System.out.println("Value was 1");
                break;
            case 2:
                System.out.println("Value was 2");
                break;
            case 3: // Without break, it will continue to the next case
                System.out.println("Value was 3");
            case 4:
                System.out.println("Value was 4");
                //break;
            default:
                System.out.println("Value was not 1, 2, 3, or 4");
                break;
        }
    }
}
