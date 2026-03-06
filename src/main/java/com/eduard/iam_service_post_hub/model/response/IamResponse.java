package com.eduard.iam_service_post_hub.model.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class IamResponse<P>{
    private String message;
    private P payload;
    private boolean success;

    public static <P> IamResponse<P> success(P payload) {
        return new IamResponse<>("", payload, true);
    }
}
