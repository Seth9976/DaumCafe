package net.daum.android.cafe.appwidget.popular;

import U7.r;
import Vc.v0;
import Vc.w0;
import a1.b;
import a1.d;
import a1.e;
import a1.f;
import a1.g;
import android.annotation.SuppressLint;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.contentcapture.a;
import androidx.glance.appwidget.action.l;
import androidx.glance.appwidget.lazy.j;
import androidx.glance.c;
import androidx.glance.layout.ColumnKt;
import androidx.glance.layout.PaddingKt;
import androidx.glance.layout.RowKt;
import androidx.glance.layout.v;
import androidx.glance.y;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.model.popular.PopularCard;
import net.daum.android.cafe.model.popular.PopularContent;
import net.daum.android.cafe.model.popular.PopularPage;

public abstract class PopularWidgetComposeKt {
    @SuppressLint({"RestrictedApi"})
    public static final void PopularCardItem(PopularContent popularContent0, boolean z, o o0, int v) {
        A.checkNotNullParameter(popularContent0, "content");
        o o1 = ((s)o0).startRestartGroup(0x2904BE33);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(popularContent0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            y y0 = v.fillMaxWidth(y.Companion);
            d d0 = new d("daumcafe");
            StringBuilder stringBuilder0 = a.w("daumcafe://popular?grpcode=", popularContent0.getGrpcode(), "&fldid=", popularContent0.getFldid(), "&dataid=");
            stringBuilder0.append(popularContent0.getDataid());
            f f0 = g.actionParametersOf(new e[]{d0.to(stringBuilder0.toString())});
            y y1 = PaddingKt.padding-VpY3zN4$default(b.clickable(y0, l.actionRunCallback(WidgetSchemeTabAction.class, f0)), 0.0f, ((float)(z ? 12 : 6)), 1, null);
            androidx.compose.runtime.internal.a a0 = androidx.compose.runtime.internal.b.rememberComposableLambda(-213735089, true, new v0(popularContent0, z, 2), o1, 54);
            RowKt.Row-lMAjyxE(y1, 0, androidx.glance.layout.f.Companion.getCenterVertically-mnfRV0w(), a0, o1, 0xC00, 2);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new w0(popularContent0, z, v, 1));
        }
    }

    @SuppressLint({"RestrictedApi"})
    public static final void PopularWidgetList(PopularPage popularPage0, o o0, int v) {
        A.checkNotNullParameter(popularPage0, "popularPage");
        o o1 = ((s)o0).startRestartGroup(1654503818);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(popularPage0) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            ColumnKt.Column-K4GKKTE(c.background(PaddingKt.padding-VpY3zN4$default(PaddingKt.padding-qDBjuR0$default(v.fillMaxWidth(y.Companion), 0.0f, 12.0f, 0.0f, 8.0f, 5, null), 8.0f, 0.0f, 2, null), Q0.bg_1_white), 0, 0, androidx.compose.runtime.internal.b.rememberComposableLambda(-945084800, true, new net.daum.android.cafe.appwidget.popular.e(popularPage0, 0), o1, 54), o1, 0xC00, 6);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Ad.b(popularPage0, v, 8));
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u00020\u0004H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "T", "index", "", "invoke", "(I)Ljava/lang/Long;", "androidx/glance/appwidget/lazy/LazyListKt$items$2"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        public final class net.daum.android.cafe.appwidget.popular.PopularWidgetComposeKt.PopularWidgetList.lambda.4.lambda.3.lambda.2..inlined.items.default.1 extends Lambda implements U7.l {
            final List $items;

            public net.daum.android.cafe.appwidget.popular.PopularWidgetComposeKt.PopularWidgetList.lambda.4.lambda.3.lambda.2..inlined.items.default.1(List list0) {
                this.$items = list0;
                super(1);
            }

            public final Long invoke(int v) {
                this.$items.get(v);
                return 0x8000000000000000L;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }


        @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u000B¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "Landroidx/glance/appwidget/lazy/LazyItemScope;", "it", "", "invoke", "(Landroidx/glance/appwidget/lazy/LazyItemScope;ILandroidx/compose/runtime/Composer;I)V", "androidx/glance/appwidget/lazy/LazyListKt$items$3"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        public final class net.daum.android.cafe.appwidget.popular.PopularWidgetComposeKt.PopularWidgetList.lambda.4.lambda.3.lambda.2..inlined.items.default.2 extends Lambda implements r {
            final boolean $isWide$inlined;
            final List $items;

            public net.daum.android.cafe.appwidget.popular.PopularWidgetComposeKt.PopularWidgetList.lambda.4.lambda.3.lambda.2..inlined.items.default.2(List list0, boolean z) {
                this.$items = list0;
                this.$isWide$inlined = z;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(((j)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(j j0, int v, o o0, int v1) {
                int v2 = (v1 & 6) == 0 ? (((s)o0).changed(j0) ? 4 : 2) | v1 : v1;
                if((v1 & 0x30) == 0) {
                    v2 |= (((s)o0).changed(v) ? 0x20 : 16);
                }
                if((v2 & 0x93) == 0x92 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                PopularCard popularCard0 = (PopularCard)this.$items.get(v);
                ((s)o0).startReplaceGroup(1080941090);
                PopularWidgetComposeKt.PopularCardItem(popularCard0.getContent(), this.$isWide$inlined, ((s)o0), 0);
                ((s)o0).endReplaceGroup();
            }
        }

    }
}

