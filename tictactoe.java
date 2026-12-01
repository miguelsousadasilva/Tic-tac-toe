//tres en raya contra ia modo imposible
//en el modo imposible juega la mejor jugada posible de cada turno

import java.util.InputMismatchException;
import java.util.Scanner;

public class tictactoe{

  public static void main(String[]args){
    game();
  }
  
  public static void game(){
    
    char [] tablero = {' ',' ',' ',' ',' ',' ',' ',' ',' '};
    int turno = -1;
    
    do{
      mostrarTablero(tablero);
      if(turno==1){
        tablero[ia(aux(tablero),tablero,turno)]='x';
        turno*=-1;
      }else if(turno==-1){
        tablero[imput(tablero)]='o';
        turno*=-1;
      }
    }while(tresEnRaya(tablero)==-2);
    
    for(int i=0;i<30;i++){
        System.out.println();
    }
    mostrarTablero(tablero);
    
    if(tresEnRaya(tablero)==-1)
      System.out.println("HAS GANADO");
    else if(tresEnRaya(tablero)==1)
      System.out.println("GANA LA IA");
    else 
       System.out.println("EMPATE");
  }

  public static void mostrarTablero(char []tablero){
    
    char [] num={'1','2','3','4','5','6','7','8','9'};
    
    for(int i=0;i<tablero.length;i++)
      if(tablero[i]==' ')
        tablero[i]=num[i];

    for(int i=0;i<30;i++){
        System.out.println();
    }
    System.out.println(" CASILLA (1-9)");
    System.out.println("");
    System.out.println(" "+tablero[0]+" "+" | "+" "+tablero[1]+" "+" | "+" "+tablero[2]+" ");
    System.out.println("- - + - - + - -");
    System.out.println(" "+tablero[3]+" "+" | "+" "+tablero[4]+" "+" | "+" "+tablero[5]+" ");
    System.out.println("- - + - - + - -");
    System.out.println(" "+tablero[6]+" "+" | "+" "+tablero[7]+" "+" | "+" "+tablero[8]+" ");
    for(int i=0;i<tablero.length;i++)
      if(tablero[i]==num[i])
        tablero[i]=' ';
  }

  public static int ia(char []tableroAux,char []tablero,int turno){
    
    int resultado=0;
    int [] best = new int [9];
    int beat;
    
    if(turno==1)
      beat=-1;
    else
      beat=1;
    for(int i=0;i<tableroAux.length;i++){
      if(tableroAux[i]==' '){
        if(turno==1){
          tableroAux[i]='x';
        }else{
          tableroAux[i]='o';
        }
        resultado=ia(tableroAux,tablero,turno*-1);
        if (turno==1 && resultado > beat)
          beat=resultado;
        else if (turno==-1 && resultado < beat)
          beat=resultado;
        tableroAux[i]=' ';
        if(iguales(tablero,tableroAux))
          best[i]=resultado;
      }else
        best[i]=-50000;
    }
    
    if(iguales(tableroAux,tablero))
      return mejor(best);
    else if(tresEnRaya(tableroAux)!=-2)
      return tresEnRaya(tableroAux);
    else
      return beat;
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
    else if (tablero[0]!=' ' && tablero[1]!=' '&& tablero[2]!=' ' && tablero[3]!=' ' && tablero[4]!=' ' && tablero[5]!=' ' && tablero[6]!=' ' && tablero[7]!=' ' && tablero[8]!=' ')
      return 0;
     else
      return -2;
  }
  
  public static char[] aux(char []tablero){
    char [] aux = new char [9];
    for(int i=0; i<aux.length; i++){
      aux[i]=tablero[i];
    }
    return aux;
  }
  
  public static int imput(char [] tablero){
    
    Scanner sc = new Scanner(System.in);
    boolean valid = false;
    String fallo="";
    int imp;
    do{
      imp=0;
      do{
      try{
        System.out.println(fallo);
        imp=sc.nextInt();
        sc.nextLine();
        valid=true;
      }catch(InputMismatchException e){
        valid=false;
        fallo="CASILLA NO VALIDA";
        sc.nextLine();
      }
      mostrarTablero(tablero);
      }while(!valid);
      imp--;
      fallo="CASILLA NO VALIDA";
    }while(imp>8||imp<0||tablero[imp]!=' ');
    return imp;
  } 
}
