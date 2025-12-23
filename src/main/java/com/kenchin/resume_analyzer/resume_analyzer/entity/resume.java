package com.kenchin.resume_analyzer.resume_analyzer.entity;

import java.util.UUID;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class resume {

    @Id
    @GeneratedValue  // UUID works fine without columnDefinition
    private UUID id;  // Remove columnDefinition entirely - Hibernate handles UUID properly

    @Column(name = "filename")
    private String filename;

    @Column(name = "filetype")
    private String filetype;

    @Lob
    @Column(name = "data")
    private byte[] data;

    @Lob
    @Column(name = "content")  // Add explicit column name
    private String content;
}
