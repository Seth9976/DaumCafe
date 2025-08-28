package net.daum.android.cafe.favorite;

import U7.a;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.repository.b;

public final class s implements a {
    public final int b;
    public final Object c;

    public s(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            q q0 = (q)this.c;
            d d0 = q0.b;
            None favoriteState$None0 = None.INSTANCE;
            boolean z = A.areEqual(d0.getBeforeState(), favoriteState$None0);
            b b0 = q0.e;
            Eb.a a0 = q0.c;
            if(z) {
                a0.onStart();
                b0.insertFriend(d0, new o(q0, 2), new o(q0, 3));
                return L.INSTANCE;
            }
            if(A.areEqual(d0.getAfterState(), favoriteState$None0)) {
                a0.onStart();
                b0.deleteFollowingFriend(d0.getGrpCode(), d0.getUserId(), new o(q0, 0), new o(q0, 1));
                return L.INSTANCE;
            }
            a0.onStart();
            boolean z1 = d0.isToggleSubscribeOn();
            o o0 = new o(q0, 4);
            o o1 = new o(q0, 5);
            q0.e.modifyFriend(d0.getGrpCode(), d0.getUserId(), z1, o0, o1);
            return L.INSTANCE;
        }
        v v0 = (v)this.c;
        net.daum.android.cafe.favorite.a a1 = v0.b;
        if(a1.shouldRequestInsert()) {
            boolean z2 = a1.isToggleSubscribeOn();
            t t0 = new t(v0, 0);
            FavoriteBoardAction.insertFavoriteBoard.2 favoriteBoardAction$insertFavoriteBoard$20 = new FavoriteBoardAction.insertFavoriteBoard.2(v0);
            v0.e.insertFavoriteBoard(a1.getGrpCode(), a1.getFldId(), z2, t0, favoriteBoardAction$insertFavoriteBoard$20);
            return L.INSTANCE;
        }
        if(a1.shouldRequestDelete()) {
            t t1 = new t(v0, 2);
            FavoriteBoardAction.deleteFavoriteBoard.2 favoriteBoardAction$deleteFavoriteBoard$20 = new FavoriteBoardAction.deleteFavoriteBoard.2(v0);
            v0.e.deleteFavoriteBoard(a1.getGrpId(), a1.getFldId(), t1, favoriteBoardAction$deleteFavoriteBoard$20);
            return L.INSTANCE;
        }
        if(a1.shouldRequestModify()) {
            boolean z3 = a1.isToggleSubscribeOn();
            t t2 = new t(v0, 1);
            FavoriteBoardAction.modifyFavoriteBoard.2 favoriteBoardAction$modifyFavoriteBoard$20 = new FavoriteBoardAction.modifyFavoriteBoard.2(v0);
            v0.e.modifyFavoriteBoard(a1.getGrpCode(), a1.getFldId(), z3, t2, favoriteBoardAction$modifyFavoriteBoard$20);
        }
        return L.INSTANCE;
    }
}

