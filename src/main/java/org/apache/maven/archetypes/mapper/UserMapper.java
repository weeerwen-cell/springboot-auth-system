package org.apache.maven.archetypes.mapper;

import org.apache.ibatis.annotations.*;
import org.apache.maven.archetypes.pojo.User;

@Mapper
public interface UserMapper {
    //根据用户名查询用户

    @Select("select * from user where username=#{username}")
    User findByUserName(String username);

    @Insert("insert into user(username, password, create_time, update_time)" +
    " values(#{username}, #{password}, now(), now())")
    void add(@Param("username") String username,@Param("password") String password);

    @Update("update user set nickname= #{nickname}, email=#{email}, update_time=#{updateTime} where id = #{id}")
    void update(User user);
//    void add(String username, String password);

    @Update("update user set user_pic =#{avatarUrl}, update_time= now() where id =#{id}")
    void updateAvatar(@Param("avatarUrl") String avatarUrl, @Param("id") Integer id);

    @Update("update user set password=#{md5String}, update_time = now() where id=#{id}")
    void updatePwd(String md5String, Integer id);
}
