package net.daum.android.cafe.external.tiara;

import U7.p;

public final class q implements p {
    public static final q INSTANCE;

    static {
        q.INSTANCE = new q();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Number)object0).intValue(), object1);
    }

    public final Void invoke(int v, Object object0) {
        return null;
    }
}

