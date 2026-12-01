//tres en raya contra ia modo imposible
//en el modo imposible juega la mejor jugada posible de cada turno

import java.util.Scanner;

public class tictactoe{

  public static void main(String[]args){
    juego();
  }
  
  public static void game(){
    char [] tablero = new char {' ',' ',' ',' ',' ',' ',' ',' ',' '};
    int turno = -1;
    do{
      System.out.println(""+tablero[0]+""+"|"+""+tablero[1]+""+"|"+""+tablero[2]+"");
      System.out.println("---+---+---");
      System.out.println(""+tablero[3]+""+"|"+""+tablero[4]+""+"|"+""+tablero[5]+"");
      System.out.println("---+---+---");
      System.out.println(""+tablero[6]+""+"|"+""+tablero[7]+""+"|"+""+tablero[8]+"");
      if(turno==1){
        tablero[ia(aux(tablero),turno)]='x';
        turno*=-1;
      }
      if(turno==-1){
        tablero[imput()]='o';
        turno*=-1;
      }
    }while(tresEnRaya(tablero)==-2);
    if(tresEnRaya(tablero)==-1)
      System.out.println("HAS GANADO");
    else if(tresEnRaya(tablero)==1)
      System.out.println("GANA LA IA");
    else 
       System.out.println("EMPATE");
  }

  public static int ia(char []tableroAux,char []tablero, turnos){
    int peso=0;
    itn resultado=0;
    int [] best = new int [9];
    for(int i=0;i<tableroAux.length;i++){
      if(tableroAux[i]==' '){
        if(turno==1){
          tableroAux[i]='x';
          turno*=-1;
        }else{
          tableroAux[i]='o';
          turno*=-1;
        }
        resultado=ia(tableroAux,tablero,turnos*-1);
        peso+=resltado
        tableroAux[i]=' ';
        if(iguales(tablero,tableroAux))
          best[i]=resultado;
      }
    }
    if(iguales(tableroAux,tablero))
      return mejor(best);
    else if(tresEnRaya(tableroAux)!=-2)
      return tresEnRaya(tableroAux);
    else
      return peso;
  }
    
  public static int mejor(int []best){
    int a = 0;
    int b = 1;
    while(b<8&&a<8){
      if(best[a]>best[b])
        if(b>a)
          b++;
        else
          b=a+1;
      else
        if(a>b)
          a++;
        else
          a=b+1;
    }
    if(best[a]>best[b])
      return a;
    else
      return b;
  }

  public static boolean iguales(char []tableroAux,char []tablero){
    for(int i=0;i<tablero.length;i++) 
      if(tablero[i]!=tableroAux[i])
        return false;
    return true;
  }
  
  public static int tresEnRaya(char []tablero){
    
    if(tablero[0]==tablero[1]&&tablero[1]==tablero[2]&&tablero[0]!=' ')
      if(tablero[0]=='x')
        return 1;
      else
        return -1;
    else if(tablero[0]==tablero[4]&&tablero[4]==tablero[8]&&tablero[0]!=' ')
      if(tablero[0]=='x')
        return 1;
      else
        return -1;
    else if(tablero[0]==tablero[3]&&tablero[3]==tablero[6]&&tablero[0]!=' ')
      if(tablero[0]=='x')
        return 1;
      else
        return -1;
    else if(tablero[1]==tablero[4]&&tablero[4]==tablero[7]&&tablero[1]!=' ')
      if(tablero[1]=='x')
        return 1;
      else
        return -1;
    else if(tablero[2]==tablero[5]&&tablero[5]==tablero[8]&&tablero[2]!=' ')
      if(tablero[2]=='x')
        return 1;
      else
        return -1;
    else if(tablero[3]==tablero[4]&&tablero[4]==tablero[5]&&tablero[3]!=' ')
      if(tablero[3]=='x')
        return 1;
      else
        return -1;
    else if(tablero[6]==tablero[7]&&tablero[7]==tablero[8]&&tablero[6]!=' ')
      if(tablero[6]=='x')
        return 1;
      else
        return -1;
    else if(tablero[6]==tablero[4]&&tablero[4]==tablero[2]&&tablero[6]!=' ')
      if(tablero[6]=='x')
        return 1;
      else
        return -1;
    else if (tablero[0]!=' ' && tablero[2]!=' ' && tablero[3]!=' ' && tablero[4]!=' ' && tablero[5]!=' ' && tablero[6]!=' ' && tablero[7]!=' ' && tablero[8]!=' ')
      return 0;
     else
      return -2;
  }
  
  public static char[] aux(char []tablero){
    String [] aux = new String [9];
    for(int i; i<aux.length; i++){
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



















