package com.knf.dev.librarymanagementsystem.controller.rest;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.knf.dev.librarymanagementsystem.entity.Publisher;
import com.knf.dev.librarymanagementsystem.service.PublisherService;

@RestController
@RequestMapping("/api/publishers")
public class PublisherRestController {

    private final PublisherService publisherService;

    public PublisherRestController(PublisherService publisherService) {
        this.publisherService = publisherService;
    }

    @GetMapping
    public List<Publisher> getAllPublishers() {
        return publisherService.findAllPublishers();
    }

    @GetMapping("/{id}")
    public Publisher getPublisherById(@PathVariable Long id) {
        return publisherService.findPublisherById(id);
    }

    @PostMapping
    public void createPublisher(@RequestBody Publisher publisher) {
        publisherService.createPublisher(publisher);
    }

    @PutMapping("/{id}")
    public void updatePublisher(@PathVariable Long id, @RequestBody Publisher publisher) {
        publisher.setId(id);
        publisherService.updatePublisher(publisher);
    }

    @DeleteMapping("/{id}")
    public void deletePublisher(@PathVariable Long id) {
        publisherService.deletePublisher(id);
    }
}
