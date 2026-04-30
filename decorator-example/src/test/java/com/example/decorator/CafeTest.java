package com.example.decorator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CafeTest {

    @Test
    void testCafeSimples() {
        Cafe cafe = new CafeSimples();

        assertEquals("Café simples", cafe.getDescricao());
        assertEquals(5.0, cafe.getCusto());
    }

    @Test
    void testCafeComLeite() {
        Cafe cafe = new Leite(new CafeSimples());

        assertEquals("Café simples, Leite", cafe.getDescricao());
        assertEquals(7.0, cafe.getCusto());
    }

    @Test
    void testCafeCompleto() {
        Cafe cafe = new Chocolate(new Leite(new CafeSimples()));

        assertEquals("Café simples, Leite, Chocolate", cafe.getDescricao());
        assertEquals(10.0, cafe.getCusto());
    }
}