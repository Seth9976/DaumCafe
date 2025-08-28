package kotlinx.coroutines.internal;

import U7.a;

public final class x extends w {
    public final a b;

    public x(LockFreeLinkedListNode lockFreeLinkedListNode0, a a0) {
        this.b = a0;
        super(lockFreeLinkedListNode0);
    }

    @Override  // kotlinx.coroutines.internal.b
    public Object prepare(Object object0) {
        return this.prepare(((LockFreeLinkedListNode)object0));
    }

    // 去混淆评级： 低(20)
    public Object prepare(LockFreeLinkedListNode lockFreeLinkedListNode0) {
        return ((Boolean)this.b.invoke()).booleanValue() ? null : v.getCONDITION_FALSE();
    }
}

