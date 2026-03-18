/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.Springdemo;

import com.example.domain.Ordenamiento;
import com.example.domain.individuo;
import java.util.Arrays;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 *
 * @author sebai
 */
@Controller
@Slf4j
public class RestController {
        @GetMapping("/")
        public String comenzar(Model model){
            String saludo =  "Esto es una variable";
            model.addAttribute("saludo",saludo);
            
            individuo i = new individuo();
            
            i.setNombre("Sebastian");
            i.setApellido("Jimenez");
            i.setEdad("20");
            i.setTelefono("415-xxx-xxxx");
            i.setCorreo("sebas@gmail.com");
            model.addAttribute("i",i);
            
            individuo i2 = new individuo();
            
            i2.setNombre("Haru");
            i2.setApellido("Urara");
            i2.setEdad("29");
            i2.setTelefono("415-xxx-xxxx");
            i2.setCorreo("haru@hotmail.com");
            model.addAttribute("i2",i2);
            
            int [] myList = {45, 12, 89, 3, 76, 23, 9, 54, 98, 31, 
        67, 8, 42, 19, 88, 5, 60, 27, 73, 91, 14, 50, 33, 
        82, 6, 70, 25, 99, 1, 38, 55, 17, 64, 29, 94, 11, 
        48, 81, 36, 7};
            
        model.addAttribute("listaSinOrdenar", Arrays.toString(myList));
        
        Ordenamiento.countingSort(myList);
        
        model.addAttribute("listaOrdenada", Arrays.toString(myList));
            
        log.info("Comenzo el servidor");
        return "Indice";
        }
}
