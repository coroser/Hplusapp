package com.test.hplus.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.test.hplus.beans.User;

@Repository
public interface RegisterRepository extends CrudRepository<User,Integer> {
    
}
