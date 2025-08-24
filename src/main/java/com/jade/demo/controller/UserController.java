package com.jade.demo.controller;

import com.jade.demo.dto.UserQueryReqDTO;
import com.jade.demo.entity.User;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/user")
@Api(tags = "用户管理")
@Slf4j
public class UserController {

    @PostMapping
    @ApiOperation("添加用户")
    public ResponseEntity<?> addUser(@RequestBody User user){
        log.info("添加用户[{}]", user);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{username}")
    @ApiOperation("根据用户名查询用户")
    public ResponseEntity<User> getUser(@PathVariable String username){
        return ResponseEntity.ok()
                .body(new User(username, "123456"));
    }

    @PostMapping("/list")
    @ApiOperation("根据用户名查询用户")
    public ResponseEntity<List<User>> listUser(@RequestBody UserQueryReqDTO reqDTO){
        log.info("查询条件[{}]", reqDTO);
        return ResponseEntity.ok()
                .body(Collections.singletonList(new User("jade", "123456")));
    }
}
