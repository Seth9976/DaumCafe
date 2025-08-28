package net.daum.android.cafe.v5.data.repository;

import Dc.c;
import Lb.a;
import Lb.e;
import Lb.g;
import java.time.OffsetDateTime;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.model.history.ReadUnreadCheckable.Cafe;
import net.daum.android.cafe.model.history.ReadUnreadCheckable.Table;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;

public final class r implements c {
    public static final int $stable;
    public static final k Companion;
    public final a a;
    public final g b;

    static {
        r.Companion = new k(null);
    }

    public r(a a0, g g0) {
        A.checkNotNullParameter(a0, "cafeReadUnreadHistoryDao");
        A.checkNotNullParameter(g0, "otableReadUnreadHistoryDao");
        super();
        this.a = a0;
        this.b = g0;
    }

    public static final a access$getCafeReadUnreadHistoryDao$p(r r0) {
        return r0.a;
    }

    public static final g access$getOtableReadUnreadHistoryDao$p(r r0) {
        return r0.b;
    }

    public static final String access$maxCommentId(r r0, String s, String s1) {
        r0.getClass();
        return String.valueOf(Math.max(U.toLongOrDefault(s, 0L), U.toLongOrDefault(s1, 0L)));
    }

    public static final Object access$updateReadHistory(r r0, ReadUnreadCheckable readUnreadCheckable0, OffsetDateTime offsetDateTime0, String s, d d0) {
        r0.getClass();
        return j.withContext(j0.getIO(), new CafeReadUnreadHistoryRepositoryImpl.updateReadHistory.2(readUnreadCheckable0, r0, offsetDateTime0, s, null), d0);
    }

    @Override  // Dc.c
    public h getLatestCommentId(ReadUnreadCheckable readUnreadCheckable0) {
        A.checkNotNullParameter(readUnreadCheckable0, "content");
        if(readUnreadCheckable0 instanceof Cafe) {
            String s = ((Cafe)readUnreadCheckable0).getGrpId();
            String s1 = ((Cafe)readUnreadCheckable0).getFldId();
            String s2 = ((Cafe)readUnreadCheckable0).getDataId();
            return new l(((e)this.a).getItem(s, s1, s2));
        }
        if(!(readUnreadCheckable0 instanceof Table)) {
            throw new NoWhenBranchMatchedException();
        }
        long v = ((Table)readUnreadCheckable0).getTableId();
        String s3 = ((Table)readUnreadCheckable0).getPostId();
        return new m(((Lb.k)this.b).getItem(v, s3));
    }

    @Override  // Dc.c
    public h getPostLastCommentId(ReadUnreadCheckable readUnreadCheckable0) {
        A.checkNotNullParameter(readUnreadCheckable0, "content");
        if(readUnreadCheckable0 instanceof Cafe) {
            String s = ((Cafe)readUnreadCheckable0).getGrpId();
            String s1 = ((Cafe)readUnreadCheckable0).getFldId();
            String s2 = ((Cafe)readUnreadCheckable0).getDataId();
            return new n(((e)this.a).getItem(s, s1, s2));
        }
        if(!(readUnreadCheckable0 instanceof Table)) {
            throw new NoWhenBranchMatchedException();
        }
        long v = ((Table)readUnreadCheckable0).getTableId();
        String s3 = ((Table)readUnreadCheckable0).getPostId();
        return new o(((Lb.k)this.b).getItem(v, s3));
    }

    @Override  // Dc.c
    public h isReadPost(ReadUnreadCheckable readUnreadCheckable0) {
        A.checkNotNullParameter(readUnreadCheckable0, "content");
        if(readUnreadCheckable0 instanceof Cafe) {
            String s = ((Cafe)readUnreadCheckable0).getGrpId();
            String s1 = ((Cafe)readUnreadCheckable0).getFldId();
            String s2 = ((Cafe)readUnreadCheckable0).getDataId();
            return new p(((e)this.a).getItem(s, s1, s2));
        }
        if(!(readUnreadCheckable0 instanceof Table)) {
            throw new NoWhenBranchMatchedException();
        }
        long v = ((Table)readUnreadCheckable0).getTableId();
        String s3 = ((Table)readUnreadCheckable0).getPostId();
        return new q(((Lb.k)this.b).getItem(v, s3));
    }

    @Override  // Dc.c
    public Object updateCommentRead(ReadUnreadCheckable readUnreadCheckable0, String s, d d0) {
        return j.withContext(j0.getIO(), new CafeReadUnreadHistoryRepositoryImpl.updateReadHistory.2(readUnreadCheckable0, this, null, s, null), d0);
    }

    @Override  // Dc.c
    public Object updatePostAndCommentRead(ReadUnreadCheckable readUnreadCheckable0, String s, d d0) {
        return j.withContext(j0.getIO(), new CafeReadUnreadHistoryRepositoryImpl.updateReadHistory.2(readUnreadCheckable0, this, OffsetDateTime.now(), s, null), d0);
    }

    @Override  // Dc.c
    public Object updatePostRead(ReadUnreadCheckable readUnreadCheckable0, d d0) {
        return j.withContext(j0.getIO(), new CafeReadUnreadHistoryRepositoryImpl.updateReadHistory.2(readUnreadCheckable0, this, OffsetDateTime.now(), null, null), d0);
    }
}

