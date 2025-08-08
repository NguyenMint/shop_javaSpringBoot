package vn.edu.stu.shopquanao.DTO;

import lombok.Data;

@Data
public class ProductCreateDTO {
    private String productName;
    private String description;
    private String imageUrl;
    private int categoryId;
}
