package com.minimarket.hateoas;

import com.minimarket.controller.ProductoController;
import com.minimarket.entity.Producto;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

//clase encargada para ensamblar recursos HATEOAS para productos.
@Component
public class ProductoModelAssembler implements RepresentationModelAssembler<Producto, EntityModel<Producto>> {
    @Override
    public EntityModel<Producto> toModel(Producto producto) {
        EntityModel<Producto> model = EntityModel.of(producto,
                linkTo(methodOn(ProductoController.class).listarProductos()).withRel("productos"));

        return model;
    }


    // Convierte una lista en un recurso de colección con enlaces
    public CollectionModel<EntityModel<Producto>> toCollectionModel(List<Producto> productos) {

        List<EntityModel<Producto>> items = productos.stream()
                .map(this::toModel)
                .collect(Collectors.toList());

        return CollectionModel.of(items,
                linkTo(methodOn(ProductoController.class)
                        .listarProductos())
                        .withRel("productos")
        );
    }
}
