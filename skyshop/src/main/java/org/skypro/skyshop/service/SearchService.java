package org.skypro.skyshop.service;

import org.skypro.skyshop.model.SearchResult;
import org.springframework.stereotype.Service;
import java.util.Collection;
import java.util.stream.Collectors;

@Service
public class SearchService {
    private final StorageService storageService;

    public SearchService(StorageService storageService) {
        this.storageService = storageService;
    }

    public Collection<SearchResult> search(String pattern) {
        String lower = pattern.toLowerCase();
        return storageService.getAllSearchables()
                .stream()
                .filter(s -> s.getSearchTerm().toLowerCase().contains(lower))
                .map(SearchResult::fromSearchable)
                .collect(Collectors.toList());
    }
}
