package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Page;
import com.example.demo.repository.PageRepository;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class PageService {
	private final PageRepository repository;

    public PageService(PageRepository repository) {
        this.repository = repository;
    }

    public void createPage(Page page) {
        repository.save(page);
    }

    public Page getPage(String path) {
        return repository.findByPath(path);
    }

    public List<Page> searchByTag(String tag) {
        List<Page> results = new ArrayList<Page>();
        for (Page page : repository.findAll()) {
            results.addAll(page.searchByTag(tag));
        }
        return results;
    }

    public List<Page> getRecentlyModified(int days) {
        List<Page> results = new ArrayList<>();
        for (Page page : repository.findAll()) {
            results.addAll(page.getRecentlyModified(days));
        }
        return results;
    }
}