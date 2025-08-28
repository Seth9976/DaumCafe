package W0;

import V0.W;
import android.text.Editable.Factory;
import android.text.Editable;

public final class b extends Editable.Factory {
    public static final Object a;
    public static volatile b b;
    public static Class c;

    static {
        b.a = new Object();
    }

    @Override  // android.text.Editable$Factory
    public static Editable.Factory getInstance() {
        if(b.b == null) {
            Object object0 = b.a;
            __monitor_enter(object0);
            try {
                if(b.b == null) {
                    b b0 = new b();  // 初始化器: Landroid/text/Editable$Factory;-><init>()V
                    try {
                        b.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
                    }
                    catch(Throwable unused_ex) {
                    }
                    b.b = b0;
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
        }
        return b.b;
    }

    @Override  // android.text.Editable$Factory
    public Editable newEditable(CharSequence charSequence0) {
        Class class0 = b.c;
        return class0 != null ? W.create(class0, charSequence0) : super.newEditable(charSequence0);
    }
}

