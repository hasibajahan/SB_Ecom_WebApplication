package com.ecommerce.project.tools;

import com.ecommerce.project.payload.ProductDTO;
import com.ecommerce.project.service.ProductService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProductTools {
    private final ProductService productService;

    public ProductTools(ProductService productService){
        this.productService=productService;
    }
    @Tool(description = "Search available, in-stock store products filtered by optional maximum price and optional category name. ")
    public List<ProductDTO> searchProducts(@ToolParam(required = false,description = "Maximum budget/price in rupees, Null if no budget is specified.")Double maxPrice,
                                           @ToolParam(required = false,description = "Product category name, Null if no specific category is requested.")String categoryName){
            System.out.println("Tool called with maxPrice="+maxPrice+"category name="+categoryName);
            return productService.getProductsForAI(maxPrice,categoryName);
    }
}
