package net.daum.android.cafe.v5.presentation.screen.drawer.composable;

import U7.l;
import Vc.V;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.jvm.internal.A;

public abstract class h {
    public static final void SideMenuFilteredList(w w0, List list0, boolean z, l l0, LazyListState lazyListState0, o o0, int v, int v1) {
        int v3;
        LazyListState lazyListState1;
        w w1;
        int v2;
        A.checkNotNullParameter(list0, "tableList");
        A.checkNotNullParameter(l0, "onDrawerAction");
        o o1 = ((s)o0).startRestartGroup(0x94C4F030);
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
            v2 |= (((s)o1).changedInstance(list0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            if((v1 & 16) == 0) {
                lazyListState1 = lazyListState0;
                v3 = ((s)o1).changed(lazyListState1) ? 0x4000 : 0x2000;
            }
            else {
                lazyListState1 = lazyListState0;
                v3 = 0x2000;
            }
            v2 |= v3;
        }
        else {
            lazyListState1 = lazyListState0;
        }
        if((v2 & 9363) != 9362 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            int v4 = 0;
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v1 & 1) != 0) {
                    w1 = w.Companion;
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                    lazyListState1 = LazyListStateKt.rememberLazyListState(0, 0, ((s)o1), 0, 3);
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
            }
            ((s)o1).endDefaults();
            w w2 = PaddingKt.padding-qDBjuR0$default(w1, 0.0f, 10.0f, 0.0f, 0.0f, 13, null);
            boolean z1 = ((s)o1).changedInstance(list0);
            if((v2 & 0x1C00) == 0x800) {
                v4 = 1;
            }
            Object object0 = ((s)o1).rememberedValue();
            if((z1 | (v2 & 0x380) == 0x100 | v4) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new V(list0, z, l0);
                ((s)o1).updateRememberedValue(object0);
            }
            LazyDslKt.LazyColumn(w2, lazyListState1, null, false, null, null, null, false, ((l)object0), ((s)o1), v2 >> 9 & 0x70, 0xFC);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.composable.common.h(w1, list0, z, l0, lazyListState1, v, v1, 2));
        }
    }
}

