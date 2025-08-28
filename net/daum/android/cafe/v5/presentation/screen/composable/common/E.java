package net.daum.android.cafe.v5.presentation.screen.composable.common;

import B.j;
import B.k;
import android.content.Context;
import androidx.compose.foundation.p;
import androidx.compose.foundation.r;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.draw.f;
import androidx.compose.ui.graphics.m1;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.w;
import bd.c;
import coil.decode.v;
import coil.request.ImageRequest.Builder;
import k2.b;

public abstract class e {
    public static final void CafeAsyncImage(w w0, Object object0, Integer integer0, String s, boolean z, B b0, r r0, w1 w10, b b1, o o0, int v, int v1) {
        w1 w11;
        w w2;
        boolean z2;
        r r1;
        B b2;
        w1 w13;
        boolean z1;
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x86E4EB91);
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
            v2 |= (((s)o1).changedInstance(object0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(integer0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x800 : 0x400);
        }
        if((16 & v1) != 0) {
            v2 |= 0x6000;
            z1 = z;
        }
        else if((v & 0x6000) == 0) {
            z1 = z;
            v2 |= (((s)o1).changed(z1) ? 0x4000 : 0x2000);
        }
        else {
            z1 = z;
        }
        if((0x20 & v1) != 0) {
            v2 |= 0x30000;
        }
        else if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changed(b0) ? 0x20000 : 0x10000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((s)o1).changed(r0) ? 0x100000 : 0x80000);
        }
        if((0x80 & v1) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o1).changed(w10) ? 0x800000 : 0x400000);
        }
        if((0x100 & v1) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((s)o1).changedInstance(b1) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v2) != 0x2492492 || !((s)o1).getSkipping()) {
            if((v1 & 1) != 0) {
                w1 = w.Companion;
            }
            if((16 & v1) != 0) {
                z1 = true;
            }
            B b3 = (0x20 & v1) == 0 ? b0 : B.Companion.getCrop();
            r r2 = (v1 & 0x40) == 0 ? r0 : null;
            w1 w12 = (0x80 & v1) == 0 ? w10 : m1.getRectangleShape();
            b b4 = (0x100 & v1) == 0 ? b1 : null;
            Context context0 = (Context)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext());
            w w3 = f.clip(w1, w12);
            if(r2 != null) {
                w3 = p.border(w3, r2, w12);
            }
            ImageRequest.Builder imageRequest$Builder0 = new ImageRequest.Builder(context0).crossfade(true).data(object0);
            if(z1) {
                w13 = w12;
                imageRequest$Builder0.decoderFactory(new v(false, 1, null));
            }
            else {
                w13 = w12;
            }
            if(integer0 != null) {
                imageRequest$Builder0.placeholder(((int)integer0));
                imageRequest$Builder0.error(((int)integer0));
            }
            if(b4 != null) {
                imageRequest$Builder0.transformations(new b[]{b4});
            }
            coil.compose.r.AsyncImage-3HmZ8SU(imageRequest$Builder0.build(), s, w3, null, null, null, b3, 0.0f, null, 0, ((s)o1), v2 >> 6 & 0x70 | v2 << 3 & 0x380000, 952);
            r1 = r2;
            z2 = z1;
            w11 = w13;
            b2 = b3;
            w2 = w1;
        }
        else {
            ((s)o1).skipToGroupEnd();
            b2 = b0;
            r1 = r0;
            z2 = z1;
            w2 = w1;
            w11 = w10;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new c(w2, object0, integer0, s, z2, b2, r1, w11, v, v1));
        }
    }

    public static final void CafeCircleAsyncImage(w w0, Object object0, Integer integer0, boolean z, String s, B b0, r r0, o o0, int v, int v1) {
        boolean z1;
        w w1;
        r r1;
        B b1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xE734E951);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(object0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(integer0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
            b1 = b0;
        }
        else if((0x30000 & v) == 0) {
            b1 = b0;
            v2 |= (((s)o1).changed(b1) ? 0x20000 : 0x10000);
        }
        else {
            b1 = b0;
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
            r1 = r0;
        }
        else if((0x180000 & v) == 0) {
            r1 = r0;
            v2 |= (((s)o1).changed(r1) ? 0x100000 : 0x80000);
        }
        else {
            r1 = r0;
        }
        if((0x92493 & v2) != 0x92492 || !((s)o1).getSkipping()) {
            w1 = (v1 & 1) == 0 ? w0 : w.Companion;
            boolean z2 = (v1 & 8) == 0 ? z : true;
            B b2 = (v1 & 0x20) == 0 ? b1 : B.Companion.getCrop();
            r r2 = (v1 & 0x40) == 0 ? r1 : null;
            e.CafeAsyncImage(w1, object0, integer0, s, z2, b2, r2, k.getCircleShape(), null, o1, v2 & 0x3FE | v2 >> 3 & 0x1C00 | 0xE000 & v2 << 3 | 0x70000 & v2 | v2 & 0x380000, 0x100);
            b1 = b2;
            r1 = r2;
            z1 = z2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            z1 = z;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Wc.c(w1, object0, integer0, z1, s, b1, r1, v, v1, 4));
        }
    }

    public static final r getDefaultImageBorder(o o0, int v) {
        return androidx.compose.foundation.s.BorderStroke-cXLIe8U(0.6f, ud.c.INSTANCE.getColors(o0, 6).getLineThum(o0, 0));
    }

    public static final j getDefaultImageBorderShape() {
        return k.RoundedCornerShape-0680j_4(4.0f);
    }
}

