package net.daum.android.cafe.external.editor;

import android.content.Context;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.w;
import coil.compose.r;
import coil.request.ImageRequest.Builder;
import coil.request.l;
import com.kakao.kandinsky.delegate.ImageLibrary;
import g0.A;

public final class b implements ImageLibrary {
    public static final int $stable;

    public b() {
        super();
    }

    @Override  // com.kakao.kandinsky.delegate.ImageLibrary
    public void AsyncImage-v934gDM(Object object0, A a0, String s, w w0, g g0, B b0, o o0, int v) {
        l l0;
        kotlin.jvm.internal.A.checkNotNullParameter(w0, "modifier");
        kotlin.jvm.internal.A.checkNotNullParameter(g0, "alignment");
        kotlin.jvm.internal.A.checkNotNullParameter(b0, "contentScale");
        o o1 = ((s)o0).startRestartGroup(0x4021FF07);
        int v1 = (v & 6) == 0 ? (((v & 8) == 0 ? ((s)o1).changed(object0) : ((s)o1).changedInstance(object0)) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(a0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changed(s) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changed(w0) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (((s)o1).changed(g0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v1 |= (((s)o1).changed(b0) ? 0x20000 : 0x10000);
        }
        if((74899 & v1) != 74898 || !((s)o1).getSkipping()) {
            if(a0 == null) {
                ((s)o1).startReplaceGroup(0x343113BF);
                ((s)o1).endReplaceGroup();
                l0 = null;
            }
            else {
                ((s)o1).startReplaceGroup(0x343113C0);
                long v2 = a0.unbox-impl();
                l l1 = new ImageRequest.Builder(((Context)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext()))).data(object0).size(A.getWidth-impl(v2), A.getHeight-impl(v2)).build();
                ((s)o1).endReplaceGroup();
                l0 = l1;
            }
            r.AsyncImage-3HmZ8SU(l0, s, w0, null, null, g0, b0, 0.0f, null, 0, o1, v1 >> 3 & 0x3F0 | 0x70000 & v1 << 3 | v1 << 3 & 0x380000, 920);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new a(this, object0, a0, s, w0, g0, b0, v, 0));
        }
    }
}

