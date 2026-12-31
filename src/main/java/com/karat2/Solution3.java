package com.karat2;

import java.util.function.Function;

public class Solution3 {


    Function<String, Integer> find() {
        return new Function<String, Integer>() {
            @Override
            public Integer apply(String s) {
                return s.length();
            }
        };
    }

}
