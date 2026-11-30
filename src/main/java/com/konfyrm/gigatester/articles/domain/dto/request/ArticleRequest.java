package com.konfyrm.gigatester.articles.domain.dto.request;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ArticleRequest {
    private String name;
    private String content;
    /** Null means HTML. */
    private com.konfyrm.gigatester.articles.domain.entity.ArticleFormat format;
    private boolean published;
    private UUID relatedTestId;
}
