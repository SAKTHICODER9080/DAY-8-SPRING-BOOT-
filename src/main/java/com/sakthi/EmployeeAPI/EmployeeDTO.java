package com.sakthi.EmployeeAPI;

public class EmployeeDTO {
  private Integer id;
  private String name;
  private String department;
  private double salary;
  
  //no Args-constructor
  public EmployeeDTO(){
	  
  }
//Constructor with parameters
  public EmployeeDTO(Integer id,String name,String department,double salary) {
	  this.id=id;
	  this.department=department;
	  this.name=name;
	  this.salary=salary;
  }
  
  ///GETTER AND SETTER 
   public Integer getId() {
	   return id;
   }
   public void setId(Integer id) {
	   this.id=id;
   }
   
   public String getName() {
	   return name;
   }
   public void setName(String name) {
	   this.name=name;
   }
   
   public String getDepartment() {
	   return department;
   }
   public void setDepartment(String department) {
	   this.department=department;
   }
   public double getSalary() {
	   return salary;
   }
   public void setSalary(double salary) {
	   this.salary=salary;
   }
}
