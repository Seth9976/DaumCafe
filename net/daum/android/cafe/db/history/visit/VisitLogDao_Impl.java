package net.daum.android.cafe.db.history.visit;

import Fa.M;
import U7.l;
import U7.p;
import androidx.room.RoomDatabase;
import androidx.room.util.c;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.activity.setting.keyword.j;

public final class VisitLogDao_Impl implements VisitLogDao {
    public static final int $stable;
    public static final g Companion;
    public final RoomDatabase a;
    public final f b;

    static {
        VisitLogDao_Impl.Companion = new g(null);
        VisitLogDao_Impl.$stable = 8;
    }

    public VisitLogDao_Impl(RoomDatabase roomDatabase0) {
        A.checkNotNullParameter(roomDatabase0, "__db");
        super();
        this.a = roomDatabase0;
        this.b = new f();  // 初始化器: Landroidx/room/m;-><init>()V
    }

    @Override  // net.daum.android.cafe.db.history.visit.VisitLogDao
    public Object getCount(String s, d d0) {
        M m0 = new M(s, 9);
        return c.performSuspending(this.a, true, false, m0, d0);
    }

    @Override  // net.daum.android.cafe.db.history.visit.VisitLogDao
    public Object getLogs(String s, d d0) {
        M m0 = new M(s, 8);
        return c.performSuspending(this.a, true, false, m0, d0);
    }

    @Override  // net.daum.android.cafe.db.history.visit.VisitLogDao
    public Object getLogsAndClear(String s, p p0, d d0) {
        net.daum.android.cafe.db.history.visit.VisitLogDao_Impl.getLogsAndClear.2 visitLogDao_Impl$getLogsAndClear$20 = new l(s, p0, null) {
            final p $doSendLogs;
            final String $userId;
            int label;

            {
                VisitLogDao_Impl.this = visitLogDao_Impl0;
                this.$userId = s;
                this.$doSendLogs = p0;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(d d0) {
                return new net.daum.android.cafe.db.history.visit.VisitLogDao_Impl.getLogsAndClear.2(VisitLogDao_Impl.this, this.$userId, this.$doSendLogs, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final Object invoke(d d0) {
                return ((net.daum.android.cafe.db.history.visit.VisitLogDao_Impl.getLogsAndClear.2)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = VisitLogDao_Impl.this.super.getLogsAndClear(this.$userId, this.$doSendLogs, this);
                        return object0 == object1 ? object1 : object0;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return object0;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        };
        return c.performInTransactionSuspending(this.a, visitLogDao_Impl$getLogsAndClear$20, d0);
    }

    @Override  // net.daum.android.cafe.db.history.visit.VisitLogDao
    public Object insertLog(h h0, d d0) {
        j j0 = new j(2, this, h0);
        Object object0 = c.performSuspending(this.a, false, true, j0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // net.daum.android.cafe.db.history.visit.VisitLogDao
    public Object removeLogs(String s, long v, d d0) {
        Lb.h h0 = new Lb.h(s, v);
        return c.performSuspending(this.a, false, true, h0, d0);
    }

    @Override  // net.daum.android.cafe.db.history.visit.VisitLogDao
    public Object removeLogsExceptUserId(String s, d d0) {
        M m0 = new M(s, 10);
        return c.performSuspending(this.a, false, true, m0, d0);
    }
}

