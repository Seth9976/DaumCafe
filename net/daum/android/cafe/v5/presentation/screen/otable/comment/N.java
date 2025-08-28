package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class n implements l {
    public final int b;
    public final Object c;

    public n(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        Object object1 = this.c;
        if(this.b != 0) {
            A.checkNotNullParameter(((Long)object0), "it");
            return Boolean.valueOf(((OtableCommentWriterViewDelegator)object1).e.hasWindowFocus());
        }
        if(((Boolean)object0).booleanValue()) {
            ((OtableCommentWriterView)object1).i();
            return L.INSTANCE;
        }
        ((OtableCommentWriterView)object1).fold();
        return L.INSTANCE;
    }
}

