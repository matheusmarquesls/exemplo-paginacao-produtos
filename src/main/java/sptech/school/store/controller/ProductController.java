package sptech.school.store.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import sptech.school.store.dto.PagedResponseDTO;
import sptech.school.store.dto.ProductDTO;
import sptech.school.store.entity.Product;
import sptech.school.store.service.ProductService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping
    public PagedResponseDTO<ProductDTO> getProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "asc") String sort
    ){
        Page<Product> productPage = productService.getPaginatedProducts(page, size, sort);
        List<ProductDTO> productDTOs = productPage.getContent().stream()
                .map(product -> new ProductDTO(
                        product.getId(),
                        product.getNome(),
                        product.getPreco()))
             .collect(Collectors.toList());

        return new PagedResponseDTO<>(
                  productDTOs,
                  productPage.getNumber(),
                  productPage.getSize(),
                  productPage.getTotalElements()
                );

        //return productService.getPaginatedProducts(page, size, sort);
    }
}
