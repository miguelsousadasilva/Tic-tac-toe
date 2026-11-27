//tres en raya contra ia modo imposible
//en el modo imposible la ia predice todas las jugadas hasta el final

import java.util.Scanner;
improt java.util.Random;

public class tictactoe{

  public static void main(String[]args){
    juego();
  }
  
  public static void game(){
    char [] tablero = new char [9]; 
    do{
      System.out.println(""+tablero[0]+""+"|"+""+tablero[1]+""+"|"+""+tablero[3]+"");
      System.out.println("---+---+---");
      System.out.println(""+tablero[3]+""+"|"+""+tablero[4]+""+"|"+""+tablero[5]+"");
      System.out.println("---+---+---");
      System.out.println(""+tablero[6]+""+"|"+""+tablero[7]+""+"|"+""+tablero[8]+"");
      if(turno==1){
        tablero[ia(tablero)]='x';
        turno--;
      }
      if(turno==0){
        tablero[imput()]='o';
        turno++;
      }
    }while(!tresEnRaya());
  }
  
  public static int ia(char []tablero){
    char [] tableroaux = aux(tablero);
    if()
  }
  
  public static boolean tresEnRaya(char []tablero){
    if(tablero[1]==tablero[2]&&tablero[2]==tablero[3])
      return true;
    else if(tablero[0]==tablero[4]&&tablero[4]==tablero[8])
      return true;
    else if(tablero[0]==tablero[3]&&tablero[3]==tablero[6])
      return true;
    else if(tablero[1]==tablero[4]&&tablero[4]==tablero[7])
      return true;
    else if(tablero[2]==tablero[5]&&tablero[5]==tablero[8])
      return true;
    else if(tablero[3]==tablero[4]&&tablero[4]==tablero[5])
      return true;
    else if(tablero[6]==tablero[7]&&tablero[7]==tablero[8])
      return true;
    else if(tablero[6]==tablero[4]&&tablero[4]==tablero[2])
      return true;
    else
      return false;
  }
  
  public static char[] aux(char []tablero){
    String [] aux = new String [9];
    for(int i; i<10; 1++){
      aux[i]=tablero[i];
    }
    return aux;
  }
  
  public static int imput(){
    Scanner sc = new scanner(System.in);
    do{
      int imp="";
      imp=sc.nextInt();
    }while(imp>=10);
    return imp;
  }
  
}



















