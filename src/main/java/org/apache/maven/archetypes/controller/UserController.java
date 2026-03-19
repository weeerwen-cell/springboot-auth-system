package org.apache.maven.archetypes.controller;

import jakarta.validation.constraints.Pattern;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.maven.archetypes.pojo.Category;
import org.apache.maven.archetypes.pojo.Result;
import org.apache.maven.archetypes.pojo.User;
import org.apache.maven.archetypes.service.CategoryService;
import org.apache.maven.archetypes.service.UserService;
import org.apache.maven.archetypes.utils.JwtUtil;
import org.apache.maven.archetypes.utils.Md5Util;
import org.apache.maven.archetypes.utils.ThreadLocalUtil;
import org.hibernate.validator.constraints.URL;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user")
@Validated
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public Result register(

           @RequestParam("username")
           // @RequestParam(value = "username", required = false)
            @Pattern(regexp = "^\\S{5,16}$", message = "username must be 5-16 chars")
            String username,

           @RequestParam("password")
         //  @RequestParam(value = "password", required = false)
            @Pattern(regexp = "^\\S{5,16}$", message = "password must be 5-16 chars")
            String password
    ) {
        System.out.println("username = " + username);
        System.out.println("password = " + password);

        User u = userService.findByUserName(username);
        if (u == null) {
            userService.register(username, password);
            return Result.success();
        } else {
            return Result.error("username already exist");
        }
    }

    @PostMapping("/login")
    public Result<String> login
            (
                    @RequestParam("username")
                    @Pattern(regexp = "^\\S{5,16}$", message = "username must be 5-16 chars")
                    String username,

                    @RequestParam("password")
                    @Pattern(regexp = "^\\S{5,16}$", message = "password must be 5-16 chars")
                    String password
            )
    {
        //search by username
        User loginUser = userService.findByUserName(username);

        //determine if user exist
        if( loginUser == null){
            return Result.error("username error");
        }

        //check if password correct
        if(Md5Util.getMD5String(password).equals(loginUser.getPassword())){

        //登陆成功
            Map<String, Object> claims = new HashMap<>();
            claims.put("id", loginUser.getId());
            claims.put("username", loginUser.getUsername());
            String token = JwtUtil.genToken(claims);
            return Result.success(token);
           // return Result.success(" jwt token....");
        }

        return Result.error("incorrect password");
    }

    @PostMapping("/userInfo")
    public Result<User> userInfo(){

        //根据用户名查询用户
        Map<String, Object> map= ThreadLocalUtil.get();
        String username = (String) map.get("username");
        User user = userService.findByUserName(username);
            return Result.success(user);
        }

        @PutMapping("/update")
        public Result update(@RequestBody @Validated User user){
            userService.update(user);
            return Result.success();
        }

        @PatchMapping("/updateAvatar")
        public Result updateAvatar(@RequestParam @URL String avatarUrl){
                userService.updateAvatar(avatarUrl);
                return Result.success();
        }

        @PatchMapping("/updatePwd")
        public Result updatePwd(@RequestBody Map<String, String>params){
         //1.校验参数
            String old_pwd = params.get("old_pwd");
            String new_pwd = params.get("new_pwd");
            String re_pwd = params.get("re_pwd");

            if(!StringUtils.hasLength(old_pwd) || !StringUtils.hasLength(new_pwd) || !StringUtils.hasLength(re_pwd)){
                return Result.error("缺少必要得参数");
            }

         //2. 原密码是否正确
         //调用userService 根据用户名拿到原密码，再和old_pwd比对
        Map<String, Object>map = ThreadLocalUtil.get();
        String username = (String) map.get("username");
        User loginUser = userService.findByUserName(username);
        if(!loginUser.getPassword().equals(Md5Util.getMD5String(old_pwd))){
            return Result.error("old password incorrect");
        }

        //check if newPwd & rePwd is same
        if(!re_pwd.equals(new_pwd)){
            return Result.error("two password enter are incorrect");
        }

        userService.updatePwd(new_pwd);
        return Result.success();
            //2.调用service 完成密码更新
        }




}
