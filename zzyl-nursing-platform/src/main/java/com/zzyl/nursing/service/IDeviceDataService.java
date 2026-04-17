package com.zzyl.nursing.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zzyl.common.core.page.TableDataInfo;
import com.zzyl.nursing.domain.DeviceData;
import com.zzyl.nursing.domain.Elder;
import com.zzyl.nursing.dto.DeviceDataPageReqDto;
import com.zzyl.nursing.job.vo.IotMsgNotifyData;

import java.util.List;

public interface IDeviceDataService extends IService<DeviceData> {
    /**
     * 批量保存数据
     * @param iotMsgNotifyData
     */
    void batchInsertDeviceData(IotMsgNotifyData iotMsgNotifyData);

    /**
     * 查询设备数据列表
     *
     * @param deviceDataPageReqDto 设备数据
     * @return 设备数据集合
     */
    public TableDataInfo selectDeviceDataList(DeviceDataPageReqDto deviceDataPageReqDto);

}
