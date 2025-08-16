package org.motoak.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/library")
public class LibraryController {

    @GetMapping("/name")
    public String getLibraryName(){
        return "Moto AK Library";
    }

}
