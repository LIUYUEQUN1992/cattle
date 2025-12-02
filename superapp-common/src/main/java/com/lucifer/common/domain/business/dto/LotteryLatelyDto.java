package com.lucifer.common.domain.business.dto;


import lombok.Data;

@Data
public class LotteryLatelyDto {

    private LotterySsqDrawDto ssqDrawDto;

    private LotterySdDrawDto sdDrawDto;

    private LotteryKl8DrawDto kl8DrawDto;

    private LotteryQlcDrawDto qlcDrawDto;

    public LotteryLatelyDto(LotterySsqDrawDto lotterySsqDrawDto, LotterySdDrawDto lotterySdDrawDto, LotteryKl8DrawDto lotteryKl8DrawDto, LotteryQlcDrawDto lotteryQlcDrawDto) {
        this.ssqDrawDto = lotterySsqDrawDto;
        this.sdDrawDto = lotterySdDrawDto;
        this.kl8DrawDto = lotteryKl8DrawDto;
        this.qlcDrawDto = lotteryQlcDrawDto;
    }
}
