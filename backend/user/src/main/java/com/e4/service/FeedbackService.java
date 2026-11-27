package com.e4.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.DepositCoinMapper;
import com.e4.dao.FeedbackMapper;
import com.e4.entity.DepositCoin;
import com.e4.entity.Feedback;
import org.springframework.stereotype.Service;

@Service
public class FeedbackService extends ServiceImpl<FeedbackMapper, Feedback> {
}
