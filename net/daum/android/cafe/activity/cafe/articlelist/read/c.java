package net.daum.android.cafe.activity.cafe.articlelist.read;

import U7.a;

public final class c implements a {
    public final ReadStateManager b;

    public c(ReadStateManager readStateManager0) {
        super();
        this.b = readStateManager0;
    }

    @Override  // U7.a
    public final Object invoke() {
        Object object0 = new n();
        ((n)object0).readState(new net.daum.android.cafe.activity.cafe.articlelist.read.ReadStateManager.readUnreadExecutorManager.2.1.1(((e)this.b.b.getValue())));
        ((n)object0).lastId(new net.daum.android.cafe.activity.cafe.articlelist.read.ReadStateManager.readUnreadExecutorManager.2.1.2(((e)this.b.b.getValue())));
        return object0;
    }
}

