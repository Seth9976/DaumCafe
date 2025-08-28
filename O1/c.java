package o1;

import T7.a;
import androidx.lifecycle.D0;
import androidx.lifecycle.J0;
import kotlin.jvm.internal.A;
import kotlin.reflect.d;

public final class c implements J0 {
    public static final c INSTANCE;

    static {
        c.INSTANCE = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.lifecycle.J0
    public D0 create(Class class0) {
        return J0.super.create(class0);
    }

    @Override  // androidx.lifecycle.J0
    public D0 create(Class class0, n1.c c0) {
        return J0.super.create(class0, c0);
    }

    @Override  // androidx.lifecycle.J0
    public D0 create(d d0, n1.c c0) {
        A.checkNotNullParameter(d0, "modelClass");
        A.checkNotNullParameter(c0, "extras");
        Class class0 = a.getJavaClass(d0);
        return o1.d.INSTANCE.createViewModel(class0);
    }
}

