package com.itheima.AlgorithmTraining;

import java.util.Random;

public class Test2 {
    public static void main(String[] args) {
        int m=4,n=4,num=0;
        Random r=new Random();
        for(int i=1;i<=n-1;i++){
            num=r.nextInt(m-(n-i))+1;
            m=m-num;
            System.out.println( num);
        }
        System.out.println(m);

    }

}
