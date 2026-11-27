package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.e4.dao.MemberMapper;
import com.e4.entity.Member;
import com.e4.entity.MemberWalletFund;
import com.e4.utils.Md5;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
public class MemberService extends ServiceImpl<MemberMapper, Member> {
    public Integer isForexTrader(Long uid){
        return this.baseMapper.isForexTrader(uid);
    }
    public void updatePromotionCode(String code,Long uid){
        LambdaUpdateWrapper<Member> wrapper = new LambdaUpdateWrapper<>();
        wrapper.set(Member::getPromotionCode, code);
        this.baseMapper.update(wrapper);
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

    public static void main(String[] args){
        try {
            String pwd = "111111";
            pwd = Md5.md5Digest(pwd);
            System.out.println(pwd);
        }catch (Exception e){
            e.printStackTrace();
        }
    }



    public Member login(Member member) {
        String pwd= member.getPassword();
        try {
            pwd = Md5.md5Digest(pwd);
        }catch (Exception e){
            e.printStackTrace();
        }
        QueryWrapper<Member> queryWrapper = new QueryWrapper<>();
        Map<String, Object> map = new HashMap<>();
        map.put("email", member.getEmail());
        queryWrapper.allEq(map);
        Member m = baseMapper.selectOne(queryWrapper);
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
