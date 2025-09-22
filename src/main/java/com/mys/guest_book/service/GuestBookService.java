package com.mys.guest_book.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.mys.guest_book.entitiy.GuestBook;
import com.mys.guest_book.repository.GuestBookRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GuestBookService {
	private final GuestBookRepository guestBookRepository;
	
	public List<GuestBook> listPosts() throws DataAccessException {
		List<GuestBook> booklist = guestBookRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
		return booklist;
	}
	
	public void addPost(GuestBook book) throws DataAccessException {
		guestBookRepository.save(book);
	}
}
