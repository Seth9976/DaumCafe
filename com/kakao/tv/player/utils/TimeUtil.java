package com.kakao.tv.player.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Formatter;
import java.util.Locale;
import java.util.TimeZone;

public class TimeUtil {
    public TimeUtil() {
        super();
    }

    public static int getSeconds(long v) {
        return (int)(((long)Math.floor(((float)v) / 1000.0f)) % 60L);
    }

    public static int msToSec(long v) {
        return (int)Math.floor(((float)v) / 1000.0f);
    }

    public static String secondToString(int v) {
        return TimeUtil.timeToString(v * 1000);
    }

    public static String stringToDescription(String s) {
        String[] arr_s = s.split(":");
        if(arr_s.length < 1) {
            return "";
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        Formatter formatter0 = new Formatter(stringBuilder0, Locale.getDefault());
        stringBuilder0.setLength(0);
        switch(arr_s.length) {
            case 1: {
                return formatter0.format("%s초", arr_s[0]).toString();
            }
            case 2: {
                return formatter0.format("%s분 %s초", arr_s[0], arr_s[1]).toString();
            }
            case 3: {
                return formatter0.format("%s시간 %s분 %s초", arr_s[0], arr_s[1], arr_s[2]).toString();
            }
            default: {
                return "";
            }
        }
    }

    public static long stringToMilliseconds(String s) {
        SimpleDateFormat simpleDateFormat0 = new SimpleDateFormat("HH:mm:ss", Locale.US);
        simpleDateFormat0.setTimeZone(TimeZone.getTimeZone("UTC"));
        try {
            return simpleDateFormat0.parse(s).getTime();
        }
        catch(ParseException unused_ex) {
            return 0L;
        }
    }

    public static int stringToSeconds(String s) {
        return s == null ? TimeUtil.msToSec(0L) : TimeUtil.msToSec(TimeUtil.stringToMilliseconds(s));
    }

    public static String timeToString(long v) {
        return TimeUtil.timeToString(v, v);
    }

    public static String timeToString(long v, long v1) {
        int v2 = Math.round(((float)v) / 1000.0f);
        int v3 = Math.round(((float)v1) / 1000.0f);
        int v4 = v2 / 60 % 60;
        StringBuilder stringBuilder0 = new StringBuilder();
        Formatter formatter0 = new Formatter(stringBuilder0, Locale.getDefault());
        stringBuilder0.setLength(0);
        if(v3 / 3600 > 0) {
            return formatter0.format("%d:%02d:%02d", ((int)(v2 / 3600)), v4, ((int)(v2 % 60))).toString();
        }
        return v3 / 60 % 60 < 10 ? formatter0.format("%d:%02d", v4, ((int)(v2 % 60))).toString() : formatter0.format("%02d:%02d", v4, ((int)(v2 % 60))).toString();
    }
}

