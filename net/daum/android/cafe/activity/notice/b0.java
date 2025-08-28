package net.daum.android.cafe.activity.notice;

import androidx.compose.animation.j0;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.widget.errorlayout.d;

public final class b0 extends f0 {
    public static final int $stable = 8;
    public final CafeAsyncState d;
    public final List e;
    public final List f;

    public b0(CafeAsyncState cafeAsyncState0, List list0, List list1) {
        A.checkNotNullParameter(cafeAsyncState0, "result");
        A.checkNotNullParameter(list0, "actionList");
        A.checkNotNullParameter(list1, "noticeComment");
        super(cafeAsyncState0, list0, list1, null);
        this.d = cafeAsyncState0;
        this.e = list0;
        this.f = list1;
    }

    public b0(CafeAsyncState cafeAsyncState0, List list0, List list1, int v, s s0) {
        if((v & 2) != 0) {
            list0 = h0.emptyList();
        }
        if((v & 4) != 0) {
            list1 = h0.emptyList();
        }
        this(cafeAsyncState0, list0, list1);
    }

    public final CafeAsyncState component1() {
        return this.d;
    }

    public final List component2() {
        return this.e;
    }

    public final List component3() {
        return this.f;
    }

    public final b0 copy(CafeAsyncState cafeAsyncState0, List list0, List list1) {
        A.checkNotNullParameter(cafeAsyncState0, "result");
        A.checkNotNullParameter(list0, "actionList");
        A.checkNotNullParameter(list1, "noticeComment");
        return new b0(cafeAsyncState0, list0, list1);
    }

    public static b0 copy$default(b0 b00, CafeAsyncState cafeAsyncState0, List list0, List list1, int v, Object object0) {
        if((v & 1) != 0) {
            cafeAsyncState0 = b00.d;
        }
        if((v & 2) != 0) {
            list0 = b00.e;
        }
        if((v & 4) != 0) {
            list1 = b00.f;
        }
        return b00.copy(cafeAsyncState0, list0, list1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof b0)) {
            return false;
        }
        if(!A.areEqual(this.d, ((b0)object0).d)) {
            return false;
        }
        return A.areEqual(this.e, ((b0)object0).e) ? A.areEqual(this.f, ((b0)object0).f) : false;
    }

    public final List getActionList() {
        return this.e;
    }

    public final List getNoticeComment() {
        return this.f;
    }

    public final CafeAsyncState getResult() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return this.f.hashCode() + j0.i(this.e, this.d.hashCode() * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("NoticeActionEvent(result=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", actionList=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", noticeComment=");
        return d.d(stringBuilder0, this.f, ")");
    }
}

