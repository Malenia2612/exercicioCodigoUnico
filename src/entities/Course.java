package entities;

import java.util.Objects;

public class Course {
	
	private Integer students;
	
	public Course () {
		
	}
	
	public Course(Integer students) {
		this.students = students;
	}


	public Integer getStudents() {
		return students;
	}

	public void setStudents(Integer students) {
		this.students = students;
	}

	@Override
	public int hashCode() {
		return Objects.hash(students);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Course other = (Course) obj;
		return Objects.equals(students, other.students);
	}
	
	
	
	
	
	
}
