package caranto;
import java.util.ArrayDeque;
import java.util.Scanner;

// Item class
class Item {
	String code;
	String name;
	int quantity;
	
	
	// Constructor
	Item(String code, String name, int quantity) {
	// assign fields
		this.code = code;
		this.name = name;
		this.quantity = quantity;
	}
	
	
	// toString() -> return formatted string
	@Override
	public String toString() {
		return code + " | " + name + " | " + quantity;
	}
}


// Truck class
class Truck {
	String plate;
	String driver;
	
	
	// Constructor
	Truck(String plate, String driver) {
	// assign fields
		this.plate = plate;
		this.driver = driver;
	}


	// toString() -> return formatted string
	@Override
	public String toString() {
		return plate + " | " + driver;
	}
}


class WarehouseLoadingSystem {

	Scanner sc = new Scanner(System.in);
	// Data structures
	ArrayDeque<Item> warehouseStack = new ArrayDeque<>();
	ArrayDeque<Truck> truckQueue = new ArrayDeque<>();
	
	
	// Store item
	void storeItem() {
	// ask user for code, name, quantity
		System.out.println("");
		System.out.println("Store Item");
		System.out.print("Enter Code: ");
		String code = sc.nextLine();
		System.out.print("Enter Name: ");
		String name = sc.nextLine();
		System.out.print("Enter Quantity: ");
		int quantity = sc.nextInt();
		
		sc.nextLine();
		System.out.println("");
		
	// create Item object
		Item item = new Item(code, name, quantity);
		
	// warehouseStack.push(item);
		warehouseStack.push(item);
		
	}
	
	
	// View stack
	void viewWarehouseStack() {
	// print "TOP →"
		System.out.println("");
		System.out.println("TOP →");
		
	// loop through warehouseStack
	// print each item
		for(Item stack : warehouseStack) {
			System.out.println(stack);
		}
	
	// print "← BOTTOM"
		System.out.println("← BOTTOM");
		System.out.println("");
	}
	
	
	// Register truck
	void registerTruck() {
		System.out.println("");
		System.out.println("Register Truck");
	// ask user for plate, driver
		System.out.print("Enter Plate: ");
		String plate = sc.nextLine();
		System.out.print("Enter Driver: ");
		String driver = sc.nextLine();
		System.out.println("");
		
	// create Truck object
		Truck truck = new Truck(plate, driver);
		
	// truckQueue.offer(truck);
		truckQueue.offer(truck);
	}
	
	
	// View trucks
	void viewWaitingTrucks() {
	// print "FRONT →"
		System.out.println("");
		System.out.println("FRONT →");
		
	// loop through truckQueue
	// print each truck
		for(Truck queue : truckQueue) {
			System.out.println(queue);
		}
	// print "← REAR"
		System.out.println("← REAR");
		System.out.println("");
	}
	
	
	// Load truck
	void loadNextTruck() {
		if(warehouseStack.isEmpty()) {
			System.out.println("No items available.");
		} else if(truckQueue.isEmpty()) {
			System.out.println("No trucks available.");
		} else {
		// pop item from warehouseStack
			Item item = warehouseStack.pop();
		// poll truck from truckQueue
			Truck truck = truckQueue.poll();
		// if both not null → print "Loaded: [item] → [truck]"
			System.out.println("Loaded: " + item + " → " + truck);
		}
	}
	
	
	// Main menu
	void run() {
		Scanner sc = new Scanner(System.in);
	int choice;
	do {
		// display menu
		System.out.println("Warehouse Loading System");
		System.out.println("[1] Store Item");
		System.out.println("[2] View Warehouse Stack");
		System.out.println("[3] Register Truck");
		System.out.println("[4] View Waiting Trucks");
		System.out.println("[5] Load Next Truck");
		System.out.println("[0] Exit");
		System.out.print("Enter Choice: ");
		
		// read choice
		choice = sc.nextInt();
		
		sc.nextLine();
		switch(choice) {
			case 1: storeItem(); break;
			case 2: viewWarehouseStack(); break;
			case 3: registerTruck(); break;
			case 4: viewWaitingTrucks(); break;
			case 5: loadNextTruck(); break;
			case 0: System.out.println("Exiting..."); break;
			}
		} while(choice != 0);
	}
	
	
	public static void main(String[] args) {
		new WarehouseLoadingSystem().run();
	}
}

