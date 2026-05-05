package com.example.suppliermanagementservice.controller;

import com.example.suppliermanagementservice.model.dto.supplier.SupplierDto;
import com.example.suppliermanagementservice.service.SupplierService;

import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/suppliers")
@RequiredArgsConstructor
@Tag(name = "Supplier Management", description = "CRUD operations for suppliers with Kafka event publishing")
@SecurityRequirement(name = "bearerAuth")
public class SupplierController {

    private final SupplierService supplierService;

    @GetMapping
    @Operation(summary = "Get all suppliers")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Suppliers retrieved successfully")
    })
    public ResponseEntity<List<SupplierDto.Response>> getAllSuppliers() {
        return ResponseEntity.ok(supplierService.getAllSuppliers());
    }

    @PostMapping("/add")
    @Operation(summary = "Add a new supplier")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Supplier created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request body")
    })
    public ResponseEntity<SupplierDto.Response> addSupplier(@Valid @RequestBody SupplierDto.Request request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(supplierService.addSupplier(request));
    }

    @PutMapping("/update/{id}")
    @Operation(summary = "Update an existing supplier")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Supplier updated successfully"),
            @ApiResponse(responseCode = "404", description = "Supplier not found")
    })
    public ResponseEntity<SupplierDto.Response> updateSupplier(
            @PathVariable Long id,
            @Valid @RequestBody SupplierDto.Request request) {
        return ResponseEntity.ok(supplierService.updateSupplier(id, request));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a supplier by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Supplier retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Supplier not found")
    })
    public ResponseEntity<SupplierDto.Response> getSupplier(@PathVariable Long id) {
        return ResponseEntity.ok(supplierService.getSupplier(id));
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "Delete a supplier by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Supplier deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Supplier not found")
    })
    public ResponseEntity<String> deleteSupplier(@PathVariable Long id) {
        supplierService.deleteSupplier(id);
        return ResponseEntity.ok("Supplier with id " + id + " has been deleted successfully.");
    }
}
