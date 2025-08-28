package ud;

import U7.p;
import android.content.Context;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.Y;
import androidx.compose.material3.L1;
import androidx.compose.material3.N1;
import androidx.compose.material3.Z;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.M0;
import androidx.compose.ui.platform.ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.util.h0;

public abstract class i {
    public static final void CafeTheme(boolean z, boolean z1, p p0, o o0, int v, int v1) {
        int v4;
        boolean z3;
        int v3;
        int v2;
        boolean z2;
        A.checkNotNullParameter(p0, "content");
        o o1 = ((s)o0).startRestartGroup(0x120BDB0E);
        if((v & 6) == 0) {
            if((v1 & 1) == 0) {
                z2 = z;
                v2 = ((s)o1).changed(z2) ? 4 : 2;
            }
            else {
                z2 = z;
                v2 = 2;
            }
            v3 = v2 | v;
        }
        else {
            z2 = z;
            v3 = v;
        }
        if((v & 0x30) == 0) {
            if((v1 & 2) == 0) {
                z3 = z1;
                v4 = ((s)o1).changed(z3) ? 0x20 : 16;
            }
            else {
                z3 = z1;
                v4 = 16;
            }
            v3 |= v4;
        }
        else {
            z3 = z1;
        }
        if((v & 0x180) == 0) {
            v3 |= (((s)o1).changedInstance(p0) ? 0x100 : 0x80);
        }
        if((v3 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v1 & 1) != 0) {
                    z2 = ((Boolean)((s)o1).consume(M0.getLocalInspectionMode())).booleanValue();
                    v3 &= -15;
                }
                if((v1 & 2) != 0) {
                    if(z2) {
                        ((s)o1).startReplaceGroup(0xBE815FC3);
                        z3 = androidx.compose.foundation.A.isSystemInDarkTheme(((s)o1), 0);
                        ((s)o1).endReplaceGroup();
                    }
                    else {
                        ((s)o1).startReplaceGroup(-1098816197);
                        ((s)o1).endReplaceGroup();
                        z3 = h0.INSTANCE.isNightMode();
                    }
                label_53:
                    v3 &= 0xFFFFFF8F;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 1) != 0) {
                    v3 &= -15;
                }
                if((v1 & 2) != 0) {
                    goto label_53;
                }
            }
            ((s)o1).endDefaults();
            Context context0 = (Context)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext());
            boolean z4 = (v3 & 0x70 ^ 0x30) > 0x20 && ((s)o1).changed(z3) || (v3 & 0x30) == 0x20;
            Object object0 = ((s)o1).rememberedValue();
            if(z4 || object0 == o.Companion.getEmpty()) {
                object0 = i.createCafeTheme(context0, !z3, !z2);
                ((s)o1).updateRememberedValue(object0);
            }
            Y y0 = N1.ripple-H2RKhps$default(false, 0.0f, 0L, 7, null);
            CompositionLocalKt.CompositionLocalProvider(new a1[]{e.getLocalCafeColor().provides(((j)object0).getColors()), k.getLocalCafeTypography().provides(((j)object0).getTypography()), IndicationKt.getLocalIndication().provides(y0), N1.getLocalRippleConfiguration().provides(i.cafeRippleConfiguration-Iv8Zu3U(0L, ((s)o1), 0, 1)), Z.getLocalContentColor().provides(b0.box-impl(c.INSTANCE.getColors(((s)o1), 6).getType1(((s)o1), 0)))}, b.rememberComposableLambda(0xB9C4EE4E, true, new Db.b(p0, 3), ((s)o1), 54), ((s)o1), a1.$stable | 0x30);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new h(z2, z3, p0, v, v1));
        }
    }

    public static final L1 cafeRippleConfiguration-Iv8Zu3U(long v, o o0, int v1, int v2) {
        if((v2 & 1) != 0) {
            v = c.INSTANCE.getColors(o0, 6).getPress(o0, 0);
        }
        return new L1(v, new androidx.compose.material.ripple.e(0.08f, 0.1f, 0.08f, 0.1f), null);
    }

    public static final j createCafeTheme(Context context0, boolean z, boolean z1) {
        A.checkNotNullParameter(context0, "<this>");
        return new j(e.createCafeColors(context0, z, z1), k.createCafeTypography());
    }

    public static final void setComposeContent(ComposeView composeView0, n n0, p p0) {
        A.checkNotNullParameter(composeView0, "<this>");
        A.checkNotNullParameter(p0, "content");
        composeView0.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        composeView0.setContent(b.composableLambdaInstance(0x379FB37E, true, new g(n0, p0, 0)));
    }
}

