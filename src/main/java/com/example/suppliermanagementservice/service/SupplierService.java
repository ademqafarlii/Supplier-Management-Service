package com.example.suppliermanagementservice.service;

import com.example.suppliermanagementservice.model.dto.supplier.SupplierDto;

import java.util.List;

public interface SupplierService {

    List<SupplierDto.Response> getAllSuppliers();

    SupplierDto.Response addSupplier(SupplierDto.Request request);

    SupplierDto.Response updateSupplier(Long id, SupplierDto.Request request);

    SupplierDto.Response getSupplier(Long id);

    void deleteSupplier(Long id);
}
