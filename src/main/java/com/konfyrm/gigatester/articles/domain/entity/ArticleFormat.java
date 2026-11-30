package com.konfyrm.gigatester.articles.domain.entity;

/** How an article's content is written; the browser turns either one into the page. */
public enum ArticleFormat {
    /** HTML from the rich-text editor. */
    HTML,
    /** Markdown text, rendered in the browser. */
    MARKDOWN
}
