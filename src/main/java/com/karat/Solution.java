package com.karat;

import java.io.*;

import java.util.*;


public class Solution {

    public static void main(String[] argv) {

        String[][] products = {

                {"Cheese", "Dairy"},

                {"Carrots", "Produce"},

                {"Potatoes", "Produce"},

                {"Canned Tuna", "Pantry"},

                {"Romaine Lettuce", "Produce"},

                {"Chocolate Milk", "Dairy"},

                {"Flour", "Pantry"},

                {"Iceberg Lettuce", "Produce"},

                {"Coffee", "Pantry"},

                {"Pasta", "Pantry"},

                {"Milk", "Dairy"},

                {"Blueberries", "Produce"},

                {"Pasta Sauce", "Pantry"}

        };


        String[] list1 = {"Blueberries", "Milk", "Coffee", "Flour", "Cheese", "Carrots"};

        String[] list2 = {"Blueberries", "Carrots", "Coffee", "Milk", "Flour", "Cheese"};

        String[] list3 = {"Blueberries", "Carrots", "Romaine Lettuce", "Iceberg Lettuce"};

        String[] list4 = {"Milk", "Flour", "Chocolate Milk", "Pasta Sauce"};

        String[] list5 = {"Cheese", "Potatoes", "Blueberries", "Canned Tuna"};

// return shopping(products, list1);

        System.out.println(shopping(products, list1)); //=> 2

        System.out.println(shopping(products, list2)); //=>2

        System.out.println(shopping(products, list3)); // =>0

        System.out.println(shopping(products, list4)); // => 2

        System.out.println(shopping(products, list5)); //=> 0

    }

    static int shopping(String[][] mat, String[] list1) {

        HashMap<String, String> map = new HashMap<String, String>();

        for (int i = 0; i < mat.length; i++) {

            map.put(mat[i][0], mat[i][1]);

        }

// System.out.println("Inside shopping");

        int first = findInitialCount(map, list1);

//System.out.println("first << "+ first);

        int sec = findLeastDepartToVisit(map, list1);

        return first - sec;

    }

    static int findInitialCount(HashMap<String, String> map, String[] list1) {

        int count = 0;

        String prevDep = "";

        for (String s : list1) {

            if (!map.get(s).equals(prevDep)) {
                count++;
                prevDep = map.get(s);
            }

        }
        return count;
    }


    static int findLeastDepartToVisit(HashMap<String, String> map, String[] list1) {


        HashSet<String> set = new HashSet<String>();

        for (String s : list1) {

            set.add(map.get(s));

        }
        System.out.println("size >> "+ set.size());
        return set.size();

    }


}