package com.beat_code.demo.dto.updatesPostDTOs;

import com.beat_code.demo.model.enums.PostType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdatesPostRequestDto {

    private PostType postType;

    private String postTitle;
    private String postDescription;
    private String imageUrl;

    private String actionUrl;
}
