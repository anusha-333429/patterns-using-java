/******
*****
*****
*****
*****
*/
class printing{
  public static void p(int r,int c){
      for(int i=0;i<r;i++){
         for(int j=0;j<c;j++){                              
             System.out.print("*");
              //System.out.print("-");
         
         }
         System.out.println("");
      }
   }
}


/*
 pr2
* 
* * 
* * * 
* * * * 
* * * * * 

*/
class pr2{
  public static void p(int r,int c){
      for(int i=1;i<=r;i++){
         for(int j=1;j<=i;j++){                              
             System.out.print("* ");
              //System.out.print("-");
         
         }
         System.out.println("");
      }
   }
}


class pr3{
  public static void p(int r,int c){
      for(int i=1;i<=r;i++){
         for(int j=1;j<=i;j++){                              
             System.out.print(j);
              System.out.print(" ");
         
         }
         System.out.println("");
      }
   }
}
/*
pr4
1

22

333

4444

55555

*/

class pr4{
  public static void p(int r,int c){
      for(int i=1;i<=r;i++){
         for(int j=1;j<=i;j++){                              
             System.out.print(i);
              System.out.print(" ");
         
         }
         System.out.println("");
      }
   }
}


/*
  pr5
*****

****

***

**

*
*/

class pr5{
  public static void p(int n,int c){
      for(int i=1;i<=n;i++){
         for(int j=1;j<=n-i+1;j++){                              
             System.out.print("* ");
              //System.out.print(" ");
         
         }
         System.out.println("");
      }
   }
}

/*
pr6 
12345

1234

123

12

1
*/

class pr6{
  public static void p(int n,int c){
      for(int i=1;i<=n;i++){
         for(int j=1;j<=n-i+1;j++){                              
             System.out.print(j);
              System.out.print(" ");
         
         }
         System.out.println("");
      }
   }
}

/* pr7
    *
   ***
  *****
 *******
*********

*/

class pr7{
  public static void p(int n,int c){
      for(int i=1;i<=n;i++){
         for(int j=1;j<=n-i+1;j++){                              
             System.out.print(" ");
              //System.out.print(" ");
              }
         for(int k=1;k<=2*i-1;k++){
             System.out.print("*");
         }
         
         System.out.println("");
      }
   }
}

/*
pr8
*********
 *******
  *****
   ***
    *


*/

class pr8{
  public static void p(int n,int c){
      for(int i=0;i<n;i++){
     
         for(int j=0;j<i;j++){                              
             System.out.print(" ");
              //System.out.print(" ");
              
              }
         for(int k=0;k<2*n-(2*i+1);k++){
             System.out.print("*");
         }
         
         System.out.println("");
      }
   }
}

/*
pr9

    * 
   ***
  *****
 *******
*********
*********
 *******
  *****
   ***
    *

*/

class pr9{
  public static void p(int n,int c){
      for(int i=1;i<=n;i++){
         for(int j=1;j<=n-i+1;j++){                              
             System.out.print(" ");
              //System.out.print(" ");
              }
         for(int k=1;k<=2*i-1;k++){
             System.out.print("*");
         }
         
         System.out.println("");
      }
   
      for(int i=1;i<=n;i++){
     
         for(int j=0;j<i;j++){                              
             System.out.print(" ");
              //System.out.print(" ");
              
              }
         for(int k=0;k<=2*n-(2*i);k++){
             System.out.print("*");
         }
         
         System.out.println("");
      }
      
      
   }
}

/*
pr10
*

**

***

****

*****

****

***

**

*

*/

class pr10{
  public static void p(int n,int c){
      for(int i=1;i<=n;i++){
         for(int j=1;j<=i;j++){                              
             System.out.print("* ");
              //System.out.print(" ");
              }
         System.out.println("");
      }
   
      for(int i=1;i<n;i++){
     
         for(int j=1;j<=n-i;j++){                              
             System.out.print("* ");
              //System.out.print(" ");
              
              }
         
         System.out.println("");
      }
      
      
   }
}
/*
pr11
1 

0 1 

1 0 1 

0 1 0 1 

1 0 1 0 1


*/

class pr11{
  public static void p(int n,int c){
      for(int i=1;i<=n;i++){
         for(int j=1;j<=i;j++){                              
             if((i+j)%2==0){
               System.out.print(1);
             }
             else{
                System.out.print(0);
             }
         
         }
         System.out.println("");
      }
   }
}

/*
pr12
1        1
12      21
123    321
1234  4321
1234554321


*/

class pr12{
    public static void p(int n,int c){
   for(int i=1;i<=n;i++){
     
          //number
          for(int k=1;k<=i;k++){
            System.out.print(k);
          }
          //space
          for(int j=1;j<=2*(n-i);j++){
            System.out.print(" ");
          }
          //number
          for(int k=i;k>=1;k--){
            System.out.print(k);
          }
        System.out.println("");
      }
   }
   }
   
/*

pr13
1 

2 3 

4 5 6 

7 8 9 10 

11 12 13 14 15



*/

class pr13{
    public static void p(int n,int c){
    int num=1;
   for(int i=1;i<=n;i++){
     
          //number
          for(int k=1;k<=i;k++){
            System.out.print(num);
            System.out.print(" ");
            num++;
          }
          
        System.out.println("");
      }
   }
   }

/*
A

AB

ABC

ABCD

ABCDE

*/

class pr14{
    public static void p(int n,int c){
    
   for(int i=1;i<=n;i++){
     int num=65;
        
          for(int k=1;k<=i;k++){
          char ch=(char)num;
            System.out.print(ch);
            System.out.print(" ");
            num++;
          }
          
        System.out.println("");
      }
   }
   }
   
/*
pr15
ABCDE

ABCD

ABC

AB

A
*/   
/*
pr16
A

BB

CCC

DDDD

EEEEE
*/   

/*
pr17
    A
   ABA
  ABCBA
 ABCDCBA
ABCDEDCBA

*/   

/*
pr18
E 

D E 

C D E 

B C D E 

A B C D E
*/   

/*
pr19
**********
****  ****
***    ***
**      **
*        *
*        *
**      **
***    ***
****  ****
**********

*/   

/*
pr20
*        *
**      **
***    ***
****  ****
**********
****  ****
***    ***
**      **
*        *

*/   

/*
pr21
*****
*   *
*   *
*   *
*****
*/   
/*
pr22
5 5 5 5 5 5 5 5 5 
5 4 4 4 4 4 4 4 5 
5 4 3 3 3 3 3 4 5 
5 4 3 2 2 2 3 4 5 
5 4 3 2 1 2 3 4 5 
5 4 3 2 2 2 3 4 5 
5 4 3 3 3 3 3 4 5 
5 4 4 4 4 4 4 4 5 
5 5 5 5 5 5 5 5 5
*/   


class pattern{
   public static void main(String[] args){
   //printing pr=new printing();
      //printing.p(5,5);
      pr14.p(5,5);
   }
}
