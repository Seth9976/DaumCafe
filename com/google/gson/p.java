package com.google.gson;

import com.google.gson.internal.L;

public final class p implements t {
    // 去混淆评级： 低(20)
    @Override  // com.google.gson.t
    public ReflectionAccessFilter.FilterResult check(Class class0) {
        return L.isJavaType(class0) ? ReflectionAccessFilter.FilterResult.BLOCK_INACCESSIBLE : ReflectionAccessFilter.FilterResult.INDECISIVE;
    }
}

