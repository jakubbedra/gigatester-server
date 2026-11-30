package com.konfyrm.gigatester.subjects.domain.dto.request;

import lombok.*;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubjectRequest {

    private String name;

    private String description;

    /** Page layout JSON (sections/folders); on update, null keeps the current one. */
    private String layout;

    private double difficulty;

    private List<UUID> tests;

    private List<UUID> crosswords;

    private List<UUID> graphs;

    /** Null means "leave unchanged". */
    private List<UUID> codingTasks;

    /** Null means "leave unchanged". */
    private List<UUID> articles;

}
