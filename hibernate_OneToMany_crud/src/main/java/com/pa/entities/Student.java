package com.pa.entities;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table
public class Student {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY,generator = "s_id")
	@SequenceGenerator(name = "s_id",sequenceName = "std_id",initialValue = 1001,allocationSize = 1)
	private int stdId;
	
	@JoinColumn
	private String name;
	
	@Column
	private String address;
	
	@OneToMany()
	@JoinColumn
	private List<Course> courses;

	public int getStdId() {
		return stdId;
	}

	public void setStdId(int stdId) {
		this.stdId = stdId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public List<Course> getCourses() {
		return courses;
	}

	public void setCourses(List<Course> courses) {
		this.courses = courses;
	}

	@Override
	public String toString() {
		return "Student [stdId=" + stdId + ", name=" + name + ", address=" + address + ", courses=" + courses + "]";
	}
	
	

}
