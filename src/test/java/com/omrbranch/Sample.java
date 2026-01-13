package com.omrbranch;

public class Sample {

	public void display() {
		System.out.println("This is a sample display method.");
	}

	public void show() {
		System.out.println("This is a sample show method.");
	}

	public void print() {
		System.out.println("This is a sample print method.");
	}

	public static void main(String[] args) {
		Sample sample = new Sample();
		sample.display();
		sample.show();
		sample.print();
	}

}