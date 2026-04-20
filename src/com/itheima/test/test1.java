package com.itheima.test;

import java.util.Arrays;
import java.util.Scanner;

public class test1 {
    public static void main(String[] args){
        int arr[]=new int[5];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<arr.length;i++){
            System.out.println("input");
            arr[i]=sc.nextInt();
        }
        for(int j=0;j<arr.length;j++){
            System.out.print(arr[j]);
        }
    }
}

/*
方法,是否换行,是否支持占位符,主要用途
print,  ❌ 否,❌ 否,简单的连续输出
println,✅ 是,❌ 否,打印一行完整信息（最常用）
printf, ❌ 否,✅ 是,对齐表格、保留小数位、美化输出
print：原样输出，不换行
它是最基础的方法。你给它什么，它就打印什么，打印完后光标会停留在同一行。

特点：连续调用多次，内容会横向连在一起。
        System.out.print("Hello ");
        System.out.print("World");
// 输出结果：Hello World
2. println：输出并换行
这是 Java 中最常用的打印方式。ln 代表 line。

特点：打印完括号内的内容后，会自动在末尾加一个换行符。下次打印会从下一行开始。

小技巧：如果你只想打一个空行，可以直接写 System.out.println();。

例子：

Java
System.out.println("Hello");
System.out.println("World");
*/
/* 输出结果：
   Hello
   World
*//*

Gemini 说
这三个方法虽然都属于 System.out，但它们就像是同一种乐器的三种不同演奏方式。理解它们的区别，能让你的代码输出既整洁又专业。

        1. print：原样输出，不换行
它是最基础的方法。你给它什么，它就打印什么，打印完后光标会停留在同一行。

特点：连续调用多次，内容会横向连在一起。

例子：

Java
System.out.print("Hello ");
System.out.print("World");
// 输出结果：Hello World
2. println：输出并换行
这是 Java 中最常用的打印方式。ln 代表 line。

特点：打印完括号内的内容后，会自动在末尾加一个换行符。下次打印会从下一行开始。

小技巧：如果你只想打一个空行，可以直接写 System.out.println();。

例子：

Java
System.out.println("Hello");
System.out.println("World");
*/
/* 输出结果：
   Hello
   World
*//*

3. printf：格式化输出
f 代表 format。它借用了 C 语言的风格，允许你通过“占位符”来控制数字的精度、对齐方式或日期格式。

特点：不会自动换行。最适合处理复杂的字符串拼接，避免写出一长串的 + 号。

常见占位符：

        %d: 整数

%f: 浮点数（小数）

        %s: 字符串

%n: 换行（在 printf 中推荐用这个代替 \n）

例子：

Java
String name = "阿强";
double score = 95.5;
System.out.printf("姓名：%s，分数：%.1f", name, score);
// 输出结果：姓名：阿强，分数：95.5*/
