package com.google.common.cache;

import com.google.common.base.D0;

public abstract class n implements q {
    public abstract void a(s arg1, long arg2);

    @Override  // com.google.common.cache.q
    public void parse(s s0, String s1, String s2) {
        if(!D0.isNullOrEmpty(s2)) {
            try {
                this.a(s0, Long.parseLong(s2));
                return;
            }
            catch(NumberFormatException numberFormatException0) {
                throw new IllegalArgumentException("key " + s1 + " value set to " + s2 + ", must be integer", numberFormatException0);
            }
        }
        throw new IllegalArgumentException("value of key " + s1 + " omitted");
    }
}

