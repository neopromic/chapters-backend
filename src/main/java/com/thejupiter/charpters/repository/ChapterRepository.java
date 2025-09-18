package com.thejupiter.charpters.repository;

import com.thejupiter.charpters.model.Chapter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ChapterRepository extends JpaRepository<Chapter, Long> {
    List<Chapter> findByBookId(Long bookId);
    List<Chapter> findByBookIdOrderByChapterNumberAsc(Long bookId);

    @Query("SELECT c FROM Chapter c WHERE c.book.id = :bookId AND c.isPublished = true ORDER BY c.chapterNumber ASC")
    List<Chapter> findPublishedChaptersByBookId(@Param("bookId") Long bookId);

    Chapter findByBookIdAndChapterNumber(Long bookId, Integer chapterNumber);

    @Query("SELECT COUNT(c) FROM Chapter c WHERE c.book.id = :bookId AND c.isPublished = true")
    Integer countPublishedChaptersByBookId(@Param("bookId") Long bookId);
}