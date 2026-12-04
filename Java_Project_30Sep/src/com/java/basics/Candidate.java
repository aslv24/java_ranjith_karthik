package com.java.basics;



public class Candidate {

	
	 String candidateName="Karthik";
	 String candidatePlace="Chennai";
	 String candidateDegree="MCA";
	 String candidateMobileNumber="9876543210";
	 String candidateEmailID="karthik@mail.com";
	
	public  void candidateName()
	{
		int a=10;
		System.out.println(candidateName);
	}
	
	public  void candidatePlace()
	{
		System.out.println(candidatePlace);
	}
	
	public  void candidateDegree()
	{
		System.out.println(candidateDegree);
	}
	
	public  void candidateMobileNumber()
	{
		System.out.println(candidateMobileNumber);
	}
	
	public  void candidateEmailID()
	{
		System.out.println(candidateEmailID);
	}
	public static void main(String args[]) {
		// TODO Auto-generated method stub
		Candidate c = new Candidate();
		
		c.candidateName();
		System.out.println(c.candidateName);
		
		
		
		

	}
	
}


