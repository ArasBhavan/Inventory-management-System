package JAVA_PROJECT;

import java.util.*;
class Polymer {
	String name;
	int quantity; // in kg
	double pricePerKg;

	Polymer(String name, int quantity, double pricePerKg) {
		this.name = name;
		this.quantity = quantity;
		this.pricePerKg = pricePerKg;
	}

	double getTotalValue() {
		return quantity * pricePerKg;
	}

	public String toString() {
		return String.format("%-10s | %-10d | Rs. %-10.2f | Rs. %-10.2f", name, quantity, pricePerKg, getTotalValue());
	}
}

public class InventoryManagementSystem {
	static Scanner sc = new Scanner(System.in);
	static HashMap<String, Polymer> inventory = new HashMap<>();
	
	static String green = "\u001B[32m"; // ANSI escape code
	static String normal = "\u001B[0m";// SGR code ->Select Graphic Rendition (SGR) code.
	static String red = "\u001B[31m";  
	static String yellow = "\u001B[33m";

	static void initializeInventory() {
		inventory.put("LD", new Polymer("LD", 10000, 101));
		inventory.put("LLD", new Polymer("LLD", 10000, 120));
		inventory.put("EVA", new Polymer("EVA", 10000, 144));
		inventory.put("HDPE", new Polymer("HDPE", 10000, 130));
		inventory.put("PP", new Polymer("PP", 10000, 111));
		inventory.put("PVC", new Polymer("PVC", 10000, 290));
	}

	static void displayInventory() {
		String uName = "Aras";
		String pass = "1308";
		System.out.print("🔐 Enter Username: " + green);
		String un = sc.next();
		System.out.print(normal + "🔑 Enter Password: " + green);
		String pw = sc.next();
		if (uName.equals(un) && pass.equals(pw)) {
			System.out.println(normal + "\n✅ Login Successful! Displaying Inventory...");
			System.out.println("\n============= 📊 CURRENT POLYMER INVENTORY ==================");
			System.out.println("Polymer    |Quantity(kg)| Price/kg       | Total Value");
			System.out.println("----------------------------------------------------------");
			for (Polymer p : inventory.values()) {
				System.out.println(p);
			}
			System.out.println("----------------------------------------------------------");
		} else {
			System.out.println(red + "❎ Invalid username or password!" + normal);
		}
	}

	static void purchase() {
		System.out.print("\n➕ Enter Polymer Name (LD/LLD/EVA/HDPE/PP/PVC): ");
		String name = sc.next().toUpperCase();
		if (inventory.containsKey(name)) {   
			System.out.print("📦 Enter quantity to purchase (kgs): ");
			int qty = sc.nextInt();
			inventory.get(name).quantity += qty;
			
			System.out.println("✅ " + qty + " kgs purchased successfully for " + name + ".");
		} else {
			System.out.println(red + "❌ Polymer not found!" + normal);
		}
	}

	static void Sales() {
		System.out.print("\n💼 Enter Polymer Name (LD/LLD/EVA/HDPE/PP/PVC): ");
		String name = sc.next().toUpperCase();
		if (inventory.containsKey(name)) {
			System.out.print("📉 Enter quantity sold (kg): ");
			int qty = sc.nextInt();
			Polymer p = inventory.get(name);
			if (qty <= p.quantity) {
				p.quantity -= qty;
				double saleValue = qty * p.pricePerKg;
				System.out.println("💰 Sale "+qty+"kgs"+"! Total Sale Value: Rs. " + saleValue);
			} else {
				System.out.println(red + "⚠️ Not enough stock! Available: " + p.quantity + " kg" + normal);
			}  
		} else {
			System.out.println(red + "❌ Polymer not found!" + normal);
		}
	}
    
	static void showAnalytics() {
		System.out.println("\n📈 INVENTORY ANALYTICS");
		double totalValue = 0;  
		Polymer maxValuePolymer = null;
		for (Polymer p : inventory.values()) {
			totalValue += p.getTotalValue();
			if (maxValuePolymer == null || p.getTotalValue() > maxValuePolymer.getTotalValue()) {
				maxValuePolymer = p;
			}
		}
		System.out.println(yellow + "🔢 Total Inventory Value: Rs. " + totalValue);
		System.out.println("🏆 Highest Value Polymer: " + maxValuePolymer.name + " (Rs. "
				+ maxValuePolymer.getTotalValue() + ")" + normal);
	}

	public static void main(String[] args) { 
		initializeInventory();  
		while (true) { // entry contorolled loop
			System.out.println("\n******** "+yellow+"🚛 POLYMER INVENTORY MANAGEMENT SYSTEM"+normal+" ********");
			System.out.println("1️ View Inventory");
			System.out.println("2️ Purchase");
			System.out.println("3️ Sales");
			System.out.println("4️ Inventory Analytics");
			System.out.println("5️ Exit");
			System.out.print("📌 Enter your choice: ");
			int choice = sc.nextInt();
			switch (choice) {  //1 2 3 4 5 8888866544
			case 1:
				displayInventory();
				break;
			case 2:
				purchase();
				break;
			case 3:
				Sales();
				break;
			case 4:
				showAnalytics();
				break; 
			case 5:
				System.out.println("🛑 Exiting System... Thank you🤗!");
				return;     
			default:
				System.out.println(red + "❌ Invalid Choice! Please try again." + normal);
			}
		}
	}
}
