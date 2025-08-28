package net.daum.android.cafe.activity.popular.read;

import kotlin.L;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;
import net.daum.android.cafe.v5.domain.usecase.readunread.a;
import net.daum.android.cafe.v5.domain.usecase.readunread.b;
import net.daum.android.cafe.v5.domain.usecase.readunread.e;
import net.daum.android.cafe.v5.domain.usecase.readunread.g;

public final class d implements ReadUnreadDelegate {
    public static final int $stable;
    public final a a;
    public final g b;
    public final b c;
    public final e d;

    public d(a a0, g g0, b b0, e e0) {
        A.checkNotNullParameter(a0, "getIsReadPostUseCase");
        A.checkNotNullParameter(g0, "updateReadPostUseCase");
        A.checkNotNullParameter(b0, "getPostLastCommentIdUseCase");
        A.checkNotNullParameter(e0, "updateReadPostAndCommentUseCase");
        super();
        this.a = a0;
        this.b = g0;
        this.c = b0;
        this.d = e0;
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public h contains(Object object0) {
        return this.contains(((ReadUnreadCheckable)object0));
    }

    public h contains(ReadUnreadCheckable readUnreadCheckable0) {
        A.checkNotNullParameter(readUnreadCheckable0, "content");
        return this.a.invoke(readUnreadCheckable0);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public Object getPostLastCommentId(Object object0, kotlin.coroutines.d d0) {
        return this.getPostLastCommentId(((ReadUnreadCheckable)object0), d0);
    }

    public Object getPostLastCommentId(ReadUnreadCheckable readUnreadCheckable0, kotlin.coroutines.d d0) {
        return ReadUnreadDelegate.super.getPostLastCommentId(readUnreadCheckable0, d0);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public h getPostLastCommentIdAsFlow(Object object0) {
        return this.getPostLastCommentIdAsFlow(((ReadUnreadCheckable)object0));
    }

    public h getPostLastCommentIdAsFlow(ReadUnreadCheckable readUnreadCheckable0) {
        A.checkNotNullParameter(readUnreadCheckable0, "content");
        return this.c.invoke(readUnreadCheckable0);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public Object insertReadPost(Object object0, kotlin.coroutines.d d0) {
        return this.insertReadPost(((ReadUnreadCheckable)object0), d0);
    }

    public Object insertReadPost(ReadUnreadCheckable readUnreadCheckable0, kotlin.coroutines.d d0) {
        return this.b.invoke(readUnreadCheckable0, d0);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public Object insertReadPostAndComment(Object object0, String s, kotlin.coroutines.d d0) {
        return this.insertReadPostAndComment(((ReadUnreadCheckable)object0), s, d0);
    }

    public Object insertReadPostAndComment(ReadUnreadCheckable readUnreadCheckable0, String s, kotlin.coroutines.d d0) {
        Object object0 = this.d.invoke(readUnreadCheckable0, s, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

