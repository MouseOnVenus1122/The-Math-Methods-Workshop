public class MathUtils {
    //given two integers x and y, returns their average
    public static double average(int x, int y){
        return (x + y) / 2.0;
    }

    //given two points (x1, y1) and (x2, y2), return
    //the slope of the line through them. You may assume
    //x1 is not equal to x2
    public static double slope(int x1, int y1, int x2, int y2) {
        return (y2 -y1) / (x2 - x1);
    }

    //Given two integers x and y, returns the difference x - y;
    public static int difference(int x, int y){
        return Math.abs(x-y);
    }

    //Given an integer x, returns x*x
    public static int square(int x){
        return (x*x);
    }

    //Given two points one a plane, retuns the distance between them
    //Formula: cant type it

    public static double distance (int x1, int y1, int x2, int y2){
        return Math.sqrt(((x2 - x1) * (x2 - x1)) - ((y2 - y1) * (y2 - y1)));
    }

    //Add two integers
    public static int add(int x, int y){
        return x + y;
    }

    //Add two doubles
    public static double add(double x, double y){
        return x + y;
    }

    //1. methods are usefull in programming because it allows us to organize code into reusable ones, reduce the repition in our code, and make it easier to read
    //2. the difference is that static methods belongs to the class it is in, and can be called without using an object, while non static mehtods needs to be called with an object
    //3. Use void as a when you want to print something but you dont need to give it any reuslt back
    //4. Method overloading is usefull when you use the same method name for different types of numbers or parameters. Its helpful because you can still keep the same name even using different data.
    //5. It was important to use my own methods in the distance program, because it proves my intuition and logic in java without any errors, and proves my future codings.
}
