package FacadePattern;

import java.util.Scanner;

public class MultiMediaApp {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        MediaFacade mediaFacade=new MediaFacade();
        System.out.println("Welcome to media player app");
        String action=sc.nextLine();
        mediaFacade.performAction(action);
        sc.close();
    }
}
