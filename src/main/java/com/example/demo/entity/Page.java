package com.example.demo.entity;



import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Page {
	private String title;
    private String path;
    private List<String> tags;
    private Date lastModified;
    private List<Page> children;

    public Page() {
        this.children = new ArrayList<>();
        this.tags = new ArrayList<>();
        this.lastModified = new Date();
    }

    public Page(String title, String path, List<String> tags, Date lastModified) {
        this.title = title;
        this.path = path;
        this.tags = tags != null ? tags : new ArrayList<>();
        this.lastModified = lastModified != null ? lastModified : new Date();
        this.children = new ArrayList<>();
    }

    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }

    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }

    public Date getLastModified() { return lastModified; }
    public void setLastModified(Date lastModified) { this.lastModified = lastModified; }

    public List<Page> getChildren() { return children; }
    public void setChildren(List<Page> children) { this.children = children; }

    
    public void addChild(Page child) {
        children.add(child);
    }

    
    public List<Page> searchByTag(String tag) {
        List<Page> results = new ArrayList<>();
        if (tags.contains(tag)) {
            results.add(this);
        }
        for (Page child : children) {
            results.addAll(child.searchByTag(tag));
        }
        return results;
    }


    public List<Page> getRecentlyModified(int days) {
        List<Page> results = new ArrayList<>();

        long currentTime = System.currentTimeMillis();
        long diffMillis = days * 24L * 60L * 60L * 1000L;

        if (lastModified != null && (currentTime - lastModified.getTime() <= diffMillis)) {
            results.add(this);
        }

        for (Page child : children) {
            results.addAll(child.getRecentlyModified(days));
        }
        return results;
    }
}