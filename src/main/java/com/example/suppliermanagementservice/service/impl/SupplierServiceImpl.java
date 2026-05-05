package com.example.suppliermanagementservice.service.impl;

import com.example.suppliermanagementservice.config.KafkaConfig;
import com.example.suppliermanagementservice.exceptions.SupplierNotFoundException;
import com.example.suppliermanagementservice.kafka.event.SupplierEvent;
import com.example.suppliermanagementservice.kafka.producer.SupplierKafkaProducer;
import com.example.suppliermanagementservice.model.dto.supplier.SupplierDto;
import com.example.suppliermanagementservice.model.entity.Supplier;
import com.example.suppliermanagementservice.repository.SupplierRepository;
import com.example.suppliermanagementservice.service.SupplierService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class SupplierServiceImpl implements SupplierService {

    private final SupplierRepository supplierRepository;
    private final SupplierKafkaProducer kafkaProducer;

    @Override
    public List<SupplierDto.Response> getAllSuppliers() {
        List<Supplier> suppliers = supplierRepository.findAll();
        log.info("Retrieved all suppliers, count: {}", suppliers.size());
        return suppliers.stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public SupplierDto.Response addSupplier(SupplierDto.Request request) {
        Supplier supplier = Supplier.builder()
                .name(request.getName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .address(request.getAddress())
                .contactPerson(request.getContactPerson())
                .build();

        Supplier saved = supplierRepository.save(supplier);
        log.info("Supplier created with id: {}", saved.getId());

        kafkaProducer.publish(KafkaConfig.SUPPLIER_CREATED, buildEvent("CREATED", saved));

        return toResponse(saved);
    }

    @Override
    public SupplierDto.Response updateSupplier(Long id, SupplierDto.Request request) {
        Supplier supplier = findById(id);

        supplier.setName(request.getName());
        supplier.setEmail(request.getEmail());
        supplier.setPhone(request.getPhone());
        supplier.setAddress(request.getAddress());
        supplier.setContactPerson(request.getContactPerson());

        Supplier updated = supplierRepository.save(supplier);
        log.info("Supplier updated with id: {}", updated.getId());

        kafkaProducer.publish(KafkaConfig.SUPPLIER_UPDATED, buildEvent("UPDATED", updated));

        return toResponse(updated);
    }

    @Override
    public SupplierDto.Response getSupplier(Long id) {
        Supplier supplier = findById(id);
        log.info("Supplier retrieved with id: {}", supplier.getId());

        kafkaProducer.publish(KafkaConfig.SUPPLIER_RETRIEVED, buildEvent("RETRIEVED", supplier));

        return toResponse(supplier);
    }

    @Override
    public void deleteSupplier(Long id) {
        Supplier supplier = findById(id);
        supplierRepository.delete(supplier);
        log.info("Supplier deleted with id: {}", id);

        kafkaProducer.publish(KafkaConfig.SUPPLIER_DELETED, buildEvent("DELETED", supplier));
    }

    private Supplier findById(Long id) {
        return supplierRepository.findById(id)
                .orElseThrow(() -> new SupplierNotFoundException("Supplier not found with id: " + id));
    }

    private SupplierEvent buildEvent(String eventType, Supplier supplier) {
        return SupplierEvent.builder()
                .eventType(eventType)
                .supplierId(supplier.getId())
                .supplierName(supplier.getName())
                .supplierEmail(supplier.getEmail())
                .supplierPhone(supplier.getPhone())
                .supplierAddress(supplier.getAddress())
                .contactPerson(supplier.getContactPerson())
                .timestamp(LocalDateTime.now())
                .build();
    }

    private SupplierDto.Response toResponse(Supplier supplier) {
        return SupplierDto.Response.builder()
                .id(supplier.getId())
                .name(supplier.getName())
                .email(supplier.getEmail())
                .phone(supplier.getPhone())
                .address(supplier.getAddress())
                .contactPerson(supplier.getContactPerson())
                .createdAt(supplier.getCreatedAt())
                .updatedAt(supplier.getUpdatedAt())
                .build();
    }
}
