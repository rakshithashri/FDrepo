package com.file.io;

import java.io.File;
import java.io.IOException;

public class Fileiodemo {
	public static void main(String[] args) {
		File file = new File ("demo.txt");
		try {
		if(file.createNewFile()) {
			System.out.println("file created succesfully");
		}else {
			System.out.println("file exists");
		}
		System.out.println(file.getName());
		System.out.println(file.getAbsolutePath());
		System.out.println(file.isDirectory());
		System.out.println(file.isFile());
		System.out.println(file.getParentFile());
		
		
			
			
		}
		catch(IOException e) {
			e.printStackTrace();
		}
	}

}
