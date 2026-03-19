package org.apache.maven.archetypes.service.impl;

import org.apache.maven.archetypes.mapper.CategoryMapper;
import org.apache.maven.archetypes.pojo.Category;
import org.apache.maven.archetypes.service.CategoryService;
import org.apache.maven.archetypes.utils.ThreadLocalUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    public void deleteCategory(Integer categoryId) {
        Map<String, Object> map = ThreadLocalUtil.get();
        Integer userId = (Integer) map.get("id");
        categoryMapper.deleteById(categoryId, userId);
    }

    @Override
    public void add(Category category) {
        //补充属性值
        category.setCreateTime(LocalDateTime.now());
        category.setUpdateTime(LocalDateTime.now());

        Map<String,Object> map =  ThreadLocalUtil.get(); //之前信息在ThreadLocal那边，现在用get获取集合
        Integer userId = (Integer) map.get("id"); //接着用get获取集合的id
        category.setCreateUser(userId);      //把 userId放进category

        categoryMapper.add(category);
    }

    @Override
    public List<Category> list() {
      Map <String, Object> map = ThreadLocalUtil.get();
        Integer userId = (Integer) map.get("id");
     return categoryMapper.list(userId);

}

    @Override
    public Category findById(Integer id) {

       Category c =  categoryMapper.findById(id);

        return c;
    }

    @Override
    public void update(Category category) {
        category.setUpdateTime(LocalDateTime.now());
        categoryMapper.update(category);

    }





}
