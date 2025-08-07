package sandwatchkk;
public class oopsandwatch {
    int A,B,SideA,round;
    public oopsandwatch (int A ,int B,int SideA){
           this.A = A ;
           this.B = B ;
           this.SideA = SideA ;
    }
    private void sw (int SideA){
    switch (SideA) {
                 case 2:
                     System.out.println("Sand A อยู่ด้าน : Side 2 มีทรายอยู่ " +A+ " เม็ด" +" Sand B อยู่ด้าน : Side 4 มีทรายอยู่ " +B+ " เม็ด");
                     break;
                 case 4:
                     System.out.println("Sand A อยู่ด้าน : Side 4 มีทรายอยู่ " +A+ " เม็ด" +" Sand B อยู่ด้าน : Side 2 มีทรายอยู่ " +B+ " เม็ด");
                     break;
                 case 1:
                     if(A == 0) System.out.println("Sand A อยู่ด้าน : Side 1 มีทรายอยู่ " +A+ " เม็ด" +" Sand B อยู่ด้าน : Side 3 มีทรายอยู่ " +B+ " เม็ด"); 
                     else loop(A);
                     break;
                 case 3:
                     if(A != 0) System.out.println("Sand A อยู่ด้าน : Side 3 มีทรายอยู่ " +A+ " เม็ด" +" Sand B อยู่ด้าน : Side 1 มีทรายอยู่ " +B+ " เม็ด");
                     else loop(B);
                     break;
             }
    }
    private void loop (int x){
        int s ; s = 0;
    if(x % 1000 == 0){
          round = x / 1000 ;
          for (int i = 0 ; i<round ; i++){
               x = x - 1000 ;
               s = s + 1000 ;
               if (SideA == 1){
               A = x; B=s;
               System.out.println("Sand A อยู่ด้าน : Side 1 มีทรายอยู่ " +x+ " เม็ด" +" Sand B อยู่ด้าน : Side 3 มีทรายอยู่ " +s+ " เม็ด");
               }else if(SideA == 3){
                   A = s; B=x;
                   System.out.println("Sand A อยู่ด้าน : Side 3 มีทรายอยู่ " +s+ " เม็ด" +" Sand B อยู่ด้าน : Side 1 มีทรายอยู่ " +x+ " เม็ด");}
          }
         }else if(x % 1000 != 0){
                round = x / 1000 ;
                round = round+1 ;
                for (int i = 0 ; i<round ; i++){
                 if(x>=1000){ 
                  x = x - 1000 ;
                  s = s + 1000 ;
                  if (SideA == 1){
                      A = x; B=s;
               System.out.println("Sand A อยู่ด้าน : Side 1 มีทรายอยู่ " +x+ " เม็ด" +" Sand B อยู่ด้าน : Side 3 มีทรายอยู่ " +s+ " เม็ด");
               }else if(SideA == 3){
                   A = s; B=x;
                   System.out.println("Sand A อยู่ด้าน : Side 3 มีทรายอยู่ " +s+ " เม็ด" +" Sand B อยู่ด้าน : Side 1 มีทรายอยู่ " +x+ " เม็ด");}                          
                 }else if(x<1000){
                  s = s+x ;
                  x = 0 ;
                  if (SideA == 1){
                      A = x; B=s;
               System.out.println("Sand A อยู่ด้าน : Side 1 มีทรายอยู่ " +x+ " เม็ด" +" Sand B อยู่ด้าน : Side 3 มีทรายอยู่ " +s+ " เม็ด");
               }else if(SideA == 3){
                   A = s; B=x;
                   System.out.println("Sand A อยู่ด้าน : Side 3 มีทรายอยู่ " +s+ " เม็ด" +" Sand B อยู่ด้าน : Side 1 มีทรายอยู่ " +x+ " เม็ด");}
                 }
                }
               }
    
    }
    public void setupsandwacth() {
         System.out.println("Setup SandWatch ");
         sw(SideA);
    }
    public void rotateRight90 (){
        System.out.println("RotateRight 90 !!");
         SideA++ ;       
         if(SideA <= 4)sw(SideA); else if(SideA > 4){SideA = SideA-4; sw(SideA);}
    }
    public void rotateRight180 (){
        System.out.println("RotateRight 180 !!");
         SideA = SideA+2 ;
         if(SideA <= 4){
            sw(SideA);  
         }else if(SideA > 4) {SideA = SideA-4; sw(SideA);}
    }
}