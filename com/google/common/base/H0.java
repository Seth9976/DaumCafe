package com.google.common.base;

import java.util.regex.Pattern;

public final class h0 implements g0 {
    @Override  // com.google.common.base.g0
    public K compile(String s) {
        return new JdkPattern(Pattern.compile(s));
    }

    @Override  // com.google.common.base.g0
    public boolean isPcreLike() {
        return true;
    }
}

