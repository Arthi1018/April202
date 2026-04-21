package com.stepdef;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	
	@Before
	public void start() {
    System.out.println("START");
	}
	
	@After
	public void stop() {
		System.out.println("STOP");
	}

}
