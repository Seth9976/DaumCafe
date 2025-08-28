package androidx.navigation.fragment;

import androidx.fragment.app.A0;
import androidx.fragment.app.G0;
import androidx.fragment.app.J;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.M;

public final class a implements G0 {
    public final f b;

    public a(f f0) {
        super();
        this.b = f0;
    }

    @Override  // androidx.fragment.app.G0
    public final void onAttachFragment(A0 a00, J j0) {
        f f0 = this.b;
        A.checkNotNullParameter(f0, "this$0");
        A.checkNotNullParameter(a00, "<anonymous parameter 0>");
        A.checkNotNullParameter(j0, "childFragment");
        if(M.asMutableCollection(f0.e).remove(j0.getTag())) {
            j0.getLifecycle().addObserver(f0.f);
        }
        M.asMutableMap(f0.g).remove(j0.getTag());
    }
}

