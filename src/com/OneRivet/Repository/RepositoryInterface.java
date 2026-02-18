package com.OneRivet.Repository;

import java.util.*;

import com.OneRivet.Model.Entity.User;

public interface RepositoryInterface <T,String>{
	 List<T> findAll();

	    Optional<T> findById(String id);

	    T save(T entity);

	    boolean delete(String id);
	   
}
