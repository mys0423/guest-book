package com.mys.guest_book.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mys.guest_book.entitiy.GuestBook;

public interface GuestBookRepository extends JpaRepository<GuestBook, Integer>{

}
