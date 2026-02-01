package com.PEWUE;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Builder
@Getter
public class PagePojo<T> {
    List<T> content;
    int pageNumber;
    int pageSize;
    long totalElements;
    int totalPages;
}
