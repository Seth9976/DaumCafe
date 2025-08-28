package net.daum.android.cafe.v5.presentation.screen.otable.write;

import androidx.activity.G;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.M;
import net.daum.android.cafe.extension.b;

public final class r extends G {
    public final OtableWriteActivity a;

    public r(OtableWriteActivity otableWriteActivity0) {
        this.a = otableWriteActivity0;
        super(true);
    }

    @Override  // androidx.activity.G
    public void handleOnBackPressed() {
        OtableWriteActivity otableWriteActivity0 = this.a;
        Ib.r r0 = otableWriteActivity0.A;
        Ib.r r1 = null;
        if(r0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            r0 = null;
        }
        if(r0.keditorToolbar.onBackPressed()) {
            return;
        }
        Ib.r r2 = otableWriteActivity0.A;
        if(r2 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            r2 = null;
        }
        A.checkNotNullExpressionValue(r2.ablKeditor, "ablKeditor");
        if(!b.isExpanded(r2.ablKeditor)) {
            Ib.r r3 = otableWriteActivity0.A;
            if(r3 == null) {
                A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                r1 = r3;
            }
            r1.ablKeditor.setExpanded(true, true);
            return;
        }
        if(otableWriteActivity0.h().isModified()) {
            OtableWriteActivity.access$showCloseOrContinueWriteDialog(otableWriteActivity0);
            return;
        }
        M.onForceBackPressed(otableWriteActivity0.getOnBackPressedDispatcher(), this);
    }
}

