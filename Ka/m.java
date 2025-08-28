package Ka;

import Id.f;
import Jd.a;
import Jd.d;
import android.view.View.OnClickListener;
import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.D;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.model.profile.Follow;

public final class m implements View.OnClickListener {
    public final int b;
    public final o c;
    public final Follow d;

    public m(o o0, Follow follow0, int v) {
        this.b = v;
        this.c = o0;
        this.d = follow0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(this.b != 0) {
            A.checkNotNull(view0);
            this.c.getClass();
            FavoriteState favoriteState0 = this.d.getFavoriteState();
            a.show$default(d.Companion.create(view0, favoriteState0).setOnStateChangeListener(new f(1, this.d, this.c)), D.dp2px(12), 0, 2, null);
            return;
        }
        this.c.c.invoke(this.d);
    }
}

