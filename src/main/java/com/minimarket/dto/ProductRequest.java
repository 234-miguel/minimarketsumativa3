package com.minimarket.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Datos de entrada para registrar o actualizar un producto")
public class ProductRequest {

    @NotBlank
    @Schema(description = "Nombre del producto", example = "Teclado Numérico")
    private String nombre;

    @NotBlank
    @Schema(description = "Categoria del producto", example = "perifericos")
    private String categoria;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false)
    @Schema(description = "Precio del producto", example = "1500.50")
    private Double precio;

    @NotNull
    @Min(0)
    private Integer stock;

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPrecio() {
        return precio;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}