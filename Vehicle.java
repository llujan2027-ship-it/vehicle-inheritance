/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package vehicle;

/**
 *
 * @author llujan2027
 */

public class Vehicle{
    public static void main(String[] args) {
        
    }
}

// The Base Vehicle Class, implements the Speedometer interface
class VehicleClass implements Speedometer{
    //base (Class wide) variables
    protected String brandName = "";
    protected double speed = 0.0;
    protected int passengers = 0;
    protected double cargoWeight = 0.0;
    //Base default constructor 
    public VehicleClass(){
        brandName = "";
        speed = 0.0;
        passengers = 0;
        cargoWeight = 0.0;
    }

    public VehicleClass(String inBrand, double inSpeed, int inPassengers, double inCargo){
        brandName = inBrand;
        speed = inSpeed;
        passengers = inPassengers;
        cargoWeight = inCargo;
    }

    public VehicleClass(String inBrand){
        brandName = inBrand;
    }
    
    //getters and setters
    public String getBrand(){
        return brandName;
    }

    public  void setBrandName(String inBrand){
        brandName = inBrand;
    }

    @Override
    public double getSpeed(){
        return  speed;
    }

    @Override
    public void setSpeed(double inSpeed){
        speed = inSpeed;
    }

    public int getPassengers(){
        return  passengers;
    }

    public void setPassengers(int inPassengers){
        speed = inPassengers;
    }

    public double getCargoWeight(){
        return  cargoWeight;
    }

    public void setCargoWeight(double inCargoWeight){
        cargoWeight = inCargoWeight;
    }

    //Base toString
    @Override
    public String toString(){
        String result = "";
        result = "Brand: \t\t\t" + getBrand() + "\n" +
                "Speed (mph): \t" + getSpeed() + "\n" +
                "Passengers: \t" + getPassengers() + "\n" +
                "Cargo (lbs): \t" + getCargoWeight() + "\n";
        return result;
    }
}
//the Speedometer interface to show the speed of any vehicle in the same way
interface Speedometer{
    public void setSpeed(double inSpeed);
    public double getSpeed();
 }

// Car Class inherits from Vehicle Class
class Car extends VehicleClass{
    int wheels = 4;
    String color = "";
    boolean spoiler = false;
    boolean stereo = false;
    double mpg = 0.0; //has an extra variable, mpg

    public Car(String inBrand, double inSpeed, int inPassengers, double inCargo, double inMPG){
        super(inBrand, inSpeed, inPassengers, inCargo); //uses the super constructor
        mpg = inMPG; //also include the extra variable in the Car constructor
    }
    //another additional variable
    public void setSpoiler(boolean inSpoiler){
        spoiler = inSpoiler;
    }

    public boolean getSpoiler(){
        return spoiler;
    }
    //another additional variable
    public void setStereo(boolean inStereo){
        stereo = inStereo;
    }

    public boolean getStereo(){
        return  stereo;
    }
    //overrides the super getSpeed method
    @Override
    public double getSpeed() {
        if (spoiler)
            return super.getSpeed() + 20;
        else
            return super.getSpeed();
    }

    public void setMpg(double mpg) {
        this.mpg = mpg;
    }

    public double getMPG(){
        if(stereo)
            return mpg - (mpg / 10);
        else
            return mpg;
    }
    //usesd the super toString, as well as addingnthe new variable to it.
    @Override
    public String toString(){
        String result = super.toString() +
                "MPG: \t\t\t" + this.getMPG();
        return  result ;
    }
}

class Van extends VehicleClass{
    int wheels = 4;
    boolean camper = false;
    int height = 7;

    public Van(String inBrand, double inSpeed, int inPassengers, double inCargo, int inHeight){
        super(inBrand, inSpeed, inPassengers, inCargo); //uses the super constructor
        height = inHeight; //also include the extra variable in the Car constructor
    }
    //another additional variable
    public void setCamper(boolean inCamper){
        camper = inCamper;
    }

    public boolean getCamper(){
        return camper;
    }
    
    //overrides the super getSpeed method
    @Override
    public double getSpeed() {
        if (camper)
            return super.getSpeed() - 15;
        else
            return super.getSpeed();
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public double getHeight(){
        return height;
    }
    
    //used the super toString, as well as adding the new variable to it.
    @Override
    public String toString(){
        String result = super.toString() +
                "Height (ft): \t" + this.getHeight();
        return  result ;
    }
}

class Boat extends VehicleClass{
    int motors = 4;
    String color = "";
    boolean sail = false;
    boolean crowsNest = false;
    double maxKnots = 0.0; //has an extra variable, maxKnots
    
    public Boat(String inBrand, double inSpeed, int inPassengers, double inCargo, double inKnots){
        super(inBrand, inSpeed, inPassengers, inCargo); //uses the super constructor
        maxKnots = inKnots; //also include the extra variable in the Boat constructor
    }
    
    //another additional variable
    public void setSail(boolean inSail){
        sail = inSail;
    }

    public boolean getSail(){
        return sail;
    }
    //another additional variable
    public void setCrowsNest(boolean inCrowsNest){
        crowsNest = inCrowsNest;
    }

