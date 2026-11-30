package com.konfyrm.gigatester.subjects.domain.dto.response;

import com.konfyrm.gigatester.comments.domain.dto.response.CommentResponse;
import com.konfyrm.gigatester.users.domain.dto.response.UserResponse;
import lombok.*;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubjectResponse {

    private UUID id;

    private String name;

    private String description;

    /** Page layout JSON (sections/folders); on update, null keeps the current one. */
    private String layout;

    private double difficulty;

    private List<UUID> tests;

    private List<UUID> crosswords;

    private List<UUID> graphs;

    private List<UUID> codingTasks;

    private List<UUID> articles;

    private List<CommentResponse> comments;

    private List<UserResponse> authors;

}
