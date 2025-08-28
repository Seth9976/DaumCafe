package com.squareup.moshi;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

public final class x0 implements InvocationHandler {
    public final Class a;

    public x0(Class class0) {
        super();
        this.a = class0;
    }

    @Override
    public Object invoke(Object object0, Method method0, Object[] arr_object) {
        String s = method0.getName();
        s.getClass();
        Object object1 = this.a;
        switch(s) {
            case "annotationType": {
                return object1;
            }
            case "equals": {
                return Boolean.valueOf(((Class)object1).isInstance(arr_object[0]));
            }
            case "hashCode": {
                return 0;
            }
            case "toString": {
                return "@" + ((Class)object1).getName() + "()";
            }
            default: {
                return method0.invoke(object0, arr_object);
            }
        }
    }
}

