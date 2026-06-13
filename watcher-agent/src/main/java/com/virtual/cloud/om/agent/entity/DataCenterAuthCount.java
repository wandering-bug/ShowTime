package com.virtual.cloud.om.agent.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;



@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
//相当于数据库里的表名
public class DataCenterAuthCount {

    
    private String id;

    @Schema(description = ("认证次数  网络不通20次自动断开 需要用户手动重连"))
    private Integer count;
}
