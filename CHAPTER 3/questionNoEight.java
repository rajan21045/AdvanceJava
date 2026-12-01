/*
 * Q8. Bound Property
 * Write a Java program to demonstrate Bound Properties in JavaBeans.
 * Create a Student Bean with a name property and implement
 * PropertyChangeSupport. Register a PropertyChangeListener to display the old
 * and new values whenever the student's name changes.
 */

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.io.Serializable;

// Student Bean
class Student implements Serializable {

    private String name;

    private PropertyChangeSupport pcs =
            new PropertyChangeSupport(this);

    // No-argument constructor
    public Student() {}

    // Getter method
    public String getName() {
        return name;
    }

    // Setter method
    public void setName(String name) {
        String oldName = this.name;
        this.name = name;

        // Notify listeners about the property change
        pcs.firePropertyChange("name", oldName, name);
    }

    // Register PropertyChangeListener
    public void addPropertyChangeListener(
            PropertyChangeListener listener) {
        pcs.addPropertyChangeListener(listener);
    }
}

// Main class
public class questionNoEight {

    public static void main(String[] args) {

        Student student = new Student();

        // Register listener
        student.addPropertyChangeListener(event -> {
            System.out.println("Property: " + event.getPropertyName());
            System.out.println("Old Value: " + event.getOldValue());
            System.out.println("New Value: " + event.getNewValue());
            System.out.println("----------------------");
        });

        // Change student name
        student.setName("Ram");
        student.setName("Shyam");
        student.setName("Hari");
    }
}
