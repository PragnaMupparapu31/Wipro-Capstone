package com.shop.product;
import java.util.*;import jakarta.validation.Valid;import jakarta.validation.constraints.*;import org.springframework.http.HttpStatus;import org.springframework.web.bind.annotation.*;import org.springframework.web.server.ResponseStatusException;
@RestController @RequestMapping("/api/products") public class ProductController{
 private final ProductRepository repo;private final ProductReviewRepository reviews;public ProductController(ProductRepository r,ProductReviewRepository reviews){repo=r;this.reviews=reviews;}
 @GetMapping public List<Product> list(@RequestParam(required=false)String search,@RequestParam(required=false)String category){return repo.findByActiveTrue().stream().filter(p->search==null||p.name.toLowerCase().contains(search.toLowerCase())||(p.description!=null&&p.description.toLowerCase().contains(search.toLowerCase()))).filter(p->category==null||p.category.equalsIgnoreCase(category)).toList();}
 @GetMapping("/{id}")public Product one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found"));}
 @PostMapping public Product create(@Valid @RequestBody Product p){p.id=null;return repo.save(p);}
 @PutMapping("/{id}")public Product update(@PathVariable Long id,@Valid @RequestBody Product p){if(!repo.existsById(id))throw new ResponseStatusException(HttpStatus.NOT_FOUND);p.id=id;return repo.save(p);}
 @DeleteMapping("/{id}")@ResponseStatus(HttpStatus.NO_CONTENT)public void delete(@PathVariable Long id){Product p=one(id);p.active=false;repo.save(p);}
 @GetMapping("/categories")public List<String> categories(){return repo.findByActiveTrue().stream().map(p->p.category).distinct().sorted().toList();}
 @PostMapping("/{id}/reviews")public Map<String,Object> review(@PathVariable Long id,@Valid @RequestBody ReviewRequest r,@RequestHeader(value="X-Authenticated-User",required=false)String email){Product p=one(id);if(r.rating()<1||r.rating()>5)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Rating must be from 1 to 5");double avg=((p.rating*p.reviewCount)+r.rating())/(p.reviewCount+1);p.rating=Math.round(avg*10.0)/10.0;p.reviewCount++;repo.save(p);reviews.save(new ProductReview(id,email==null?"unknown":email,r.rating(),r.comment()));return Map.of("productId",id,"rating",p.rating,"reviewCount",p.reviewCount,"message","Thank you for your review");}
 @GetMapping("/{id}/reviews")public List<ProductReview> reviews(@PathVariable Long id){one(id);return reviews.findByProductIdOrderByCreatedAtDesc(id);}
 public record ReviewRequest(@Min(1) @Max(5)int rating,@NotBlank @Size(max=500)String comment){}
}
