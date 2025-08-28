package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;

public abstract class k {
    public static final ThreadLocal a;
    public static final Class b;
    public static final long c;

    static {
        long v;
        Class class0;
        k.a = new ThreadLocal();
        try {
            class0 = null;
            class0 = Class.forName("java.io.FileOutputStream");
        }
        catch(ClassNotFoundException unused_ex) {
        }
        k.b = class0;
        if(class0 == null) {
            v = -1L;
            k.c = v;
            return;
        }
        else {
            try {
                if(D2.e) {
                    Field field0 = class0.getDeclaredField("channel");
                    v = D2.c.objectFieldOffset(field0);
                }
                else {
                    v = -1L;
                }
            }
            catch(Throwable unused_ex) {
                v = -1L;
                k.c = v;
                return;
            }
        }
        k.c = v;
    }
}

