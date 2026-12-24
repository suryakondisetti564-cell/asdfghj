package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;

public interface latestreleaserepo extends JpaRepository<latestrelease, Integer>{

	latestrelease findByTemplateurl(String templateurl);

}
