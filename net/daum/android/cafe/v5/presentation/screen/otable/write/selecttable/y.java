package net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable;

import U7.a;
import U7.l;
import U7.p;
import Vc.r0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.G;
import androidx.compose.foundation.layout.H;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.i1;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.text.S;
import androidx.compose.ui.text.e;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.x;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.presentation.model.WriteSelectTableItem;
import net.daum.android.cafe.v5.presentation.model.WriteSelectTableListType;
import ud.c;

public abstract class y {
    public static final void WriteSelectTableList(WriteSelectTableItem writeSelectTableItem0, LazyListState lazyListState0, p p0, o o0, int v, int v1) {
        int v3;
        LazyListState lazyListState1;
        A.checkNotNullParameter(writeSelectTableItem0, "selectTargetTable");
        A.checkNotNullParameter(p0, "onSelectTable");
        o o1 = ((s)o0).startRestartGroup(193290640);
        int v2 = (v & 6) == 0 ? (((s)o1).changedInstance(writeSelectTableItem0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            if((v1 & 2) == 0) {
                lazyListState1 = lazyListState0;
                v3 = ((s)o1).changed(lazyListState1) ? 0x20 : 16;
            }
            else {
                lazyListState1 = lazyListState0;
                v3 = 16;
            }
            v2 |= v3;
        }
        else {
            lazyListState1 = lazyListState0;
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            boolean z = false;
            if((v & 1) != 0 && !((s)o1).getDefaultsInvalid()) {
                ((s)o1).skipToGroupEnd();
                if((v1 & 2) != 0) {
                    v2 &= 0xFFFFFF8F;
                }
            }
            else if((v1 & 2) != 0) {
                lazyListState1 = LazyListStateKt.rememberLazyListState(0, 0, ((s)o1), 0, 3);
                v2 &= 0xFFFFFF8F;
            }
            ((s)o1).endDefaults();
            w w0 = SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null);
            boolean z1 = ((s)o1).changedInstance(writeSelectTableItem0);
            if((v2 & 0x380) == 0x100) {
                z = true;
            }
            Object object0 = ((s)o1).rememberedValue();
            if((z1 | z) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.w(writeSelectTableItem0, p0);
                ((s)o1).updateRememberedValue(object0);
            }
            LazyDslKt.LazyColumn(w0, lazyListState1, null, false, null, null, null, false, ((l)object0), ((s)o1), v2 & 0x70 | 6, 0xFC);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new hd.s(v, writeSelectTableItem0, v1, lazyListState1, 14, p0));
        }
    }

    public static final void WriteSelectTableSearchItemList(w w0, String s, WriteSelectTableItem writeSelectTableItem0, LazyListState lazyListState0, p p0, o o0, int v, int v1) {
        int v3;
        LazyListState lazyListState1;
        w w1;
        int v2;
        A.checkNotNullParameter(s, "keyword");
        A.checkNotNullParameter(writeSelectTableItem0, "selectTargetTable");
        A.checkNotNullParameter(p0, "onSelectTable");
        o o1 = ((s)o0).startRestartGroup(0xFC04021B);
        if((v1 & 1) != 0) {
            v2 = v | 6;
            w1 = w0;
        }
        else if((v & 6) == 0) {
            w1 = w0;
            v2 = (((s)o1).changed(w1) ? 4 : 2) | v;
        }
        else {
            w1 = w0;
            v2 = v;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(writeSelectTableItem0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            if((v1 & 8) == 0) {
                lazyListState1 = lazyListState0;
                v3 = ((s)o1).changed(lazyListState1) ? 0x800 : 0x400;
            }
            else {
                lazyListState1 = lazyListState0;
                v3 = 0x400;
            }
            v2 |= v3;
        }
        else {
            lazyListState1 = lazyListState0;
        }
        if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x4000 : 0x2000);
        }
        if((v2 & 9363) != 9362 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            boolean z = false;
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v1 & 1) != 0) {
                    w1 = w.Companion;
                }
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                    lazyListState1 = LazyListStateKt.rememberLazyListState(0, 0, ((s)o1), 0, 3);
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                }
            }
            ((s)o1).endDefaults();
            int v4 = v2 >> 3 & 14;
            a2 a20 = N1.rememberUpdatedState(s, ((s)o1), v4);
            Object object0 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = N1.derivedStateOf(new u(1, writeSelectTableItem0, a20));
                ((s)o1).updateRememberedValue(object0);
            }
            if(((List)((a2)object0).getValue()).isEmpty()) {
                ((s)o1).startReplaceGroup(1450736572);
                y.a(s, ((s)o1), v4);
            }
            else {
                ((s)o1).startReplaceGroup(1450794542);
                w w2 = SizeKt.fillMaxSize$default(w1, 0.0f, 1, null);
                if((0xE000 & v2) == 0x4000) {
                    z = true;
                }
                Object object1 = ((s)o1).rememberedValue();
                if(z || object1 == n0.getEmpty()) {
                    object1 = new net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.w(1, p0, ((a2)object0));
                    ((s)o1).updateRememberedValue(object1);
                }
                LazyDslKt.LazyColumn(w2, lazyListState1, null, false, null, null, null, false, ((l)object1), ((s)o1), v2 >> 6 & 0x70, 0xFC);
            }
            ((s)o1).endReplaceGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new r0(w1, s, writeSelectTableItem0, lazyListState1, p0, v, v1));
        }
    }

    public static final void a(String s, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x13E53FA7);
        if((((v & 6) == 0 ? (((s)o1).changed(s) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            t t0 = w.Companion;
            w w0 = SizeKt.fillMaxSize$default(t0, 0.0f, 1, null);
            Arrangement arrangement0 = Arrangement.INSTANCE;
            d d0 = g.Companion;
            n0 n00 = F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), o1, 0);
            int v1 = k.getCurrentCompositeKeyHash(o1, 0);
            androidx.compose.runtime.F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = androidx.compose.ui.n.materializeModifier(((s)o1), w0);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v1)) {
                z.w(v1, ((s)o2), v1, p0);
            }
            Updater.set-impl(((s)o2), w1, f1.getSetModifier());
            H h0 = H.INSTANCE;
            s s1 = (s)o1;
            i1.Spacer(G.weight$default(h0, t0, 4.0f, false, 2, null), s1, 0);
            w w2 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), 18.0f, 0.0f, 2, null);
            n0 n01 = F.columnMeasurePolicy(arrangement0.getTop(), d0.getCenterHorizontally(), s1, 0x30);
            int v2 = k.getCurrentCompositeKeyHash(s1, 0);
            androidx.compose.runtime.F f2 = s1.getCurrentCompositionLocalMap();
            w w3 = androidx.compose.ui.n.materializeModifier(s1, w2);
            a a1 = f1.getConstructor();
            if(s1.getApplier() == null) {
                k.invalidApplier();
            }
            s1.startReusableNode();
            if(s1.getInserting()) {
                s1.createNode(a1);
            }
            else {
                s1.useNode();
            }
            p p1 = z.e(f1, s1, n01, s1, f2);
            if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v2)) {
                z.w(v2, s1, v2, p1);
            }
            Updater.set-impl(s1, w3, f1.getSetModifier());
            ImageKt.Image(Z.g.painterResource(S0.ico_56_search, s1, 0), Z.k.stringResource(Z0.search, s1, 0), null, null, null, 0.0f, null, s1, 0, 0x7C);
            w w4 = PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 12.0f, 0.0f, 0.0f, 13, null);
            s1.startReplaceGroup(1044065296);
            e e0 = new e(0, 1, null);
            c c0 = c.INSTANCE;
            int v3 = e0.pushStyle(new S(c0.getColors(s1, 6).getTypeRed(s1, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 0xFFFE, null));
            try {
                e0.append(s);
            }
            catch(Throwable throwable0) {
                e0.pop(v3);
                throw throwable0;
            }
            e0.pop(v3);
            e0.append(Z.k.stringResource(Z0.WriteSelectTableSearchBar_search_empty, s1, 0));
            i i0 = e0.toAnnotatedString();
            s1.endReplaceGroup();
            int v4 = x.Companion.getCenter-e0LSkKk();
            long v5 = c0.getColors(s1, 6).getType2(s1, 0);
            k0 k00 = c0.getTypography(s1, 6).getBody3();
            TextKt.Text-IbK3jfQ(i0, w4, v5, 0L, null, null, null, 0L, null, x.box-impl(v4), 0L, 0, false, 0, 0, null, null, k00, s1, 0x30, 0, 0x1FDF8);
            s1.endNode();
            i1.Spacer(G.weight$default(h0, t0, 6.0f, false, 2, null), s1, 0);
            s1.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.o(s, v, 6));
        }
    }

    public static final void access$EmptySearchContent(String s, o o0, int v) {
        y.a(s, o0, v);
    }

    public static final void b(LazyListScope lazyListScope0, WriteSelectTableListType writeSelectTableListType0, List list0, boolean z, p p0) {
        LazyListScope.item$default(lazyListScope0, null, null, b.composableLambdaInstance(0x6F71FD7D, true, new Vc.f(writeSelectTableListType0, z, list0, p0)), 3, null);
    }
}

