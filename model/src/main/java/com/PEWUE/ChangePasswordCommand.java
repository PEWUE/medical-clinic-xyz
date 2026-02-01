package com.PEWUE;

import lombok.Builder;

@Builder
public record ChangePasswordCommand(String password) {
}
