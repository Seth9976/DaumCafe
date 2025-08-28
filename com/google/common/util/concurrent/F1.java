package com.google.common.util.concurrent;

import androidx.compose.ui.contentcapture.a;
import com.google.common.collect.H5;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

public abstract class f1 {
    public static final H5 a;

    static {
        f1.a = H5.natural().onResultOf(new c1()).reverse();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static Exception a(Throwable throwable0, Class class0) {
        Object object1;
        List list0 = Arrays.asList(class0.getConstructors());
        for(Object object0: f1.a.sortedCopy(list0)) {
            Constructor constructor0 = (Constructor)object0;
            Class[] arr_class = constructor0.getParameterTypes();
            Object[] arr_object = new Object[arr_class.length];
            for(int v = 0; true; ++v) {
                object1 = null;
                if(v >= arr_class.length) {
                    try {
                        object1 = constructor0.newInstance(arr_object);
                    }
                    catch(IllegalArgumentException | InstantiationException | IllegalAccessException | InvocationTargetException unused_ex) {
                    }
                    break;
                }
                Class class1 = arr_class[v];
                if(class1.equals(String.class)) {
                    arr_object[v] = throwable0.toString();
                }
                else if(class1.equals(Throwable.class)) {
                    arr_object[v] = throwable0;
                }
                else {
                    break;
                }
            }
            if(((Exception)object1) != null) {
                if(((Exception)object1).getCause() == null) {
                    ((Exception)object1).initCause(throwable0);
                }
                return (Exception)object1;
            }
            if(false) {
                break;
            }
        }
        String s = String.valueOf(class0);
        throw new IllegalArgumentException(a.i(s.length() + 82, "No appropriate constructor for exception of type ", s, " in response to chained exception"), throwable0);
    }
}

