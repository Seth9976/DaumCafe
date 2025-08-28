package net.daum.android.cafe.v5.presentation.screen.composable.cafe;

import U7.p;
import Z.g;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.favorite.FavoriteState.Favorite.Subscribed;
import net.daum.android.cafe.favorite.FavoriteState.Favorite.UnSubscribed;
import net.daum.android.cafe.favorite.FavoriteState.None;
import net.daum.android.cafe.favorite.FavoriteState;

public final class h implements p {
    public final int b;
    public final FavoriteState c;

    public h(int v, FavoriteState favoriteState0) {
        this.b = v;
        this.c = favoriteState0;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        int v;
        switch(this.b) {
            case 0: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                w w0 = SizeKt.size-3ABfNKs(w.Companion, 24.0f);
                ImageKt.Image(g.painterResource((this.c.isFavorite() ? S0.ic_24_favorite_on : S0.ic_24_favorite_off), ((o)object0), 0), null, w0, null, null, 0.0f, null, ((o)object0), 0x1B0, 120);
                return L.INSTANCE;
            }
            case 1: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                w w1 = SizeKt.size-3ABfNKs(w.Companion, 24.0f);
                ImageKt.Image(g.painterResource((this.c.isSubscribed() ? S0.ic_24_alarm_on : S0.ic_24_alarm_off), ((o)object0), 0), null, w1, null, null, 0.0f, null, ((o)object0), 0x1B0, 120);
                return L.INSTANCE;
            }
            default: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                FavoriteState favoriteState0 = this.c;
                if(A.areEqual(favoriteState0, Subscribed.INSTANCE)) {
                    v = S0.ic_24_alarm_on;
                }
                else if(A.areEqual(favoriteState0, UnSubscribed.INSTANCE)) {
                    v = S0.ic_24_favorite_on;
                }
                else if(A.areEqual(favoriteState0, None.INSTANCE)) {
                    v = S0.ic_24_favorite_off;
                }
                else {
                    throw new NoWhenBranchMatchedException();
                }
                ImageKt.Image(g.painterResource(v, ((o)object0), 0), null, null, null, null, 0.0f, null, ((o)object0), 0x30, 0x7C);
                return L.INSTANCE;
            }
        }
    }
}

