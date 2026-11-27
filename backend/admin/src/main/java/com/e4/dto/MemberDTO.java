package com.e4.dto;

import com.e4.entity.Member;
import com.e4.entity.MemberWallet;
import lombok.Data;

import java.util.List;

@Data
public class MemberDTO {

    private Member member ;

    private List<MemberWallet> list ;

}