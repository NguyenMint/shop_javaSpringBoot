package vn.edu.stu.shopquanao.DTO;

import lombok.Data;

@Data
public class ProductVariantDTO {
    private int variantId;
    private String colorName;
    private String sizeName; // Thêm sizeName
    private double price;
    private Double discountPrice;

}
