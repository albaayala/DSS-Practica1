package com.alba.dss.practica1.api;


import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alba.dss.practica1.model.Store;
import com.alba.dss.practica1.service.StoreService;

@RestController
@RequestMapping("/api/stores")
public class ApiStoreController {
	private final StoreService storeService;
	
	public ApiStoreController(StoreService storeService) {
		this.storeService = storeService;
	}
	
	// Obter todos los almacenes
	@GetMapping
    public List<Store> getAllStores() {
        return storeService.getAllStores();
    }

    // Obtener un almacén por ID
    @GetMapping("/{id}")
    public ResponseEntity<Store> getStoreById(@PathVariable Long id) {

        Store store = storeService.getStoreById(id);

        if (store == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(store);
    }
}
