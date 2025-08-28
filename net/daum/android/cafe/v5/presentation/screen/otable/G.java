package net.daum.android.cafe.v5.presentation.screen.otable;

import O7.a;
import U7.p;
import kotlin.coroutines.d;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.presentation.base.E;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.UserFavoriteTableCountLimit;

public final class g implements p {
    public final OcafeFavoriteViewModel b;

    public g(OcafeFavoriteViewModel ocafeFavoriteViewModel0) {
        super();
        this.b = ocafeFavoriteViewModel0;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Api)object0), ((d)object1));
    }

    public Object invoke(Api ocafeError$Api0, d d0) {
        boolean z = false;
        if(ocafeError$Api0.getErrorCode() instanceof UserFavoriteTableCountLimit) {
            this.b.getGetFavoriteTableListUseCase().setMaxFavoriteCount();
            E e0 = new E(ocafeError$Api0.setMessage(Z0.ocafe_error_message_for_user_favorite_table_count_limit_for_new_post_alim_message, new Object[0]).setTitle(Z0.ocafe_error_message_for_user_favorite_table_count_limit_new_post_alim_title, new Object[0]), null, null, false, 0, 0, 62, null);
            this.b.tryEmit(this.b.getShowAlertMessageEvent(), e0);
            z = true;
        }
        return a.boxBoolean(z);
    }
}

