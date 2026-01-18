package com.cjc.ims.app.controller;

import com.cjc.ims.app.serviceimpl.Karvenagar; 

public class IsController {

    Karvenagar k = new Karvenagar(); 

    public void addCourse() {
        k.addCourse();
    }

    public void viewCourse() {
        k.viewCourse();
    }

    public void addFaculty() {
        k.addFaculty();
    }

    public void viewFaculty() {
        k.viewFaculty();
    }

    public void addBatch() {
        k.addBatch();
    }

    public void viewBatch() {
        k.viewBatch();
    }

    public void addStudent() {
        k.addStudent();
    }

    public void viewStudent() {
        k.viewStudent();
    }
}
