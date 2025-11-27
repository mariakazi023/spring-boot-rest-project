package com.example.komentarservice.feign;

import com.example.komentarservice.model.Kur;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient("KursServis")
public interface KursProxy {

//    @PostMapping("/api/{idVK}/noviKursSaVrstom")
//    public KursDTO createCourse(@RequestBody KursDTO request,@PathVariable Integer idVK) ;

    @GetMapping("/api/kurs/{idk}")
    public Kur getKursByID(@PathVariable Integer idk);


    }
