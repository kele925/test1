package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.TongzhijiluEntity;
import java.util.List;
import java.util.Map;
import java.util.Date;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.TongzhijiluView;


/**
 * 通知记录
 *
 * @author 
 * @email 
 * @date 2025-03-27 15:44:15
 */
public interface TongzhijiluService extends IService<TongzhijiluEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<TongzhijiluView> selectListView(Wrapper<TongzhijiluEntity> wrapper);
   	
   	TongzhijiluView selectView(@Param("ew") Wrapper<TongzhijiluEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<TongzhijiluEntity> wrapper);

    /**
     * 创建预约通知记录
     */
    void createAppointmentNotifications(String yuyuebianhao, String yishengzhanghao, String zhanghao, 
                                        Date jiuzhenshijian, String doctorName, String userPhone);

    /**
     * 发送通知
     */
    boolean sendNotification(Long notificationId);

    /**
     * 重试发送失败的通知
     */
    void retryFailedNotifications();

    /**
     * 更新用户接收状态
     */
    void updateUserReceiveStatus(Long notificationId, Integer status);

    /**
     * 获取通知统计信息
     */
    Map<String, Object> getNotificationStatistics();
   	
   
}
