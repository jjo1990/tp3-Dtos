package org.example;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<ProductoDTO> listadto = new ArrayList<>();

        Producto p1 = new Producto();
        p1.setCodigo(1);
        p1.setNombre("leche descremada");
        p1.setPrecio(1.5);
        p1.setAutor("la serenisima");

        Producto p2 = new Producto();
        p2.setCodigo(2);
        p2.setNombre("harina");
        p2.setPrecio(15.5);
        p2.setAutor("blanca flor");

        ProductoDTO dto1 = new ProductoDTO();
        dto1.setCodigo(p1.getCodigo());
        dto1.setNombre(p1.getNombre());
        dto1.setPrecio(p1.getPrecio());

        ProductoDTO dto2 = new ProductoDTO();
        dto2.setCodigo(p2.getCodigo());
        dto2.setNombre(p2.getNombre());
        dto2.setPrecio(p2.getPrecio());

        listadto.add(dto1);
        listadto.add(dto2);

        for (ProductoDTO dto : listadto) {
            System.out.println(dto);
        }

    }
}