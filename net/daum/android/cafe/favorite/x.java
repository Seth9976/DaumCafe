package net.daum.android.cafe.favorite;

import U7.l;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import v7.N;

public final class x {
    public static final int $stable = 8;
    public final RetrofitManager a;
    public final r b;

    public x() {
        super();
        this.a = new RetrofitManager();
        this.b = v.INSTANCE.getFavoriteApi();
    }

    public final void deleteFavoriteBoard(String s, String s1, l l0, l l1) {
        A.checkNotNullParameter(s, "grpId");
        A.checkNotNullParameter(s1, "fldId");
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onError");
        N n0 = this.b.deleteFavoriteBoard(s, s1);
        w w0 = new w(l0, 2);
        w w1 = new w(l1, 3);
        this.a.subscribe(n0, w0, w1);
    }

    public final void insertFavoriteBoard(String s, String s1, boolean z, l l0, l l1) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldId");
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onError");
        N n0 = this.b.insertFavoriteBoard(s, s1, (z ? "Y" : "N"));
        w w0 = new w(l0, 0);
        w w1 = new w(l1, 1);
        this.a.subscribe(n0, w0, w1);
    }

    public final void modifyFavoriteBoard(String s, String s1, boolean z, l l0, l l1) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldId");
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onError");
        N n0 = this.b.modifyFavoriteBoard(s, s1, (z ? "Y" : "N"));
        w w0 = new w(l0, 4);
        w w1 = new w(l1, 5);
        this.a.subscribe(n0, w0, w1);
    }
}

