package com.lucifer.business.service.impl;

import com.lucifer.common.domain.business.mapper.LotterySsqDrawDetailMapper;
import com.lucifer.business.service.LotterySsqDrawDetailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


@Slf4j
@Service
@RequiredArgsConstructor
public class LotterySsqDrawDetailServiceImpl implements LotterySsqDrawDetailService {

    private final LotterySsqDrawDetailMapper lotterySsqDrawDetailMapper;

}
