package com.finalKeyword;

public class WaysToMakeTheBlankFinalVariable {

	//--- 1st way---
	final int x;
	
	{
		
		x = 20;
	}
	
	// -----2nd way----
	final int y;
	
	WaysToMakeTheBlankFinalVariable(){
		
		y=56;
	}
	
	//---3rd way----
	
	final static int z;
	
	static{
		z=80;
	}
	
	
	public static void main(String[] args) {
		
		WaysToMakeTheBlankFinalVariable  s = new WaysToMakeTheBlankFinalVariable ();
		
		System.out.println(s.x);
		System.out.println(s.y);
		System.out.println(s.z);
		
	}

}
