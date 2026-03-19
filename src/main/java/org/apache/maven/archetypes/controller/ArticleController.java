package org.apache.maven.archetypes.controller;


import jakarta.servlet.http.HttpServletResponse;
import org.apache.maven.archetypes.pojo.Result;
import org.apache.maven.archetypes.utils.JwtUtil;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/article")
public class ArticleController {

    @GetMapping("/list")
    public Result<String>list(/*@RequestHeader(name = "Authorization") String token,
                              HttpServletResponse response*/){
        //验证token

/*       try{
           Map<String, Object> claims = JwtUtil.parseToken(token);
       }catch(Exception e){

         //http 响应码状态为401
            response.setStatus(401);
          return Result.error("need to login");
       }*/
       return Result.success("all articel..");
    }

}
