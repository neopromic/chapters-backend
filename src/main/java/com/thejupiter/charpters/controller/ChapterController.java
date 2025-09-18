package com.thejupiter.charpters.controller;

import com.thejupiter.charpters.model.Chapter;
import com.thejupiter.charpters.repository.ChapterRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books/{bookId}/chapters")
public class ChapterController {
    private final ChapterRepository chapterRepository;

    public ChapterController(ChapterRepository chapterRepository) {
        this.chapterRepository = chapterRepository;
    }

    @GetMapping
    public List<Chapter> getChaptersByBook(@PathVariable Long bookId) {
        return chapterRepository.findByBookIdOrderByChapterNumberAsc(bookId);
    }

    @GetMapping("/{chapterId}")
    public Chapter getChapter(@PathVariable Long bookId, @PathVariable Long chapterId) {
        return chapterRepository.findById(chapterId).orElseThrow();
    }

    @PostMapping
    public Chapter createChapter(@PathVariable Long bookId, @RequestBody Chapter chapter) {
        // Você precisará associar o chapter ao book (veremos isso depois)
        return chapterRepository.save(chapter);
    }

    @PutMapping("/{chapterId}")
    public Chapter updateChapter(@PathVariable Long chapterId, @RequestBody Chapter chapterDetails) {
        Chapter chapter = chapterRepository.findById(chapterId).orElseThrow();

        // Atualize os campos necessários
        if (chapterDetails.getTitle() != null) {
            chapter.setTitle(chapterDetails.getTitle());
        }
        if (chapterDetails.getContent() != null) {
            chapter.setContent(chapterDetails.getContent());
        }
        // ... outros campos

        return chapterRepository.save(chapter);
    }

    @DeleteMapping("/{chapterId}")
    public void deleteChapter(@PathVariable Long chapterId) {
        chapterRepository.deleteById(chapterId);
    }
}