package OrdinaSync.MeetupApp.serviceimpl;

import OrdinaSync.MeetupApp.entity.UserEntity;
import OrdinaSync.MeetupApp.response.UserResponse;

public class UserConvertor {

    public static UserResponse convert(UserEntity userEntity) {
        return UserResponse.builder()
                .id(userEntity.getId())
                .username(userEntity.getUsername())
                .build();
    }

}
