package com.cjc.ims.app.client;

import java.util.Scanner;

import com.cjc.ims.app.controller.IsController;
import com.cjc.ims.app.serviceimpl.Karvenagar;

public class Test {
public static void main(String[] args) {
		
	Karvenagar k = new Karvenagar();
	IsController ic = new IsController();
		Scanner sc = new Scanner(System.in);
		int ch=0;
		do {
			try {
		System.out.println("*courses");
		System.out.println("1.addCourse");
		System.out.println("2.viewCourse");
		System.out.println("3.addFaculty");
		System.out.println("4.viewFaculty");
		System.out.println("5.addbatch");
		System.out.println("6.viewBatch");
		System.out.println("7.addstudent");
		System.out.println("8.viewStudent");
		System.out.println("enter your choice");
		 ch = sc.nextInt();
		 if(ch==1) {
				
				ic.addCourse();
				
			}else if(ch==2) {
				ic.viewCourse();
			}
			else if(ch==3) {
				ic.addFaculty();
			}
			else if(ch==4) {
				ic.viewFaculty();
			}
			else if(ch==5) {
				ic.addBatch();
			}
			
			else if(ch==6) {
				ic.viewBatch();
			}
			
			else if(ch==7) {
				ic.addStudent();
			}
			else if(ch==8) {
				ic.viewStudent();
			}
			else {
				System.out.println("invalid choice");
			}
					}catch (Exception e) {
						// TODO: handle exception
					}
		}while(ch!=8);
}

}