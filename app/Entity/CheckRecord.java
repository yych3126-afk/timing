package com.example.habitapp.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * 打卡记录实体类，对应数据库 check_record 表
 */
@Entity(tableName = "check_record")
public class CheckRecord {
    @PrimaryKey(autoGenerate = true)
    private int recordId;         // 记录ID
    private int habitId;          // 关联的习惯ID
    private String checkDate;     // 打卡日期（格式：yyyy-MM-dd）
    private String remark;        // 打卡备注
    private int isMakeup;         // 是否补卡：0-正常 1-补卡
    private long createTime;      // 打卡时间戳

    public CheckRecord(int habitId, String checkDate, String remark, int isMakeup, long createTime) {
        this.habitId = habitId;
        this.checkDate = checkDate;
        this.remark = remark;
        this.isMakeup = isMakeup;
        this.createTime = createTime;
    }

    // Getter 和 Setter
    public int getRecordId() { return recordId; }
    public void setRecordId(int recordId) { this.recordId = recordId; }
    public int getHabitId() { return habitId; }
    public void setHabitId(int habitId) { this.habitId = habitId; }
    public String getCheckDate() { return checkDate; }
    public void setCheckDate(String checkDate) { this.checkDate = checkDate; }
    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
    public int getIsMakeup() { return isMakeup; }
    public void setIsMakeup(int isMakeup) { this.isMakeup = isMakeup; }
    public long getCreateTime() { return createTime; }
    public void setCreateTime(long createTime) { this.createTime = createTime; }
}