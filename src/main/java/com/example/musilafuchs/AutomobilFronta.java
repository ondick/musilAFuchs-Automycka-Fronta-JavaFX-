package com.example.musilafuchs;

public class AutomobilFronta {
    private final int kapacita = 5;
    private final Automobil[] frontaAut;
    private int front;
    private int rear;
    private int size;

    public AutomobilFronta() {
        this.frontaAut = new Automobil[kapacita];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    public boolean jePrazdna() {
        return size == 0;
    }

    public boolean jePlna() {
        return size == kapacita;
    }

    public void vloz(Automobil auto) {
        if (jePlna()) {
            throw new IllegalStateException("Fronta je plna");
        }
        rear = (rear + 1) % kapacita;
        frontaAut[rear] = auto;
        size++;
    }

    public Automobil odeber() {
        if (jePrazdna()) {
            throw new IllegalStateException("Fronta je prazdna");
        }
        Automobil odebirane = frontaAut[front];
        frontaAut[front] = null;
        front = (front + 1) % kapacita;
        size--;
        return odebirane;
    }

    public Automobil prvni() {
        if (jePrazdna()) {
            return null;
        }
        return frontaAut[front];
    }

    public int velikost() {
        return size;
    }

    public void vymaz() {
        for (int i = 0; i < kapacita; i++) {
            frontaAut[i] = null;
        }
        front = 0;
        rear = -1;
        size = 0;
    }
}
