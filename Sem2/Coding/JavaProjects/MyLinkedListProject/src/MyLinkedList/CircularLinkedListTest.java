package MyLinkedList;

import java.util.Scanner;

public class CircularLinkedListTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ch, data;
        CircularLinkedList list = new CircularLinkedList();
        do{
            System.out.println("Press 1 to insert node at Head");
            System.out.println("Press 2 to display the list");
            System.out.println("Press 0 to exit");
            System.out.println("Enter your choice: ");
            ch = sc.nextInt();
            switch (ch) {
                case 1:
                    System.out.println("Enter any integer value: ");
                    data = sc.nextInt();
                    list.addNodeAtHead(data);
                    break;
                case 2:
                    list.display();
                    break;
                case 0:
                    System.out.println("Good bye");
                    return; //exit from main()
                default:
                    break;
            }
        }while(ch != 0);
        sc.close();
    }
}
