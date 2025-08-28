package net.daum.android.cafe.v5.presentation.screen.view;

import U7.l;
import android.view.View.OnClickListener;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.w;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.text.G;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.d;

public final class e implements l {
    public final int b;
    public final CafeSwitchComposeView c;

    public e(CafeSwitchComposeView cafeSwitchComposeView0, int v) {
        this.b = v;
        this.c = cafeSwitchComposeView0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        CafeSwitchComposeView cafeSwitchComposeView0 = this.c;
        if(this.b != 0) {
            boolean z = ((Boolean)object0).booleanValue();
            if(cafeSwitchComposeView0.n == null) {
                View.OnClickListener view$OnClickListener0 = cafeSwitchComposeView0.o;
                if(view$OnClickListener0 != null) {
                    view$OnClickListener0.onClick(cafeSwitchComposeView0);
                }
            }
            else {
                cafeSwitchComposeView0.setChecked(z);
                l l0 = cafeSwitchComposeView0.n;
                if(l0 != null) {
                    l0.invoke(((Boolean)object0));
                    return L.INSTANCE;
                }
            }
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((w)object0), "$this$clearAndSetSemantics");
        String s = cafeSwitchComposeView0.getChecked() ? cafeSwitchComposeView0.getContext().getString(Z0.acc_selected) : cafeSwitchComposeView0.getContext().getString(Z0.acc_not_selected);
        String s1 = cafeSwitchComposeView0.getComposeContentDescription();
        if(s1.length() == 0) {
            s1 = cafeSwitchComposeView0.getLabel();
        }
        SemanticsPropertiesKt.setContentDescription(((w)object0), G.trimIndent(("\n        " + s + ",\n        " + s1 + ",\n        " + cafeSwitchComposeView0.getContext().getString(Z0.acc_checkbox) + "\n        ")));
        SemanticsPropertiesKt.onClick$default(((w)object0), null, new d(cafeSwitchComposeView0, 6), 1, null);
        return L.INSTANCE;
    }
}

