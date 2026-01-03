package Assignment1;

public class Marksheet {
	
	public static void main(String[] args) {
        // Data Storage
        int math = 99, english = 80, nepali = 87, computer = 88, science = 69;
        
        // Calculations
        int total = math + english + nepali + computer + science;
        double percent = total / 5.0; // Dividing by 5 subjects

        // Formatting Output
        System.out.println("Subject\t\tMarks");
        System.out.println("-------\t\t----------");
        System.out.println("Math\t\t" + math);
        System.out.println("English\t\t" + english);
        System.out.println("Nepali\t\t" + nepali);
        System.out.println("Computer\t" + computer);
        System.out.println("Science\t\t" + science);
        System.out.println("----------------------------");
        System.out.println("Total\t\t" + total);
        System.out.println("Percent\t\t" + percent + " %");
        System.out.println("----------------------------");
    }

}
