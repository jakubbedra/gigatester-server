package com.konfyrm.gigatester.subjects.domain.converter;

import com.konfyrm.gigatester.comments.service.CommentService;
import com.konfyrm.gigatester.crosswords.domain.entity.Crossword;
import com.konfyrm.gigatester.crosswords.repository.CrosswordRepository;
import com.konfyrm.gigatester.articles.domain.entity.Article;
import com.konfyrm.gigatester.articles.repository.ArticleRepository;
import com.konfyrm.gigatester.coding.domain.entity.CodingTask;
import com.konfyrm.gigatester.coding.repository.CodingTaskRepository;
import com.konfyrm.gigatester.graphs.domain.entity.Graph;
import com.konfyrm.gigatester.graphs.repository.GraphRepository;
import com.konfyrm.gigatester.subjects.domain.dto.request.SubjectRequest;
import com.konfyrm.gigatester.subjects.domain.dto.response.SubjectResponse;
import com.konfyrm.gigatester.subjects.domain.dto.response.SubjectsResponse;
import com.konfyrm.gigatester.subjects.domain.entity.Subject;
import com.konfyrm.gigatester.tests.domain.entity.Test;
import com.konfyrm.gigatester.tests.repository.TestRepository;
import com.konfyrm.gigatester.users.domain.dto.response.UserResponse;
import com.konfyrm.gigatester.users.domain.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class SubjectConverter {

    private final TestRepository testRepository;
    private final CrosswordRepository crosswordRepository;
    private final GraphRepository graphRepository;
    private final CodingTaskRepository codingTaskRepository;
    private final ArticleRepository articleRepository;
    private final CommentService commentService;

    @Autowired
    public SubjectConverter(TestRepository testRepository, CrosswordRepository crosswordRepository,
                            GraphRepository graphRepository, CodingTaskRepository codingTaskRepository,
                            ArticleRepository articleRepository, CommentService commentService) {
        this.articleRepository = articleRepository;
        this.codingTaskRepository = codingTaskRepository;
        this.testRepository = testRepository;
        this.crosswordRepository = crosswordRepository;
        this.graphRepository = graphRepository;
        this.commentService = commentService;
    }

    public Subject toEntity(SubjectRequest request) {
        List<Crossword> crosswords = request.getCrosswords() == null ? List.of() :
                request.getCrosswords().stream()
                        .map(id -> crosswordRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Crossword not found for id: " + id)))
                        .toList();

        List<Graph> graphs = request.getGraphs() == null ? List.of() :
                request.getGraphs().stream()
                        .map(id -> graphRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Graph not found for id: " + id)))
                        .toList();

        List<CodingTask> codingTasks = request.getCodingTasks() == null ? null :
                request.getCodingTasks().stream()
                        .map(id -> codingTaskRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Coding task not found for id: " + id)))
                        .toList();

        List<Article> articles = request.getArticles() == null ? null :
                request.getArticles().stream()
                        .map(id -> articleRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Article not found for id: " + id)))
                        .toList();

        return Subject.builder()
                .name(request.getName())
                .description(request.getDescription())
                .layout(request.getLayout())
                .difficulty(request.getDifficulty())
                .tests(request.getTests().stream()
                        .map(id -> testRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Test not found for id: " + id)))
                        .toList())
                .crosswords(crosswords)
                .graphs(graphs)
                .codingTasks(codingTasks)
                .articles(articles)
                .build();
    }

    public SubjectResponse toResponse(Subject subject, UUID currentUserId) {
        List<UUID> crosswordIds = subject.getCrosswords() == null ? List.of() :
                subject.getCrosswords().stream().map(Crossword::getId).toList();

        return SubjectResponse.builder()
                .id(subject.getId())
                .name(subject.getName())
                .description(subject.getDescription())
                .layout(subject.getLayout())
                .difficulty(subject.getDifficulty())
                .tests(subject.getTests().stream().map(Test::getId).toList())
                .crosswords(crosswordIds)
                .graphs(subject.getGraphs() == null ? List.of() :
                        subject.getGraphs().stream().map(Graph::getId).toList())
                .codingTasks(subject.getCodingTasks() == null ? List.of() :
                        subject.getCodingTasks().stream().map(CodingTask::getId).toList())
                .articles(subject.getArticles() == null ? List.of() :
                        subject.getArticles().stream().map(Article::getId).toList())
                .comments(subject.getComments() == null ? List.of() :
                        subject.getComments().stream().map(c -> commentService.toResponse(c, currentUserId)).toList())
                .authors(subject.getAuthors() == null ? List.of() :
                        subject.getAuthors().stream().map(this::toAuthorResponse).toList())
                .build();
    }

    private UserResponse toAuthorResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .role(user.getRole())
                .profilePictureUrl(user.getProfilePictureUrl())
                .bio(user.getBio())
                .build();
    }

    public SubjectsResponse toResponse(List<Subject> subjects) {
        return new SubjectsResponse(subjects.stream()
                .map(s -> SubjectsResponse.SubjectSummaryResponse.builder().id(s.getId()).name(s.getName()).build())
                .toList());
    }

}
