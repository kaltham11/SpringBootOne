package com.codeline.SpringBootOne.Helper;

import java.util.List;

public class HelperUtils {
    public static <T> Boolean isNull(T para){
        return null==para;
    }

    public static <T> Boolean isNotNull(T para){
        return !isNull(para);
    }

    public static <T> Boolean isNull(List<T> tList){
      return tList==null;
    }

    public static <T> Boolean isNotNull(List<T> tList){
        return !isNull(tList);
    }

    public static <T> Boolean isListEmpty(List<T> tList){
        return tList.isEmpty();
    }

    public static <T> Boolean isListNotEmpty(List<T> tList) {
        return !isListEmpty(tList);
    }
}
