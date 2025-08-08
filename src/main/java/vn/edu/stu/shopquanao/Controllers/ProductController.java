package vn.edu.stu.shopquanao.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import vn.edu.stu.shopquanao.DTO.*;
import vn.edu.stu.shopquanao.Models.*;
import vn.edu.stu.shopquanao.Repository.*;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class ProductController {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final SizeRepository sizeRepository;
    private final ColorRepository colorRepository;
    private final ProductVariantRepository productVariantRepository;
    private final OrderRepository orderRepository;
    private final OrderDetailRepository orderDetailRepository;
    private final CartRepository cartRepository;

    @Autowired

    public ProductController(ProductRepository productRepository, CategoryRepository categoryRepository, SizeRepository sizeRepository, ColorRepository colorRepository, ProductVariantRepository productVariantRepository, OrderRepository orderRepository, OrderDetailRepository orderDetailRepository, CartRepository cartRepository, UserRepository userRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.sizeRepository = sizeRepository;
        this.colorRepository = colorRepository;
        this.productVariantRepository = productVariantRepository;
        this.orderRepository = orderRepository;
        this.orderDetailRepository = orderDetailRepository;
        this.cartRepository = cartRepository;
    }
    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productRepository.findAll();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<Optional<Product>> getProductById(@PathVariable("id") int id) {
        Optional<Product> products = productRepository.findById(id);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/categories")
    public ResponseEntity<List<Category>> getAllCategories() {
        List<Category> categories = categoryRepository.findAll();
        return ResponseEntity.ok(categories);
    }
    @GetMapping("/categories/{id}")
    public ResponseEntity<Optional<Category>> getCategoriesById(@PathVariable("id") int id) {
        Optional<Category> categories = categoryRepository.findById(id);
        return ResponseEntity.ok(categories);
    }
    @PostMapping("/categories")
    public ResponseEntity<Category> createCategory(@Validated @RequestBody Category category) {
        System.out.println(category);
        try {
            Category savedCategory = categoryRepository.save(category);
            return ResponseEntity.ok(savedCategory);
        } catch (Exception e) {
            return ResponseEntity.status(400).body(null);
        }
    }

    @GetMapping("/sizes")
    public ResponseEntity<List<Size>> getAllSizes() {
        List<Size> sizes = sizeRepository.findAll();
        return ResponseEntity.ok(sizes);
    }

    @GetMapping("/colors")
    public ResponseEntity<List<Color>> getAllColors() {
        List<Color> colors = colorRepository.findAll();
        return ResponseEntity.ok(colors);
    }

    @PostMapping(value = "/products", consumes = {"multipart/form-data"})
    public ResponseEntity<Product> createProduct(
            @RequestPart("product") ProductCreateRequest productCreateRequest,
            @RequestPart(value = "image", required = false) MultipartFile imageFile) {
        try {
            Product product = new Product();
            product.setProductName(productCreateRequest.getProductName());
            product.setDescription(productCreateRequest.getDescription());
            String replacedText = productCreateRequest.getProductName().replace(' ', '-');
            if (imageFile != null && !imageFile.isEmpty()) {
                String fileName = System.currentTimeMillis() + "_" + replacedText + ".png";
                Path uploadPath = Paths.get("uploads").toAbsolutePath();
                Files.createDirectories(uploadPath);

                Path filePath = uploadPath.resolve(fileName);
                Files.write(filePath, imageFile.getBytes());

                product.setImageUrl(fileName);
            } else {
                return ResponseEntity.status(400).body(null);
            }

            Optional<Category> categoryOptional = categoryRepository.findById(productCreateRequest.getCategoryId());
            if (categoryOptional.isEmpty()) {
                return ResponseEntity.status(400).body(null);
            }
            product.setCategory(categoryOptional.get());

            Product savedProduct = productRepository.save(product);

            List<ProductVariant> variants = new ArrayList<>();
            if (productCreateRequest.getVariants() != null) {
                for (ProductVariantCreateDTO variantDTO : productCreateRequest.getVariants()) {
                    Optional<Size> sizeOptional = sizeRepository.findById(variantDTO.getSizeId());
                    Optional<Color> colorOptional = colorRepository.findById(variantDTO.getColorId());
                    if (sizeOptional.isEmpty() || colorOptional.isEmpty()) {
                        return ResponseEntity.status(400).body(null);
                    }

                    ProductVariant variant = new ProductVariant();
                    variant.setProduct(savedProduct);
                    variant.setSize(sizeOptional.get());
                    variant.setColor(colorOptional.get());
                    variant.setPrice(variantDTO.getPrice());
                    variant.setDiscountPrice(variantDTO.getDiscountPrice());
                    variant.setStockQuantity(variantDTO.getStockQuantity());
                    productVariantRepository.save(variant);
                }
            }

            savedProduct.setVariants(variants);
            productRepository.save(savedProduct);

            return ResponseEntity.ok(savedProduct);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(400).body(null);
        }
    }


    @DeleteMapping("/products/{id}")
    public ResponseEntity<Optional<ProductVariant>> deleteProduct(@PathVariable("id") int id) {
        Optional<Product> productOptional = productRepository.findById(id);
        if (productOptional.isEmpty()) {
            return ResponseEntity.status(404).build();
        }

        Product product = productOptional.get();

        List<ProductVariant> variants = product.getVariants();
        if (variants != null && !variants.isEmpty()) {
            productVariantRepository.deleteAll(variants);
        }

        if (product.getImageUrl() != null && !product.getImageUrl().isEmpty()) {
            String imagePath = "uploads" + File.separator + product.getImageUrl().substring("/uploads/".length());
            File imageFile = new File(imagePath);
            if (imageFile.exists()) {
                try {
                    Files.delete(Paths.get(imagePath));
                } catch (Exception e) {
                    System.err.println("Failed to delete image file: " + imagePath + " - " + e.getMessage());
                }
            }
        }
        productRepository.deleteById(id);

        return ResponseEntity.ok().build();
    }

    @PostMapping("/products/batch-delete")
    public ResponseEntity<Void> batchDeleteProducts(@RequestBody Map<String, List<Integer>> request) {
        List<Integer> ids = request.get("ids");
        if (ids != null && !ids.isEmpty()) {
            for (Integer id : ids) {
                Optional<Product> productOptional = productRepository.findById(id);
                Product product = productOptional.get();
                List<ProductVariant> variants = product.getVariants();
                if (variants != null && !variants.isEmpty()) {
                    productVariantRepository.deleteAll(variants);
                }
            productRepository.deleteById(id);
            }
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.status(400).build();
    }

    @PutMapping(value = "/products/{id}", consumes = {"multipart/form-data"})
    public ResponseEntity<Product> updateProduct(
            @PathVariable("id") int id,
            @RequestPart("product") ProductCreateRequest updatedRequest,
            @RequestPart(value = "image", required = false) MultipartFile imageFile
    ) {
        System.out.println(id);
        Optional<Product> productOptional = productRepository.findById(id);
        if (productOptional.isEmpty()) {
            return ResponseEntity.status(404).build();
        }

        Product product = productOptional.get();

        try {
            // Update basic fields
            product.setProductName(updatedRequest.getProductName());
            product.setDescription(updatedRequest.getDescription());

            // Update category
            Optional<Category> categoryOptional = categoryRepository.findById(updatedRequest.getCategoryId());
            if (categoryOptional.isEmpty()) {
                return ResponseEntity.status(400).body(null);
            }
            product.setCategory(categoryOptional.get());

            // Update image if provided
            if (imageFile != null && !imageFile.isEmpty()) {
                // Delete old image
                if (product.getImageUrl() != null && !product.getImageUrl().isEmpty()) {
                    String oldImagePath = "uploads" + File.separator + product.getImageUrl();
                    File oldImageFile = new File(oldImagePath);
                    if (oldImageFile.exists()) {
                        Files.deleteIfExists(oldImageFile.toPath());
                    }
                }

                String fileName = System.currentTimeMillis() + "_" + imageFile.getOriginalFilename();
                Path uploadPath = Paths.get("uploads").toAbsolutePath();
                Files.createDirectories(uploadPath);
                Path filePath = uploadPath.resolve(fileName);
                Files.write(filePath, imageFile.getBytes());
                product.setImageUrl(fileName);
            }

            List<ProductVariant> existingVariants = productVariantRepository.findByProduct(product);
            List<ProductVariant> updatedVariants = new ArrayList<>();

            // Process input variants
            for (ProductVariantCreateDTO variantDTO : updatedRequest.getVariants()) {
                Optional<Size> sizeOptional = sizeRepository.findById(variantDTO.getSizeId());
                Optional<Color> colorOptional = colorRepository.findById(variantDTO.getColorId());
                if (sizeOptional.isEmpty() || colorOptional.isEmpty()) {
                    return ResponseEntity.status(400).body(null);
                }

                // Check if variant exists (match by size and color)
                Optional<ProductVariant> matchingVariant = existingVariants.stream()
                        .filter(v -> v.getSize().getSizeId() == (variantDTO.getSizeId()) &&
                                v.getColor().getColorId() == (variantDTO.getColorId()))
                        .findFirst();

                ProductVariant variant;
                if (matchingVariant.isPresent()) {
                    // Update existing variant
                    variant = matchingVariant.get();
                    variant.setPrice(variantDTO.getPrice());
                    variant.setDiscountPrice(variantDTO.getDiscountPrice());
                    variant.setStockQuantity(variantDTO.getStockQuantity());
                } else {
                    // Create new variant
                    variant = new ProductVariant();
                    variant.setProduct(product);
                    variant.setSize(sizeOptional.get());
                    variant.setColor(colorOptional.get());
                    variant.setPrice(variantDTO.getPrice());
                    variant.setDiscountPrice(variantDTO.getDiscountPrice());
                    variant.setStockQuantity(variantDTO.getStockQuantity());
                }

                updatedVariants.add(variant);
            }

            // Mark unused variants as out of stock (stockQuantity = 0)
            List<ProductVariant> unusedVariants = existingVariants.stream()
                    .filter(v -> !updatedVariants.contains(v))
                    .collect(Collectors.toList());
            for (ProductVariant variant : unusedVariants) {
                variant.setStockQuantity(0); // Indicate variant is no longer available
                productVariantRepository.save(variant);

                // Update giohang: mark cart items as invalid
                List<Cart> cartItems = cartRepository.findByVariant(variant);
                for (Cart cartItem : cartItems) {
                    cartRepository.save(cartItem);
                }
                // chitietdonhang remains unchanged
            }

            // Save updated/new variants
            productVariantRepository.saveAll(updatedVariants);
            product.setVariants(updatedVariants);

            Product savedProduct = productRepository.save(product);
            return ResponseEntity.ok(savedProduct);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).build();
        }
    }


    @DeleteMapping("/categories/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable("id") int id) {
        if (categoryRepository.existsById(id)) {
            categoryRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.status(404).build();
    }
    @PutMapping("/categories/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable("id") Integer id, @RequestBody Category updatedCategory) {
        Optional<Category> optionalCategory = categoryRepository.findById(id);
        if (!optionalCategory.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        Category existingCategory = optionalCategory.get();
        existingCategory.setCategoryName(updatedCategory.getCategoryName());

        categoryRepository.save(existingCategory);
        return ResponseEntity.ok(existingCategory);
    }

    @GetMapping("/donhang")
    public ResponseEntity<List<Order>> getOders() {
        List<Order> cartItems = orderRepository.findAll();
        return ResponseEntity.ok(cartItems);
    }
    @GetMapping("/chitietdonhang/{id}")
    public ResponseEntity<List<OrderDetail>> getOderDetails(@PathVariable("id") Integer id) {
        List<OrderDetail> orderDetails = orderDetailRepository.findByOrderOrderId(id);
       return ResponseEntity.ok(orderDetails);
    }
    @PutMapping("/orders/{id}/status")
    public ResponseEntity<?> updateOrderStatus(@PathVariable("id") Integer id, @RequestBody Order order) {
        Optional<Order> optionalOrder = orderRepository.findById(id);
        if (optionalOrder.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Order existingOrder = optionalOrder.get();
        existingOrder.setStatus(order.getStatus());
        orderRepository.save(existingOrder);
        return ResponseEntity.ok(existingOrder);
    }

}
