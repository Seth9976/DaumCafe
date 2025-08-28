package androidx.fragment.app;

import Y0.b;
import android.view.ViewGroup;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class d1 {
    public d1(s s0) {
        super();
    }

    public final l1 getOrCreateController(ViewGroup viewGroup0, A0 a00) {
        A.checkNotNullParameter(viewGroup0, "container");
        A.checkNotNullParameter(a00, "fragmentManager");
        m1 m10 = a00.F();
        A.checkNotNullExpressionValue(m10, "fragmentManager.specialEffectsControllerFactory");
        return this.getOrCreateController(viewGroup0, m10);
    }

    public final l1 getOrCreateController(ViewGroup viewGroup0, m1 m10) {
        A.checkNotNullParameter(viewGroup0, "container");
        A.checkNotNullParameter(m10, "factory");
        Object object0 = viewGroup0.getTag(b.special_effects_controller_view_tag);
        if(object0 instanceof l1) {
            return (l1)object0;
        }
        l1 l10 = ((i0)m10).createController(viewGroup0);
        A.checkNotNullExpressionValue(l10, "factory.createController(container)");
        viewGroup0.setTag(b.special_effects_controller_view_tag, l10);
        return l10;
    }
}

