package com.example.app.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import com.example.app.domain.SleepRecord;

@Mapper
public interface SleepMapper {
    @Insert("INSERT INTO sleep_records (sleep_date, start_time, end_time, sleep_type, feeling_score, memo) " +
            "VALUES (#{sleepDate}, #{startTime}, #{endTime}, #{sleepType}, #{feelingScore}, #{memo})")
    void save(SleepRecord record);

    @Select("SELECT * FROM sleep_records ORDER BY sleep_date DESC, start_time ASC")
    List<SleepRecord> findAll();

    @Delete("DELETE FROM sleep_records WHERE id = #{id}")
    void delete(Integer id);
}