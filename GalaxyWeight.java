public class GalaxyWeight
{
  public static void main(String[] args)
  {
        // declare all planet's gravitational pull
    int weightOnEarth = 177;
    double earthGravity = 9.81;
    double jupiterGravity = 24.79;
    double mercuryGravity = 3.59;
    double venusGravity = 8.87;
    double marsGravity = 3.711;
    double saturnGravity = 11.08;
    double uranusGravity = 10.67;
    double neptuneGravity = 11.15;
    
    // calculate weight
    double weightOnJupiter = weightOnEarth * jupiterGravity / earthGravity;
    double weightOnMercury = weightOnEarth * mercuryGravity / earthGravity;
    double weightOnVenus = weightOnEarth * venusGravity / earthGravity;
    double weightOnMars = weightOnEarth * marsGravity / earthGravity;
    double weightOnSaturn = weightOnEarth * saturnGravity / earthGravity;
    double weightOnUranus = weightOnEarth * uranusGravity / earthGravity;
    double weightOnNeptune = weightOnEarth * neptuneGravity / earthGravity;
    
    
    // show results with rounding up 
    System.out.print("Your weight on Jupiter is ");
    System.out.print((int)(weightOnJupiter + 0.5));
    System.out.println(" lbs.");
    System.out.print("Your weight on Mercury is ");
    System.out.print((int)(weightOnMercury + 0.5));
    System.out.println(" lbs.");
    System.out.print("Your weight on Venus is ");
    System.out.print((int)(weightOnVenus + 0.5));
    System.out.println(" lbs.");
    System.out.print("Your weight on Mars is ");
    System.out.print((int)(weightOnMars + 0.5));
    System.out.println(" lbs.");
    System.out.print("Your weight on Saturn is ");
    System.out.print((int)(weightOnSaturn + 0.5));
    System.out.println(" lbs.");
    System.out.print("Your weight on Uranus is ");
    System.out.print((int)(weightOnUranus + 0.5));
    System.out.println(" lbs.");
    System.out.print("Your weight on Neptune is ");
    System.out.print((int)(weightOnNeptune + 0.5));
    System.out.println(" lbs.");
    
  }
}
