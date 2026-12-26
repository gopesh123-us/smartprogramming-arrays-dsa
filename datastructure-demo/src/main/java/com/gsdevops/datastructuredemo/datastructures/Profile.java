package com.gsdevops.datastructuredemo.datastructures;

/**
 *
 * @author gopes
 */
public class Profile {

    String name;

    Profile(String theName) {
        this.name = theName;
    }

    void welcome() {
        System.out.println("Welcome: " + this.name);
    }
}
