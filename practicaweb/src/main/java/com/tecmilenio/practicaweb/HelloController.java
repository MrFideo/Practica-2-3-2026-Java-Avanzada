package com.tecmilenio.practicaweb;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class HelloController {

    @GetMapping("/")
    public String index() {
        /* Spring buscara automaticamente un archivo llamado "index.html" 
        en la carpeta de recursos estaticos*/
        return "index.html";
    }
    
    
}
