package com.overridingcom.overridingdemo2;

public class Child extends Parent {
	
	
	
	 @Override
	public int add(int x, int y) {

  if (x%2==0) {
		return x+y;
	
	}else {
		
	 return x*y+1;
	 
	}
	}

}
