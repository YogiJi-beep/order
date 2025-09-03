package com.codedecode.order.repo;

//import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import com.codedecode.order.entity.*;
@Repository
public interface OrderRepo extends  MongoRepository<Order, Integer> {




}
