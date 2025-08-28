package net.daum.android.cafe.activity.notice;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Initial;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;

public abstract class f0 {
    public static final int $stable = 8;
    public final CafeAsyncState a;
    public final List b;
    public final List c;

    public f0(CafeAsyncState cafeAsyncState0, List list0, List list1, int v, s s0) {
        if((v & 1) != 0) {
            cafeAsyncState0 = Initial.INSTANCE;
        }
        if((v & 2) != 0) {
            list0 = h0.emptyList();
        }
        if((v & 4) != 0) {
            list1 = h0.emptyList();
        }
        this(cafeAsyncState0, list0, list1, null);
    }

    public f0(CafeAsyncState cafeAsyncState0, List list0, List list1, s s0) {
        super();
        this.a = cafeAsyncState0;
        this.b = list0;
        this.c = list1;
    }

    public final List getList(MyNoticeCafeActionSubTab myNoticeCafeActionSubTab0) {
        A.checkNotNullParameter(myNoticeCafeActionSubTab0, "viewMode");
        switch(e0.$EnumSwitchMapping$0[myNoticeCafeActionSubTab0.ordinal()]) {
            case 1: {
                return this.b;
            }
            case 2: {
                return this.c;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final List getNoticeActionList() {
        return this.b;
    }

    public final List getNoticeNewComment() {
        return this.c;
    }

    public final CafeAsyncState getState() {
        return this.a;
    }
}

