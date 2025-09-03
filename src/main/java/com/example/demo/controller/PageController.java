package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Page;
import com.example.demo.service.PageService;

import java.util.List;

@RestController
@RequestMapping("/pages")
public class PageController {
	private final PageService service;

    public PageController(PageService service) {
        this.service = service;
    }

    @PostMapping
    public String createPage(@RequestBody Page page) {
        service.createPage(page);
        return "Page created successfully!";
    }

    @GetMapping("/{path}")
    public Page getPage(@PathVariable String path) {
        return service.getPage("/" + path);
    }

    @GetMapping("/search")
    public List<Page> searchByTag(@RequestParam String tag) {
        return service.searchByTag(tag);
    }

    @GetMapping("/recent")
    public List<Page> getRecent(@RequestParam int days) {
        return service.getRecentlyModified(days);
    }
}
