package com.cjc.ims.app.repositary;

import java.util.List;

import com.cjc.ims.app.model.Batch;
import com.cjc.ims.app.model.Course;
import com.cjc.ims.app.model.Faculty;
import com.cjc.ims.app.model.Student;



public interface IRepositary {
	
	void saveCourse(Course c);
	List<Course> getAllCourse();
	
	void saveFaculty(Faculty f);
	List<Faculty> getAllFaculty();
	
	void saveBatch(Batch b);
	List<Batch> getAllBatch();
	
    void saveStudent(Student s);
	List<Student> getAllStudents();
	
	

}
