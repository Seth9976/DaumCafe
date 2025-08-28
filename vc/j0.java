package Vc;

import U7.a;
import U7.p;
import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.W0;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import com.google.common.base.z;
import com.kakao.sdk.share.model.SharingResult;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.v5.presentation.screen.composable.common.CafeTooltipPopupKt;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;
import u0.h;
import ud.c;

public final class j0 implements p {
    public final int b;
    public final Context c;

    public j0(Context context0, int v) {
        this.b = v;
        this.c = context0;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), g.Companion.getTop(), ((o)object0), 0);
                int v = k.getCurrentCompositeKeyHash(((o)object0), 0);
                F f0 = ((s)(((o)object0))).getCurrentCompositionLocalMap();
                w w0 = n.materializeModifier(((s)(((o)object0))), w.Companion);
                f f1 = androidx.compose.ui.node.g.Companion;
                a a0 = f1.getConstructor();
                if(((s)(((o)object0))).getApplier() == null) {
                    k.invalidApplier();
                }
                ((s)(((o)object0))).startReusableNode();
                if(((s)(((o)object0))).getInserting()) {
                    ((s)(((o)object0))).createNode(a0);
                }
                else {
                    ((s)(((o)object0))).useNode();
                }
                o o0 = Updater.constructor-impl(((s)(((o)object0))));
                p p0 = z.e(f1, o0, n00, o0, f0);
                if(((s)o0).getInserting() || !A.areEqual(((s)o0).rememberedValue(), v)) {
                    z.w(v, ((s)o0), v, p0);
                }
                Updater.set-impl(((s)o0), w0, f1.getSetModifier());
                int v1 = Z0.HomeMainFragment_tooltip;
                String[] arr_s = {x.toHexColor(h.getColor(this.c, Q0.tooltip_text_style2))};
                TextKt.Text-IbK3jfQ(U.toAnnotatedString(net.daum.android.cafe.extension.k.getTemplateMessage(this.c, v1, arr_s)), null, c.INSTANCE.getColors(((s)(((o)object0))), 6).getTooltipTextStyle1(((s)(((o)object0))), 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, ((s)(((o)object0))), 0, 0, 0x3FFFA);
                ((s)(((o)object0))).endNode();
                return L.INSTANCE;
            }
            case 1: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                CafeTooltipPopupKt.CafeTooltipBubbleBox-FkIzlsw(null, null, 0.0f, 0L, null, null, b.rememberComposableLambda(-241393082, true, new j0(this.c, 0), ((o)object0), 54), ((o)object0), 0x180000, 0x3F);
                return L.INSTANCE;
            }
            case 2: {
                Context context0 = this.c;
                if(((SharingResult)object0) != null) {
                    context0.startActivity(((SharingResult)object0).getIntent());
                    return L.INSTANCE;
                }
                if(((Throwable)object1) != null) {
                    net.daum.android.cafe.external.b.INSTANCE.getClass();
                    net.daum.android.cafe.external.b.c(context0, ((Throwable)object1));
                }
                return L.INSTANCE;
            }
            case 3: {
                Context context1 = this.c;
                if(((SharingResult)object0) != null) {
                    context1.startActivity(((SharingResult)object0).getIntent());
                    return L.INSTANCE;
                }
                if(((Throwable)object1) != null) {
                    net.daum.android.cafe.external.b.INSTANCE.getClass();
                    net.daum.android.cafe.external.b.c(context1, ((Throwable)object1));
                }
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((MainTab)object0), "mainTab");
                Ad.g.INSTANCE.onClick(this.c, ((MainTab)object0), ((Boolean)object1).booleanValue());
                return L.INSTANCE;
            }
        }
    }
}

