package net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OtableExploreNewPostItem;

public final class q implements x {
    public static final int $stable;
    public final OtableExploreNewPostItem a;

    public q(OtableExploreNewPostItem otableExploreNewPostItem0) {
        A.checkNotNullParameter(otableExploreNewPostItem0, "post");
        super();
        this.a = otableExploreNewPostItem0;
    }

    public final OtableExploreNewPostItem component1() {
        return this.a;
    }

    public final q copy(OtableExploreNewPostItem otableExploreNewPostItem0) {
        A.checkNotNullParameter(otableExploreNewPostItem0, "post");
        return new q(otableExploreNewPostItem0);
    }

    public static q copy$default(q q0, OtableExploreNewPostItem otableExploreNewPostItem0, int v, Object object0) {
        if((v & 1) != 0) {
            otableExploreNewPostItem0 = q0.a;
        }
        return q0.copy(otableExploreNewPostItem0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof q ? A.areEqual(this.a, ((q)object0).a) : false;
    }

    public final OtableExploreNewPostItem getPost() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "PopularTablePost(post=" + this.a + ")";
    }
}

