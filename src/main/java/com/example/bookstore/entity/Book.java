package com.example.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "BOOKS")
public class Book {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "book_seq_gen")
	@SequenceGenerator(name = "book_seq_gen", sequenceName = "BOOK_SEQ", allocationSize = 1)
	private Long id;
	
	private String title;
	private String author;
	private Double price;
	private Integer stock;
}
