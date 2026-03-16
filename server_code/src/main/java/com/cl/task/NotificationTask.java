package com.cl.task;

import com.cl.entity.TongzhijiluEntity;
import com.cl.service.TongzhijiluService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 通知定时任务
 * 定时扫描并发送待发送的通知
 */
@Component
public class NotificationTask {

    @Autowired
    private TongzhijiluService tongzhijiluService;

    /**
     * 每分钟检查一次待发送的通知
     */
    @Scheduled(cron = "0 * * * * ?")
    public void checkAndSendNotifications() {
        // 重试发送失败的通知
        tongzhijiluService.retryFailedNotifications();
    }
}
