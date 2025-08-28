package androidx.datastore.preferences.protobuf;

public abstract class f {
    public static final Class a;
    public static final boolean b;

    static {
        Class class1;
        Class class0 = null;
        try {
            class1 = null;
            class1 = Class.forName("libcore.io.Memory");
        }
        catch(Throwable unused_ex) {
        }
        try {
            f.a = class1;
            class0 = Class.forName("org.robolectric.Robolectric");
        }
        catch(Throwable unused_ex) {
        }
        f.b = class0 != null;
    }

    public static boolean a() {
        return f.a != null && !f.b;
    }
}

