package com.example.demo.utils;

import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

public class CronUtils {

    public static List<String> buildCronList(String startTime, String endTime, String type) {
        List<String> result = new ArrayList<>();
        // 按秒间隔
        if ("s".equals(type)) {
            String[] startArr = startTime.split(":");
            String[] endArr = endTime.split(":");

        } else {

        }
        return result;
    }

}
