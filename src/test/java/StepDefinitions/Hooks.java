package StepDefinitions;

import java.io.IOException;

import base.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	
	@Before
	public void setup() throws IOException {
		BaseClass.setup();
	}
	
	@After
	public void teardown() {
		BaseClass.teardown();
	}
	
}
