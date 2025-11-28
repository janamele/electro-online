/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package electro.online;

/**
 * This class return informations about SmartWatch
 * @author Group 3
 * raghad al-marshadi
 * mayar hussain
 * jana melebary
 * ahlam al-bukair
 * ghadi nizar
 */
public class SmartWatch extends Specifications2{
   
public salesBill bill;   
public int NumberOfFrames;

//
public SmartWatch(){
NumberOfFrames=0;
bill=new salesBill();
}

//
public SmartWatch(String MI,String PM,String C,double Pr,int RY,int sc,int NOF){
    super(MI,PM,C,Pr,RY,sc);
    NumberOfFrames=NOF;
}
public void setbill(salesBill b){
this.bill=b;
}
public salesBill getbill(){
return(bill);
}
public void setNumberOfFrames(int NOF){
    NumberOfFrames=NOF;
}
public int getNumberOfFrames(){
    return(NumberOfFrames);
}
public double di(){
   double dis=Discount();
   double dif=Price-dis;
    return(dif);
}
public double Discount(){
   double Dis = Price - 0.30 * Price;
    return(Dis);    
}
public int capacity(int c){
    switch (c) {
        case 35:
            c=c+5;
            break;
        case 25:
            c=c+2;
            break;
        default:
            c=c+3;
            break;
    }
    return(c);    
}
         
public String getDeviceName(){
    return("DeviceName:Smart Watch");
}
public String getDeviceAccessories(){
    return("Accessories That Come Withe the Device:External frame");
}
public String getHuawei(){
    return("Huawei");
}
public String getApple(){
    return("Apple");
}
public String getSamsung(){
    return("Samsung");
}
public String getSony(){
    return("Sony");
}
public String getMaterials(){
    return("Materials of Devise:Glass,plastic,metal,silicone,leather,fabric");
}
public String getBrandName(){
    return("BrandName:");
}

@Override
public String toString(){
    return(getDeviceName()+"\n"+getDeviceAccessories()+"\nNumberOfFrames:"+getNumberOfFrames()+"\nColor:"+getColor()+"\nMadeIn:"+getMadeIn()+"\nReleaseYear:"+getReleaseYear()+"\nStrogeCapacity:"+getStrogeCapacity()+"\nPrice:"+getPrice()+"$");
    
}



}
