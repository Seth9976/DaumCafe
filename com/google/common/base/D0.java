package com.google.common.base;

import java.util.Arrays;

public abstract class d0 {
    // 去混淆评级： 低(20)
    public static boolean equal(Object object0, Object object1) {
        return object0 == object1 || object0 != null && object0.equals(object1);
    }

    public static int hashCode(Object[] arr_object) {
        return Arrays.hashCode(arr_object);
    }
}

