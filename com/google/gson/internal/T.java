package com.google.gson.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import t6.d;

public final class t implements F {
    public final Constructor a;

    public t(Constructor constructor0) {
        super();
        this.a = constructor0;
    }

    @Override  // com.google.gson.internal.F
    public Object construct() {
        Constructor constructor0;
        try {
            constructor0 = this.a;
            return constructor0.newInstance(null);
        }
        catch(InstantiationException instantiationException0) {
            throw new RuntimeException("Failed to invoke constructor \'" + d.constructorToString(constructor0) + "\' with no args", instantiationException0);
        }
        catch(InvocationTargetException invocationTargetException0) {
            throw new RuntimeException("Failed to invoke constructor \'" + d.constructorToString(constructor0) + "\' with no args", invocationTargetException0.getCause());
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw d.createExceptionForUnexpectedIllegalAccess(illegalAccessException0);
        }
    }
}

