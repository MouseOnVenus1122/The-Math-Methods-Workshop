public class Calculator {
    private int lastResults;
    private String operations;

    //Constructor
    public Calculator(){
        this.lastResults = 0;
        this.operations = "None";
    }
    //adds two numbers and stores results
    public void add(int a, int b){
        lastResults = a + b;
        operations = "Additions";
    }

    //Displays the last result and operations
    public void display(){
        System.out.println("Last result: " + lastResults);
        System.out.println("Operations: " + operations);
    }

    //Static method: doesnt depend on object state
    public static int multiply(int a, int b) {
        return a * b;
    }

}
