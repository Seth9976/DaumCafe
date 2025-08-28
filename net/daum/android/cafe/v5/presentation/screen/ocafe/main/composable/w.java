package net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.RecommendTable;

public final class w implements x {
    public static final int $stable = 8;
    public final RecommendTable a;

    public w(RecommendTable recommendTable0) {
        A.checkNotNullParameter(recommendTable0, "table");
        super();
        this.a = recommendTable0;
    }

    public final RecommendTable component1() {
        return this.a;
    }

    public final w copy(RecommendTable recommendTable0) {
        A.checkNotNullParameter(recommendTable0, "table");
        return new w(recommendTable0);
    }

    public static w copy$default(w w0, RecommendTable recommendTable0, int v, Object object0) {
        if((v & 1) != 0) {
            recommendTable0 = w0.a;
        }
        return w0.copy(recommendTable0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof w ? A.areEqual(this.a, ((w)object0).a) : false;
    }

    public final RecommendTable getTable() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "Table(table=" + this.a + ")";
    }
}

