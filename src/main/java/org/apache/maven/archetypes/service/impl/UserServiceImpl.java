package org.apache.maven.archetypes.service.impl;

import org.apache.maven.archetypes.mapper.UserMapper;
import org.apache.maven.archetypes.pojo.User;
import org.apache.maven.archetypes.service.UserService;
import org.apache.maven.archetypes.utils.Md5Util;
import org.apache.maven.archetypes.utils.ThreadLocalUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service //把当前class注册到容器里面
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    //报错是因为实体类userService interface 没有实现方法


    @Override
    public User findByUserName(String username) {
       User u = userMapper.findByUserName(username);
        return u;
    }

    @Override
    public void register(String username, String password){
        //加密 密码
        String md5String = Md5Util.getMD5String(password);

        //添加
        userMapper.add(username, md5String);
    }

    @Override
    public void update(User user){
        user.setUpdateTime(LocalDateTime.now());
        userMapper.update(user);
    }

    @Override
    public void updateAvatar(String avatarUrl) {
        Map<String, Object> map = ThreadLocalUtil.get();
        Integer id = (Integer) map.get("id");
        userMapper.updateAvatar(avatarUrl, id);

    }

    @Override
    public void updatePwd(String new_pwd) {
        Map<String, Object> map = ThreadLocalUtil.get();
        Integer id = (Integer) map.get("id"); //通过threadLocal获取用户id
        userMapper.updatePwd(Md5Util.getMD5String(new_pwd), id);
    }


}
