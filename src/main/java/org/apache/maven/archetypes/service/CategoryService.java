package org.apache.maven.archetypes.service;

import org.apache.maven.archetypes.pojo.Category;

import java.util.List;

public interface CategoryService {



    //delete
    void deleteCategory(Integer id);

    //新增分类
    void add(Category category);


    //列表查询
    List<Category> list();

    //根据id查询分类信息
    Category findById(Integer id);

    //update category
    void update(Category category);

}
