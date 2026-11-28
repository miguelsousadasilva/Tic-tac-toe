//tres en raya contra ia modo imposible
//en el modo imposible juega la mejor jugada posible

import java.util.Scanner;
import java.util.Random;

public class tictactoe{

  public static void main(String[]args){
    juego();
  }
  
  public static void game(){
    char [] tablero = new char {'','','','','','','','',''}; 
    do{
      System.out.println(""+tablero[0]+""+"|"+""+tablero[1]+""+"|"+""+tablero[2]+"");
      System.out.println("---+---+---");
      System.out.println(""+tablero[3]+""+"|"+""+tablero[4]+""+"|"+""+tablero[5]+"");
      System.out.println("---+---+---");
      System.out.println(""+tablero[6]+""+"|"+""+tablero[7]+""+"|"+""+tablero[8]+"");
      if(turno==1){
        tablero[ia(aux(tablero,turnos(tablero)))]='x';
        turno--;
      }
      if(turno==0){
        tablero[imput()]='o';
        turno++;
      }
    }while(!tresEnRaya(tablero));
  }

  public static int turnos(char []tablero){
    turnos=0;
    for(int i = 0; i<tablero.length;i++)
      if(tablero[i])
        turnos++;
    return int[] x = {turnos};
  }

  public static int ia(char []tablero, int [] turnos){
    
    if(tablero[0]=="")
      return ;
    if(tablero[2]=="")
      return ;
    if(tablero[3]=="")
      return ;
    if(tablero[4]=="")
      return ;
    if(tablero[5]=="")
      return ;
    if(tablero[6]=="")
      return ;
    if(tablero[7]=="")
      return ;
    if(tablero[8]=="")
      return ;
    turno[0]++;
    return
  }
  
  public static boolean tresEnRaya(char []tablero){
    if(tablero[0]==tablero[1]&&tablero[1]==tablero[2])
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
    for(int i; i<aux.length; 1++){
      aux[i]=tablero[i];
    }
    return aux;
  }
  
  public static int imput(){
    Scanner sc = new scanner(System.in);
    do{
      int imp="";
      imp=sc.nextInt();
      imp--;
    }while(imp>=9||imp>=-1);
    return imp;
  }
  
}



















