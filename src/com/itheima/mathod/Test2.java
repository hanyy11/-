package com.itheima.mathod;

import java.util.Scanner;

public class Test2 {
    public static int ScoreAveragePeople(double[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] >= 60) {
                count++;
            }
        }
        return count;
    }

    public static double ScoreNum(double[] arr) {
        double num = 0;
        for (int i = 0; i < arr.length; i++) {
            num += arr[i];
        }
        return num;
    }

    public static double ScoreMax(double[] arr) {
        double max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }
        }
        return max;
    }
    public static void main(String[] args) {
        double[] arr=new double[10];
        Scanner sc=new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) {
            System.out.println("请输入成绩");
            arr[i]=sc.nextDouble();
            if(arr[i]>100){
                System.out.println("请输入正确的成绩");
                break;
            }
        }
        System.out.println("及格人数"+ScoreAveragePeople(arr));
        System.out.println("及格率"+((ScoreAveragePeople(arr)/10.0)*100)+"%");
        System.out.println("平均分"+ScoreNum(arr)/10);
        System.out.println("最高分"+ScoreMax(arr));
    }

}
