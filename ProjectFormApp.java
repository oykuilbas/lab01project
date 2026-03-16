package java01project;

import javax.swing.JFrame;

public class ProjectFormApp {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Software Project Registration Form");

        frame.setSize(500, 450);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ProjectFormPane1 panel = new ProjectFormPane1();

        frame.add(panel);

        frame.setVisible(true);
    }
}
