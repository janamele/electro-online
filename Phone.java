/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package electro.online;

/**
 * This class return informations about Phone
 * @author Group 3
 * raghad al-marshadi
 * mayar hussain
 * jana melebary
 * ahlam al-bukair
 * ghadi nizar
 */
public class Phone extends Specifications {
public int NumberOfCamera;
public String LW;  //Lenght & width
public salesBill bill;

//default constructor
public Phone(){
    LW="unknown";
    NumberOfCamera=0;
    bill=new salesBill();
}
public void setbill(salesBill b){
this.bill=b;
}
public salesBill getbill(){
return(bill);
}

//parametarize constructor 
public Phone(String lw,int NOC){
LW=lw;
NumberOfCamera=NOC;
}
public void setNumberOfCamera(int NOC){
NumberOfCamera=NOC;
}
public int getNumberOfCamera(){
return(NumberOfCamera);
}
public void setLW(String lw){
this.LW=lw;
}
public String getLW(){
return(LW);
}
public double Discount(){
   double Dis = Price - 0.20 * Price;
    return(Dis);    
}
public double di(){
   double dis=Discount();
   double dif=Price-dis;
    return(dif);
}
@Override
public String getDeviceName(){
return("Phone");
}
@Override
public String getDeviceAccessories(){
return("Accessories That Come Withe the Device: Charger head, USB cable, headphones");
}
@Override
public String getHuawei(){
return("Huawei");
}
@Override
public String getApple(){
return("Apple");
}
@Override
public String getSamsung(){
return("Samsung");
}
@Override
public String getSony(){
return("Sony");
}
@Override
public String getMaterials(){
return("Materials of Devise:Glass,plastic,metal,silicone");
}
@Override
public String getBrandName(){
return("BrandName:");
}
@Override
public String toString(){
return("Number of camera:"+getNumberOfCamera()+"\n"+getOperatingSystem()+"\n"+"Color of Device:"+getColor()+"\n"+getProcessorType()+"\n"+"ReleaseYear:"+getReleaseYear()+"\n"+getMadeIn()+"\n"+"Performance:"+getPerformance()+"\n"+"Wight:"+getWeight()+"gram"+"\n"+"Length*width:"+getLW());
    
}

   
   
}






