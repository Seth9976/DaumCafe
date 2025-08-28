package net.daum.android.cafe.v5.presentation.screen.composable.cafe;

import U7.a;
import U7.p;
import Vc.j0;
import android.content.Context;
import com.kakao.sdk.partner.share.ShareClientKt;
import com.kakao.sdk.share.ShareClient;
import java.util.Map;
import kotlin.L;
import net.daum.android.cafe.favorite.FavoriteState;

public final class g implements a {
    public final int b;
    public final Object c;
    public final long d;
    public final Object e;
    public final Object f;

    public g(p p0, long v, FavoriteState favoriteState0, a a0, int v1) {
        this.b = v1;
        this.c = p0;
        this.d = v;
        this.e = favoriteState0;
        this.f = a0;
        super();
    }

    public g(Context context0, String s, long v, Map map0) {
        this.b = 2;
        super();
        this.c = context0;
        this.e = s;
        this.d = v;
        this.f = map0;
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                ((p)this.c).invoke(this.d, ((FavoriteState)this.e));
                ((a)this.f).invoke();
                return L.INSTANCE;
            }
            case 1: {
                ((p)this.c).invoke(this.d, ((FavoriteState)this.e));
                ((a)this.f).invoke();
                return L.INSTANCE;
            }
            default: {
                ShareClient shareClient0 = ShareClient.Companion.getInstance();
                j0 j00 = new j0(((Context)this.c), 3);
                ShareClientKt.shareCustomForPartner$default(shareClient0, ((Context)this.c), ((String)this.e), this.d, ((Map)this.f), null, j00, 16, null);
                return L.INSTANCE;
            }
        }
    }
}

