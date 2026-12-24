/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exercise.pkgclass;

/**
 *
 * @author Admin
 */
public class ExerciseClass {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //Bài 1: Kiểm tra Năm nhuận & Số ngày trong tháng
        System.out.println("Kiem tra Nam nhuan:");
        int i = 2019;
        if ((i%4==0) && (i%100 !=0)){
            System.out.println("Nam "+ i + " la nam nhuan");
        }else{
            System.out.println("Nam "+ i +" khong phai nam nhuan");
        }
        System.out.println("Kiem tra so ngay trong thang:");  
        int j = 2;
        switch (j){
            case 1: 
            case 3: 
            case 5: 
            case 7:
            case 8:
            case 10:
            case 12:
                System.out.println("Thang "+ j +" co 31 ngay");
                break;
            case 4:
            case 6: 
            case 9: 
            case 11:
                System.out.println("Thang "+ j +" co 30 ngay");
                break;
            case 2:
                System.out.println("Thang 2 co 29 ngay");
                break;
            default:
                System.out.println("Thang khong ton tai");
                
        }
    }
    
}
