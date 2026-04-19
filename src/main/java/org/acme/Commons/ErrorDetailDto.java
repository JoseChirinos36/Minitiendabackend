package org.acme.Commons;

public record ErrorDetailDto(
    Integer status,
    String error,
    String message
) {

}
