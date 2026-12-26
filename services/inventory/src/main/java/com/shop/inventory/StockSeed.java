package com.shop.inventory;
import org.springframework.boot.ApplicationRunner;import org.springframework.context.annotation.*;
@Configuration public class StockSeed{@Bean ApplicationRunner seedStock(StockRepository repo){return args->{for(long id=1;id<=24;id++)if(!repo.existsByProductId(id))repo.save(new StockItem(id,100));};}}
