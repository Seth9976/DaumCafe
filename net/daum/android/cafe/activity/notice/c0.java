package net.daum.android.cafe.activity.notice;

import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class c0 extends f0 {
    public static final int $stable = 8;
    public final List d;
    public final List e;

    public c0() {
        this(null, null, 3, null);
    }

    public c0(List list0, List list1) {
        A.checkNotNullParameter(list0, "actionList");
        A.checkNotNullParameter(list1, "noticeComment");
        super(null, list0, list1, 1, null);
        this.d = list0;
        this.e = list1;
    }

    public c0(List list0, List list1, int v, s s0) {
        if((v & 1) != 0) {
            list0 = h0.emptyList();
        }
        if((v & 2) != 0) {
            list1 = h0.emptyList();
        }
        this(list0, list1);
    }

    public final List component1() {
        return this.d;
    }

    public final List component2() {
        return this.e;
    }

    public final c0 copy(List list0, List list1) {
        A.checkNotNullParameter(list0, "actionList");
        A.checkNotNullParameter(list1, "noticeComment");
        return new c0(list0, list1);
    }

    public static c0 copy$default(c0 c00, List list0, List list1, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = c00.d;
        }
        if((v & 2) != 0) {
            list1 = c00.e;
        }
        return c00.copy(list0, list1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof c0)) {
            return false;
        }
        return A.areEqual(this.d, ((c0)object0).d) ? A.areEqual(this.e, ((c0)object0).e) : false;
    }

    public final List getActionList() {
        return this.d;
    }

    public final List getNoticeComment() {
        return this.e;
    }

    @Override
    public int hashCode() {
        return this.e.hashCode() + this.d.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "RemoveAllCafeActionDataEvent(actionList=" + this.d + ", noticeComment=" + this.e + ")";
    }
}

