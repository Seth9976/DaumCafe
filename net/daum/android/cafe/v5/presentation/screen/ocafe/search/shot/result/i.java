package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result;

import U7.l;
import androidx.compose.runtime.D0;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.v5.domain.model.OcafeSearchShotResultOrder;
import net.daum.android.cafe.v5.domain.model.OtablePostRecommendResultModel;
import net.daum.android.cafe.v5.presentation.model.OcafeRelateShot;
import net.daum.android.cafe.v5.presentation.model.OcafeShotSearchPost;

public final class i implements l {
    public final int b;
    public final Object c;
    public final Object d;

    public i(int v, Object object0, Object object1) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        super();
    }

    public i(n n0, l l0) {
        this.b = 2;
        super();
        this.d = n0;
        this.c = l0;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        Object object1 = this.c;
        Object object2 = this.d;
        switch(this.b) {
            case 0: {
                return OcafeSearchShotResultScreenKt.ShotSearchResultItem.1.1.invokeSuspend$lambda$0(((l)object1), ((D0)object2), ((int)(((Integer)object0))));
            }
            case 1: {
                return net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.OcafeSearchShotResultViewModel.toggleRecommendPost.2.invokeSuspend$lambda$2(((OcafeShotSearchPost)object1), ((OtablePostRecommendResultModel)object2), ((v)object0));
            }
            case 2: {
                A.checkNotNullParameter(((OcafeRelateShot)object0), "it");
                TiaraSectionKt.clickCode$default(((n)object2), Layer.shot_related_btn, null, null, null, 14, null);
                ((l)object1).invoke(((OcafeRelateShot)object0).getRecommendShotName());
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((v)object0), "it");
                ((OcafeSearchShotResultViewModel)object1).b(v.toRequestModel$default(((v)object0), null, 0, ((OcafeSearchShotResultOrder)object2), 3, null));
                return L.INSTANCE;
            }
        }
    }
}

