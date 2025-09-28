package InventoryManager;

import java.util.List;
import java.util.Locale.Category;
import java.util.Map;
import java.util.Set;

import javax.print.DocFlavor.STRING;

import com.sun.org.apache.xpath.internal.functions.FuncString;

import jdk.javadoc.internal.doclets.toolkit.util.DocFinder.Result.Skip;

//You must implement the logic inside these methods.

public class InventoryManager {

 // Task 1: Use a Map to store product SKUs and their stock quantities.
 public void addProductStock(Map<? extends String, ? extends Integer> sku, int quantity) {
	 
    Map<String,Integer> ls  = new Map<>();
    ls.putAll(sku);
    ls.put("stock1", 10);
    ls.put("stock2", 20);
    ls.put("stock3", 30);
    ls.put("stock4", 40);
 
	 
     // TODO: Add the product SKU and its initial stock quantity.
     // If the product already exists, this should INCREASE its stock by the given quantity.
 }

 public int getProductStock(String sku) {
	
	
Product prt = new Product();

prt.add("stock1",10);
prt.add("Stock2",20);
prt.add("Stock3",30);    // TODO: Return the current stock quantity for a specific product SKU.
     // If the product does not exist, return 0.
     return 0;
 }

 // Task 2: Use a Set to store the unique names of product categories.
 public void addCategory(String categoryName) {
	 
	 Set<String>  st = new Set<>();
	 st.add("Stock1")
	 st.add("Stock2")
	 st.add("stock3")
	 
     // TODO: Add a new, unique product category name to the set.
 }

 public Set<String> getAvailableCategories() {
	 
	 
	 Category cat = new Category();
	 
	 s.add(getAvailableCategories())
     // TODO: Return the set of all unique product categories.
     return Category;
 }

 // Task 3: Use a List to maintain a chronological log of sales.
 public void recordSale(String sku) {
	 
	 
	 List<STRING> ls = new List<>();
	 
	 ls.add("sales1");
	 ls.add("sales2");
	 ls.add("sales3");
     // TODO: Add the SKU of a sold product to the sales history log.
     // This list should maintain the order of sales as they happen.
 }

 public List<String> getSalesHistory() {
	 
	 
	 Sales sale = new Sales();
     // TODO: Return the complete list of sales transactions.
     return sale;
 }
}

