package com.example.CurrentApplication.service;

import java.util.List;

import com.example.CurrentApplication.dao.Current;

public interface CurrentService {

	public Current createData(Current current);

	public Current getData(Integer id);

	public List<Current> getall();

	public Current updateData(Current current, Integer id);

	public void DeleteData(Integer id);

}
