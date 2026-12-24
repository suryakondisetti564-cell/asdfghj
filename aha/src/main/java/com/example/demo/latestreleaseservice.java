package com.example.demo;

import java.util.List;
import java.util.Optional;


import org.springframework.stereotype.Service;

@Service
public class latestreleaseservice {

	final latestreleaserepo repo;

	latestreleaseservice(latestreleaserepo repo) {
		this.repo = repo;
	}
	
	public String addmovie(latestrelease l) {
		repo.save(l);
		return "successfully added";
	}
	
    public String addmovies(List<latestrelease> l) {
    	repo.saveAll(l);
    	return "successfully added";
    }
    
    public String deletemovie(Integer id) {
    	repo.deleteById(id);
    	return  "successfully deleted"+id;
    }
    
    public Optional<latestrelease> getmovie(Integer id){
    	return  repo.findById(id);
    }
    
    public List<latestrelease> getmovies(){
    	return  repo.findAll();
    }
    
    public String updatemovie(Integer id,latestrelease l) {
        
    	Optional<latestrelease> oldmovie=repo.findById(id);
    	if(oldmovie.isPresent()) {
    		latestrelease existing=oldmovie.get();
    		existing.setTemplateurl(l.getTemplateurl());
            existing.setTemplatealt(l.getTemplatealt());
            existing.setBannerurl(l.getBannerurl());
            existing.setBanneralt(l.getBanneralt());
    		repo.save(existing);
    		return  "successfully updated";
    	}
    	return  "movie not found"+id;
    }
    public latestrelease getdetails(String templateurl) {
    	return  repo.findByTemplateurl(templateurl);
    }
}
