package net.daum.android.cafe;

import dagger.internal.a;
import dagger.internal.e;

public final class n extends w0 {
    public final F a;
    public final n b;
    public final e c;

    public n(F f0) {
        super();
        this.b = this;
        this.a = f0;
        this.c = a.provider(new m());  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // net.daum.android.cafe.w0
    public n7.a activityComponentBuilder() {
        return new f(this.a, this.b);
    }

    @Override  // net.daum.android.cafe.w0
    public j7.a getActivityRetainedLifecycle() {
        return (j7.a)this.c.get();
    }
}

