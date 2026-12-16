package kh.edu.istad.b02m1restfulapi.dto;

import lombok.Builder;

@Builder
public record CategoryCreateRequest(
        String name,
        String icon
) {
}
