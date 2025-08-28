package net.daum.android.cafe.activity.notice.cafeaction.usecase;

import java.util.List;
import kotlin.jvm.internal.A;

public final class a {
    public static final int $stable = 8;
    public final List a;
    public final List b;

    public a(List list0, List list1) {
        A.checkNotNullParameter(list0, "actionList");
        A.checkNotNullParameter(list1, "newCommentList");
        super();
        this.a = list0;
        this.b = list1;
    }

    public final List component1() {
        return this.a;
    }

    public final List component2() {
        return this.b;
    }

    public final a copy(List list0, List list1) {
        A.checkNotNullParameter(list0, "actionList");
        A.checkNotNullParameter(list1, "newCommentList");
        return new a(list0, list1);
    }

    public static a copy$default(a a0, List list0, List list1, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = a0.a;
        }
        if((v & 2) != 0) {
            list1 = a0.b;
        }
        return a0.copy(list0, list1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof a)) {
            return false;
        }
        return A.areEqual(this.a, ((a)object0).a) ? A.areEqual(this.b, ((a)object0).b) : false;
    }

    public final List getActionList() {
        return this.a;
    }

    public final List getNewCommentList() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "CafeActionDataList(actionList=" + this.a + ", newCommentList=" + this.b + ")";
    }
}

