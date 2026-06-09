package com.its.helloutente;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/operazioni")
public class OperazioniController {
    @GetMapping("/somma")
    public Integer Somma(@RequestParam Integer num1,
                         @RequestParam Integer num2){
        return  num1 + num2;
    }

    @GetMapping("/sottrazione")
    public String Sottrazione(@RequestParam Integer num1,
                              @RequestParam Integer num2){
        if (num1 < num2) {
            return "Errore il primo numero deve essere minore del secondo numero";
        }
        return "Sottrazzione = " + (num1 - num2);
    }

    @GetMapping("/moltiplicazione")
    public Integer Moltiplicazione(@RequestParam Integer num1,
                                   @RequestParam Integer num2){
        return  num1 * num2;
    }

    @GetMapping("/divisione")
    public String Divisione(@RequestParam Integer num1,
                            @RequestParam Integer num2){
        if (num1 == 0) {
            return "Errore digitare numero diverso da 0";
        }
        if (num2 == 0) {
            return "Errore digitare numero diverso da 0";
        }
        return "Risultato = " + num1 / num2;

    }

}
