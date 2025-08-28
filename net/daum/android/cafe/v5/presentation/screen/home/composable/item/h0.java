package net.daum.android.cafe.v5.presentation.screen.home.composable.item;

import U7.a;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.List;
import kotlin.L;
import net.daum.android.cafe.extension.B;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendTable;

public final class h0 implements a {
    public final SnapshotStateList b;
    public final HomeRecommendTable c;
    public final a d;

    public h0(SnapshotStateList snapshotStateList0, HomeRecommendTable homeRecommendTable0, a a0) {
        super();
        this.b = snapshotStateList0;
        this.c = homeRecommendTable0;
        this.d = a0;
    }

    @Override  // U7.a
    public final Object invoke() {
        List list0 = B.randomIndexes(this.c.getPosts(), 3);
        B.addAll(this.b, list0, true);
        this.d.invoke();
        return L.INSTANCE;
    }
}

