package com.j15.heu_db_design.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.*; // 已修正
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "document_types")
@ToString(exclude = {"qualityDocuments"})
public class DocumentType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "type_id")
    private Integer typeId;

    @Column(name = "type_name", nullable = false, unique = true)
    private String typeName;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @OneToMany(mappedBy = "documentType", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<QualityDocument> qualityDocuments;
}