package codeAlpha_hotelreservationsystem;
import java.util.Scanner;
import java.io.IOException;
import java.io.FileWriter;
class Room{
	int roomNumber;
	String roomType;
	int price;
	boolean isBooked;
	String customerName;
	
	Room(int roomNumber, String roomType, int price)
	{
		this.roomNumber=roomNumber;
		this.roomType=roomType;
		this.price=price;
		this.isBooked=false;
		this.customerName="";
	}
	
	void displayRoom()
	{
		System.out.printf("%-10d %-15s %-10d %-10s\n",roomNumber,roomType,price,(isBooked?"Booked":"Available"));
	}
	
}
public class hotelRS {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Room[] rooms= {
				new Room(100,"Standard",999),
				new Room(101,"Deluxe",1999),
				new Room(102,"Suite",2999),
		};
		int ch;
		do
		{
			System.out.print("\n=====HOTEL RESERVATION SYSTEM=====\n");
			System.out.println("1. View Rooms");
			System.out.println("2. Book Room");
			System.out.println("3. Cancel Booking");
			System.out.println("4. View Bookings");
			System.out.println("5. Exit");
			System.out.println("Enter Your Choice");
			ch=sc.nextInt();
			sc.nextLine();
			switch(ch) 
			{
			case 1:
				System.out.printf("%-10s %-15s %-10s %-10s\n","Room No","Room Type","Price","Status");
				for(Room room:rooms)
				{
					room.displayRoom();
				}
				break;
			case 2:
				System.out.print("Enter Your Name: ");
				String name=sc.nextLine();
				System.out.print("Enter Room Number: ");
				int roomNo=sc.nextInt();
				boolean found=false;
				for(Room room:rooms)
				{
					if(room.roomNumber==roomNo)
					{
						found=true;
						if(!room.isBooked)
						{
							room.isBooked=true;
							room.customerName=name;
							System.out.println("\nPayment Successful !");
							System.out.print("Room Booked Successfully !");
							try
							{
								FileWriter fw=new FileWriter("Bookings.txt",true);
								fw.write("customer Name:"+room.customerName+"\n");
								fw.write("Room Number:"+room.roomNumber+"\n");
								fw.write("Room Type:"+room.roomType+"\n");
								fw.write("Price:"+room.price+"\n");
								fw.write("---------------------\n");
								fw.close();
							}catch(IOException e)
							{
								System.out.println("File Error!");
							}
						}
						else
						{
							System.out.println("Room Already Booked!");
						}
					}
				}
				if(!found)
				{
					System.out.println("Invalid Room Number!");
				}
				break;

			case 3:
				System.out.print("Enter Room Number to Cancel:");
				int cancelRoom=sc.nextInt();
				boolean cancelFound=false;
				for(Room room:rooms)
				{
					if(room.roomNumber==cancelRoom)
					{
						cancelFound=true;
						if(room.isBooked)
						{
							room.isBooked=false;
							room.customerName="";
							System.out.println("Booking Cancelled!");
						}
						else
						{
							System.out.println("Room is not booked.");
						}
					}
				}
				if(!cancelFound)
				{
					System.out.println("Invaid Room Number!");
				}
				break;
				
			case 4:
				boolean bookingFound=false;
				System.out.println("\n=====BOOKING DETAILS=====");
				for(Room room:rooms)
				{
					if(room.isBooked)
					{
						bookingFound=true;
						System.out.println("Customer Name:"+room.customerName);
						System.out.println("Room Number:"+room.roomNumber);
						System.out.println("Room Type:"+room.roomType);
						System.out.println("Price:"+room.price);
						System.out.println("------------------------");
					}
				}
				if(!bookingFound)
				{
					System.out.println("No Bookings Found.");
				}
				break;
				
			case 5:
				System.out.println("Thank You!");
				break;
				
			default:
				System.out.println("Invalid Choice!");
			}
		}while(ch!=5);
		sc.close();
		}
  }
