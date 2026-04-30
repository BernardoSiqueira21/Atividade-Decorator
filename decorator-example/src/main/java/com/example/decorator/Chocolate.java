package com.example.decorator;

public class Chocolate extends CafeDecorator {

    public Chocolate(Cafe cafe) {
        super(cafe);
    }

    @Override
    public String getDescricao() {
        return cafe.getDescricao() + ", Chocolate";
    }

    @Override
    public double getCusto() {
        return cafe.getCusto() + 3.0;
    }
}