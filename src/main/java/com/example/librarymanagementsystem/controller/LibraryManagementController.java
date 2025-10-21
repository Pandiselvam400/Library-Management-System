package com.example.librarymanagementsystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.librarymanagementsystem.entity.BookDetails;
import com.example.librarymanagementsystem.service.LibraryManagementService;

@RestController
public class LibraryManagementController {

    @Autowired
    private LibraryManagementService libraryManagementService;

    @PostMapping("/addAllBook")
    public String addBookList(@RequestBody List<BookDetails> bookDetailsList) {
        return libraryManagementService.addBookList(bookDetailsList);
    }

    @PostMapping("/deleteBook")
    public String deleteBytitle(@RequestBody BookDetails bookDetails) {
        libraryManagementService.deleteBytitle(bookDetails);
        return "Book removed successfully";
    }

    @PostMapping("/updateBookStatus")
    public String updateBookStatus(@RequestBody BookDetails bookDetails) {
        libraryManagementService.updateBookStatus(bookDetails);
        return "Book updated successfully";
    }

    @PostMapping("/getBook")
    public BookDetails findByTitle(@RequestBody BookDetails bookDetails) {
        return libraryManagementService.findByTitle(bookDetails);
    }

}
