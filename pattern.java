/*
printing :
     ***
     ***
     ***
     
import java.util.Scanner;
public class pattern
{
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        for(int row=1;row<=n;row++){
        for(int col=1;col<=n;col++){
        
        System.out.print("*");
        }
        System.out.println(" ");
        }
        }
        }
    o/p:
    ***
    ***
    ***   

printing 
***
**
*        


   import java.util.Scanner;
public class pattern
{
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        for(int row=1;row<=n;row++){
        for(int col=1;col<=n-row+1;col++){
        
        System.out.print("*");
        }
        System.out.println(" ");
        }
        }
        }        */   

/* printing :
      *
     **
    *** 

        import java.util.Scanner;
public class pattern
{
	public static void main(String[] args) {
	    Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        for( int row=1;row<=n;row++){
        for( int col=1;col<=n-row;col++)
        System.out.print(" ");
        for( int col=1;col<=row;col++)
        System.out.print("*");
        System.out.println();
        }
    }
}


printing :
*
**
***      
import java.util.Scanner;
public class pattern
{
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        for(int row=1;row<=n;row++){
        for(int col=1;col<=row;col++){
        
        System.out.print("*");
        }
        System.out.println(" ");
        }
        }
        }    

 printing :
 1
 12
 123  
        import java.util.Scanner;
public class pattern
{
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        for(int row=1;row<=n;row++){
        for(int col=1;col<=row;col++){
        
        System.out.print(col+"");
        }
        System.out.println(" ");
        }
        }
        }    

 printing :
 1
 22
 333 :

import java.util.Scanner;
public class pattern
{
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        for(int row=1;row<=n;row++){
        for(int col=1;col<=row;col++){
        
        System.out.print(row+"");
        }
        System.out.println(" ");
        }
        }
        }    
        
 printing :
 1
 21
 321:


        import java.util.Scanner;
public class pattern
{
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        for(int row=1;row<=n;row++){
        for(int col=row;col>=1;col--){
        
        System.out.print(col+" ");
        }
        System.out.println(" ");
        }
        }
        }  
        
printing :
--1
-12
123


        import java.util.Scanner;
public class pattern
{
	public static void main(String[] args) {
	    Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        for( int row=1;row<=n;row++){
        for( int col=1;col<=n-row;col++)
        System.out.print("-");
        for( int col=1;col<=row;col++)
        System.out.print(col+"");
        System.out.println();
        }
    }
}



printing :
--1
-22
333


import java.util.Scanner;
public class pattern
{
	public static void main(String[] args) {
	    Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        for( int row=1;row<=n;row++){
        for( int col=1;col<=n-row;col++)
        System.out.print("-");
        for( int col=1;col<=row;col++)
        System.out.print(row+"");
        System.out.println();
        }
    }
}

printing:
111
222
333

import java.util.Scanner;
public class pattern{
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        for(int row=1;row<=n;row++){
        for(int col=1;col<=n;col++)
        System.out.print(row+"");
        System.out.println("");
        }

    }
}


Printing :
123
123
123

import java.util.Scanner;
public class pattern{
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        for(int row=1;row<=n;row++){
        for(int col=1;col<=n;col++)
        System.out.print(col+"");
        System.out.println("");
        }

    }
}

printing:
ABC
ABC
ABC

import java.util.Scanner;
public class pattern
{
    public static void main(String[] args) {
        Scanner kbd=new Scanner(System.in);
        int n =kbd.nextInt();
        for(int i=1;i<=n;i++){
            char ch='A';
        for(int j=1;j<=n;j++)
        System.out.print((ch++)+"");
        System.out.println();
        }
    }
    }

  

printing :
*
**
***
**
*

 import java.util.Scanner;
public class pattern
{
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        for(int row=1;row<=n;row++){
            for(int col=1;col<=row;col++){

            System.out.print("* ");
        }
        System.out.println(" ");
        }
        
        
        for(int row=1;row<=n;row++){
        for(int col=1;col<=n-row;col++){
        
        System.out.print("* ");
        }
        System.out.println(" ");
        }
        
        }        }*/


        import java.util.Scanner;
        public class pattern{
        public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        int n= scan.nextInt();
        for(int row=1;row<=n;row++){
        for(int col=1;col<=n-row+1;col++){
        System.out.print("* ");
        System.out.println( );
}}
for(int row=1;row<=n;row++){
        for(int col=1;col<=row;col++){
        System.out.print("* ");
        System.out.println( );
}}
}}
