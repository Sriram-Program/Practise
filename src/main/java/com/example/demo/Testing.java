package com.example.demo;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class Testing {
	
	public static void main(String[] args) {
	
	{
		String[] name= {"Sriram"," ",null,"Hari"};
		System.out.println("Now the Array of String is "+Arrays.toString(name));
		List<String> validate=Arrays.stream(name)
                .filter(Objects::nonNull).filter(s->!s.equals(" "))
                .collect(Collectors.toList());
		System.out.println(validate);
		System.out.println("Testing for Raising the PR");
	}
	}

}