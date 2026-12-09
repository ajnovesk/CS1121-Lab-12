double miles = 8.5; // assigns value to variable miles double allows a decimal unit

final double conversionFactor = 1.61; // assigns variable conversionFactor to the set value 1.61 the final locks the value in place
double kilometers = miles * conversionFactor; // assigns new variable kilometers to miles * the conversion facotor value


System.out.println("The speed in kilometers is " + Double.toString(kilometers) + "km"); // displays the new speed in kilometers as a text string
