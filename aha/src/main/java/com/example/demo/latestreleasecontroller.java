package com.example.demo;

import java.util.List;
import java.util.Optional;


import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin("http://localhost:4200")
@RequestMapping("/api/v1")
public class latestreleasecontroller {

	final latestreleaseservice service;

	latestreleasecontroller(latestreleaseservice service) {
		this.service = service;
	}
	@PostMapping("/movie")
	public String addmovie(@RequestBody latestrelease l) {
		return service.addmovie(l);
	}
	
	@PostMapping("/movies")
    public String addmovies(@RequestBody List<latestrelease> l) {
    	return service.addmovies(l);
    }
    
	@DeleteMapping("/deletemovie/{id}")
    public String deletemovie(@PathVariable Integer id) {
    	return  service.deletemovie(id);
    }
    
	@GetMapping("/getmovie/{id}")
    public Optional<latestrelease> getmovie(@PathVariable Integer id){
    	return service.getmovie(id);
    }
    
    @GetMapping("/getmovies")
    public List<latestrelease> getmovies(){
    	return service.getmovies();
    }
    
    @PutMapping("/updatemovie/{id}")
    public String updatemovie(@PathVariable Integer id,@RequestBody latestrelease l) {
        
    	return service.updatemovie(id, l);
    }
	
    @GetMapping("/getdetails/{templateurl}")
    public latestrelease getdetails(@PathVariable String templateurl) {
    	return service.getdetails(templateurl);
    }
}
