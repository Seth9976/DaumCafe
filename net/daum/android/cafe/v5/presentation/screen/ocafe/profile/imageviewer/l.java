package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer;

import U7.p;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;

public final class l implements p {
    public final ProfileImageViewerActivity b;

    public l(ProfileImageViewerActivity profileImageViewerActivity0) {
        super();
        this.b = profileImageViewerActivity0;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        Object object2 = ((s)(((o)object0))).rememberedValue();
        n n0 = o.Companion;
        if(object2 == n0.getEmpty()) {
            object2 = S1.mutableStateOf$default(Boolean.TRUE, null, 2, null);
            ((s)(((o)object0))).updateRememberedValue(object2);
        }
        Boolean boolean0 = (Boolean)((D0)object2).getValue();
        boolean0.booleanValue();
        ProfileImageViewerActivity profileImageViewerActivity0 = this.b;
        boolean z = ((s)(((o)object0))).changedInstance(profileImageViewerActivity0);
        Object object3 = ((s)(((o)object0))).rememberedValue();
        if(z || object3 == n0.getEmpty()) {
            object3 = new ProfileImageViewerActivity.onCreate.1.1.1(profileImageViewerActivity0, ((D0)object2), null);
            ((s)(((o)object0))).updateRememberedValue(object3);
        }
        EffectsKt.LaunchedEffect(boolean0, ((p)object3), ((s)(((o)object0))), 0);
        profileImageViewerActivity0.getClass();
        CompositionLocalKt.CompositionLocalProvider(TiaraSectionKt.getLocalTiaraSection().provides(null), b.rememberComposableLambda(0xFA4BDE2F, true, new m(profileImageViewerActivity0, ((D0)object2), 0), ((s)(((o)object0))), 54), ((s)(((o)object0))), a1.$stable | 0x30);
        return L.INSTANCE;
    }
}

