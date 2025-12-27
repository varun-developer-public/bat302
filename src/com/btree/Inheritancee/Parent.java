package com.btree.Inheritancee;

import java.util.Objects;

public class Parent {
	 int i = 20;
	 int j = 30;
	
	public void parentMethod() {
		System.out.println("This is from parent Method..");
	}

	@Override
	public String toString() {
		return "Parent [i=" + i + ", j=" + j + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(i, j);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Parent other = (Parent) obj;
		return i == other.i && j == other.j;
	}
	
}
