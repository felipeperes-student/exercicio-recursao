package com.ebac.climbstairs;

import java.util.HashMap;
import java.util.Map;

public class ClimbStairsCalc {

    private Map<Integer, Integer> memo = new HashMap<>();

    public ClimbStairsCalc(int n) {

        int result = ways(n);

        System.out.println("Número de formas de subir " + n + " degraus: " + result);
    }

    private int ways(int n) {

        Integer valorEmMemoria = memo.get(n);
        if (valorEmMemoria != null) {
            return valorEmMemoria;
        }

        // Casos base do Climb Stairs
        if (n == 0 || n == 1) {
            return 1;
        }

        int resultado = ways(n - 1) + ways(n - 2);

        memo.put(n, resultado);

        return resultado;
    }
}