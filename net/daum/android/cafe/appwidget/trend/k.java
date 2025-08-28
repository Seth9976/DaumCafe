package net.daum.android.cafe.appwidget.trend;

import Vc.v0;
import Vc.w0;
import a1.d;
import a1.f;
import android.annotation.SuppressLint;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader.TileMode;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.glance.B;
import androidx.glance.ImageKt;
import androidx.glance.appwidget.action.l;
import androidx.glance.layout.BoxKt;
import androidx.glance.layout.PaddingKt;
import androidx.glance.layout.RowKt;
import androidx.glance.layout.SpacerKt;
import androidx.glance.layout.v;
import androidx.glance.m;
import androidx.glance.y;
import g0.q;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.activity.search.main.j;
import net.daum.android.cafe.appwidget.popular.WidgetSchemeTabAction;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem.Keyword;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem;

public abstract class k {
    @SuppressLint({"RestrictedApi"})
    public static final void TrendKeywordListItem(int v, Keyword homeTrendKeywordItem$Keyword0, boolean z, int v1, o o0, int v2, int v3) {
        boolean z1;
        A.checkNotNullParameter(homeTrendKeywordItem$Keyword0, "keyword");
        o o1 = ((s)o0).startRestartGroup(1812700139);
        int v4 = (v2 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v2 : v2;
        if((v2 & 0x30) == 0) {
            v4 |= (((s)o1).changed(homeTrendKeywordItem$Keyword0) ? 0x20 : 16);
        }
        if((v3 & 4) != 0) {
            v4 |= 0x180;
        }
        else if((v2 & 0x180) == 0) {
            v4 |= (((s)o1).changed(z) ? 0x100 : 0x80);
        }
        if((v2 & 0xC00) == 0) {
            v4 |= (((s)o1).changed(v1) ? 0x800 : 0x400);
        }
        if((v4 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            boolean z2 = (v3 & 4) == 0 ? z : false;
            BoxKt.Box(PaddingKt.padding-qDBjuR0$default(y.Companion, 0.0f, 0.0f, 0.0f, ((float)v1), 7, null), null, b.rememberComposableLambda(-870819251, true, new j(homeTrendKeywordItem$Keyword0, v, z2), o1, 54), o1, 0x180, 2);
            z1 = z2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            z1 = z;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new g(v, homeTrendKeywordItem$Keyword0, z1, v1, v2, v3));
        }
    }

    @SuppressLint({"RestrictedApi"})
    public static final void TrendWidgetList(HomeTrendKeywordItem homeTrendKeywordItem0, o o0, int v) {
        A.checkNotNullParameter(homeTrendKeywordItem0, "trendKeywordItem");
        o o1 = ((s)o0).startRestartGroup(0x51E0052);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(homeTrendKeywordItem0) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            long v1 = ((q)((s)o1).consume(m.getLocalSize())).unbox-impl();
            int v2 = (int)q.getWidth-D9Ej5fM(v1);
            int v3 = (int)q.getHeight-D9Ej5fM(v1);
            boolean z = new Z7.q(110, 0xFA).contains(v2) && new Z7.q(0x7D, 0xFA).contains(v3);
            boolean z1 = g0.j.compareTo-0680j_4(q.getWidth-D9Ej5fM(v1), 250.0f) >= 0 && new Z7.q(0x7D, 0xFA).contains(v3);
            boolean z2 = g0.j.compareTo-0680j_4(q.getWidth-D9Ej5fM(v1), 250.0f) >= 0 && g0.j.compareTo-0680j_4(q.getHeight-D9Ej5fM(v1), 250.0f) >= 0;
            if(g0.j.compareTo-0680j_4(q.getWidth-D9Ej5fM(v1), 110.0f) >= 0 || g0.j.compareTo-0680j_4(q.getHeight-D9Ej5fM(v1), 125.0f) >= 0) {
                ((s)o1).startReplaceGroup(0x359F8DA8);
                BoxKt.Box(v.fillMaxHeight(v.fillMaxWidth(y.Companion)), null, b.rememberComposableLambda(0xB16FAC90, true, new h(v2, v3, z, z1, z2, homeTrendKeywordItem0), ((s)o1), 54), ((s)o1), 0x180, 2);
            }
            else {
                ((s)o1).startReplaceGroup(0x359F7DBC);
                k.d(v2, v3, ((s)o1), 0);
            }
            ((s)o1).endReplaceGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Ad.b(homeTrendKeywordItem0, v, 10));
        }
    }

    public static final void a(boolean z, boolean z1, boolean z2, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x212EFD6D);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(z1) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changed(z2) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            if(z) {
                ((s)o1).startReplaceGroup(0x91656579);
                BoxKt.Box(PaddingKt.padding-VpY3zN4$default(v.fillMaxWidth(y.Companion), 0.0f, 14.0f, 1, null), null, a.INSTANCE.getLambda$1205782339$app_prodRelease(), ((s)o1), 0x180, 2);
            }
            else if(z1) {
                ((s)o1).startReplaceGroup(-1855616900);
                SpacerKt.Spacer(v.height-3ABfNKs(y.Companion, 11.0f), ((s)o1), 0, 0);
            }
            else if(z2) {
                ((s)o1).startReplaceGroup(0x9165909C);
                SpacerKt.Spacer(v.height-3ABfNKs(y.Companion, 10.0f), ((s)o1), 0, 0);
            }
            else {
                ((s)o1).startReplaceGroup(0x9AEB6AD5);
            }
            ((s)o1).endReplaceGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new e(z, z1, z2, v));
        }
    }

    public static final void b(boolean z, HomeTrendKeywordItem homeTrendKeywordItem0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x85D0A7BF);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(homeTrendKeywordItem0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            y y0 = v.fillMaxWidth(y.Companion);
            f f0 = a1.g.actionParametersOf(new a1.e[]{new d("daumcafe").to("daumcafe://searchtop?type=trend")});
            y y1 = a1.b.clickable(y0, l.actionRunCallback(WidgetSchemeTabAction.class, f0));
            androidx.compose.runtime.internal.a a0 = b.rememberComposableLambda(2089021987, true, new v0(z, homeTrendKeywordItem0, 3), o1, 54);
            RowKt.Row-lMAjyxE(y1, 0, androidx.glance.layout.f.Companion.getCenterVertically-mnfRV0w(), a0, o1, 0xC00, 2);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new w0(z, homeTrendKeywordItem0, v, 2));
        }
    }

    public static final void c(List list0, int v, boolean z, boolean z1, o o0, int v1, int v2) {
        boolean z3;
        boolean z2;
        int v5;
        o o1 = ((s)o0).startRestartGroup(0x6F9A4971);
        int v3 = (v1 & 6) == 0 ? (((s)o1).changedInstance(list0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changed(z) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(z1) ? 0x800 : 0x400);
        }
        if((v3 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            boolean z4 = (v2 & 4) == 0 ? z : false;
            boolean z5 = (v2 & 8) == 0 ? z1 : false;
            List list1 = h0.listOf(new Integer[]{S0.widget_num_1, S0.widget_num_2, S0.widget_num_3, S0.widget_num_4, S0.widget_num_5});
            List list2 = h0.listOf(new Integer[]{S0.widget_num_4, S0.widget_num_5, S0.widget_num_6});
            List list3 = h0.listOf(new Integer[]{S0.widget_num_wide_6, S0.widget_num_wide_7, S0.widget_num_wide_8, S0.widget_num_wide_9, S0.widget_num_wide_10});
            int v4 = 0;
            for(Object object0: list0) {
                if(v4 < 0) {
                    h0.throwIndexOverflow();
                }
                boolean z6 = v4 == h0.getLastIndex(list0);
                if(!z5 || !z4) {
                    v5 = z5 || !z4 ? ((Number)list1.get(v4)).intValue() : ((Number)list2.get(v4)).intValue();
                }
                else {
                    v5 = ((Number)list3.get(v4)).intValue();
                }
                k.TrendKeywordListItem(v5, ((Keyword)object0), z5, (z6 ? 0 : v), o1, v3 >> 3 & 0x380, 0);
                ++v4;
            }
            z2 = z4;
            z3 = z5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            z2 = z;
            z3 = z1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.appwidget.trend.f(list0, v, z2, z3, v1, v2));
        }
    }

    public static final void d(int v, int v1, o o0, int v2) {
        o o1 = ((s)o0).startRestartGroup(0x5A8CCA18);
        int v3 = (v2 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v2 : v2;
        if((v2 & 0x30) == 0) {
            v3 |= (((s)o1).changed(v1) ? 0x20 : 16);
        }
        if((v3 & 19) != 18 || !((s)o1).getSkipping()) {
            BoxKt.Box(v.fillMaxHeight(v.fillMaxWidth(y.Companion)), null, b.rememberComposableLambda(-874901002, true, new Wc.s(v, v1, 2), o1, 54), o1, 0x180, 2);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.activity.search.main.k(v, v1, v2, 1));
        }
    }

    public static final String getTrendPageScheme() [...] // Inlined contents

    public static final B getWidgetBackground(int v, int v1, o o0, int v2) {
        int v3 = Color.parseColor("#E63E48");
        int v4 = Color.parseColor("#EF4D56");
        Bitmap bitmap0 = Bitmap.createBitmap(v, v1, Bitmap.Config.ARGB_8888);
        Canvas canvas0 = new Canvas(bitmap0);
        Paint paint0 = new Paint();
        paint0.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, ((float)v1), v3, v4, Shader.TileMode.CLAMP));
        canvas0.drawRect(0.0f, 0.0f, ((float)v), ((float)v1), paint0);
        return ImageKt.ImageProvider(bitmap0);
    }
}

