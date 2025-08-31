/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.coleccionescorregido;

/**
 *
 * @author Jerry Vega
 */
import java.util.ArrayList;
import java.util.List;

public class Coleccionescorregido {
    public static void main(String[] args) {
        List<Integer> numeros = new ArrayList<>();
        numeros.add(10);
        numeros.add(20);
        numeros.add(30);

        // Verificar si el índice es válido antes de acceder
        if (numeros.size() > 2) {
            System.out.println(numeros.get(2));
        } else {
            System.out.println("Índice fuera de rango");
        }

        // Evitar agregar valores null a la lista
        Integer valor = 40;
        if (valor != null) {
            numeros.add(valor);
        }

        // Verificar si un elemento existe antes de eliminarlo
        if (numeros.contains(40)) {
            numeros.remove((Integer) 40);
        } else {
            System.out.println("El elemento no existe en la lista");
        }
    }}


