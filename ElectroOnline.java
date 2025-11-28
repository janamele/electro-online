
package electro.online;
/**
 * This is the main class of electro. online
 * It allows the user to choose the device and specifications he wants
 * When the purchase is completed, the discount value is calculated
 * The customer prints an invoice after the purchase, It contains all the data
 * It calculates the difference between the basic price of the device and the price after the discount
 * calculate The new capacity  for you after adding the free capacity
 * The customer can see the percentage of sales for each company
 * The sequence is displayed with the highest gain for each brand
 * @author Group 3
 * raghad al-marshadi
 * mayar hussain
 * jana melebary
 * ahlam al-bukair
 * ghadi nizar
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.*;
public class ElectroOnline {
 

public static void main(String[] args) {
Scanner input=new Scanner(System.in);
    System.out.println("Welcome in electro.online >_<");
    Phone p=new Phone();
    Phone T=new Tablet();
    Tablet t=new Tablet();
    String s="*******************************";

    
    
//chose device    
System.out.println("What type of device you want to buy??((Phone,Headsets,Tablet,SmartWatch))or you want to see the sales for the last month, press 1");
String type=input.next();
//to be easy for the Customer
type.toLowerCase();
// if Customer chose Phone
   if (type.equals("phone")){
       System.out.println("Which brand you want to buy?");
     
       try{
           String brand=input.next();
              brand.toLowerCase();
              //The properties of apple phone
                 if(brand.equals("apple")){
                    System.out.println("Which color you want to buy??\n(black,goldrose,gold,selver,white,plue)");
                      String color=input.next();
                        color.toUpperCase();
                         System.out.println("Which StrogeCapacity you wnt to buy??\n(128,256,512)");
                          int StrogeCapacity=input.nextInt();
                            

                            System.out.println("DeviceName:I"+p.getDeviceName());
                            System.out.println(p.getBrandName()+p.getApple());
                            System.out.println(p.getDeviceAccessories());
                            System.out.println(p.getMaterials());
                            p.setNumberOfCamera(3);
                            p.setOperatingSystem("OperatingSystem:IOS");
                            p.setColor(color);
                            p.setProcessorType("ProcessorType:A11Bionic");
                            p.setReleaseYear(2021);
                            p.setMadeIn("MadeIn:USA");
                            p.setPerformance(2290);
                            p.setWeight(260);
                            p.setLW("150mm*75.7mm");
                            System.out.println(p.toString());
                            p.setStrogeCapacity(StrogeCapacity);
                             System.out.println("StrogeCapacity:"+p.getStrogeCapacity());
                               if (StrogeCapacity==128){
                                   p.setPrice(6899);
                                     System.out.println("Price:"+p.getPrice()+"$");
                                       }else if(StrogeCapacity==256){
                                   p.setPrice(7899);
                                     System.out.println("Price:"+p.getPrice()+"$");
                                       }else if(StrogeCapacity==512){
                                   p.setPrice(9999);
                                     System.out.println("Price:"+p.getPrice()+"$");
                                }System.out.println("To complete the purchase process, press the number 1");
                          int elo=input.nextInt();
                              if(elo==1){
                                System.out.println("Whic PaymentMethod you want to use??\n((Online/discount20% , cash)) ");
                                  String PaymentMethod=input.next();
                                    PaymentMethod.toLowerCase();
                                  
                        switch (PaymentMethod) {
                            case "online":
                                System.out.println("Please enter your location");
                                  String Add=input.next();
                                System.out.println(s);
                                System.out.println("Electro.Online");
                                System.out.println(s);
                                p.setbill(new salesBill(1,4,2021,"Iphone","1Pieces",p.getPrice(),p.di(),p.Discount(),Add));
                                System.out.println(p.getbill());
                                System.out.println(s);
                                System.out.println("Thanks for your purchase from our store");
                                System.out.println(s);
                                break;
                            case "cash":
                                System.out.println("Please enter your location");
                                  String Add2=input.next();
                                System.out.println(s);
                                System.out.println("Electro.Online");
                                System.out.println(s);
                                p.setbill(new salesBill(1,4,2021,"Iphone","1Pieces",p.getPrice(),0,p.getPrice(),Add2));
                                System.out.println(p.getbill());
                                System.out.println(s);
                                System.out.println("Thanks for your purchase from our store");
                                System.out.println(s);
                                break;
                            default:
                                System.out.println("Sorry, we do not have the required payment method");
                                break;
                        }
}
           //The properties of samsung    
    }else if(brand.equals("samsung")){
                    System.out.println("Which color you want to buy??\n(black,goldrose,gold,selver,white,plue)");
                     String color=input.next();
                      color.toUpperCase();
                       System.out.println("Which StrogeCapacity you wnt to buy??\n(128,256,512)");
                        int StrogeCapacity=input.nextInt();
                         System.out.println("DeviceName:S21Ultra");
                         System.out.println(p.getBrandName()+p.getSamsung());
                         System.out.println(p.getDeviceAccessories());
                         System.out.println(p.getMaterials());
                          p.setNumberOfCamera(4);
                          p.setOperatingSystem("OperatingSystem:Android");
                          p.setColor(color);
                          p.setProcessorType("ProcessorType:Qualcomm's Snapdragon SoCs");
                          p.setReleaseYear(2021);
                          p.setMadeIn("MadeIn:Korea");
                          p.setPerformance(2683);
                          p.setWeight(220);
                          p.setLW("166.9mm*76mm");
                          System.out.println(p.toString());
                          p.setStrogeCapacity(StrogeCapacity);
                           System.out.println("StrogeCapacity:"+p.getStrogeCapacity());
                             if (StrogeCapacity==128){
                                 p.setPrice(5800);
                                   System.out.println("Price:"+p.getPrice()+"$");
                            }else if(StrogeCapacity==256){
                                 p.setPrice(6800);
                                   System.out.println("Price:"+p.getPrice()+"$");
                            }else if(StrogeCapacity==512){
                                 p.setPrice(7800);
                                   System.out.println("Price:"+p.getPrice()+"$");
                            }System.out.println("To complete the purchase process, press the number 1");
                          int elo=input.nextInt();
                              if(elo==1){
                                System.out.println("Whic PaymentMethod you want to use??\n((Online/discount20% , cash)) ");
                                  String PaymentMethod=input.next();
                                        PaymentMethod.toLowerCase();
                                   
                        switch (PaymentMethod) {
                            case "online":
                                System.out.println("Please enter your location");
                                  String Add=input.next();
                                System.out.println(s);
                                System.out.println("Electro.Online");
                                System.out.println(s);
                                p.setbill(new salesBill(1,4,2021,"S21Ultra","1Pieces",p.getPrice(),p.di(),p.Discount(),Add));
                                System.out.println(p.getbill());
                                System.out.println(s);
                                System.out.println("Thanks for your purchase from our store");
                                System.out.println(s);
                                break;
                            case "cash":
                                System.out.println("Please enter your location");
                                  String Add2=input.next();
                                System.out.println(s);
                                System.out.println("Electro.Online");
                                System.out.println(s);
                                p.setbill(new salesBill(1,4,2021,"S21Ultra","1Pieces",p.getPrice(),0,p.getPrice(),Add2));
                                System.out.println(p.getbill());
                                System.out.println(s);
                                System.out.println("Thanks for your purchase from our store");
                                System.out.println(s);
                                break;
                            default:
                                System.out.println("Sorry, we do not have the required payment method");
                                break;
                        }
}
          //The properties of huawei                 
    }else if(brand.equals("huawei")){
                    System.out.println("Which color you want to buy??\n(black,goldrose,gold,selver,white,plue)");
                     String color=input.next();
                      color.toUpperCase();
                       System.out.println("Which StrogeCapacity you wnt to buy??\n(128,256,512)");
                        int StrogeCapacity=input.nextInt();
                         System.out.println("DeviceName:NOVA");
                         System.out.println(p.getBrandName()+p.getHuawei());
                         System.out.println(p.getDeviceAccessories());
                         System.out.println(p.getMaterials());
                          p.setNumberOfCamera(4);
                          p.setOperatingSystem("OperatingSystem:HarmonyOS2.0");
                          p.setColor(color);
                          p.setProcessorType("ProcessorType:Kirin9905G");
                          p.setReleaseYear(2021);
                          p.setMadeIn("MadeIn:China");
                          p.setPerformance(970);
                          p.setWeight(160);
                          p.setLW("159mm*76.3mm");
                          System.out.println(p.toString());
                          p.setStrogeCapacity(StrogeCapacity);
                           System.out.println("StrogeCapacity:"+p.getStrogeCapacity());
                             if (StrogeCapacity==128){
                                 p.setPrice(3800);
                                   System.out.println("Price:"+p.getPrice()+"$");
                            }else if(StrogeCapacity==256){
                                 p.setPrice(4800);
                                   System.out.println("Price:"+p.getPrice()+"$");
                            }else if(StrogeCapacity==512){
                                 p.setPrice(5800);
                                   System.out.println("Price:"+p.getPrice()+"$");
                                   }
                             System.out.println("To complete the purchase process, press the number 1");
                          int elo=input.nextInt();
                              if(elo==1){
                                System.out.println("Whic PaymentMethod you want to use??\n((Online/discount20% , cash)) ");
                                  String PaymentMethod=input.next();
                                   PaymentMethod.toLowerCase();
                                   
                        switch (PaymentMethod) {
                            case "online":
                                System.out.println("Please enter your location");
                                  String Add=input.next();
                                System.out.println(s);
                                System.out.println("Electro.Online");
                                System.out.println(s);
                                p.setbill(new salesBill(1,4,2021,"NOVA","1Pieces",p.getPrice(),p.di(),p.Discount(),Add));
                                System.out.println(p.getbill());
                                System.out.println(s);
                                System.out.println("Thanks for your purchase from our store");
                                System.out.println(s);
                                break;
                            case "cash":
                                System.out.println("Please enter your location");
                                  String Add2=input.next();
                                System.out.println(s);
                                System.out.println("Electro.Online");
                                System.out.println(s);
                                p.setbill(new salesBill(1,4,2021,"NOVA","1Pieces",p.getPrice(),0,p.getPrice(),Add2));
                                System.out.println(p.getbill());
                                System.out.println(s);
                                System.out.println("Thanks for your purchase from our store");
                                System.out.println(s);
                                break;
                            default:
                                System.out.println("Sorry, we do not have the required payment method");
                                break;
                        }
}
           //The properties of sony                  
    }else if(brand.equals("sony")){
                    System.out.println("Which color you want to buy??\n(black,goldrose,gold,selver,white,plue)");
                     String color=input.next();
                      color.toUpperCase();
                       System.out.println("Which StrogeCapacity you wnt to buy??\n(128,256,512)");
                        int StrogeCapacity=input.nextInt();
                         System.out.println("DeviceName:Xperia");
                         System.out.println(p.getBrandName()+p.getSony());
                         System.out.println(p.getDeviceAccessories());
                         System.out.println(p.getMaterials());
                          p.setNumberOfCamera(5);
                          p.setOperatingSystem("OperatingSystem:Android6");
                          p.setColor(color);
                          p.setProcessorType("ProcessorType:Qualcomm's Snapdragon SoCs");
                          p.setReleaseYear(2021);
                          p.setMadeIn("MadeIn:Japan");
                          p.setPerformance(970);
                          p.setWeight(260);
                          p.setLW("146mm*72mm");
                          System.out.println(p.toString());
                          p.setStrogeCapacity(StrogeCapacity);
                           System.out.println("StrogeCapacity:"+p.getStrogeCapacity());
                             if (StrogeCapacity==128){
                                 p.setPrice(4800);
                                   System.out.println("Price:"+p.getPrice()+"$");
                            }else if(StrogeCapacity==256){
                                 p.setPrice(5800);
                                   System.out.println("Price:"+p.getPrice()+"$");
                            }else if(StrogeCapacity==512){
                                 p.setPrice(6800);
                                   System.out.println("Price:"+p.getPrice()+"$");
                            }
                     System.out.println("To complete the purchase process, press the number 1");
                          int elo=input.nextInt();
                              if(elo==1){
                                System.out.println("Whic PaymentMethod you want to use??\n((Online/discount20% , cash)) ");
                                  String PaymentMethod=input.next();
                                    PaymentMethod.toLowerCase();
                                    
                        switch (PaymentMethod) {
                            case "online":
                                System.out.println("Please enter your location");
                                  String Add=input.next();
                                System.out.println(s);
                                System.out.println("Electro.Online");
                                System.out.println(s);
                                p.setbill(new salesBill(1,4,2021,"Xperia","1Pieces",p.getPrice(),p.di(),p.Discount(),Add));
                                System.out.println(p.getbill());
                                System.out.println(s);
                                System.out.println("Thanks for your purchase from our store");
                                System.out.println(s);
                                break;
                            case "cash":
                                System.out.println("Please enter your location");
                                  String Add2=input.next();
                                System.out.println(s);
                                System.out.println("Electro.Online");
                                System.out.println(s);
                                p.setbill(new salesBill(1,4,2021,"Xperia","1Pieces",p.getPrice(),0,p.getPrice(),Add2));
                                System.out.println(p.getbill());
                                System.out.println(s);
                                System.out.println("Thanks for your purchase from our store");
                                System.out.println(s);
                                break;
                            default:
                                System.out.println("Sorry, we do not have the required payment method");
                                break;
                        }
            
         }}else{
                     System.out.println("Sorry, we do not have this brand. We promise to provide it soon");
        
    }
       } catch (InputMismatchException e){
         System.out.println("Error,Please Enter Numeric value");
               
       }
          
}else if(type.equals("tablet")){
    try{
       System.out.println("Which brand you want to buy?");
       String brand=input.next();
       brand.toLowerCase();
          if(brand.equals("apple")){
                    System.out.println("Which color you want to buy??\n(black,gold,selver,white)");
                      String color=input.next();
                        color.toUpperCase();
                         System.out.println("Which StrogeCapacity you wnt to buy??\n(128,256,512)");
                          int StrogeCapacity=input.nextInt();
                            System.out.println("DeviceName:IPadPro");
                            System.out.println(T.getBrandName()+T.getApple());
                            System.out.println(T.getDeviceAccessories());
                            System.out.println(T.getMaterials());
                            T.setNumberOfCamera(3);
                            T.setOperatingSystem("OperatingSystem:IOS");
                            T.setColor(color);
                            T.setProcessorType("ProcessorType:A11Bionic");
                            T.setReleaseYear(2021);
                            T.setMadeIn("MadeIn:USA");
                            T.setPerformance(2290);
                            T.setWeight(1);
                            T.setLW("29.2*22.8*5.5cm");
                            t.setpen(t.getApple());
                            System.out.println("the pen:"+t.equals(T.getApple())+",this tab come without pen");
                            System.out.println(T.toString());
                            T.setStrogeCapacity(StrogeCapacity);
                             System.out.println(T.getStrogeCapacity());
                               if (StrogeCapacity==128){
                                   T.setPrice(6899);
                                     System.out.println(T.getPrice()+"$");
                                       }else if(StrogeCapacity==256){
                                   T.setPrice(7899);
                                     System.out.println(T.getPrice()+"$");
                                       }else if(StrogeCapacity==512){
                                   T.setPrice(9999);
                                     System.out.println(T.getPrice()+"$");
                                }System.out.println("To complete the purchase process, press the number 1");
                          int elo=input.nextInt();
                              if(elo==1){
                                System.out.println("Whic PaymentMethod you want to use??\n((Online/discount20%, cash)) ");
                                  String PaymentMethod=input.next();
                                    PaymentMethod.toLowerCase();
                                  
                        switch (PaymentMethod) {
                            case "online":
                                System.out.println("Please enter your location");
                                  String Add=input.next();
                                System.out.println(s);
                                System.out.println("Electro.Online");
                                System.out.println(s);
                                T.setbill(new salesBill(1,4,2021,"IPadPro","1Pieces",T.getPrice(),p.di(),T.Discount(),Add));
                                System.out.println(T.getbill());
                                System.out.println(s);
                                System.out.println("Thanks for your purchase from our store");
                                System.out.println(s);
                                break;
                            case "cash":
                                System.out.println("Please enter your location");
                                  String Add2=input.next();
                                System.out.println(s);
                                System.out.println("Electro.Online");
                                System.out.println(s);
                                T.setbill(new salesBill(1,4,2021,"Iphone","1Pieces",T.getPrice(),0,T.getPrice(),Add2));
                                System.out.println(T.getbill());
                                System.out.println(s);
                                System.out.println("Thanks for your purchase from our store");
                                System.out.println(s);
                                break;
                            default:
                                System.out.println("Sorry, we do not have the required payment method");
                                break;
                        }
}
                      
          }else if(brand.equals("samsung")){
                    System.out.println("Which color you want to buy??\n(black,goldrose,gold,selver)");
                     String color=input.next();
                      color.toUpperCase();
                       System.out.println("Which StrogeCapacity you wnt to buy??\n(128,256,512)");
                        int StrogeCapacity=input.nextInt();
                         System.out.println("DeviceName:S7Pulas");
                         System.out.println(T.getBrandName()+T.getSamsung());
                         System.out.println(T.getDeviceAccessories());
                         System.out.println(T.getMaterials());
                          T.setNumberOfCamera(4);
                          T.setOperatingSystem("OperatingSystem:Android");
                          T.setColor(color);
                          T.setProcessorType("ProcessorType:Qualcomm's Snapdragon SoCs");
                          T.setReleaseYear(2021);
                          T.setMadeIn("MadeIn:Korea");
                          T.setPerformance(2683);
                          T.setWeight(220);
                          T.setLW("8.9*12.8cm");
                          t.setpen(t.getSamsung());
                            System.out.println("the pen:"+t.equals(T.getSamsung())+",this tab come with pen");
                          System.out.println(T.toString());
                          T.setStrogeCapacity(StrogeCapacity);
                           System.out.println(T.getStrogeCapacity());
                             if (StrogeCapacity==128){
                                 T.setPrice(5800);
                                   System.out.println(T.getPrice()+"$");
                            }else if(StrogeCapacity==256){
                                 T.setPrice(6800);
                                   System.out.println(T.getPrice()+"$");
                            }else if(StrogeCapacity==512){
                                 T.setPrice(7800);
                                   System.out.println(T.getPrice()+"$");
                            }System.out.println("To complete the purchase process, press the number 1");
                          int elo=input.nextInt();
                              if(elo==1){
                                System.out.println("Whic PaymentMethod you want to use??\n((Online/discount20% , cash)) ");
                                  String PaymentMethod=input.next();
                                        PaymentMethod.toLowerCase();
                                   
                        switch (PaymentMethod) {
                            case "online":
                                System.out.println("Please enter your location");
                                   String Add=input.next();
                                System.out.println(s);
                                System.out.println("Electro.Online");
                                System.out.println(s);
                                T.setbill(new salesBill(1,4,2021,"S7Plus","1Pieces",T.getPrice(),T.di(),T.Discount(),Add));
                                System.out.println(T.getbill());
                                System.out.println(s);
                                System.out.println("Thanks for your purchase from our store");
                                System.out.println(s);
                                break;
                            case "cash":
                                System.out.println("Please enter your location");
                                   String Add2=input.next();
                                System.out.println(s);
                                System.out.println("Electro.Online");
                                System.out.println(s);
                                T.setbill(new salesBill(1,4,2021,"S21Ultra","1Pieces",T.getPrice(),0,T.getPrice(),Add2));
                                System.out.println(T.getbill());
                                System.out.println(s);
                                System.out.println("Thanks for your purchase from our store");
                                System.out.println(s);
                                break;
                            default:
                                System.out.println("Sorry, we do not have the required payment method");
                                break;
                        }
}
          }else if(brand.equals("huawei")){
                    System.out.println("Which color you want to buy??\n(black,gold,selver)");
                     String color=input.next();
                      color.toUpperCase();
                       System.out.println("Which StrogeCapacity you wnt to buy??\n(128,256,512)");
                        int StrogeCapacity=input.nextInt();
                         System.out.println("DeviceName:Mate Pad T10");
                         System.out.println(T.getBrandName()+T.getHuawei());
                         System.out.println(T.getDeviceAccessories());
                         System.out.println(T.getMaterials());
                          T.setNumberOfCamera(4);
                          T.setOperatingSystem("OperatingSystem:HarmonyOS2.0");
                          T.setColor(color);
                          T.setProcessorType("ProcessorType:Kirin9905G");
                          T.setReleaseYear(2021);
                          T.setMadeIn("MadeIn:China");
                          T.setPerformance(970);
                          T.setWeight(220);
                          T.setLW("18.10*12.8cm");
                          t.setpen(t.getHuawei());
                            System.out.println("the pen:"+t.equals(T.getHuawei())+",this tab come with pen");
                          System.out.println(T.toString());
                          T.setStrogeCapacity(StrogeCapacity);
                           System.out.println(T.getStrogeCapacity());
                             if (StrogeCapacity==128){
                                 T.setPrice(5800);
                                   System.out.println(T.getPrice()+"$");
                            }else if(StrogeCapacity==256){
                                 T.setPrice(6800);
                                   System.out.println(T.getPrice()+"$");
                            }else if(StrogeCapacity==512){
                                 T.setPrice(7800);
                                   System.out.println(T.getPrice()+"$");
                            }System.out.println("To complete the purchase process, press the number 1");
                          int elo=input.nextInt();
                              if(elo==1){
                                System.out.println("Whic PaymentMethod you want to use??\n((Online/discount20% , cash)) ");
                                  String PaymentMethod=input.next();
                                        PaymentMethod.toLowerCase();
                                   
                        switch (PaymentMethod) {
                            case "online":
                                System.out.println("Please enter your location");
                                   String Add=input.next();
                                System.out.println(s);
                                System.out.println("Electro.Online");
                                System.out.println(s);
                                T.setbill(new salesBill(1,4,2021,"mate Pad T10","1Pieces",T.getPrice(),T.di(),T.Discount(),Add));
                                System.out.println(T.getbill());
                                System.out.println(s);
                                System.out.println("Thanks for your purchase from our store");
                                System.out.println(s);
                                break;
                            case "cash":
                                System.out.println("Please enter your location");
                                   String Add2=input.next();
                                System.out.println(s);
                                System.out.println("Electro.Online");
                                System.out.println(s);
                                T.setbill(new salesBill(1,4,2021,"Mate Pad T10","1Pieces",T.getPrice(),0,T.getPrice(),Add2));
                                System.out.println(T.getbill());
                                System.out.println(s);
                                System.out.println("Thanks for your purchase from our store");
                                System.out.println(s);
                                break;
                            default:
                                System.out.println("Sorry, we do not have the required payment method");
                                break;
                        }
}}else if(brand.equals("sony")){
                    System.out.println("Which color you want to buy??\n(black,selver)");
                     String color=input.next();
                      color.toUpperCase();
                       System.out.println("Which StrogeCapacity you wnt to buy??\n(128,256,512)");
                        int StrogeCapacity=input.nextInt();
                         System.out.println("DeviceName:Xperia US");
                         System.out.println(T.getBrandName()+T.getSony());
                         System.out.println(T.getDeviceAccessories());
                         System.out.println(T.getMaterials());
                          T.setNumberOfCamera(4);
                          T.setOperatingSystem("OperatingSystem:Android6");
                          T.setColor(color);
                          T.setProcessorType("ProcessorType:Qualcomm's Snapdragon SoCs");
                          T.setReleaseYear(2021);
                          T.setMadeIn("MadeIn:Japan");
                          T.setPerformance(970);
                          T.setWeight(260);
                          T.setLW("18.10*12.8cm");
                          t.setpen(t.getSony());
                            System.out.println("the pen:"+t.equals(T.getSony())+",this tab come without pen");
                          System.out.println(T.toString());
                          T.setStrogeCapacity(StrogeCapacity);
                           System.out.println(T.getStrogeCapacity());
                             if (StrogeCapacity==128){
                                 T.setPrice(5800);
                                   System.out.println(T.getPrice()+"$");
                            }else if(StrogeCapacity==256){
                                 T.setPrice(6800);
                                   System.out.println(T.getPrice()+"$");
                            }else if(StrogeCapacity==512){
                                 T.setPrice(7800);
                                   System.out.println(T.getPrice()+"$");
                            }System.out.println("To complete the purchase process, press the number 1");
                          int elo=input.nextInt();
                              if(elo==1){
                                System.out.println("Whic PaymentMethod you want to use??\n((Online/discount20% , cash)) ");
                                  String PaymentMethod=input.next();
                                        PaymentMethod.toLowerCase();
                                   
                        switch (PaymentMethod) {
                            case "online":
                                System.out.println("Please enter your location");
                                   String Add=input.next();
                                System.out.println(s);
                                System.out.println("Electro.Online");
                                System.out.println(s);
                                T.setbill(new salesBill(1,4,2021,"mate Pad T10","1Pieces",T.getPrice(),T.di(),T.Discount(),Add));
                                System.out.println(T.getbill());
                                System.out.println(s);
                                System.out.println("Thanks for your purchase from our store");
                                System.out.println(s);
                                break;
                            case "cash":
                                System.out.println("Please enter your location");
                                   String Add2=input.next();
                                System.out.println(s);
                                System.out.println("Electro.Online");
                                System.out.println(s);
                                T.setbill(new salesBill(1,4,2021,"Mate Pad T10","1Pieces",T.getPrice(),0,T.getPrice(),Add2));
                                System.out.println(T.getbill());
                                System.out.println(s);
                                System.out.println("Thanks for your purchase from our store");
                                System.out.println(s);
                                break;
                            default:
                                System.out.println("Sorry, we do not have the required payment method");
                                break;
                        }
}}else{
                     System.out.println("Sorry, we do not have this brand. We promise to provide it soon");
                    } } catch (InputMismatchException e){
         System.out.println("Error,Please Enter Numeric value");
                   
       }
}else if(type.equals("smartwatch")){
    SmartWatch s1=new SmartWatch();
    SmartWatch s2=new SmartWatch();
    SmartWatch s3=new SmartWatch();
    SmartWatch s4=new SmartWatch();
    SmartWatch SW=new SmartWatch();
    System.out.println("Which brand you want to buy?");
       
       try{
           String brand=input.next();
              brand.toLowerCase();
    System.out.println("Which color you want to buy??\n(black,selver,white,blue)");
                      String color=input.next();
                        color.toUpperCase();
                        System.out.println("Which StrogeCapacity you wnt to buy??\n(30,35,25)");
                          int Stroge=input.nextInt();
                          SW.setStrogeCapacity(SW.capacity(Stroge));
                         
        switch (SW.getStrogeCapacity()) {
            case 40://35
                SW.setPrice(4500);
                break;
            case 33://30
                SW.setPrice(2550);
                break;
            case 27://25
                SW.setPrice(1599);
                break;
            default:
                break;
        }
         
           
                         s1.setStrogeCapacity(SW.getStrogeCapacity());
                         s1.setColor(color);
                         s1.setMadeIn("USA");
                         s1.setReleaseYear(2021);
                         s1.setNumberOfFrames(1);
                         s1.setPrice(SW.getPrice());
                         
                         
                         s2.setStrogeCapacity(SW.getStrogeCapacity());
                         s2.setColor(color);
                         s2.setMadeIn("Korea");
                         s2.setReleaseYear(2021);
                         s2.setStrogeCapacity(Stroge);
                         s2.setNumberOfFrames(1);
                         s2.setPrice(SW.getPrice());

                         s3.setStrogeCapacity(SW.getStrogeCapacity());
                         s3.setColor(color);
                         s3.setMadeIn("China");
                         s3.setReleaseYear(2021);
                         s3.setStrogeCapacity(Stroge);
                         s3.setNumberOfFrames(1);
                         s3.setPrice(SW.getPrice());

                         s4.setStrogeCapacity(SW.getStrogeCapacity());
                         s4.setColor(color);
                         s4.setMadeIn("Japan");
                         s4.setReleaseYear(2021);
                         s4.setStrogeCapacity(Stroge);
                         s4.setNumberOfFrames(1);
                         s4.setPrice(SW.getPrice());

        
     SmartWatch []SW1={s1}; 
     SmartWatch []SW2={s2};
     SmartWatch []SW3={s3};
     SmartWatch []SW4={s4};
                         if(brand.equals("apple")){
                             System.out.println(s1.getBrandName()+s1.getApple());
                              String stringArr = Arrays.toString(SW1);
                              System.out.println(stringArr);
                         }else if(brand.equals("samsung")){
                             System.out.println(s2.getBrandName()+s2.getSamsung());
                             String stringArr = Arrays.toString(SW2);
                             System.out.println(stringArr);
                         }else if(brand.equals("huawei")){
                              System.out.println(s3.getBrandName()+s3.getHuawei());
                              String stringArr = Arrays.toString(SW3);
                              System.out.println(stringArr);
                         }else if(brand.equals("sony")){
                              System.out.println(s4.getBrandName()+s4.getSony());
                              String stringArr = Arrays.toString(SW4);
                              System.out.println(stringArr);
                         }else{
                     System.out.println("Sorry, we do not have this brand. We promise to provide it soon");
                    }
                             System.out.println("To complete the purchase process, press the number 1");
                                  int elo=input.nextInt();
                              if(elo==1){
                                System.out.println("Whic PaymentMethod you want to use??\n((Online/discount30% , cash)) ");
                                  String PaymentMethod=input.next();
                                        PaymentMethod.toLowerCase();
                                  
        switch (PaymentMethod) {
            case "online":
                 System.out.println("Please enter your location");
                                   String Add=input.next();
                System.out.println(s);
                System.out.println("Electro.Online");
                System.out.println(s);
                s1.setbill(new salesBill(1,4,2021,"smart watch","1Pieces",SW.getPrice(),SW.di(),SW.Discount(),Add));
                System.out.println(s1.getbill());
                System.out.println(s);
                System.out.println("Thanks for your purchase from our store");
                System.out.println(s);
                break;
            case "cash":
                 System.out.println("Please enter your location");
                                   String Add2=input.next();
                System.out.println(s);
                System.out.println("Electro.Online");
                System.out.println(s);
                s1.setbill(new salesBill(1,4,2021,"smart watch","1Pieces",SW.getPrice(),0,SW.getPrice(),Add2));
                System.out.println(s1.getbill());
                System.out.println(s);
                System.out.println("Thanks for your purchase from our store");
                System.out.println(s);
                break;
            default:
                System.out.println("Sorry, we do not have the required payment method");
                break;
        }}} catch (InputMismatchException e){
         System.out.println("Error,Please Enter Numeric value");
                   
       }
             
}else if(type.equals("headset")){
    System.out.println("Which brand you want to buy?");
              String brand=input.next();
              brand.toLowerCase();
    System.out.println("Which color you want to buy??\n(black,white)");
              String color=input.next();
              color.toUpperCase();
SmartWatch  hp= new Headsets();
    switch (brand) {
        case "apple":
            hp.setPrice(850);
            break;
        case "samsung":
            hp.setPrice(759);
            break;
        case "huawei":
            hp.setPrice(250);
            break;
        case "sony":
            hp.setPrice(658);
            break;
        default:
            break;
    }
Headsets  h1= new Headsets("USA","",color,hp.getPrice(),2021,0,4);
Headsets  h2= new Headsets("Korea","",color,hp.getPrice(),2021,0,2);
Headsets  h3= new Headsets("China","",color,hp.getPrice(),2021,0,0);
Headsets  h4= new Headsets("Japan","",color,hp.getPrice(),2021,0,5);

if(brand.endsWith("apple")){
    System.out.println(h1.toString1());
}else if(brand.equals("samsung")){
    System.out.println(h2.toString2());
}else if(brand.equals("huawei")){
    System.out.println(h3.toString3());
}else if(brand.equals("sony")){
    System.out.println(h4.toString4());
}else{
    System.out.println("Sorry, we do not have this brand. We promise to provide it soon");
}
    
System.out.println("To complete the purchase process, press the number 1");
                                  int elo=input.nextInt();
                              if(elo==1){
                                System.out.println("Whic PaymentMethod you want to use??\n((Online/discount30% , cash)) ");
                                  String PaymentMethod=input.next();
                                        PaymentMethod.toLowerCase();
                                  
        switch (PaymentMethod) {
            case "online":
                 System.out.println("Please enter your location");
                                   String Add=input.next();
                System.out.println(s);
                System.out.println("Electro.Online");
                System.out.println(s);
                hp.setbill(new salesBill(1,4,2021,"Headset","1Pieces",hp.getPrice(),hp.di(),hp.Discount(),Add));
                System.out.println(hp.getbill());
                System.out.println(s);
                System.out.println("Thanks for your purchase from our store");
                System.out.println(s);
                break;
            case "cash":
                 System.out.println("Please enter your location");
                                   String Add2=input.next();
                System.out.println(s);
                System.out.println("Electro.Online");
                System.out.println(s);
                hp.setbill(new salesBill(1,4,2021,"Headset","1Pieces",hp.getPrice(),0,hp.getPrice(),Add2));
                System.out.println(hp.getbill());
                System.out.println(s);
                System.out.println("Thanks for your purchase from our store");
                System.out.println(s);
                break;
            default:
                System.out.println("Sorry, we do not have the required payment method");
                break;}}

}else if(type.equals("1")){
                                  System.out.println(s);
                                  System.out.println("the seals for last month");
                                  System.out.println(s);
    seals S1=new seals("Apple",30,184547);
    seals S2=new seals("Samsung",60,4794954);
    seals S3=new seals("Sony",24,564364);
    seals S4=new seals("Huawei",85,9797536);
    ArrayList<seals> list = new ArrayList<seals>();
    list.add(S1);
    list.add(S2);
    list.add(S3);
    list.add(S4);
    Collections.sort(list);
    System.out.println(list);
}else{
System.out.println("The device you are looking for is not available now");
}

}}
