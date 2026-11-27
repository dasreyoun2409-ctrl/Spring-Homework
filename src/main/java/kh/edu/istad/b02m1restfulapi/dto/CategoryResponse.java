package kh.edu.istad.b02m1restfulapi.dto;

import lombok.Builder;

@Builder
public record CategoryResponse(
        Integer id,
        String name,
        String icon
) {
}
