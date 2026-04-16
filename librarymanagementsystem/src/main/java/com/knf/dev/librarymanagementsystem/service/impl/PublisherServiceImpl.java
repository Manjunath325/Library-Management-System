package com.knf.dev.librarymanagementsystem.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.knf.dev.librarymanagementsystem.entity.Book;
import com.knf.dev.librarymanagementsystem.entity.Publisher;
import com.knf.dev.librarymanagementsystem.repository.BookRepository;
import com.knf.dev.librarymanagementsystem.repository.PublisherRepository;
import com.knf.dev.librarymanagementsystem.service.PublisherService;

@Service
public class PublisherServiceImpl implements PublisherService {

    private final PublisherRepository publisherRepository;
    private final BookRepository bookRepository;

    public PublisherServiceImpl(PublisherRepository publisherRepository,
                                BookRepository bookRepository) {
        this.publisherRepository = publisherRepository;
        this.bookRepository = bookRepository;
    }

    @Override
    public List<Publisher> findAllPublishers() {
        return publisherRepository.findAll();
    }

    @Override
    public Publisher findPublisherById(Long id) {
        return publisherRepository.findById(id).orElse(null);
    }

    @Override
    public void createPublisher(Publisher publisher) {
        publisherRepository.save(publisher);
    }

    @Override
    public void updatePublisher(Publisher publisher) {
        publisherRepository.save(publisher);
    }

 
    @Override
    public void deletePublisher(Long id) {

        Publisher publisher = publisherRepository.findById(id).orElse(null);

        if (publisher != null) {

            // Copy books to avoid concurrent modification
            List<Book> books = new ArrayList<>(publisher.getBooks());

            for (Book book : books) {
                book.getPublishers().remove(publisher);
                bookRepository.save(book);
            }

            publisher.getBooks().clear();

            publisherRepository.delete(publisher);
        }
    }

	@Override
	public void deletePublisherById(Long id) {
		// TODO Auto-generated method stub
		
	}
}