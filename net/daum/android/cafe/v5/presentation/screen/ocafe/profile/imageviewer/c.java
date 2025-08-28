package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer;

import U7.a;
import androidx.compose.runtime.D0;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;

public final class c implements a {
    public final int b;
    public final Object c;

    public c(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        Object object0 = this.c;
        switch(this.b) {
            case 0: {
                Object object1 = ((d)object0).r.get("PROFILE_IMAGE_URL");
                A.checkNotNull(object1);
                return (OcafeImage)object1;
            }
            case 1: {
                ((D0)object0).setValue(Boolean.valueOf(!((Boolean)((D0)object0).getValue()).booleanValue()));
                return L.INSTANCE;
            }
            default: {
                ((ProfileImageViewerActivity)object0).getOnBackPressedDispatcher().onBackPressed();
                return L.INSTANCE;
            }
        }
    }
}

