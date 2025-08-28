package net.daum.android.cafe.v5.presentation.screen.otable.search.composable;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.search.result.post.y;

public final class a implements f {
    public static final int $stable = 8;
    public final y a;

    public a(y y0) {
        A.checkNotNullParameter(y0, "searchedComment");
        super();
        this.a = y0;
    }

    public final y component1() {
        return this.a;
    }

    public final a copy(y y0) {
        A.checkNotNullParameter(y0, "searchedComment");
        return new a(y0);
    }

    public static a copy$default(a a0, y y0, int v, Object object0) {
        if((v & 1) != 0) {
            y0 = a0.a;
        }
        return a0.copy(y0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof a ? A.areEqual(this.a, ((a)object0).a) : false;
    }

    public final y getSearchedComment() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "Comment(searchedComment=" + this.a + ")";
    }
}

