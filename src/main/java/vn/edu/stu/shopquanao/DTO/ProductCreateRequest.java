package vn.edu.stu.shopquanao.DTO;

import lombok.Data;

import java.util.List;

@Data
public class ProductCreateRequest {
    private String productName;
    private String description;
    private String imageUrl;
    private int categoryId;
    private List<ProductVariantCreateDTO> variants;
}
