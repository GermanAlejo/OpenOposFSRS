package com.german.openoposfsrs.converter;

import androidx.room.TypeConverter;
import com.german.openoposfsrs.utils.EntityEnums;

import java.time.Instant;

import static com.german.openoposfsrs.utils.EntityEnums.Difficulty.*;
import static com.german.openoposfsrs.utils.EntityEnums.State.*;
import static com.german.openoposfsrs.utils.EntityEnums.Weight.*;


public class OposConverter {
    @TypeConverter
    public static EntityEnums.Difficulty toDifficulty(int code) {
        if (code == EASY.getCode()) {
            return EASY;
        } else if (code == MEDIUM.getCode()) {
            return MEDIUM;
        } else if (code == HARD.getCode()) {
            return HARD;
        } else {
            throw new IllegalArgumentException("Invalid Difficulty Code");
        }
    }

    @TypeConverter
    public static EntityEnums.State toState(int code) {
        if (code == PENDING.getCode()) {
            return PENDING;
        } else if (code == STARTED.getCode()) {
            return STARTED;
        } else if (code == HALF_DONE.getCode()) {
            return HALF_DONE;
        } else if (code == NEAR_FINISHED.getCode()) {
            return NEAR_FINISHED;
        } else if (code == FINISHED.getCode()) {
            return FINISHED;
        } else {
            throw new IllegalArgumentException("Invalid state Code");
        }
    }

    @TypeConverter
    public static EntityEnums.Weight toWeight(int code) {
        if (code == LOW.getCode()) {
            return LOW;
        } else if (code == HALF.getCode()) {
            return HALF;
        } else if (code == HARD.getCode()) {
            return HIGHT;
        } else {
            throw new IllegalArgumentException("Invalid Weigth Code");
        }
    }

    @TypeConverter
    public static Long fromInstant(Instant value) {
        return value == null ? null : value.toEpochMilli();
    }

    @TypeConverter
    public static Instant toInstant(Long value) {
        return value == null ? null : Instant.ofEpochMilli(value);
    }
}
