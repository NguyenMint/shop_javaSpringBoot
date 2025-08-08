package vn.edu.stu.shopquanao.DTO;

import lombok.Data;

@Data
public class ProductVariantCreateDTO {
    private int sizeId;
    private int colorId;
    private double price;
    private Double discountPrice;
    private int stockQuantity;
}
