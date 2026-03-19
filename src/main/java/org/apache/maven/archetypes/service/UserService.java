package org.apache.maven.archetypes.service;

import org.apache.maven.archetypes.pojo.User;

public interface UserService {
    //根据用户名查询
    User findByUserName(String name);

    //注册
    void register(String name, String password);

    //更新/update
    void update(User user);

    void updateAvatar(String avatarUrl);

    void updatePwd(String new_pwd);
}
