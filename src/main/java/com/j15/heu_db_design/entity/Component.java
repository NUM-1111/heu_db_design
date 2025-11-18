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
@Table(name = "components")
@ToString(exclude = {"project", "qualityDocuments"})
public class Component {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "component_id")
    private Integer componentId;

    @Column(name = "component_name", nullable = false)
    private String componentName;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @OneToMany(mappedBy = "component", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<QualityDocument> qualityDocuments;
}