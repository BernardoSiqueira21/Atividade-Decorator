package com.example.decorator;

public class Main {
    public static void main(String[] args) {

        Cafe cafe = new CafeSimples();
        cafe = new Leite(cafe);
        cafe = new Chocolate(cafe);

        System.out.println(cafe.getDescricao());
        System.out.println("Custo: R$ " + cafe.getCusto());
    }
}