/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package electro.online;

/**
 *This class return all details after purchase(bill)
 * @author Group 3
 * raghad al-marshadi
 * mayar hussain
 * jana melebary
 * ahlam al-bukair
 * ghadi nizar
 */
public class salesBill {
public int Day;
public int Month;
public int Year ;
public String productName;
public String NumberOfPieces;
public double Price;
public double discount;
public double NewPrice;
public String Address;


public salesBill(){
Day = 0;
Month = 0;
Year = 0; 
productName="unknow";
NumberOfPieces="unknow";
Price=0.0;
discount=0.0;
NewPrice=0.0;
Address="unknow";   
}
public salesBill(int D ,int m ,int y,String pn,String nop,double p,double d,double np,String a){
Day= D;
Month= m;
Year= y ;
productName=pn;
NumberOfPieces=nop;
Price=p;
discount=d;
NewPrice=np;
Address=a;       
}
public void setDay(int Day) {
this.Day = Day;
}
public int getDay() {
return Day;
}
public void setMonth(int Month) {
this.Month = Month;
}
public int getMonth() {
return Month;
}
public void setYear(int Year) {
this.Year = Year;
}
public int getYear() {
return Year;
}
public void setproductName(String pn){
this.productName=pn;
}
public String getproductName(){
return(productName);
}
public void setNumberOfPieces(String nop){
this.NumberOfPieces=nop;
}
public String getNumberOfPieces(){
return(NumberOfPieces);
}
public void setPrice(double p){
this.Price=p;
}
public double getPrice(){
return(Price);
}
public void setdiscount(double d){
this.discount=d;
}
public double getdiscount(){
return(discount);
}
public void setNewPrice(double np){
this.NewPrice=np;
}
public double getNewPrice(){
return(NewPrice);
}
public void setAddress(String a){
this.Address=a;
}
public String getAddress(){
return(Address);
}

@Override
public String toString(){
    return("date of today: " + Day + "/" + Month + "/" + Year+"\n"+"productName:"+productName+"\n"+"NumberOfPieces:"+NumberOfPieces+"\n"+"Price:"+Price+"$"+"\n"+"discount:"+discount+"$"+"\n"+"Price after the discount:"+NewPrice+"$"+"\n"+"Address:"+Address);
}

    
}
