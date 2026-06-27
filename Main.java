import java.util.*;

class MilitaryCommandSystem {
    private ArrayList<String> members = new ArrayList<>();
    private int totalUnits=0;
    private int missionUnits=0;
    private int deploymentPosition=0;

    public void addMembers(Scanner sc){
        try{
            System.out.print("Enter number of members: ");
            int n=sc.nextInt();
            sc.nextLine();
            for(int i=1;i<=n;i++){
                System.out.print("Enter Member "+i+" Name: ");
                members.add(sc.nextLine());
            }
            System.out.println("Members added successfully.");
        }catch(InputMismatchException e){
            System.out.println("Invalid input.");
            sc.nextLine();
        }
    }

    public void createUnits(Scanner sc){
        try{
            System.out.print("Members per Unit: ");
            int m=sc.nextInt();
            System.out.print("Number of Units: ");
            int u=sc.nextInt();
            totalUnits=m*u;
            System.out.println("Total Members in Units: "+totalUnits);
        }catch(InputMismatchException e){
            System.out.println("Invalid input.");
            sc.nextLine();
        }
    }

    public void setMission(Scanner sc){
        try{
            System.out.print("Enter total units: ");
            missionUnits=sc.nextInt();
            for(int i=1;i<=missionUnits;i++)
                System.out.println("Mission assigned to Unit "+i);
        }catch(InputMismatchException e){
            System.out.println("Invalid input.");
            sc.nextLine();
        }
    }

    public void deployment(Scanner sc){
        try{
            System.out.println("1.Troops\n2.Tanks\n3.Aircraft");
            deploymentPosition=sc.nextInt();
            switch(deploymentPosition){
                case 1->System.out.println("Troops deployed.");
                case 2->System.out.println("Tanks deployed.");
                case 3->System.out.println("Aircraft deployed.");
                default->System.out.println("Invalid choice.");
            }
        }catch(InputMismatchException e){
            System.out.println("Invalid input.");
            sc.nextLine();
        }
    }

    public void viewControlRoom(){
        System.out.println("Members: "+members);
        System.out.println("Total Members in Units: "+totalUnits);
        System.out.println("Mission Units: "+missionUnits);
        System.out.println("Deployment Position: "+deploymentPosition);
    }
}

public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        MilitaryCommandSystem m=new MilitaryCommandSystem();
        int ch;
        do{
            System.out.println("\n1.Add Members\n2.Create Units\n3.Set Mission\n4.Deployment\n5.View Control Room\n6.Exit");
            System.out.print("Choice: ");
            ch=sc.nextInt();
            switch(ch){
                case 1->m.addMembers(sc);
                case 2->m.createUnits(sc);
                case 3->m.setMission(sc);
                case 4->m.deployment(sc);
                case 5->m.viewControlRoom();
                case 6->System.out.println("Exiting...");
                default->System.out.println("Invalid Choice");
            }
        }while(ch!=6);
        sc.close();
    }
}
