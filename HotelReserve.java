import java.io.*;
import java.util.Arrays;
import java.util.Scanner;

public class HotelReserve
{
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      BufferedWriter in;
      BufferedReader out;
      String userID;
      String password;
      String lineIn;
      String option;
      String month = "";
      int year = 0;
      String day = "";
      String adminID = "0000";
      String adminPin = "1234";
      String customName = "";
      String name = "";
      String[] contents = {};
      String[] nameList = {};
      boolean test = true;
      boolean notQuit = true;
      boolean roomDoesntMatch = true;
      boolean roomAvailable = true;
      String isCheck = "";
      int j = 0;
      int room = 0;
      int option2 = 0;
      int l = 0;
      int r = 0;
      
      
      while (test) {
         String fileName = "employee.txt";
         try {
            BufferedReader reader = new BufferedReader(new FileReader(fileName));
            System.out.print("enter UID here: ");
            userID = sc.nextLine();
            System.out.print("enter password here: ");
            password = sc.nextLine();
            lineIn = reader.readLine();
         
            while (lineIn != null) {
               if (userID.equals(lineIn.substring(0, 6)) && password.equals(lineIn.substring(6, 10))) {
                  System.out.println("Login successful, hello " + lineIn.substring(10) + "\n");
                  test = false;
               }
               lineIn = reader.readLine();
            }
         
            System.out.print("1. List the unavailable rooms for a given date\n" +
                        "2. All the Reservations made under the given name\n" +
                        "3. Change Reservation Details\n"+
                        "4. Log out\n\n" +
                        "Enter option here: ");
            option = sc.nextLine();
            while (true)
            {
               if (option.equals("1"))
               {
                  System.out.print("Enter Customer Name: ");
                  name = sc.nextLine();
                  System.out.print("Enter year here: ");
                  year = sc.nextInt();
                  System.out.print("Enter month here: ");
                  month = sc.nextLine();
                  System.out.print("Enter day here: ");
                  day = sc.nextLine();
                  int[] availability = Data.getAvailability(month + day, "" + year);
                  for (int i = 0; i < availability.length; i++)
                  {
                     if (availability[i] == 0)
                        System.out.println("No Reservation Made for that Date");
                     else
                        System.out.println(availability[i]);
                  }
                  System.out.println("");
                        
                  try
                  {
                     in = new BufferedWriter(new FileWriter(year + ".txt", true));
                     while(roomAvailable)
                     {
                        System.out.print("Enter Room Number: ");
                        room = sc.nextInt();
                     
                        while(roomDoesntMatch)
                        {
                           if((room != availability[j]) && (j < availability.length))
                           {  
                              if(j == (availability.length - 1))
                              {
                                 System.out.println("The Room is AVAILABLE");
                                 in.write(userID + month + day + room + name.toUpperCase());
                                 in.newLine();
                                 roomDoesntMatch = false;
                                 roomAvailable = false;
                              }
                              j++;
                           }
                           
                           else
                           {
                              System.out.println("Room " + availability[j] + " is not available.");
                              j = 0;
                              roomDoesntMatch = false;
                           }
                        }
                        roomDoesntMatch = true;
                     }
                     in.close();
                  }
                  catch(IOException e)
                  {
                     System.out.println("ERROR: " + e);
                  }
                  
                  sc.nextLine();
                  System.out.print("1. List the available rooms for a given date\n" +
                                "2. List all the reservations for a given date\n" +
                                "3. Look up all the reservations made under a certain name\n" +
                                "4. Make a reservation for a room\n" +
                                "Enter option here: ");
                  option = sc.nextLine();
               }
               else if (option.equals("2"))
               {
                  System.out.print("Do you want to quit? cancel or not?");
                  isCheck = sc.nextLine();
                  if (!isCheck.equalsIgnoreCase("quit"))
                  {
                     System.out.print("Enter customer name here: ");
                     customName = sc.nextLine();
                     nameList = Data.getCancelList(customName);
                     
                     if(nameList.length != 0)
                     {
                        System.out.print("Enter the Year Again Please: ");
                        year = sc.nextInt();
                     
                        System.out.print("Enter Reservation to Cancel: ");
                        option2 = sc.nextInt();
                     
                        contents = new String[Data.countLines(year)];
                        try
                        {
                           out = new BufferedReader(new FileReader(year + ".txt"));
                           lineIn = out.readLine();
                        
                           while(lineIn != null)
                           {
                              contents[r] = lineIn;
                              lineIn = out.readLine();
                              r++;
                           }
                        
                           in = new BufferedWriter(new FileWriter(year + ".txt", false));
                           
                           for(int i = 0;i < contents.length;i++)
                           {
                              if((contents[i].equals(nameList[option2 - 1])) == false)
                              {
                                 in.write(contents[i]);
                                 in.newLine();
                              }
                           }
                        
                           in.close();
                        }
                        catch(IOException e)
                        {
                           System.out.println("ERROR: " + e);
                        }
                     }
                  }
                  System.out.print("1. List the available rooms for a given date\n" +
                                "2. List all the reservations for a given date\n" +
                                "3. Look up all the reservations made under a certain name\n" +
                                "4. Make a reservation for a room\n" +
                                "Enter option here: ");
                  option = sc.nextLine();
               }
               else if (option.equals("3"))
               {
                  System.out.print("Enter name of customer here: ");
                  customName = sc.nextLine();
               
                  Data.changeDetails(customName, userID);
               }
               else
               {
                  System.out.print("1. List the available rooms for a given date\n" +
                                "2. List all the reservations for a given date\n" +
                                "3. Look up all the reservations made under a certain name\n" +
                                "4. Make a reservation for a room\n" +
                                "Enter option here: ");
                  option = sc.nextLine();
               
               }
            }
         
         }
         catch (IOException e)
         {
            System.out.println(e + " problem reading " + fileName);
         }
      }
   }
}