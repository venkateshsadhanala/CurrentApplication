package com.example.CurrentApplication.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.CurrentApplication.dao.Current;
import com.example.CurrentApplication.service.CurrentServiceImpl;

@RestController
@RequestMapping("/current")
public class CurrentController {

	@Autowired
	private CurrentServiceImpl impl;

	@PostMapping("/posting")
	public ResponseEntity<Current> createData(@RequestBody Current current) {
		Current data = impl.createData(current);
		return new ResponseEntity<Current>(data, HttpStatus.OK);
	}

	@GetMapping("/getting/{id}")
	public ResponseEntity<Current> getData(@PathVariable Integer id) {
		Current data = impl.getData(id);
		return new ResponseEntity<Current>(data, HttpStatus.OK);
	}

	@GetMapping("/getall")
	public List<Current> getall() {
		List<Current> getall = impl.getall();
		return getall;
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<Current> updateData(@RequestBody Current current, @PathVariable Integer id) {
		Current updateData = impl.updateData(current, id);
		return new ResponseEntity<Current>(updateData, HttpStatus.OK);
	}

	@DeleteMapping("/delete/{id}")
	public void DeleteData(@PathVariable Integer id) {
		impl.DeleteData(id);
	}
}
