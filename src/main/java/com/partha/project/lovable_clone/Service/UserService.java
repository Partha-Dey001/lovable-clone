package com.partha.project.lovable_clone.Service;

import com.partha.project.lovable_clone.dto.auth.UserProfileResponse;

public interface UserService {

    UserProfileResponse getProfile(Long userId);
}
