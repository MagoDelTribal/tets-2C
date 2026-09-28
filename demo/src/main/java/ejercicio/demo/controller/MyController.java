package ejercicio.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {


    private final String NOMBRE_ALUMNO = "Cristoian Eduardo Gomez Nava";

    //Servicio 1:FizzBuzz
    @GetMapping("/fizzbuzz/{n}")
    public String fizzBuzz(@PathVariable int n) {
        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("FizzBuzz");
            } else if (i % 3 == 0) {
                System.out.println("Fizz");
            } else if (i % 5 == 0) {
                System.out.println("Buzz");
            } else {
                System.out.println(i);
            }
        }
        return NOMBRE_ALUMNO;
    }

    //Servicio 2:Fibonacci
    @GetMapping("/fibonacci/{n}")
    public String fibonacci(@PathVariable int n) {
        if (n <= 0) {
            return NOMBRE_ALUMNO;
        }
        int a = 0, b = 1;

        for (int i = 1; i <= n; i++) {
            System.out.println(a);
            int siguiente = a + b;
            a = b;
            b = siguiente;
        }

        return NOMBRE_ALUMNO;
    }
}