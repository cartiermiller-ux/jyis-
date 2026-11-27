package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.AdminMapper;
import com.e4.entity.Admin;
import com.e4.utils.Md5;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class AdminService extends ServiceImpl<AdminMapper, Admin> {

    public List<Admin> selectPage(Integer pageNo, Integer pageSize) {
        return this.baseMapper.selectPage(pageNo,pageSize,null);
    }
    public Integer selectCount(){
        return this.baseMapper.selectCount();
    }



    @Resource
    private AdminMapper adminMapper;

    public Admin login(Admin admin) {
        String pwd = admin.getPassword();
        try {
            pwd = Md5.md5Digest(pwd);
            log.info("输入密码加密后==>"+pwd);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return adminMapper.selectOne(new LambdaQueryWrapper<Admin>().eq(Admin::getUsername, admin.getUsername()).eq(Admin::getPassword, pwd));


    }
}
