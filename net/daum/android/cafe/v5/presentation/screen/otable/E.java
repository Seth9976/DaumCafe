package net.daum.android.cafe.v5.presentation.screen.otable;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import net.daum.android.cafe.favorite.FavoriteState;

public final class e implements DialogInterface.OnClickListener {
    public final int b;
    public final OcafeFavoriteEventHandler c;
    public final long d;
    public final FavoriteState e;

    public e(OcafeFavoriteEventHandler ocafeFavoriteEventHandler0, long v, FavoriteState favoriteState0, int v1) {
        this.b = v1;
        this.c = ocafeFavoriteEventHandler0;
        this.d = v;
        this.e = favoriteState0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        if(this.b != 0) {
            this.c.a().onNewPostNoticeSuggestResponse(this.d, this.e, false);
            dialogInterface0.dismiss();
            return;
        }
        this.c.a().onNewPostNoticeSuggestResponse(this.d, this.e, true);
        dialogInterface0.dismiss();
    }
}

