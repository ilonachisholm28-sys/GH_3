public class Factory {
    public boolean isOpen = true; //Boolean that states whether or not the factory is open or not
    public int yearFounded = 2026; // integer that states the year founded
    public String owner = "Ilona"; //string that allows the code to type my name as the owner of the factory
    public Cupcake cupcake1; // makes variable called cupcake1
    public Cupcake cupcake2;//makes variable called cupcake2
    public Cupcake cupcake3;//makes variable called cupcake3
    public int randomNumberOfCupcakes;//makes the number of cupcakes random, when called!

    public static void main(String[] args) {
        Factory a = new Factory();
    } //psvm method that creates the factory


    public Factory() {// start of my method
        System.out.println("Wlceome to Ilona's Factory");
        System.out.println("the year founded is...");
        System.out.println(yearFounded);
        System.out.println("it is " + isOpen + " that the factory is Open");
        System.out.println("the owner is " + owner);
        //the code above prints out the start of my info (who's factory, what year, if its open)

        randomNumberOfCupcakes = (int) (Math.random() * 31); //range 0-30 and makes the number of cupcakes random
        //STARTING FIRST ORDER OF CUPCAKES
        cupcake1 = new Cupcake(10, true, "Chocolate"); // creates the first cookie order with parameters in the parenthesis// first object
        System.out.println("The first cupcake order information is this: ");//sets up info for first order!!
        // System.out.println(cupcake1.NumberOfCupcakes);
        // System.out.println("Has sprinkles: " + cupcake1.IsSprinkles);
        //cupcake1.KindOfSprinkles = "Chocolate";
        // System.out.println("The type of sprinkle is: " + cupcake1.KindOfSprinkles);
        // System.out.println();
        //ALL THE STUFF // OUT IS WHAT I HAD BEFORE, BUT CHANGED/REALIZED I COULD JUST DO PRINT INFO TO CALL IT FROM MY CUPCAKE CLASS TO MAKE IT MORE EFFICIENT
        cupcake1.printInfo(); //calls method, which writes out my stuff using the parameters

//STARTING SECOND ORDER OF CUPCAKES
        cupcake2 = new Cupcake(12, true, "rainbow");// creates the second cookie order with parameters in the parenthesis//second object
        System.out.println("The second cupcake order information is this: ");//sets up info for second order!!
        // System.out.println("random" +cupcake2.KindOfSprinkles);
        //System.out.println(cupcake2.KindOfSprinkles);
        //cupcake2.KindOfSprinkles = "Chocolate";
        // cupcake2.NumberOfCupcakes = cupcake1.NumberOfCupcakes * 2;
        // System.out.println(cupcake2.KindOfSprinkles);
        //ALL THE STUFF // OUT IS WHAT I HAD BEFORE, BUT CHANGED/REALIZED I COULD JUST DO PRINT INFO TO CALL IT FROM MY CUPCAKE CLASS TO MAKE IT MORE EFFICIENT

        cupcake2.changeTypeOfSprinkles("rainbow");//calls the method with the parameters to have a new kind of sprinkles: Rainbow
        cupcake2.printInfo();//calls method, which writes out my stuff using the parameters

        //STARTING THIRD ORDER OF CUPCAKES
        cupcake3 = new Cupcake(randomNumberOfCupcakes, true, "red, white, and blue ");// creates the third cookie order with parameters in the parenthesis//third object
        System.out.println("The third cupcake order information is this: ");// sets up the info for third order!
        //  System.out.println(cupcake3.KindOfSprinkles);
        // cupcake3.KindOfSprinkles = "Chocolate";
        // System.out.println(cupcake3.KindOfSprinkles);
        //  cupcake3.NumberOfCupcakes = 10;
        //  System.out.println(cupcake3.NumberOfCupcakes);
        //ALL THE STUFF // OUT IS WHAT I HAD BEFORE, BUT CHANGED/REALIZED I COULD JUST DO PRINT INFO TO CALL IT FROM MY CUPCAKE CLASS TO MAKE IT MORE EFFICIENT
       cupcake3.changeNumberOfCupcakes(8);
        cupcake3.printInfo();//calls method, which writes out my stuff using the parameters


    }//END OF PUBLIC FACTORY

}//END OF PUBLIC CLASS FACTORY
