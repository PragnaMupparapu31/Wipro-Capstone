package com.shop.inventory;
import jakarta.persistence.*;import jakarta.validation.constraints.Min;import jakarta.validation.constraints.NotNull;
@Entity @Table(name="stock_items") public class StockItem{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)public Long id;
 @Column(nullable=false,unique=true)@NotNull public Long productId;
 @Column(nullable=false)@Min(0)public int availableQuantity;
 @Column(nullable=false)@Min(0)public int reservedQuantity;
 @Version public long version;
 protected StockItem(){}public StockItem(Long productId,int available){this.productId=productId;availableQuantity=available;}
}
