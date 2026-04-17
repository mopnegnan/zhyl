package com.zzyl.nursing.controller;

import com.zzyl.common.core.page.TableDataInfo;
import com.zzyl.common.enums.BusinessType;
import com.zzyl.common.utils.poi.ExcelUtil;
import com.zzyl.nursing.domain.DeviceData;
import com.zzyl.nursing.dto.DeviceDataPageReqDto;
import com.zzyl.nursing.service.IDeviceDataService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

@Api(tags = "设备的数据接口")
@Slf4j
@RestController
@RequestMapping("/nursing/data")
public class DeviceDataController {
    @Autowired
    private IDeviceDataService deviceDataService;
    /**
     * 查询设备数据列表
     */
    @PreAuthorize("@ss.hasPermi('elder:data:list')")
    @GetMapping("/list")
    @ApiOperation("查询设备数据列表")
    public TableDataInfo list(DeviceDataPageReqDto deviceDataPageReqDto)
    {
        return deviceDataService.selectDeviceDataList(deviceDataPageReqDto);
    }

}
