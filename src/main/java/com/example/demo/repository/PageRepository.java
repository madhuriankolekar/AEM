package com.example.demo.repository;



import org.springframework.stereotype.Repository;

import com.example.demo.entity.Page;

import java.util.*;

@Repository
public class PageRepository {
    private Map<String, Page> pages = new HashMap<>();

    public void save(Page page) {
        pages.put(page.getPath(), page);
    }

    public Page findByPath(String path) {
        return pages.get(path);
    }

    public Collection<Page> findAll() {
        return pages.values();
    }
}
