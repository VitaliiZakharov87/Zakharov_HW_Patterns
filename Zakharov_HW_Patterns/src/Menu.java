import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;

public class Menu {
    protected String header1;
    protected String header2;
    protected List<String> optionList;

    public Menu(String header1, String header2, List<String> optionList) {
        this.header1 = header1;
        this.header2 = header2;
        this.optionList = optionList;
    }

    public void showMenu() {
        System.out.println(header1);
        System.out.println(header2);
        for (String option : optionList) System.out.println(option);
        System.out.println();
    }
}
