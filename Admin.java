import java.io.*;
import java.util.Scanner;
import java.lang.*;

public class Admin
{
  /*==============================================================================
 |  void Admin                                                                  |
 |------------------------------------------------------------------------------|
 |  returns none                                                                |
 |------------------------------------------------------------------------------|
 |  no parameter                                                                |
 |------------------------------------------------------------------------------|
 |  This program consists the admin system and does everything about the admin. |
 ==============================================================================*/
    public static void admin()
    {
        //declaring scanner and variables
        Scanner sc = new Scanner(System.in);
        String fileName = "admin.txt";
        String numRoomFile = "hotelroom.txt";
        String option = "";
        String lineIn = "";
        String adminID = "";
        String adminPin = "";
        String tempName = "temporary.txt";
        String adminName = "";
        String lineIn2 = "";
        String lineIn3 = "";
        int roomNum = 0;
        int addRoom = 0;
        int deleteRoom = 0;
        int lineCount = 0;
        String line = "";
        String hireFire = "";
        String fireID = "";
        String hireID = "";
        boolean test = true;


        //main menu, process, and whatever is related to admin
        while (test)
        {
            //main menu that asks for options
            System.out.print("1. add room\n" +
                    "2. delete room\n" +
                    "3. fire or hire employee\n" +
                    "4. changing admin ID and Pin\n" +
                    "5. admin logout\n\n" +
                    "enter option here: ");
            //usr input
            option = sc.nextLine();
            try
            {
                BufferedReader reader = new BufferedReader(new FileReader(fileName));
                BufferedWriter writer = new BufferedWriter(new FileWriter(tempName, false));

                //switch case statement for all option 1~4(3 not working)
                switch (option) {
                    //first case: add room
                    case "1":
                        //initializing variables
                        addRoom = 0;
                        lineCount = 0;
                        lineIn = "";

                        lineIn = reader.readLine();
                        //usr input
                        System.out.print("add amount of room to add here: ");
                        addRoom = sc.nextInt();
                        sc.nextLine();

                        //loop that gets input until correct input is inputted
                        while (addRoom < 0)
                        {
                            System.out.print("add amount of room to delete here: ");
                            addRoom = sc.nextInt();
                            sc.nextLine();
                        }

                        //reading and checks if it is the corresponding line to number of rooms
                        while (lineIn != null)
                        {
                            //checks and writes the new number of rooms
                            if (lineCount == 4)
                            {
                                writer.write("# of Rooms: " + (Integer.parseInt(lineIn.substring(12)) + addRoom) + "\n");
                                roomNum = (Integer.parseInt(lineIn.substring(12)) + addRoom) + addRoom;
                            }
                            else
                                writer.write(lineIn + "\n");

                            lineIn = reader.readLine();
                            lineCount++;
                        }

                        //prints room
                        System.out.println(addRoom + " rooms added");
                        break;

                    //option 2: delete room
                    case "2":
                        //initializing variables
                        lineCount = 0;
                        deleteRoom = 0;
                        lineIn = "";
                        //user input
                        lineIn = reader.readLine();
                        System.out.print("add amount of room to delete here: ");
                        deleteRoom = sc.nextInt();
                        sc.nextLine();
                        //loop that gets input until correct input is inputted
                        while (deleteRoom < 0)
                        {
                            System.out.print("add amount of room to delete here: ");
                            deleteRoom = sc.nextInt();
                            sc.nextLine();
                        }
                        //reading and checks if it is the corresponding line to number of rooms
                        while (lineIn != null)
                        {
                            //writes new number of rooms
                            if (lineCount == 4)
                            {
                                writer.write("# of Rooms: " + (Integer.parseInt(lineIn.substring(12)) - addRoom) + "\n");
                                roomNum = (Integer.parseInt(lineIn.substring(12)) - addRoom);
                            }
                            //changes the number of room deletes
                            else if (lineCount == 5)
                            {
                                writer.write("Deleted Rooms: " + deleteRoom);
                                roomNum = roomNum - deleteRoom;
                            }
                            else
                                writer.write(lineIn + "\n");

                            lineIn = reader.readLine();
                            lineCount++;
                        }
                        //prints number of room deleted
                        System.out.println(deleteRoom + " rooms deleted");
                        break;
                    //fire or hire(does not work)
                    case "3":
                        //initializing variables
                        lineCount = 0;
                        lineIn = "";
                        lineIn = reader.readLine();

                        //user input
                        System.out.print("Fire or Hire:? F for fire and H for hire: ");
                        hireFire = sc.nextLine().toUpperCase();

                        //checks what the user wants
                        if (hireFire.equals("F")) {
                            System.out.print("find employee to fire by ID: ");
                            fireID = sc.nextLine();
                            while (lineIn != null) {
                                if (lineIn.substring(11).equals(fireID))
                                    writer.write("");
                                else
                                    writer.write(lineIn + "\n");
                                lineIn = reader.readLine();
                            }
                        }
                        else if (hireFire.equals("H"))
                        {
                            while (lineIn != null)
                            {
                                if (lineCount == 7)
                                    writer.write("Employees: \n" + hireID + "\n");
                                else
                                    writer.write(lineIn + "\n");
                                lineIn = reader.readLine();
                                lineCount++;
                            }
                        }
                        break;

                    //changing admin name, UID, and pin
                    case "4":
                        //initializing variables
                        lineCount = 0;
                        lineIn = "";
                        lineIn = reader.readLine();

                        //user input
                        System.out.print("Enter new admin name here: ");
                        adminName = sc.nextLine();
                        System.out.print("Enter new admin UID here: ");
                        adminID = sc.nextLine();
                        System.out.print("Enter new admin password here: ");
                        adminPin = sc.nextLine();

                        //loop that gets input until correct input is inputted
                        while (!(adminID.length() == 6) || !(adminPin.length() == 4))
                        {
                            System.out.print("Enter new admin UID here: ");
                            adminID = sc.nextLine();

                            System.out.print("Enter new admin password here: ");
                            adminPin = sc.nextLine();
                        }

                        //reading and checks if it is the corresponding line to number of rooms and changes name, pin and UID
                        while (lineIn != null)
                        {
                            if (lineCount == 0)
                                writer.write("Administer: " + adminName + "\n");
                            else if (lineCount == 1)
                                writer.write("Id Number: " + adminID + "\n");
                            else if (lineCount == 2)
                                writer.write("Pin Number: " + adminPin + "\n");
                            else
                                writer.write(lineIn + "\n");
                            lineIn = reader.readLine();
                            lineCount++;
                        }
                        break;
                    //log out
                    case "5":
                        System.out.println("Thanks for using cs!\n\n");
                        //ends the loop
                        test = false;

                        break;
                }

                //closing reader and writer
                writer.close();
                reader.close();


            }
            //exception
            catch (IOException e)
            {
                System.out.println(e + " problem reading " + fileName + " or " + tempName);
            }

            //record changes from temporary file
            changeHotelRoom(roomNum, numRoomFile);
            //not working properly, changeAdmin(adminID, adminPin, fileName);
        }
    }

