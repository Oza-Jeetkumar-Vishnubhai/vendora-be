package com.vendora.vendora.product;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "category")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name; // e.g. "Masala & Spices"

    @Column(unique = true)
    private String slug; // e.g. "masala-spices", used in URLs/filters

    // Self-referencing relation so sub-categories work
    // e.g. "Spice Blends" under "Masala & Spices"
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private Category parent;

    @Builder.Default
    @Column(nullable = false)
    private Boolean active = true;
}
