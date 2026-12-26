package com.example.CurrentApplication.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.CurrentApplication.dao.Current;
import com.example.CurrentApplication.repo.CurrentRepo;

@Service
public class CurrentServiceImpl implements CurrentService {

	@Autowired
	private CurrentRepo repo;

	@Override
	public Current createData(Current current) {
		Current save = repo.save(current);
		return save;
	}

	@Override
	public Current getData(Integer id) {
		Optional<Current> byId = repo.findById(id);
		if (byId.isEmpty()) {
			throw new RuntimeException("Data not found");
		}
		Current current = byId.get();
		return current;
	}

	@Override
	public List<Current> getall() {
		List<Current> all = repo.findAll();
		return all;
	}

	@Override
	public Current updateData(Current current, Integer id) {
		Optional<Current> byId = repo.findById(id);
		if (byId.isPresent()) {
			Current current2 = byId.get();

			if (current.getName() != null && !(current.getName().isEmpty())) {
				current2.setName(current.getName());
			}
			if (current.getAddress() != null && !(current.getAddress().isEmpty())) {
				current2.setAddress(current.getAddress());
			}
			if (current.getEmail() != null && !(current.getEmail().isEmpty())) {
				current2.setEmail(current.getEmail());
			}
			if (current.getStreet() != null && !(current.getStreet().isEmpty())) {
				current2.setStreet(current.getStreet());
			}
			if (current.getVillage() != null && !(current.getVillage().isEmpty())) {
				current2.setVillage(current.getVillage());
			}
			return repo.save(current2);
		} else {
			throw new RuntimeException("data not found");
		}
	}

	@Override
	public void DeleteData(Integer id) {
		repo.deleteById(id);

	}

}
