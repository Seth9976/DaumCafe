package net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.RecommendTablePost;

public final class s implements x {
    public static final int $stable = 8;
    public final RecommendTablePost a;

    public s(RecommendTablePost recommendTablePost0) {
        A.checkNotNullParameter(recommendTablePost0, "post");
        super();
        this.a = recommendTablePost0;
    }

    public final RecommendTablePost component1() {
        return this.a;
    }

    public final s copy(RecommendTablePost recommendTablePost0) {
        A.checkNotNullParameter(recommendTablePost0, "post");
        return new s(recommendTablePost0);
    }

    public static s copy$default(s s0, RecommendTablePost recommendTablePost0, int v, Object object0) {
        if((v & 1) != 0) {
            recommendTablePost0 = s0.a;
        }
        return s0.copy(recommendTablePost0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof s ? A.areEqual(this.a, ((s)object0).a) : false;
    }

    public final RecommendTablePost getPost() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "PostInRecommendTable(post=" + this.a + ")";
    }
}

