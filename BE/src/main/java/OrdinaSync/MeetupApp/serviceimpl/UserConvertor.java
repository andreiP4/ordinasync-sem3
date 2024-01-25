package OrdinaSync.MeetupApp.serviceimpl;

import OrdinaSync.MeetupApp.entity.UserEntity;
import OrdinaSync.MeetupApp.response.UserDetailsResponse;
import OrdinaSync.MeetupApp.response.UserResponse;

public class UserConvertor {

    public static UserResponse convert(UserEntity userEntity) {
        return UserResponse.builder()
                .id(userEntity.getId())
                .username(userEntity.getUsername())
                .build();
    }

    public static UserDetailsResponse convertUserDetails(UserEntity userEntity){
        return UserDetailsResponse.builder()
                .id(userEntity.getId())
                .bio(userEntity.getBio())
                .email(userEntity.getEmail())
                .avatar(userEntity.getAvatar())
                .username(userEntity.getUsername())
                .build();
    }

}
