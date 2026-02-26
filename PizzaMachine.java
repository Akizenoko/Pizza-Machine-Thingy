import java.util.Scanner;

public class PizzaMachine{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
            String Name;
            String ChoiceCheese, ChoiceMayo, ChoiceKetchup;
            int Tomato = 0, Pepperoni = 0, Mushroom = 0, Potato = 0,
                Beef = 0, Pork = 0, Pineapple = 0, Cheese = 0,
                Ketchup = 0, Mayo = 0, Total = 0, Money = 0, Change = 0;


            System.out.println("Welcome to the Pizzeria!");
            System.out.print("Please Enter Your Name: ");
            Name = scanner.nextLine();

            System.out.println("Hello there "+Name+"!");
            System.out.println("Now, Lets make your Pizza!");

            System.out.print("\nNumber of Tomato Slices: ");
            Tomato = scanner.nextInt();
            System.out.print("Number of Pepperoni Slices: ");
            Pepperoni = scanner.nextInt();
            System.out.print("Number of Mushroom Slices: ");
            Mushroom = scanner.nextInt();
            System.out.print("Number of Potato Slices: ");
            Potato = scanner.nextInt();
            System.out.print("Number of Beef Slices: ");
            Beef = scanner.nextInt();
            System.out.print("Number of Pork Slices: ");
            Pork = scanner.nextInt();
            System.out.print("Number of Pineapple Slices: ");
            Pineapple = scanner.nextInt();
            System.out.print("\nAdd Cheese?[Y/N]: "); 
            ChoiceCheese = scanner.next();
            System.out.print("Add Ketchup?[Y/N]: "); 
            ChoiceKetchup = scanner.next();
            System.out.print("Add Mayo?[Y/N]: "); 
            ChoiceMayo = scanner.next();

                if(ChoiceCheese == "Y" || ChoiceCheese == "y"){
                    Cheese = 1;
                }
                else{}
                if(ChoiceKetchup == "Y" || ChoiceKetchup == "y"){
                    Ketchup = 1;
                }
                else{}
                if(ChoiceMayo == "Y" || ChoiceMayo == "y"){
                    Mayo = 2;
                }
                else{}
            
            Tomato *= 1;
            Pepperoni *= 1;
            Mushroom *= 2;
            Potato *= 1;
            Beef *= 3;
            Pork *= 3;
            Pineapple *= 2;

            Total = Tomato + Pepperoni + Mushroom + Potato + Beef 
            + Pork + Pineapple + Cheese + Ketchup + Mayo;

            System.out.println("The Total Cost is: " + Total + "$");
            
		
		do{
		System.out.print("Money: ");
            		Money = scanner.nextInt();

				if(Money < Total){
					System.out.print("Not Enough Credits");
				}
				else{
				Change = Money - Total;
                break;
				}
                
		}while(Money<Total);
            System.out.println("Change: "+Change+"$");
            System.out.print("Thank You For Buying!");
            
        scanner.close();
    }

}