package ru.netology;

public class Main {

    public static void main(String[] args) {
        int[] prices = {13, 17, 19, 25, 25, 25, 25, 25, 25, 27, 30};

        System.out.println("Для 31: " + countMore(prices, 31));
        System.out.println("Для 26: " + countMore(prices, 26));
        System.out.println("Для 25: " + countMore(prices, 25));
        System.out.println("Для 20: " + countMore(prices, 20));
    }

    public static int countMore(int[] prices, int money) {
        if (prices == null || prices.length == 0) {
            return 0;
        }

        if (prices[0] > money) {
            return prices.length;
        }

        if (prices[prices.length - 1] <= money) {
            return 0;
        }

        int left = 0;
        int right = prices.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (prices[mid] <= money) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return prices.length - left;
    }
}
