package com.PEWUE;

import org.mapstruct.Mapper;
import org.springframework.data.domain.Page;

import java.util.function.Function;

@Mapper(componentModel = "spring")
public interface PageMapper {
    default <T, D> PageDto<D> toDto(Page<T> page, Function<T, D> mapper) {
        var content = page.getContent().stream()
                .map(mapper)
                .toList();

        return new PageDto<>(
                content,
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages()
        );
    }

    default <T, D> PageDto<D> toDto(PagePojo<T> page, Function<T, D> mapper) {
        var content = page.getContent().stream()
                .map(mapper)
                .toList();

        return new PageDto<>(
                content,
                page.getPageNumber(),
                page.getPageSize(),
                page.getTotalElements(),
                page.getTotalPages()
        );
    }

    default <T, D> PagePojo<D> toPojo(Page<T> page, Function<T, D> mapper) {
        var content = page.getContent().stream()
                .map(mapper)
                .toList();

        return new PagePojo<>(
                content,
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages()
        );
    }
}
