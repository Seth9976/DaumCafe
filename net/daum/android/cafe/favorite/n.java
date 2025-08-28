package net.daum.android.cafe.favorite;

import Eb.a;
import Hb.t;
import android.content.Context;
import android.widget.Toast;
import androidx.fragment.app.J;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.model.RequestResult;

public final class n {
    public static final int $stable = 8;
    public final Context a;
    public final FavoriteActionInfo.Cafe b;
    public final a c;
    public J d;
    public final RetrofitManager e;
    public final t f;

    public n(Context context0, FavoriteActionInfo.Cafe favoriteActionInfo$Cafe0, a a0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(favoriteActionInfo$Cafe0, "info");
        super();
        this.a = context0;
        this.b = favoriteActionInfo$Cafe0;
        this.c = a0;
        this.e = new RetrofitManager();
        this.f = v.getMyHomeApi();
    }

    public final void a(RequestResult requestResult0) {
        String s;
        boolean z = requestResult0.isResultOk();
        Context context0 = this.a;
        if(z) {
            FavoriteState favoriteState0 = this.b.getBeforeState();
            FavoriteState favoriteState1 = this.b.getAfterState();
            None favoriteState$None0 = None.INSTANCE;
            if(A.areEqual(favoriteState$None0, favoriteState0) && A.areEqual(UnSubscribed.INSTANCE, favoriteState1)) {
                s = context0.getResources().getString(Z0.FavoriteActionTemplateForCafe_toast_not_follow_to_follow);
                A.checkNotNullExpressionValue(s, "getString(...)");
            }
            else if(!A.areEqual(UnSubscribed.INSTANCE, favoriteState0) || !A.areEqual(favoriteState$None0, favoriteState1)) {
                s = "";
            }
            else {
                s = context0.getResources().getString(Z0.FavoriteActionTemplateForCafe_toast_follow_to_not_follow);
                A.checkNotNullExpressionValue(s, "getString(...)");
            }
            Toast.makeText(context0, s, 0).show();
            return;
        }
        if(requestResult0.getResultCode() == 30002) {
            Toast.makeText(context0, requestResult0.getResultMessage(), 0).show();
            return;
        }
        Toast.makeText(context0, Z0.FavoriteActionTemplateForCafe_toast_failed, 0).show();
    }

    public final void execute() {
        String s;
        if(LoginFacade.INSTANCE.isLoggedIn()) {
            FavoriteActionInfo.Cafe favoriteActionInfo$Cafe0 = this.b;
            if(!favoriteActionInfo$Cafe0.isMember()) {
                s = this.a.getString(Z0.FavoriteActionTemplateForCafe_toast_failed_not_member);
                Toast.makeText(this.a, s, 0).show();
                return;
            }
            boolean z = favoriteActionInfo$Cafe0.shouldRequestInsert();
            RetrofitManager retrofitManager0 = this.e;
            t t0 = this.f;
            if(z) {
                retrofitManager0.subscribe(t0.insertFavoriteCafe(favoriteActionInfo$Cafe0.getGrpCode()), new m(this, 2), new m(this, 3));
                return;
            }
            if(favoriteActionInfo$Cafe0.shouldRequestDelete()) {
                retrofitManager0.subscribe(t0.deleteFavoriteCafe(favoriteActionInfo$Cafe0.getGrpId()), new m(this, 0), new m(this, 1));
            }
        }
        else {
            s = this.a.getString(Z0.FavoriteActionTemplateForCafe_toast_failed_not_member);
            Toast.makeText(this.a, s, 0).show();
        }
    }

    public final n setFragment(J j0) {
        this.d = j0;
        return this;
    }
}

