package com.alba.dss.practica1.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.alba.dss.practica1.model.Store;
import com.alba.dss.practica1.repository.StoreRepository;

@Service
public class StoreService {
	private final StoreRepository storeRepository;
	
	public StoreService(StoreRepository storeRepository) {
		this.storeRepository = storeRepository;
	}
	
	// Obtener almacenes:
	public List<Store> getAllStores(){
		return storeRepository.findAll();
	}
	
	// Obtener almacen por ID
	public Store getStoreById(Long id) {
		return storeRepository.findById(id).orElse(null);
	}
	
	// Guardar un almacen nuevo
	public Store saveStore(Store store) {
		return storeRepository.save(store);
	}
	
}