    /*==============================================================================
 |  void changeAdmin                                                            |
 |------------------------------------------------------------------------------|
 |  returns none                                                                |
 |------------------------------------------------------------------------------|
 |   String iD - the admin ID                                                   |
 |   String pin - the admin pin                                                 |
 |   String file - the admin.txt file                                           |
 |------------------------------------------------------------------------------|
 |  This program changes the password and UID for the admin file                |
 ==============================================================================*/
    public static void changeAdmin(String iD, String pin, String file)
    {
        //initializing variable
        String lineIn = "";
        int lineCount = 0;
        try
        {
            BufferedWriter writer1 = new BufferedWriter(new FileWriter(file, false));
            BufferedReader reader1 = new BufferedReader(new FileReader(file));
            lineIn = reader1.readLine();

            //reading and checks if it is the corresponding line to number of rooms and changes name, pin and UID
            while (lineIn != null)
            {
                if (lineIn.equals("Id Number: "))
                {
                    writer1.write("Id Number: " + iD + "\n");
                }
                else if (lineIn.equals("Pin Number: "))
                {
                    writer1.write("Pin Number: " + pin + "\n");
                }
                else
                {
                    writer1.write(lineIn + "\n");
                }
                lineIn = reader1.readLine();
                lineCount++;
            }

            //closing reader and writer
            writer1.close();
            reader1.close();
        }

        //exception
        catch (IOException s)
        {
            System.out.println(s + " problem reading/writing " + file);
        }
    }

    /*==============================================================================
 |  void changeHotelRoom                                                        |
 |------------------------------------------------------------------------------|
 |  returns none                                                                |
 |------------------------------------------------------------------------------|
 |  int num - number of rooms                                                   |
 |  String file - file name of hotelroom                                        |
 |------------------------------------------------------------------------------|
 |  This program changes number of rooms for hotelroom.txt.                     |
 ==============================================================================*/
    public static void changeHotelRoom(int num, String file)
    {
        //initializing variable
        String lineIn = "";
        try {
            BufferedWriter writer2 = new BufferedWriter(new FileWriter(file, false));
            //writing changes to the hotelroom file
            writer2.write(num + "\n");
            writer2.close();
        }
        //exception
        catch (IOException r)
        {
            System.out.println(r + " problem reading/writing " + file);
        }
    }

}