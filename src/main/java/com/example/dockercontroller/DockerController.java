package com.example.dockercontroller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/docker")
@RestController
public class DockerController {

	@GetMapping("/getContent")
	public ResponseEntity<String> getDockerContent() {
		return new ResponseEntity<String>("Docker Integration Sucess...!", HttpStatus.OK);
	}
}
