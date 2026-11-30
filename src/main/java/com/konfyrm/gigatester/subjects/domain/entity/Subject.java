package com.konfyrm.gigatester.subjects.domain.entity;

import com.konfyrm.gigatester.articles.domain.entity.Article;
import com.konfyrm.gigatester.coding.domain.entity.CodingTask;
import com.konfyrm.gigatester.comments.domain.entity.Comment;
import com.konfyrm.gigatester.crosswords.domain.entity.Crossword;
import com.konfyrm.gigatester.graphs.domain.entity.Graph;
import com.konfyrm.gigatester.tests.domain.entity.Test;
import com.konfyrm.gigatester.users.domain.entity.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;

import java.util.List;
import java.util.UUID;

@Entity
@Getter
@Setter
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "subjects")
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String name;

    @Lob
    @JdbcTypeCode(org.hibernate.type.SqlTypes.LONGVARCHAR)
    @Column(columnDefinition = "text")
    private String description;

    /** JSON of the subject page's custom sections and folders; null means the default per-type sections. */
    @Lob
    @JdbcTypeCode(org.hibernate.type.SqlTypes.LONGVARCHAR)
    @Column(columnDefinition = "text")
    private String layout;

    @Column(columnDefinition = "float8 default 0")
    private double difficulty;

    @ManyToMany
    private List<Test> tests;

    @ManyToMany
    private List<Crossword> crosswords;

    @ManyToMany
    @JoinTable(name = "subjects_graphs",
        joinColumns = @JoinColumn(name = "subject_id"),
        inverseJoinColumns = @JoinColumn(name = "graph_id"))
    @Builder.Default
    private List<Graph> graphs = new java.util.ArrayList<>();

    @ManyToMany
    @JoinTable(name = "subjects_coding_tasks",
        joinColumns = @JoinColumn(name = "subject_id"),
        inverseJoinColumns = @JoinColumn(name = "coding_task_id"))
    @Builder.Default
    private List<CodingTask> codingTasks = new java.util.ArrayList<>();

    @ManyToMany
    @JoinTable(name = "subjects_articles",
        joinColumns = @JoinColumn(name = "subject_id"),
        inverseJoinColumns = @JoinColumn(name = "article_id"))
    @Builder.Default
    private List<Article> articles = new java.util.ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Comment> comments;

    @ManyToMany
    @JoinTable(name = "subject_authors",
        joinColumns = @JoinColumn(name = "subject_id"),
        inverseJoinColumns = @JoinColumn(name = "user_id"))
    @Builder.Default
    private List<User> authors = new java.util.ArrayList<>();

}