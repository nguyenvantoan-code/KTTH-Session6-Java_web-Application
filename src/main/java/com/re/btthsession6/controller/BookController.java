package com.re.btthsession6.controller;

import com.re.btthsession6.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.ArrayList;
import java.util.List;
@Controller
public class BookController {

    private List<Book> getBooks() {
        List<Book> books = new ArrayList<>();
        books.add(new Book(1L, "Lập trình Java", "Nguyễn Văn A", "Công nghệ", 250000, "Sách học Java cơ bản"));
        books.add(new Book(2L, "Spring MVC Thực chiến", "Trần Văn B", "Công nghệ", 350000, "Sách học Spring MVC"));
        books.add(new Book(3L, "Clean Code", "Robert C. Martin", "Kỹ năng", 450000, "Viết code sạch và dễ bảo trì"));
        return books;
    }
    @GetMapping("/books")
    public String showBookList(Model model) {
        model.addAttribute("books", getBooks());
        return "book/list";
    }
    @GetMapping("/books/{id}")
    public String showBookDetail(@PathVariable("id") Long id, Model model) {
        Book selectedBook = null;
        for (Book book : getBooks()) {
            if (book.getId().equals(id)) {
                selectedBook = book;
                break;
            }
        }
        model.addAttribute("book", selectedBook);
        return "book/detail";
    }
}