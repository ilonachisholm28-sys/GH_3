
public class Cupcake {
    //here I name the instance variables
    public boolean IsSprinkles;
    public int NumberOfCupcakes;
    public String KindOfSprinkles;

    public Cupcake (int pNumberOfCupcakes, boolean pIsSprinkles, String pKindOfSprinkles){ //a method that is a constructor that includes parameters
        //giving value to the instance variables
        NumberOfCupcakes = pNumberOfCupcakes;
        IsSprinkles = pIsSprinkles;
        KindOfSprinkles = pKindOfSprinkles;
    }
    public void printInfo(){ // method that prints attributes coherently
        System.out.println("there are " + NumberOfCupcakes + " cupcakes");
        System.out.println("It is " + IsSprinkles + " that there is sprinkles on the cupcakes ");
        System.out.println("the kind of sprinkles are " + KindOfSprinkles);
    }
public void changeTypeOfSprinkles(String newKindOfSprinkles){ //method that has parameters that changes the kind of sprinkles
  KindOfSprinkles = newKindOfSprinkles; //naming


}
public void changeNumberOfCupcakes(int newNumberOfCupcakes){
        NumberOfCupcakes = newNumberOfCupcakes;
}
}
