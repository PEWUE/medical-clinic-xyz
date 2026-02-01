package com.PEWUE;

import lombok.Builder;

@Builder
public record PageRequest(
        int pageNumber,
        int pageSize
) {
}
