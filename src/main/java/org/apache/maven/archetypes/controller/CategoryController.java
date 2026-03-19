package org.apache.maven.archetypes.controller;


import org.apache.maven.archetypes.pojo.Category;
import org.apache.maven.archetypes.pojo.Result;
import org.apache.maven.archetypes.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService; //连接categoryService接口

    @PostMapping
    public Result add(@RequestBody @Validated(Category.Add.class)  Category category){
        categoryService.add(category);
        return Result.success();
    }

    @GetMapping
    public Result<List<Category>>list(){

      List<Category> cs =  categoryService.list(); //返回list的集合，需要存放多个categories
        return Result.success(cs);
    }

    @GetMapping("/detail")
    public Result<Category>detail(Integer id){
      Category c =  categoryService.findById(id);
      return Result.success(c);
    }

    @PutMapping                                  //validate 分租校验
    public Result update(@RequestBody @Validated(Category.Update.class) Category category){
        categoryService.update(category);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result deleteCategory(@PathVariable Integer id){
        categoryService.deleteCategory(id);
        return Result.success();
    }


}
