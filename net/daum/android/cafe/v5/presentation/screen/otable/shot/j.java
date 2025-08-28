package net.daum.android.cafe.v5.presentation.screen.otable.shot;

import U7.l;
import androidx.compose.ui.focus.D;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.c0;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.v5.presentation.model.Shot;

public final class j implements l {
    public final int b;
    public final OtableAddShotFragment c;

    public j(OtableAddShotFragment otableAddShotFragment0, int v) {
        this.b = v;
        this.c = otableAddShotFragment0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        OtableAddShotFragment otableAddShotFragment0 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((r)object0), "factory");
                return ((c0)(((r)object0))).create(otableAddShotFragment0.requireTableId(), otableAddShotFragment0.requirePostId(otableAddShotFragment0));
            }
            case 1: {
                A.checkNotNullParameter(((D)object0), "it");
                otableAddShotFragment0.p().setHasFocus(((D)object0).getHasFocus());
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((Shot)object0), "it");
                CafeBaseFragment.clickCode$default(this.c, Layer.shot_delete_btn, null, null, null, 14, null);
                this.c.p().deleteShot(((Shot)object0));
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((String)object0), "it");
                CafeBaseFragment.clickCode$default(this.c, Layer.shot_plus_btn, null, null, null, 14, null);
                this.c.p().addShot(((String)object0));
                return L.INSTANCE;
            }
        }
    }
}

