package vn.edu.stu.shopquanao.DTO;

import lombok.Data;

import java.util.List;

@Data
public class ProductDetailDTO {
    private int productId;
    private String productName;
    private String description;
    private String imageUrl;
    private List<ProductVariantDTO> variants;
}
