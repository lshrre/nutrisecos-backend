package com.nutrisecos.nutrisecosbackend.service.implementation;

import com.nutrisecos.nutrisecosbackend.model.Supplier;
import com.nutrisecos.nutrisecosbackend.repository.SupplierRepository;
import com.nutrisecos.nutrisecosbackend.service.ISupplierService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SupplierServiceImpl extends GenericServiceImpl<Supplier, Long> implements ISupplierService {

    private final SupplierRepository supplierRepository;

    @Override
    protected JpaRepository<Supplier, Long> getRepo() {
        return supplierRepository;
    }
}