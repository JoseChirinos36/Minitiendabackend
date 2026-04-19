package org.acme.Commons;

import java.util.List;

public record PageDto<T>(
    List<T> content,
    int currentPage,
    int pageSize,
    long totalElements,
    int totalPages
) {

}
