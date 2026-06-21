package com.example.habitapp.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "check_record")
public class CheckRecord {
    @PrimaryKey(autoGenerate = true)
    private int recordId;
    private int habitId;
    private String checkDate;
    private String remark;
    private int isMakeup;
    private long createTime;

    public CheckRecord(int habitId, String checkDate, String remark, int isMakeup, long createTime) {
        this.habitId = habitId;
        this.checkDate = checkDate;
        this.remark = remark;
        this.isMakeup = isMakeup;
        this.createTime = createTime;
    }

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