package electro.online;

/**
 *
 * @author Rirena
 */
public abstract class Specifications2 implements InitialProperties {
     //6atribut 
    public String MadeIn;
    public String Color;
    public int StrogeCapacity;
    public int ReleaseYear;
    public double Price;
    public String PaymentMethod;
    
    
//6 default constructor
public Specifications2(){
    MadeIn="unknow";     
    PaymentMethod="unknow";  
    Color="unknow";
    StrogeCapacity=0;
    Price=0.0;
    ReleaseYear=0;
}
//6 parametarize constructor  
public Specifications2(String MI,String PM,String C,double Pr,int RY,int sc){
    PaymentMethod=PM;
    MadeIn=MI; 
    Color=C;
    Price=Pr;
    ReleaseYear=RY;
    StrogeCapacity=sc;
} 

//6setter & getter to Assignment&Return value
public void setMadeIn(String MI){
    MadeIn=MI;
}
public String getMadeIn(){
    return(MadeIn);
}
public void setColor(String C){
    Color=C;
}
public String getColor(){
    return(Color);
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


}
