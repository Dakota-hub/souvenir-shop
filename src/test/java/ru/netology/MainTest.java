package ru.netology;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    @DisplayName("Тесты из условия: 31 → 0, 26 → 2, 25 → 2, 20 → 8")
    public void testExamplesFromTask() {
        int[] prices = {13, 17, 19, 25, 25, 25, 25, 25, 25, 27, 30};

        assertEquals(0, Main.countMore(prices, 31));
        assertEquals(2, Main.countMore(prices, 26));
        assertEquals(2, Main.countMore(prices, 25));
        assertEquals(8, Main.countMore(prices, 20));
    }

    @Test
    @DisplayName("Граничные значения: все/ничего недоступно")
    void testBoundaries() {
        int[] prices = {10, 20, 30};

        assertEquals(3, Main.countMore(prices, 5));
        assertEquals(2, Main.countMore(prices, 10));
        assertEquals(1, Main.countMore(prices, 20));
        assertEquals(0, Main.countMore(prices, 30));
        assertEquals(0, Main.countMore(prices, 100));
    }

    @Test
    @DisplayName("Дубликаты: [5,5,10,10,15] → money=5 → 3 элемента >5")
    void testWithDuplicates() {
        int[] prices = {5, 5, 10, 10, 15};

        assertEquals(5, Main.countMore(prices, 4));
        assertEquals(3, Main.countMore(prices, 5));
        assertEquals(1, Main.countMore(prices, 10));
        assertEquals(0, Main.countMore(prices, 15));
    }

    @Test
    @DisplayName("Пустой и null массивы — не должны падать")
    void testEmptyOrNullArray() {
        assertEquals(0, Main.countMore(new int[0], 10), "Пустой массив");
        assertEquals(0, Main.countMore(null, 10), "null-массив");
    }

    @Test
    @DisplayName("Массив из одного элемента")
    void testSingleElement() {
        assertEquals(1, Main.countMore(new int[]{10}, 5));
        assertEquals(0, Main.countMore(new int[]{10}, 10));
        assertEquals(0, Main.countMore(new int[]{10}, 15));
    }
}