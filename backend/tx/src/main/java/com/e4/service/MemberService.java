package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.MemberMapper;
import com.e4.entity.Member;
import com.e4.utils.Md5;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
public class MemberService extends ServiceImpl<MemberMapper, Member> {
    public String getAccount(Long uid){
         return baseMapper.getAccount(uid);
    }
    public Integer isFutureTrader(Long uid){
        return this.baseMapper.isFutureTrader(uid);
    }

    public Integer isForexTrader(Long uid){
        return this.baseMapper.isForexTrader(uid);
    }

    public Integer getControlVal(Long uid){
        return this.memberMapper.getControlVal(uid);
    }

    public boolean emailIsExist(String email) {
        QueryWrapper<Member> queryWrapper = new QueryWrapper<>();
        Map<String, Object> map = new HashMap<>();
        map.put("email", email);
        queryWrapper.allEq(map);
        Member member = baseMapper.selectOne(queryWrapper);
        if (member!=null){
            return true;
        }
        return false;
    }

    public Member findByEmail(String email){
        return memberMapper.selectOne(new LambdaQueryWrapper<Member>().eq(Member::getEmail, email));
    }

    public Long  saveMember(Member member){
        this.baseMapper.insert(member);
        Long id=member.getId();
        return id;
    }

    @Resource
    private MemberMapper memberMapper;
    public Member findOne(Long uid){
        return this.memberMapper.selectById(uid);
    }



    public Member login(Member member) {
        String pwd= member.getPassword();
        try {
            pwd = Md5.md5Digest(pwd);
        }catch (Exception e){
            e.printStackTrace();
        }
        Long id=member.getId();
        log.info("id===>"+id);
        Member m= this.memberMapper.selectById(id);
        if (m!=null){
            String dbPwd= m.getPassword();
            log.info("dbPwd===>"+dbPwd+"   pwd==>"+pwd);
            if (dbPwd.equals(pwd)){
                return m;
            }
        }
        return null;



    }
}
