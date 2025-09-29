import java.util.Scanner;
import java.util.Random;

public class HealthKiosk{
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        // Task 1
        System.out.println("Welcome to Ashesi Health Kiosk");
        System.out.println("Enter service code (P/L/T/C): ");
        char serviceCode= input.nextLine().charAt(0);
        serviceCode=Character.toUpperCase(serviceCode);

        switch(serviceCode){
            case 'P':
                System.out.println("Go to: Pharmacy Desk");
                break;
            case 'L':
                System.out.println("Go to: Lab Desk");
                break;
            case 'T':
                System.out.println("Go to: Triage Desk");
                break;
            case 'C':
                System.out.println("Go to: Counseling Desk");
                break;
            default:
                System.out.println("Invalid Service Code");
        }

        // Task 2
        double bmi=0;
        double metricValue=0;
        System.out.println("1=BMI\n2=Dosage round-up\n3=Simple trig helper\n");
        System.out.println("Enter health metric: ");
        int healthMetric=input.nextInt();
        if(healthMetric==1){
            System.out.println("Please enter your weight(kg): ");
            double weight=input.nextDouble();
            System.out.println("Please enter your height(m): ");
            double height=input.nextDouble();
            bmi=weight/Math.pow(height,2);
            bmi=Math.round(bmi * 10)/10.0;
            metricValue=bmi;
            if(bmi<18.5){
                System.out.println("BMI: " + bmi + " Category: Underweight ");
            }else if(bmi>=18.5 && bmi<=24.9){
                System.out.println("BMI: " + bmi + " Category: Normal" );
            }else if(bmi>=25.0 && bmi<=29.9){
                System.out.println("BMI: " + bmi + " Category: Overweight ");
            }else{
                System.out.println("BMI: " + bmi + " Category: Obese " );
            }
                
        }
        else if(healthMetric==2){
            System.out.println("Enter required dosage: ");
            double dosage=input.nextDouble();
            final double DISPENSE=250;
            int numberOfTablets=(int)(Math.ceil(dosage/DISPENSE));
            metricValue=numberOfTablets;
            System.out.println(" Total Number of tablets is: "+numberOfTablets);
        }
        else if(healthMetric==3){
            System.out.println("Please enter angle in degrees: ");
            double angleDeg=input.nextDouble();
            double radians=Math.toRadians(angleDeg);
            double sinVal=Math.sin(radians);
            double cosVal=Math.cos(radians);
            metricValue=Math.round(sinVal*100)/100.0;
            System.out.println("Sin of angle: "+(Math.round(sinVal*1000)/1000.0));
            System.out.println("Cos of angle: "+(Math.round(cosVal*1000)/1000.0));
        }

        // Task 3
        char randomChar=(char)('A'+(int)(Math.random()*26));
        Random random=new Random();
        int n1=random.nextInt(7)+3;
        int n2=random.nextInt(7)+3;
        int n3=random.nextInt(7)+3;
        int n4=random.nextInt(7)+3;
        String idStudent=""+ randomChar+ n1+ n2+ n3+ n4;
        System.out.println("Student ID: "+idStudent);
        if(idStudent.length() !=5){
            System.out.println("Invalid length");
        }
        else if(!Character.isLetter(idStudent.charAt(0))){
            System.out.println("First char must be a letter");
        }
        else if(!(Character.isDigit(idStudent.charAt(1)) && Character.isDigit(idStudent.charAt(2)) && Character.isDigit(idStudent.charAt(3)) && Character.isDigit(idStudent.charAt(4)))){
            System.out.println("Invalid last 4 numbers");
        }
        else{
            System.out.println("ID OK");
        }

        // Task 4
        input.nextLine();
        System.out.println("Enter your first name: ");
        String name=input.nextLine();
        char firstLetter=Character.toUpperCase(name.charAt(0));
        char shiftedLetter=(char)('A'+(firstLetter-'A'+2) %26);

        String lastTwo=idStudent.substring(3);
        int roundedMetric=(int)Math.round(metricValue);
        String displayCode="" + shiftedLetter + lastTwo + "-" + roundedMetric;
        System.out.println("Display code: "+ displayCode);

        // Task 5
        System.out.println("Summary: ");
        switch(serviceCode){
            case 'P':
                System.out.println("PHARMACY | ID= " + idStudent + " | Code= " + displayCode);
                break;
            case 'T':
                System.out.println("TRIAGE | ID= " + idStudent + " |BMI= " + bmi + "| Code= " + displayCode);
                break;
            case 'L':
                System.out.println("LAB | ID= " + idStudent + "| Code= " + displayCode);
                break;
            case 'C':
                System.out.println("COUNSELING | ID= " + idStudent + "| Code= " + displayCode);
                break;
            default:
                System.out.println("Invalid Service code");
        }


    }
}