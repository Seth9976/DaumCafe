package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified;

import U7.a;
import U7.p;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import ud.i;

public final class c implements p {
    public final int b;
    public final OcafeProfileCertifiedActivity c;

    public c(OcafeProfileCertifiedActivity ocafeProfileCertifiedActivity0, int v) {
        this.b = v;
        this.c = ocafeProfileCertifiedActivity0;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        OcafeProfileCertifiedActivity ocafeProfileCertifiedActivity0 = this.c;
        int v = (int)(((Integer)object1));
        switch(this.b) {
            case 0: {
                if((v & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                CompositionLocalKt.CompositionLocalProvider(TiaraSectionKt.getLocalTiaraSection().provides(ocafeProfileCertifiedActivity0.x), b.rememberComposableLambda(0x6030F58D, true, new c(ocafeProfileCertifiedActivity0, 1), ((o)object0), 54), ((o)object0), a1.$stable | 0x30);
                return L.INSTANCE;
            }
            case 1: {
                if((v & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                i.CafeTheme(false, false, b.rememberComposableLambda(0x895158EE, true, new c(ocafeProfileCertifiedActivity0, 2), ((o)object0), 54), ((o)object0), 0x180, 3);
                return L.INSTANCE;
            }
            default: {
                if((v & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                boolean z = ((s)(((o)object0))).changedInstance(ocafeProfileCertifiedActivity0);
                Object object2 = ((s)(((o)object0))).rememberedValue();
                if(z || object2 == o.Companion.getEmpty()) {
                    object2 = new d(ocafeProfileCertifiedActivity0, 0);
                    ((s)(((o)object0))).updateRememberedValue(object2);
                }
                OcafeProfileCertifiedScreenKt.OcafeProfileCertifiedScreenRoute(null, ((a)object2), ((s)(((o)object0))), 0, 1);
                return L.INSTANCE;
            }
        }
    }
}

