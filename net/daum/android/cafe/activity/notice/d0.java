package net.daum.android.cafe.activity.notice;

import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class d0 extends f0 {
    public static final int $stable = 8;
    public final List d;
    public final List e;

    public d0() {
        this(null, null, 3, null);
    }

    public d0(List list0, List list1) {
        A.checkNotNullParameter(list0, "actionList");
        A.checkNotNullParameter(list1, "noticeComment");
        super(null, list0, list1, 1, null);
        this.d = list0;
        this.e = list1;
    }

    public d0(List list0, List list1, int v, s s0) {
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

    public final d0 copy(List list0, List list1) {
        A.checkNotNullParameter(list0, "actionList");
        A.checkNotNullParameter(list1, "noticeComment");
        return new d0(list0, list1);
    }

    public static d0 copy$default(d0 d00, List list0, List list1, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = d00.d;
        }
        if((v & 2) != 0) {
            list1 = d00.e;
        }
        return d00.copy(list0, list1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof d0)) {
            return false;
        }
        return A.areEqual(this.d, ((d0)object0).d) ? A.areEqual(this.e, ((d0)object0).e) : false;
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
        return "RemoveAllNewCommentDataEvent(actionList=" + this.d + ", noticeComment=" + this.e + ")";
    }
}

