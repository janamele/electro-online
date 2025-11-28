/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package electro.online;

/**
 * This class return informations about Tablet
 * @author Group 3
 * raghad al-marshadi
 * mayar hussain
 * jana melebary
 * ahlam al-bukair
 * ghadi nizar
 */
public class Tablet extends Phone{

String pen;
 public boolean equals(Object o) {
        if(pen.equals(getSamsung())||pen.equals(getHuawei())) {
            return true;
        }
            return false;
}
 //default constructor
public Tablet(){
    pen="unknow";
}

//parametarize constructor 
public Tablet(String p){
    pen=p;
}
public void setpen(String p){
this.pen=p;
}
public String getpen(){
return(pen);
}
public String getDeviceName(){
    return("tablet");
}

public String getDeviceAccessories(){
    return("Accessories That Come Withe the Device: Charger head, USB cable, headphones");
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
    return("Materials of Devise:Glass,plastic,metal,silicone");
}
public String getBrandName(){
    return("BrandName:");
}



}
