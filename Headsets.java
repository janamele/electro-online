/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package electro.online;
/**
 * This class return informations about Headsets
 * @author Group 3
 * raghad al-marshadi
 * mayar hussain
 * jana melebary
 * ahlam al-bukair
 * ghadi nizar
 */
public class Headsets extends SmartWatch {


public int LeatherCovers;


//
public Headsets() {
    LeatherCovers=0;    
}

public void setLeatherCovers(int l){
    this.LeatherCovers=l;
}
public int getLeatherCovers(){
    return(getNumberOfFrames());
}
    
//
public Headsets(String MI,String PM,String C,double Pr,int RY,int sc,int NOF){
   super(MI,PM,C,Pr,RY,sc,NOF);

}
public String getDeviceName(){
    return("DeviceName:Headsets");
}
public String getDeviceAccessories(){
    return("Accessories That Come Withe the Device:leather extra protection");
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
    return("Materials of Devise:plastic");
}
public String getBrandName(){
    return("BrandName:");
}



    public String toString1() {
        return(getBrandName()+getApple()+"\n"+getDeviceName()+"\n"+getDeviceAccessories()+"\n Number of LeatherCovers:"+getLeatherCovers()+"\nColor:"+getColor()+"\nMadeIn:"+getMadeIn()+"\nReleaseYear:"+getReleaseYear()+"\nPrice:"+getPrice()+"$");
    }
    public String toString2() {
        return(getBrandName()+getSamsung()+"\n"+getDeviceName()+"\n"+getDeviceAccessories()+"\n Number of LeatherCovers:"+getLeatherCovers()+"\nColor:"+getColor()+"\nMadeIn:"+getMadeIn()+"\nReleaseYear:"+getReleaseYear()+"\nPrice:"+getPrice()+"$");
    }
    public String toString3() {
        return(getBrandName()+getHuawei()+"\n"+getDeviceName()+"\n"+getDeviceAccessories()+"\n Number of LeatherCovers:"+getLeatherCovers()+"\nColor:"+getColor()+"\nMadeIn:"+getMadeIn()+"\nReleaseYear:"+getReleaseYear()+"\nPrice:"+getPrice()+"$");
    }
    public String toString4() {
        return(getBrandName()+getSony()+"\n"+getDeviceName()+"\n"+getDeviceAccessories()+"\n Number of LeatherCovers:"+getLeatherCovers()+"\nColor:"+getColor()+"\nMadeIn:"+getMadeIn()+"\nReleaseYear:"+getReleaseYear()+"\nPrice:"+getPrice()+"$");
    }
    



}