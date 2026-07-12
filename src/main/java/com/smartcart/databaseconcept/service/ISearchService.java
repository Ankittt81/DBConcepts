package com.smartcart.databaseconcept.service;

import com.smartcart.databaseconcept.JpaQueries.models.Product;
import com.smartcart.databaseconcept.dtos.SortParam;
import org.springframework.data.domain.Page;


import java.util.List;

public interface ISearchService {
    Page<Product> search(String query, Integer pageNumber, Integer pageSize, List<SortParam> sortParams);
}
