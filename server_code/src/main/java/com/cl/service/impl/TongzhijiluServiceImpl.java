package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;
import java.util.Date;
import java.util.Calendar;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.TongzhijiluDao;
import com.cl.entity.TongzhijiluEntity;
import com.cl.service.TongzhijiluService;
import com.cl.entity.view.TongzhijiluView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

@Service("tongzhijiluService")
public class TongzhijiluServiceImpl extends ServiceImpl<TongzhijiluDao, TongzhijiluEntity> implements TongzhijiluService {

    @Autowired
    private TongzhijiluDao tongzhijiluDao;
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<TongzhijiluEntity> page = this.selectPage(
                new Query<TongzhijiluEntity>(params).getPage(),
                new EntityWrapper<TongzhijiluEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<TongzhijiluEntity> wrapper) {
		  Page<TongzhijiluView> page =new Query<TongzhijiluView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<TongzhijiluView> selectListView(Wrapper<TongzhijiluEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public TongzhijiluView selectView(Wrapper<TongzhijiluEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    @Transactional
    public void createAppointmentNotifications(String yuyuebianhao, String yishengzhanghao, String zhanghao, 
                                               Date jiuzhenshijian, String doctorName, String userPhone) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        String jiuzhenTimeStr = sdf.format(jiuzhenshijian);
        
        List<TongzhijiluEntity> notifications = new ArrayList<>();
        Date now = new Date();
        
        // 1. 预约成功通知 - 立即发送
        TongzhijiluEntity successNotify = new TongzhijiluEntity();
        successNotify.setYuyuebianhao(yuyuebianhao);
        successNotify.setYishengzhanghao(yishengzhanghao);
        successNotify.setZhanghao(zhanghao);
        successNotify.setTongzhileixing(1);
        successNotify.setTongzhineirong("预约成功！您已成功预约" + doctorName + "医生，就诊时间为：" + jiuzhenTimeStr + "，请准时就诊。");
        successNotify.setJihuafasongshijian(now);
        successNotify.setFasongzhuangtai(0); // 待发送
        successNotify.setChongshicishu(0);
        successNotify.setJieshouzhuangtai(0);
        successNotify.setJiuzhenshijian(jiuzhenshijian);
        successNotify.setAddtime(now);
        notifications.add(successNotify);
        
        // 2. 就诊前一天提醒
        Calendar oneDayBefore = Calendar.getInstance();
        oneDayBefore.setTime(jiuzhenshijian);
        oneDayBefore.add(Calendar.DAY_OF_MONTH, -1);
        oneDayBefore.set(Calendar.HOUR_OF_DAY, 9);
        oneDayBefore.set(Calendar.MINUTE, 0);
        oneDayBefore.set(Calendar.SECOND, 0);
        
        if (oneDayBefore.getTime().after(now)) {
            TongzhijiluEntity oneDayNotify = new TongzhijiluEntity();
            oneDayNotify.setYuyuebianhao(yuyuebianhao);
            oneDayNotify.setYishengzhanghao(yishengzhanghao);
            oneDayNotify.setZhanghao(zhanghao);
            oneDayNotify.setTongzhileixing(2);
            oneDayNotify.setTongzhineirong("就诊提醒：您明天（" + jiuzhenTimeStr + "）有就诊预约，请做好准备。");
            oneDayNotify.setJihuafasongshijian(oneDayBefore.getTime());
            oneDayNotify.setFasongzhuangtai(0);
            oneDayNotify.setChongshicishu(0);
            oneDayNotify.setJieshouzhuangtai(0);
            oneDayNotify.setJiuzhenshijian(jiuzhenshijian);
            oneDayNotify.setAddtime(now);
            notifications.add(oneDayNotify);
        }
        
        // 3. 就诊当天提醒
        Calendar sameDay = Calendar.getInstance();
        sameDay.setTime(jiuzhenshijian);
        sameDay.set(Calendar.HOUR_OF_DAY, 8);
        sameDay.set(Calendar.MINUTE, 0);
        sameDay.set(Calendar.SECOND, 0);
        
        if (sameDay.getTime().after(now)) {
            TongzhijiluEntity sameDayNotify = new TongzhijiluEntity();
            sameDayNotify.setYuyuebianhao(yuyuebianhao);
            sameDayNotify.setYishengzhanghao(yishengzhanghao);
            sameDayNotify.setZhanghao(zhanghao);
            sameDayNotify.setTongzhileixing(3);
            sameDayNotify.setTongzhineirong("就诊提醒：您今天（" + jiuzhenTimeStr + "）有就诊预约，请准时到达。");
            sameDayNotify.setJihuafasongshijian(sameDay.getTime());
            sameDayNotify.setFasongzhuangtai(0);
            sameDayNotify.setChongshicishu(0);
            sameDayNotify.setJieshouzhuangtai(0);
            sameDayNotify.setJiuzhenshijian(jiuzhenshijian);
            sameDayNotify.setAddtime(now);
            notifications.add(sameDayNotify);
        }
        
        // 4. 就诊前一小时提醒
        Calendar oneHourBefore = Calendar.getInstance();
        oneHourBefore.setTime(jiuzhenshijian);
        oneHourBefore.add(Calendar.HOUR_OF_DAY, -1);
        
        if (oneHourBefore.getTime().after(now)) {
            TongzhijiluEntity oneHourNotify = new TongzhijiluEntity();
            oneHourNotify.setYuyuebianhao(yuyuebianhao);
            oneHourNotify.setYishengzhanghao(yishengzhanghao);
            oneHourNotify.setZhanghao(zhanghao);
            oneHourNotify.setTongzhileixing(4);
            oneHourNotify.setTongzhineirong("就诊即将开始：您的就诊预约将在1小时后（" + jiuzhenTimeStr + "）开始，请尽快前往。");
            oneHourNotify.setJihuafasongshijian(oneHourBefore.getTime());
            oneHourNotify.setFasongzhuangtai(0);
            oneHourNotify.setChongshicishu(0);
            oneHourNotify.setJieshouzhuangtai(0);
            oneHourNotify.setJiuzhenshijian(jiuzhenshijian);
            oneHourNotify.setAddtime(now);
            notifications.add(oneHourNotify);
        }
        
        // 批量保存通知记录
        this.insertBatch(notifications);
        
        // 立即发送预约成功通知
        for (TongzhijiluEntity notify : notifications) {
            if (notify.getTongzhileixing() == 1) {
                sendNotification(notify.getId());
            }
        }
    }

    @Override
    public boolean sendNotification(Long notificationId) {
        TongzhijiluEntity notification = this.selectById(notificationId);
        if (notification == null) {
            return false;
        }
        
        // 更新状态为发送中
        notification.setFasongzhuangtai(1);
        this.updateById(notification);
        
        try {
            // 模拟发送通知（这里可以集成短信、推送等实际发送逻辑）
            boolean sendSuccess = doSendNotification(notification);
            
            if (sendSuccess) {
                notification.setFasongzhuangtai(2); // 发送成功
                notification.setShijifasongshijian(new Date());
                notification.setShibaiyuanyin(null);
            } else {
                notification.setFasongzhuangtai(3); // 发送失败
                notification.setShibaiyuanyin("发送服务返回失败");
                notification.setChongshicishu(notification.getChongshicishu() + 1);
            }
        } catch (Exception e) {
            notification.setFasongzhuangtai(3); // 发送失败
            notification.setShibaiyuanyin(e.getMessage());
            notification.setChongshicishu(notification.getChongshicishu() + 1);
        }
        
        this.updateById(notification);
        return notification.getFasongzhuangtai() == 2;
    }
    
    /**
     * 实际发送通知的方法（可集成短信、推送等）
     */
    private boolean doSendNotification(TongzhijiluEntity notification) {
        // TODO: 这里可以集成实际的发送服务，如短信、APP推送等
        // 目前模拟发送成功
        return true;
    }

    @Override
    public void retryFailedNotifications() {
        // 查询发送失败且重试次数小于3次的通知
        List<TongzhijiluEntity> failedNotifications = tongzhijiluDao.selectFailedNotificationsForRetry(3);
        
        for (TongzhijiluEntity notification : failedNotifications) {
            sendNotification(notification.getId());
        }
    }

    @Override
    public void updateUserReceiveStatus(Long notificationId, Integer status) {
        TongzhijiluEntity notification = this.selectById(notificationId);
        if (notification != null) {
            notification.setJieshouzhuangtai(status);
            notification.setJieshoushijian(new Date());
            this.updateById(notification);
        }
    }

    @Override
    public Map<String, Object> getNotificationStatistics() {
        Map<String, Object> statistics = new java.util.HashMap<>();
        
        // 统计各状态数量
        EntityWrapper<TongzhijiluEntity> wrapper = new EntityWrapper<>();
        
        int total = this.selectCount(wrapper);
        int pending = this.selectCount(wrapper.eq("fasongzhuangtai", 0));
        int sending = this.selectCount(wrapper.eq("fasongzhuangtai", 1));
        int success = this.selectCount(wrapper.eq("fasongzhuangtai", 2));
        int failed = this.selectCount(wrapper.eq("fasongzhuangtai", 3));
        
        statistics.put("total", total);
        statistics.put("pending", pending);
        statistics.put("sending", sending);
        statistics.put("success", success);
        statistics.put("failed", failed);
        
        return statistics;
    }

}
