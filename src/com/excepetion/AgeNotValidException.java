package com.excepetion;

public class AgeNotValidException  extends RuntimeException{

		public AgeNotValidException(String msg) {
			super(msg); // calling parent class constructior
		}
	}

