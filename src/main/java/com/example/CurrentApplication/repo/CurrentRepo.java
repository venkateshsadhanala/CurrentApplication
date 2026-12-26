package com.example.CurrentApplication.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.CurrentApplication.dao.Current;

@Repository
public interface CurrentRepo extends JpaRepository<Current, Integer>{

}
