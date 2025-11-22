package athleticsteamapp;

import java.text.DecimalFormat;
import java.util.Scanner;

public class AthleticsTeamApp {

    public static double calcAvgDistance(double[] distances){   
    //calculate avgerage distance
    double sum = 0, avg;  
        for (double distance : distances) 
        {
          sum += distance;  
        }
       avg = sum / distances.length;
    //return average
    return avg;
    }
    
    public static int determineFastRunner(double[] distances, double avg){
     //determine the index of the runner that run more than average
     int index = 0;   
        for (int i = 0; i < distances.length; i++) 
        {
          if(distances[i] > avg)
          {
            index = i;  
          }
        }
    //return index
     return index;
    }
    
    public static void displayMemberDetails(String[] memNames, int[] memAges, double[] distances, double avg, int index){
        System.out.println("Club Member Information:");
        System.out.println("Name" + "\t" + "Age" + "\t" + "Distance");
        
        for (int i = 0; i < distances.length; i++)
        {
         System.out.println(memNames[i] + "\t" + memAges[i] + "\t" + distances[i]);
        }
           
        System.out.println(memNames[index] + " run is above the average distance"
                    + " by Club Members");
        //format
        DecimalFormat df = new DecimalFormat("0.0");
        System.out.println("Average Distance Run by Club Members: " + df.format(avg)
                + " kilometers");
    }
    
    public static void main(String[] args) {
    //declare two parallel arrays and initialise them with the table info
    String[] memberNames = {"Sello M.", "Jason P.", "Lethu A.", "Banda B.", "Johnn B.", "Wicky J."};
    int[] memberAges = {35, 42, 42, 25, 32, 49}; 
    //declare paallel arrays with prompt    
    double[] distanceRun = new double[6];
    //scanner
    Scanner sc = new Scanner(System.in); 
    //prompt user to enter distance
        for (int i = 0; i < memberAges.length; i++)
        {
            System.out.print("Enter distance run by " + memberNames[i] + 
                    " (in kilometers):");
            distanceRun[i] = sc.nextDouble();
        } 
    //calculate teams average by call method
    double average = calcAvgDistance(distanceRun);
    //call method
    int fast = determineFastRunner(distanceRun, average);
    //call display method
    int index = 0;
    displayMemberDetails(memberNames, memberAges, distanceRun, average, index);
    
    }
    
}
