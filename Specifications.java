package electro.online;
/**
 * This abstract class has informations about Specifications of our Devices
 * this class implements from InitialProperties
 * @author Group 3
 * raghad al-marshadi
 * mayar hussain
 * jana melebary
 * ahlam al-bukair
 * ghadi nizar
 */
public abstract class Specifications implements InitialProperties {
   //10atribut 
    public String PaymentMethod;
    public String MadeIn;
    public String Color;
    public String ProcessorType;
    public String OperatingSystem;
    public int StrogeCapacity;
    public int Weight;
    public int ReleaseYear;
    public double Price;
    public double Performance;
    
    
   
  
    
   //10default constructor
    public Specifications(){
    MadeIn="unknow";     
    PaymentMethod="unknow";  
    OperatingSystem="unknow";
    Color="unknow";
    ProcessorType="unknow"; 
    Performance=0.0;
    StrogeCapacity=0;
    Price=0.0;
    Weight=0;
    ReleaseYear=0;
    }
     
 //5parametarize constructor of type (String)    
public Specifications(String MI,String PM,String OS,String C,String PT){
    PaymentMethod=PM;
    MadeIn=MI; 
    OperatingSystem=OS;
    Color=C;
    ProcessorType=PT; 
    }
//2parametarize constructor of type (double) 
public Specifications(double P,double Pr){
    Performance=P;
    Price=Pr;
 }
//3parametarize constructor of type (int) 
 public Specifications(int W,int RY,int SC){
     StrogeCapacity=SC;
    Weight=W;
    ReleaseYear=RY;
 } 
 
 
 
 
//10 setter & getter to Assignment&Return value
public void setMadeIn(String MI){
    MadeIn=MI;
}
public String getMadeIn(){
    return(MadeIn);
}
public void setOperatingSystem(String OP){
    OperatingSystem=OP;
}
public String getOperatingSystem(){
    return(OperatingSystem);
}

public void setColor(String C){
    Color=C;
}
public String getColor(){
    return(Color);
}

public void setProcessorType(String PT){
    ProcessorType=PT;
}
public String getProcessorType(){
    return(ProcessorType);
}

public void setPerformance(double P){
    Performance=P;
}
public double getPerformance(){
    return(Performance);
}

public void setStrogeCapacity(int SC){
    StrogeCapacity=SC;
}
public int getStrogeCapacity(){
    return(StrogeCapacity);
}

public void setPrice(double Pr){
    Price=Pr;
}
public double getPrice(){
    return(Price);
}

public void setWeight(int W){
  Weight=W;
}
public int getWeight(){
    return(Weight);
}

public void setReleaseYear(int RY){
  ReleaseYear=RY;
}
public int getReleaseYear(){
    return(ReleaseYear);
}
public void setPaymentMethod(String PM){
    PaymentMethod=PM;
}
public String getPaymentMethod(){
    return(PaymentMethod);
}
    
// to String method to display the value
public String toString(){
    return("Color"+Color+"/n"+"StrogeCapacity:"+StrogeCapacity+"/n"+"ProcessorType:"+ProcessorType+"/n"+"OperatingSystem:"+OperatingSystem+"/n"+"Performance:"+Performance+"/n"+"Weight:"+Weight+"/n"+"ReleaseYear:"+ReleaseYear+"/n"+"Price:"+Price+"/n"+"PaymentMethod:"+PaymentMethod+"/n");
}


   
    
     
    
    
    
}
