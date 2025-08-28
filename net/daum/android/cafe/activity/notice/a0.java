package net.daum.android.cafe.activity.notice;

import androidx.compose.animation.j0;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.widget.errorlayout.d;

public final class a0 extends f0 {
    public static final int $stable = 8;
    public final List d;
    public final List e;
    public final List f;

    public a0(List list0, List list1, List list2) {
        A.checkNotNullParameter(list0, "actionList");
        A.checkNotNullParameter(list1, "noticeComment");
        A.checkNotNullParameter(list2, "removedList");
        super(null, list0, list1, 1, null);
        this.d = list0;
        this.e = list1;
        this.f = list2;
    }

    public a0(List list0, List list1, List list2, int v, s s0) {
        if((v & 1) != 0) {
            list0 = h0.emptyList();
        }
        if((v & 2) != 0) {
            list1 = h0.emptyList();
        }
        this(list0, list1, list2);
    }

    public final List component1() {
        return this.d;
    }

    public final List component2() {
        return this.e;
    }

    public final List component3() {
        return this.f;
    }

    public final a0 copy(List list0, List list1, List list2) {
        A.checkNotNullParameter(list0, "actionList");
        A.checkNotNullParameter(list1, "noticeComment");
        A.checkNotNullParameter(list2, "removedList");
        return new a0(list0, list1, list2);
    }

    public static a0 copy$default(a0 a00, List list0, List list1, List list2, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = a00.d;
        }
        if((v & 2) != 0) {
            list1 = a00.e;
        }
        if((v & 4) != 0) {
            list2 = a00.f;
        }
        return a00.copy(list0, list1, list2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof a0)) {
            return false;
        }
        if(!A.areEqual(this.d, ((a0)object0).d)) {
            return false;
        }
        return A.areEqual(this.e, ((a0)object0).e) ? A.areEqual(this.f, ((a0)object0).f) : false;
    }

    public final List getActionList() {
        return this.d;
    }

    public final List getNoticeComment() {
        return this.e;
    }

    public final List getRemovedList() {
        return this.f;
    }

    @Override
    public int hashCode() {
        return this.f.hashCode() + j0.i(this.e, this.d.hashCode() * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("DeleteNoticeNewCommentEvent(actionList=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", noticeComment=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", removedList=");
        return d.d(stringBuilder0, this.f, ")");
    }
}

