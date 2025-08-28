package net.daum.android.cafe.activity.cafe;

import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.c;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.a;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.model.CafeDataModel;

public final class z implements c, wd.c {
    public final a b;

    public z(a a0) {
        this.b = a0;
        super();
    }

    @Override  // androidx.activity.result.c
    public void onActivityResult(Object object0) {
        A.checkNotNullParameter(((ActivityResult)object0), "it");
        if(((ActivityResult)object0).getResultCode() == -1) {
            Intent intent0 = ((ActivityResult)object0).getData();
            if(intent0 != null) {
                CafeDataModel cafeDataModel0 = (CafeDataModel)y.getSerializableExtraCompat(intent0, "CAFEINFOMODEL", CafeDataModel.class);
                if(cafeDataModel0 != null) {
                    ((CafeActivity)this.b).n().onUpdateFavorite(cafeDataModel0.isFavorite());
                }
            }
        }
    }

    @Override  // wd.c
    public void onRequestRefreshData() {
        ((PendingJoinActivity)this.b).h();
    }
}

