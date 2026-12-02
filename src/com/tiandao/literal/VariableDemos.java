package com.tiandao.literal;
 import java.util.Scanner;
public class VariableDemos {
    public static void main(String[] args){
        //计算你的BMI
        Scanner scanner = new Scanner(System.in);
        float height;
        float weight;
        System.out.println("请输入你的身高(米)");
        height = scanner.nextFloat();
        System.out.println("请输入你的体重(千克)");
        weight = scanner.nextFloat();
        float BMI = weight / (height * height);

        if(BMI < 18.5){
            System.out.println("身形消瘦，部分增加健康风险");
        }else if(18.5 < BMI && BMI < 23.9){
            System.out.println("身形正常，不增加健康风险");
        }else if(24.0 < BMI && BMI < 26.9){
            System.out.println("身形偏胖，增加健康风险");
        }else if(27.0 < BMI && BMI < 29.9){
            System.out.println("身形肥胖，中度增加健康风险");
        }else {
            System.out.println("身形严重肥胖，严重增加健康风险");
        }
    }
}
