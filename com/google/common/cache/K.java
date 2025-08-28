package com.google.common.cache;

import com.google.common.base.D0;
import java.util.concurrent.TimeUnit;

public abstract class k implements q {
    public abstract void a(s arg1, long arg2, TimeUnit arg3);

    @Override  // com.google.common.cache.q
    public void parse(s s0, String s1, String s2) {
        TimeUnit timeUnit0;
        if(!D0.isNullOrEmpty(s2)) {
            try {
                switch(s2.charAt(s2.length() - 1)) {
                    case 100: {
                        timeUnit0 = TimeUnit.DAYS;
                        break;
                    }
                    case 104: {
                        timeUnit0 = TimeUnit.HOURS;
                        break;
                    }
                    case 109: {
                        timeUnit0 = TimeUnit.MINUTES;
                        break;
                    }
                    case 0x73: {
                        timeUnit0 = TimeUnit.SECONDS;
                        break;
                    }
                    default: {
                        throw new IllegalArgumentException("key " + s1 + " invalid unit: was " + s2 + ", must end with one of [dhms]");
                    }
                }
                this.a(s0, Long.parseLong(s2.substring(0, s2.length() - 1)), timeUnit0);
                return;
            }
            catch(NumberFormatException unused_ex) {
                throw new IllegalArgumentException("key " + s1 + " value set to " + s2 + ", must be integer");
            }
        }
        throw new IllegalArgumentException("value of key " + s1 + " omitted");
    }
}

