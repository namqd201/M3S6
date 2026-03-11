package com.tmdt.m3s6.response;

import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Getter
@Setter
public class PageResponse<T> {

    private List<T> items;
    private Integer page;
    private Integer size;
    private Long totalItems;
    private Integer totalPages;
    private Boolean isLast;

    public PageResponse(List<T> items, Integer page, Integer size,
                        Long totalItems, Integer totalPages, Boolean isLast) {
        this.items = items;
        this.page = page;
        this.size = size;
        this.totalItems = totalItems;
        this.totalPages = totalPages;
        this.isLast = isLast;
    }

    public PageResponse() {}
}