    public boolean getCrowsNest(){
        return  crowsNest;
    }
    //another additional variable
    public void setMotors(int inMotors){
        motors = inMotors;
    }

    public int getMotors(){
        return  motors;
    }
    //another additional variable
    public void setColor(String inColor){
        color = inColor;
    }

    public String getColor(){
        return  color;
    }
    //overrides the super getSpeed method
    @Override
    public double getSpeed() {
        double tempSpeed = super.getSpeed();
        for(int i=0; i < motors; i++){
            tempSpeed = (tempSpeed + 15);
        }
        if(sail == true){
            tempSpeed = tempSpeed + 5;
        }
        return tempSpeed;
    }

    public void setMaxKnots(double maxKnots) {
        this.maxKnots = maxKnots;
    }

    public double getMaxKnots(){
        maxKnots = (getSpeed()/1.15);
        return maxKnots;
    }
    //used the super toString, as well as adding the new variables to it.
    @Override
    public String toString(){
        String result = super.toString() +
                "Knots: \t\t\t" + this.getMaxKnots() + "\n" +
                "Color: \t\t\t" + this.getColor() + "\n";
        return  result ;
    }
}

class Airplane extends VehicleClass{
    int engines = 2;
    boolean propeller = false;
    boolean LSA = false;
    double maxKnots = 0.0; //has an extra variable, maxKnots
    
    public Airplane(String inBrand, double inSpeed, int inPassengers, double inCargo, double inKnots){
        super(inBrand, inSpeed, inPassengers, inCargo); //uses the super constructor
        maxKnots = inKnots; //also include the extra variable in the Airplane constructor
    }
    
    //another additional variable
    public void setPropeller(boolean inPropeller){
        propeller = inPropeller;
    }

    public boolean getPropeller(){
        return propeller;
    }
    //another additional variable
    public void setLSA(boolean inLSA){
        LSA = inLSA;
    }

    public boolean getLSA(){
        return  LSA;
    }
    //another additional variable
    public void setEngines(int inEngines){
        engines = inEngines;
    }

    public int getEngines(){
        return  engines;
    }
    
    //overrides the super getSpeed method
    @Override
    public double getSpeed() {
        double tempSpeed = super.getSpeed();
        for(int i=0; i < engines; i++){
            tempSpeed = (tempSpeed + 15);
        }
        if(LSA == true){
            tempSpeed = (tempSpeed / 2.0);
            if(propeller == true){
                tempSpeed = (tempSpeed + 3);
            }
        }
        return tempSpeed;
    }

    public void setMaxKnots(double maxKnots) {
        this.maxKnots = maxKnots;
    }

    public double getMaxKnots(){
        maxKnots = (getSpeed()/1.15);
        return maxKnots;
    }
    //used the super toString, as well as adding the new variables to it.
    @Override
    public String toString(){
        String result = super.toString() +
                "Knots :\t\t\t" + this.getMaxKnots();
        return  result ;
    }
}

class ArtificialPlanet extends VehicleClass{
    int hyperspaceEngines = 8;
    boolean laser = false;
    boolean shields = false;
    boolean inhabitable = true;
    double HSkmh = 0.0; //has an extra variable, HSkmh (hyperspace speed)
    
    public ArtificialPlanet(String inBrand, double inSpeed, int inPassengers, double inCargo, double inHSkmh){
        super(inBrand, inSpeed, inPassengers, inCargo); //uses the super constructor
        HSkmh = inHSkmh; //also include the extra variable in the Car constructor
    }
    //another additional variable
    public void setLaser(boolean inLaser){
        laser = inLaser;
    }

    public boolean getLaser(){
        return laser;
    }
    //another additional variable
    public void setShields(boolean inShields){
        shields = inShields;
    }

    public boolean getShields(){
        return  shields;
    }
    //another additional variable
    public void setInhabitable(boolean inhabitable){
        this.inhabitable = inhabitable;
    }

    public boolean getInhabitable(){
        return  inhabitable;
    }
    //overrides the super getSpeed method
    @Override
    public double getSpeed() {
        double tempSpeed = super.getSpeed();
        for(int i=0; i < hyperspaceEngines; i++){
            tempSpeed = (tempSpeed + 15000.0);
        }
            return tempSpeed;
    }
    
    @Override
    public int getPassengers(){
        int tempPassengers = super.getPassengers();
        if(inhabitable == false){
            tempPassengers = 0;
        }
        return tempPassengers;
    }
    
    public void setHSkmh(double HSkmh) {
        this.HSkmh = HSkmh;
    }

    public double getHSkmh(){
        HSkmh = (getSpeed() * 200.0);
        return HSkmh;
    }
    //usesd the super toString, as well as addingnthe new variable to it.
    @Override
    public String toString(){
        String result = "Brand: \t\t\t" + getBrand() + "\n" +
                "Speed (km/h): \t" + getSpeed() + "\n" +
                "Passengers: \t" + getPassengers() + "\n" +
                "Cargo (Teratonnes): \t" + getCargoWeight() + "\n" +
                "Hyperspace speed (km/h): " + getHSkmh();
        return  result ;
    }
}

