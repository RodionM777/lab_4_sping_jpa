package com.example.lab4.service;

import com.example.lab4.entity.Store;
import com.example.lab4.repository.StoreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class StoreService {

    private final StoreRepository storeRepository;

    // Spring injects StoreRepository via constructor DI
    public StoreService(StoreRepository storeRepository) {
        this.storeRepository = storeRepository;
    }

    @Transactional(readOnly = true)
    public List<Store> findAll() {
        return storeRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Store> findById(UUID id) {
        return storeRepository.findById(id);
    }

    @Transactional
    public Store save(Store store) {
        return storeRepository.save(store);
    }

    @Transactional
    public void deleteById(UUID id) {
        storeRepository.deleteById(id);
    }
}