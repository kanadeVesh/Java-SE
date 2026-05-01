package com.nit.practice;

public class InterThreadCommunication {
    public static void main(String[] args) {
        Washroom washroom = new Washroom();

        Person p1 = new Person(washroom, "Person 1");
        Person p2 = new Person(washroom, "Person 2");

        p1.start();
        
        p2.start();
    }
}

class Washroom {
    private boolean isOccupied = false;

    public synchronized void useWashroom(String name) {

        while (isOccupied) {
            System.out.println(name + " waiting outside");
            try {
            Thread.sleep(3000);
                wait(); // waits until washroom becomes free
            } 
            catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // person enters
        isOccupied = true;
        System.out.println(name + " entered the washroom");

        try {
            Thread.sleep(3000);  // simulate usage
        } 
        catch (InterruptedException e) {
            e.printStackTrace();
        }

        // person leaves
        System.out.println(name + " left the washroom");
        isOccupied = false;
        notify(); // wake up next person
    }
}

class Person extends Thread {
    private Washroom washroom;
    private String personName;

    Person(Washroom washroom, String name) {
        this.washroom = washroom;
        this.personName = name;
    }

    @Override
    public void run() {
        washroom.useWashroom(personName);
    }
}
