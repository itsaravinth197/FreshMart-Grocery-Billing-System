FRESH MART - OOPS SYLLABUS DEMONSTRATION

Purpose:
A small real-world grocery billing application designed to demonstrate core Java OOPS topics.

Requirements:
JDK installed and javac/java available in PATH.

Run in PowerShell from the project root (the folder containing src):
  New-Item -ItemType Directory -Force out
  $files = Get-ChildItem .\src\grocery\*.java | ForEach-Object { $_.FullName }
  javac -d out $files
  java -cp out grocery.Main

Admin password: admin123

Features:
- Admin login; add, update, remove and list products
- Consumer menu; add basket items, view basket, clear basket and generate bill
- 11 default grocery products and categories
- 5% GST calculation
- Sales report counting quantity sold per category during the current run
- Input validation and custom checked exceptions

OOPS demonstration map:
- Class and objects: Product, Basket, BasketItem, BillGenerator
- Encapsulation: private fields and public getters/setter in Product and BasketItem
- Constructor and this: Product, DiscountProduct, BasketItem
- Inheritance and super: DiscountProduct extends Product; super(...) calls parent constructor
- Method overriding: DiscountProduct.getEffectivePrice() and display() provide specialized behavior
- Runtime polymorphism: Product references can refer to DiscountProduct objects if added to the service
- Interface: BasketItem implements Billable
- Method overloading: Basket.addItem(Product, int) and Basket.addItem(Product, double); BasketItem constructors
- Exception handling: try/catch and input validation in Main
- User-defined exceptions: InvalidQuantityException and ProductNotFoundException
- Collections: ArrayList<Product> and ArrayList<BasketItem>
- Enum: Category

Note:
This demo keeps data in memory. Product changes and sales report are reset when the application exits.
It uses no @Override annotation. If your official syllabus excludes interfaces, collections, enums, or generics, ask your instructor whether to include those explanations. This project uses collections and enums but does not require generics as a separate topic.
