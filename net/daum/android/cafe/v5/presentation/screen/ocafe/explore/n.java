package net.daum.android.cafe.v5.presentation.screen.ocafe.explore;

import U7.a;
import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.b0;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.v5.domain.model.OtableCategoryModel;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.g;
import net.daum.android.cafe.v5.presentation.screen.otable.TableFavoriteStateInfo;

public final class n implements l {
    public final int b;
    public final Object c;

    public n(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        Object object1 = this.c;
        switch(this.b) {
            case 0: {
                return OcafeTableExploreFragment.initObserve.1.invokeSuspend$lambda$0(((OcafeTableExploreFragment)object1), ((OcafeProfile)object0));
            }
            case 1: {
                A.checkNotNullParameter(((g)object0), "factory");
                return ((b0)(((g)object0))).create(((OtableCategoryModel)object1).getId());
            }
            case 2: {
                A.checkNotNullParameter(((y)object0), "it");
                TiaraSectionKt.clickCode$default(((net.daum.android.cafe.external.tiara.n)object1), Layer.table_category, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 3: {
                if(((Integer)object0) != null && ((int)(((Integer)object0))) == T0.error_layout_button_retry) {
                    ((a)object1).invoke();
                }
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((C)object0), "$this$setState");
                return C.copy$default(((C)object0), null, null, ((TableFavoriteStateInfo)object1), null, false, 27, null);
            }
        }
    }
}

