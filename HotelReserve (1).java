import java.io.*;
import java.util.Arrays;
import java.util.Scanner;

public class HotelReserve
{
    public static void getPrompt(String str)
    {
        System.out.print("1. List the unavailable rooms for a given date\n" +
                "2. All the Reservations made under the given name\n" +
                "3. Change Reservation Details\n"+
                "4. Log out\n\n" +
                "Enter option here: ");
    }
    public static void login()
    {
        String fileName = "employee (1).txt";
        Scanner sc = new Scanner(System.in);
        String userID = "";
        String password = "";
        String lineIn;
        String adminID = "";
        String adminPin = "";
        String adminFile = "admin.txt";
        boolean test = true;
        int lineCount = 0;
        while (test)
        {
            try
            {
                BufferedReader reader2 = new BufferedReader(new FileReader(adminFile));
                String lineIn2 = reader2.readLine();
                lineCount = 0;
                while (lineIn2 != null)
                {
                    if (lineCount == 1)
                    {
                        adminID = lineIn2.substring(11);
                    }
                    else if (lineCount == 2)
                    {
                        adminPin = lineIn2.substring(12);
                    }
                    lineIn2 = reader2.readLine();
                    lineCount++;
                }
            }
            catch (IOException s)
            {
                System.out.println(s + " problem reading " + adminFile);
            }
        try
        {
            BufferedReader reader = new BufferedReader(new FileReader(fileName));
            System.out.print("enter UID here: ");
            userID = sc.nextLine();
            System.out.print("enter password here: ");
            password = sc.nextLine();
            lineIn = reader.readLine();


            if (userID.equals(adminID) && password.equals(adminPin))
            {
                System.out.println("Login successful, hello " + lineIn.substring(10) + " admin"+ "\n");
                Admin.admin();
            }
            else if (userID.equals(lineIn.substring(0, 6)) && password.equals(lineIn.substring(6, 10)))
            {
                System.out.println("Login successful, hello " + lineIn.substring(10) + "\n");
                test = false;
            }
            else
            {
                if (!userID.equals(lineIn.substring(0, 6)) && !userID.equals(adminID))
                    System.out.println("Wrong UID!!");
                if (!password.equals(lineIn.substring(6, 10)) && !password.equals(adminPin))
                    System.out.println("Wrong password");
            }
        }
        catch (IOException e)
        {
            System.out.println(e + " problem reading " + fileName);
        }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String userID = "";
        String password = "";
        String lineIn;
        String option = "";
        String month = "";
        String year = "";
        String day = "";
        String adminID = "0000";
        String adminPin = "1234";
        String customName = "";
        String[] nameList = {};
        boolean test = true;
        boolean notQuit = true;
        String isCheck = "";

        login();
        getPrompt(option);
        option = sc.nextLine();
                while (true)
                {
                    if (option.equals("1"))
                    {
                        System.out.print("Enter year here: ");
                        year = sc.nextLine();
                        System.out.print("Enter month here: ");
                        month = sc.nextLine();
                        System.out.print("Enter day here: ");
                        day = sc.nextLine();
                        int[] availability = Data.getAvailability(month + day, year);
                        for (int i = 0; i < availability.length; i++)
                        {
                            if (availability[i] == 0)
                                System.out.println("No Reservation Made for that Date");
                            else
                                System.out.println(availability[i]);
                        }

                        getPrompt(option);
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
                            if (nameList.length != 0)
                            {
                                for (int i = 0; i < nameList.length; i++)
                                    System.out.println(nameList[i]);
                            }
                            System.out.println("");
                        }
                        getPrompt(option);
                        option = sc.nextLine();
                    }
                    else if (option.equals("3"))
                    {
                        System.out.print("Enter name of customer here: ");
                        customName = sc.nextLine();

                        Data.changeDetails(customName, userID);
                    }
                    else if (option.equals("4"))
                    {
                        System.out.println("Thanks for using cs!\n\n");
                        login();
                    } else
                    {
                        getPrompt(option);
                        option = sc.nextLine();
                    }
                }
            }
    }
