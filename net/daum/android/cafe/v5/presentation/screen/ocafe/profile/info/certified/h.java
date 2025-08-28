package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.b;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.UserInfo.Certified;
import ud.c;

public final class h implements q {
    public final int b;
    public final Certified c;

    public h(Certified userInfo$Certified0, int v) {
        this.b = v;
        this.c = userInfo$Certified0;
        super();
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        if(this.b != 0) {
            A.checkNotNullParameter(((b)object0), "$this$item");
            if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                ((s)(((o)object1))).skipToGroupEnd();
                return L.INSTANCE;
            }
            OcafeProfileCertifiedScreenKt.a(this.c, ((o)object1), 0);
            return L.INSTANCE;
        }
        int v = (int)(((Integer)object2));
        A.checkNotNullParameter(((O0)object0), "paddingValues");
        if((v & 6) == 0) {
            v |= (((s)(((o)object1))).changed(((O0)object0)) ? 4 : 2);
        }
        if((v & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        Certified userInfo$Certified0 = this.c;
        s s0 = (s)(((o)object1));
        if(userInfo$Certified0 == null) {
            s0.startReplaceGroup(0xDA28640C);
        }
        else {
            s0.startReplaceGroup(0xDA28640D);
            t t0 = w.Companion;
            w w0 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(PaddingKt.padding(t0, ((O0)object0)), 0.0f, 1, null), c.INSTANCE.getColors(s0, 6).getBgFeed(s0, 0), null, 2, null);
            n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), s0, 0);
            int v1 = k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(s0, w0);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a0);
            }
            else {
                s0.useNode();
            }
            p p0 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v1)) {
                z.w(v1, s0, v1, p0);
            }
            Updater.set-impl(s0, w1, f1.getSetModifier());
            w w2 = SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null);
            boolean z = s0.changed(userInfo$Certified0);
            Object object3 = s0.rememberedValue();
            if(z || object3 == o.Companion.getEmpty()) {
                object3 = new net.daum.android.cafe.v5.presentation.screen.composable.common.b(userInfo$Certified0, 3);
                s0.updateRememberedValue(object3);
            }
            LazyDslKt.LazyColumn(w2, null, null, false, null, null, null, false, ((l)object3), s0, 6, 0xFE);
            s0.endNode();
        }
        s0.endReplaceGroup();
        return L.INSTANCE;
    }
}

