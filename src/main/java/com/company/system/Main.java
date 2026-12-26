package com.company.system;

import com.company.system.handler.UserInputHandler;
import com.company.system.service.DataService;
import com.company.system.service.ErrorHandlingService;

public class Main {
	public static void main(String[] args) {
		UserInputHandler userInputHandler = new UserInputHandler();
		DataService dataService = new DataService();
		ErrorHandlingService errorHandlingService = new ErrorHandlingService();
		// Start the application or system
	}
}