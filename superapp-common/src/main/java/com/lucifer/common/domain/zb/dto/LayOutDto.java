package com.lucifer.common.domain.zb.dto;

import lombok.Data;

@Data
public class LayOutDto {
    private String id;
    private String label;
    private String value;
    private String url;
    public LayOutDto(String label, String value, String url) {
        this.label = label;
        this.value = value;
        this.url = url;
    }

}
