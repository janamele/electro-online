/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package electro.online;

/**
 * This class return all details of seals for last month of each brand,and print it by the large Profit.
 *@author Group 3
 * raghad al-marshadi
 * mayar hussain
 * jana melebary
 * ahlam al-bukair
 * ghadi nizar
 */
public class seals implements Comparable<seals> {
private int Pieces;
private String brandName;
private double Profit;

//
public seals(){
    Pieces=0;
    brandName="unknow";
    Profit=0.0;
}

//
public seals(String b,int p,double P){
    Pieces=p;
    brandName=b;
    Profit=P;
}
public void setPieces(int p){
this.Pieces=p;
}
public int getPieces(){
return(Pieces);
}
public void setbrandName(String b){
this.brandName=b;
}
public String getbrandName(){
return(brandName);
}
public void setProfit(double P){
this.Profit=P;
}
public double getProfit(){
return(Profit);
}
@Override

  public int compareTo(seals o) {

    if( this.Profit < o.Profit)

      return 1;

    else if(this.Profit> o.Profit)

      return -1;

    else

      return 0;
    }
 public String toString(){
    return ("\n"+"brand name:"+getbrandName()+"  Pieces:"+getPieces()+"  Profit:"+getProfit());
} 



}
