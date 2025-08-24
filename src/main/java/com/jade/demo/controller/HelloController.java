package com.jade.demo.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello")
@Api(tags = "测试api")
public class HelloController {

    @GetMapping("/hello/{name}")
    @ApiOperation("你好")
    public String hello(@ApiParam("名字") @PathVariable String name) {
        return String.format("Hello, %s!", name);
    }
}
