package com.basic.array;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StudentDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Student> studentList = new ArrayList<>();
		studentList.add(new Student(103, "Ram", 76));
		studentList.add(new Student(201, "Raj", 56));
		studentList.add(new Student(78, "Mohan", 34));
		studentList.add(new Student(192, "Shrenick", 17));

		System.out.println(studentList);
		 Collections.sort(studentList);
		 System.out.println(studentList);

	}

}
