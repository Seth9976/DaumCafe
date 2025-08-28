package Fa;

import A9.c;
import Nb.d;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.Spanned;
import androidx.compose.animation.j0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.G;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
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
import androidx.compose.ui.t;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import com.kakao.keditor.plugin.pluginspec.image.ImagePluginSpec;
import com.kakao.keditor.plugin.pluginspec.video.VideoPluginSpec;
import java.util.List;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.external.editor.i;
import net.daum.android.cafe.v5.presentation.model.RecommendTable;
import net.daum.android.cafe.v5.presentation.model.RecommendTablePost;
import net.daum.android.cafe.v5.presentation.screen.composable.common.E0;
import net.daum.android.cafe.v5.presentation.screen.composable.common.K;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.I;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.J;
import u0.h;

public final class v implements q {
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public v(Object object0, int v, Object object1, Object object2) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        this.e = object2;
        super();
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((G)object0), "$this$PopularCard");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                w w7 = PaddingKt.padding(((w)this.c), ((O0)this.d));
                n0 n04 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), g.Companion.getTop(), ((o)object1), 0);
                int v5 = k.getCurrentCompositeKeyHash(((o)object1), 0);
                F f5 = ((s)(((o)object1))).getCurrentCompositionLocalMap();
                w w8 = n.materializeModifier(((s)(((o)object1))), w7);
                f f6 = androidx.compose.ui.node.g.Companion;
                a a4 = f6.getConstructor();
                if(((s)(((o)object1))).getApplier() == null) {
                    k.invalidApplier();
                }
                ((s)(((o)object1))).startReusableNode();
                if(((s)(((o)object1))).getInserting()) {
                    ((s)(((o)object1))).createNode(a4);
                }
                else {
                    ((s)(((o)object1))).useNode();
                }
                o o0 = Updater.constructor-impl(((s)(((o)object1))));
                p p4 = z.e(f6, o0, n04, o0, f5);
                if(((s)o0).getInserting() || !A.areEqual(((s)o0).rememberedValue(), v5)) {
                    z.w(v5, ((s)o0), v5, p4);
                }
                Updater.set-impl(((s)o0), w8, f6.getSetModifier());
                ((q)this.e).invoke(Y0.INSTANCE, ((s)(((o)object1))), 6);
                ((s)(((o)object1))).endNode();
                return L.INSTANCE;
            }
            case 1: {
                d d1 = new d(1, ((long)(((Long)object2))), ((ImagePluginSpec)this.e));
                Intent intent0 = ((net.daum.android.cafe.external.editor.f)(((i)this.c))).newIntent(((Activity)this.d), ((int)(((Integer)object0))), ((int)(((Integer)object1))), d1);
                int v6 = ((ImagePluginSpec)this.e).getPickerRequestCode();
                ((Activity)this.d).startActivityForResult(intent0, v6);
                return L.INSTANCE;
            }
            case 2: {
                d d2 = new d(2, ((long)(((Long)object2))), ((VideoPluginSpec)this.e));
                Intent intent1 = ((net.daum.android.cafe.external.editor.f)(((i)this.c))).newIntent(((Activity)this.d), ((int)(((Integer)object0))), ((int)(((Integer)object1))), d2);
                int v7 = ((VideoPluginSpec)this.e).getPickerRequestCode();
                ((Activity)this.d).startActivityForResult(intent1, v7);
                return L.INSTANCE;
            }
            case 3: {
                ((Integer)object2).intValue();
                A.checkNotNullParameter(((w)object0), "$this$composed");
                ((s)(((o)object1))).startReplaceGroup(0xB904144F);
                List list0 = (List)this.c;
                boolean z1 = ((s)(((o)object1))).changedInstance(list0);
                Context context0 = (Context)this.d;
                boolean z2 = ((s)(((o)object1))).changedInstance(context0);
                l l0 = (l)this.e;
                boolean z3 = ((s)(((o)object1))).changed(l0);
                Object object3 = ((s)(((o)object1))).rememberedValue();
                if((z1 | z2 | z3) != 0 || object3 == o.Companion.getEmpty()) {
                    object3 = new Nb.f(list0, 14, context0, l0);
                    ((s)(((o)object1))).updateRememberedValue(object3);
                }
                Object object4 = androidx.compose.ui.semantics.q.clearAndSetSemantics(((w)object0), ((l)object3));
                ((s)(((o)object1))).endReplaceGroup();
                return object4;
            }
            case 4: {
                ((Integer)object2).intValue();
                A.checkNotNullParameter(((w)object0), "$this$composed");
                ((s)(((o)object1))).startReplaceGroup(0xE8DBD87D);
                Object object5 = ((w)object0).then(ClickableKt.clickable-XHw0xAI$default(((w)object0), false, ((String)this.c), ((androidx.compose.ui.semantics.l)this.d), ((a)this.e), 1, null));
                ((s)(((o)object1))).endReplaceGroup();
                return object5;
            }
            case 5: {
                int v8 = (int)(((Integer)object2));
                A.checkNotNullParameter(((X0)object0), "$this$BottomTabBarContent");
                if((v8 & 6) == 0) {
                    v8 |= (((s)(((o)object1))).changed(((X0)object0)) ? 4 : 2);
                }
                if((v8 & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                E0.CafeSubTabBarQuickButton(((net.daum.android.cafe.v5.domain.feature.d)this.c).isVisible(), ((net.daum.android.cafe.v5.domain.feature.d)this.c).isQuickBadgeOn(), ((a)this.d), ((o)object1), 0);
                ((q)this.e).invoke(((X0)object0), ((o)object1), ((int)(v8 & 14)));
                return L.INSTANCE;
            }
            case 6: {
                int v9 = (int)(((Integer)object2));
                A.checkNotNullParameter(((p)object0), "innerTextField");
                if((v9 & 6) == 0) {
                    v9 |= (((s)(((o)object1))).changedInstance(((p)object0)) ? 4 : 2);
                }
                if((v9 & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                androidx.compose.runtime.internal.a a5 = b.rememberComposableLambda(0x1727A445, true, new c(((p)this.d), 11, ((Y)this.e), ((p)object0)), ((o)object1), 54);
                TextKt.ProvideTextStyle(((k0)this.c), a5, ((o)object1), 0x30);
                return L.INSTANCE;
            }
            case 7: {
                ((Integer)object2).intValue();
                A.checkNotNullParameter(((RecommendTable)object0), "it");
                t t1 = w.Companion;
                n0 n05 = androidx.compose.foundation.layout.F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), ((o)object1), 0);
                int v10 = k.getCurrentCompositeKeyHash(((o)object1), 0);
                s s1 = (s)(((o)object1));
                F f7 = s1.getCurrentCompositionLocalMap();
                w w9 = n.materializeModifier(s1, t1);
                f f8 = androidx.compose.ui.node.g.Companion;
                a a6 = f8.getConstructor();
                if(s1.getApplier() == null) {
                    k.invalidApplier();
                }
                s1.startReusableNode();
                if(s1.getInserting()) {
                    s1.createNode(a6);
                }
                else {
                    s1.useNode();
                }
                p p5 = z.e(f8, s1, n05, s1, f7);
                if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v10)) {
                    z.w(v10, s1, v10, p5);
                }
                Updater.set-impl(s1, w9, f8.getSetModifier());
                w w10 = SizeKt.fillMaxWidth$default(PaddingKt.padding-VpY3zN4(t1, 15.0f, 15.5f), 0.0f, 1, null);
                String s2 = ((RecommendTable)object0).getName();
                String s3 = ((RecommendTable)object0).getIntroduction();
                l l1 = (l)this.c;
                boolean z4 = s1.changed(l1);
                boolean z5 = s1.changedInstance(((RecommendTable)object0));
                Object object6 = s1.rememberedValue();
                if((z4 | z5) != 0 || object6 == o.Companion.getEmpty()) {
                    object6 = new net.daum.android.cafe.activity.select.fragment.adapter.type.a(22, l1, ((RecommendTable)object0));
                    s1.updateRememberedValue(object6);
                }
                J.RecommendTableGroupTitle(w10, s2, s3, ((a)object6), s1, 6, 0);
                K.CafeSimpleLineDivider-aM-cp0Q(SizeKt.fillMaxWidth$default(PaddingKt.padding-qDBjuR0$default(t1, 0.0f, 0.0f, 0.0f, 8.0f, 7, null), 0.0f, 1, null), 0L, 0.0f, s1, 6, 6);
                s1.startReplaceGroup(0x58B66803);
                int v11 = 0;
                for(Object object7: ((RecommendTable)object0).posts()) {
                    if(v11 < 0) {
                        h0.throwIndexOverflow();
                    }
                    w w11 = SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null);
                    l l2 = (l)this.d;
                    boolean z6 = s1.changed(l2);
                    boolean z7 = s1.changedInstance(((RecommendTablePost)object7));
                    net.daum.android.cafe.external.tiara.n n0 = (net.daum.android.cafe.external.tiara.n)this.e;
                    boolean z8 = s1.changed(n0);
                    boolean z9 = s1.changed(v11);
                    Object object8 = s1.rememberedValue();
                    if((z6 | z7 | z8 | z9) != 0 || object8 == o.Companion.getEmpty()) {
                        object8 = new I(l2, ((RecommendTablePost)object7), n0, v11);
                        s1.updateRememberedValue(object8);
                    }
                    J.RecommendTopicTableListItem(PaddingKt.padding-VpY3zN4(net.daum.android.cafe.extension.I.buttonClickable-Vn3bF5k$default(w11, null, null, ((a)object8), 3, null), 15.0f, 8.0f), ((RecommendTablePost)object7), s1, 0, 0);
                    ++v11;
                }
                boolean z10 = !z.B(s1);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((G)object0), "$this$CafeBottomSheetScaffold");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                t t0 = w.Companion;
                w w0 = SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null);
                ud.c c0 = ud.c.INSTANCE;
                w w1 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(w0, c0.getColors(((o)object1), 6).getBg1White(((o)object1), 0), null, 2, null), 18.0f, 24.0f);
                androidx.compose.ui.d d0 = g.Companion;
                Arrangement arrangement0 = Arrangement.INSTANCE;
                n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(arrangement0.spacedBy-0680j_4(31.0f), d0.getCenterHorizontally(), ((o)object1), 54);
                int v = k.getCurrentCompositeKeyHash(((o)object1), 0);
                s s0 = (s)(((o)object1));
                F f0 = s0.getCurrentCompositionLocalMap();
                w w2 = n.materializeModifier(s0, w1);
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
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v)) {
                    z.w(v, s0, v, p0);
                }
                Updater.set-impl(s0, w2, f1.getSetModifier());
                int v1 = Z0.OcafeProfileCreateGuideBottomSheetDialog_title;
                String[] arr_s = {x.toHexColor(h.getColor(((Context)this.c), Q0.type_red))};
                Spanned spanned0 = net.daum.android.cafe.util.z.getTemplateMessage(((Context)this.c), v1, arr_s);
                A.checkNotNullExpressionValue(spanned0, "getTemplateMessage(...)");
                TextKt.Text-IbK3jfQ(U.toAnnotatedString(spanned0), null, c0.getColors(s0, 6).getType1(s0, 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.x.box-impl(androidx.compose.ui.text.style.x.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, null, null, c0.getTypography(s0, 6).getBody1(), s0, 0, 0, 0x1FDFA);
                w w3 = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), c0.getColors(s0, 6).getBg2(s0, 0), B.k.RoundedCornerShape-0680j_4(8.0f)), 0.0f, 12.0f, 1, null);
                n0 n01 = W0.rowMeasurePolicy(arrangement0.spacedBy-D5KLDUw(12.0f, d0.getCenterHorizontally()), d0.getCenterVertically(), s0, 54);
                int v2 = k.getCurrentCompositeKeyHash(s0, 0);
                F f2 = s0.getCurrentCompositionLocalMap();
                w w4 = n.materializeModifier(s0, w3);
                a a1 = f1.getConstructor();
                if(s0.getApplier() == null) {
                    k.invalidApplier();
                }
                s0.startReusableNode();
                if(s0.getInserting()) {
                    s0.createNode(a1);
                }
                else {
                    s0.useNode();
                }
                p p1 = z.e(f1, s0, n01, s0, f2);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
                    z.w(v2, s0, v2, p1);
                }
                Updater.set-impl(s0, w4, f1.getSetModifier());
                ImageKt.Image(Z.g.painterResource(S0.img_144_scappy_profile, s0, 0), "", null, null, null, 0.0f, null, s0, 0x30, 0x7C);
                n0 n02 = androidx.compose.foundation.layout.F.columnMeasurePolicy(arrangement0.spacedBy-0680j_4(4.0f), d0.getStart(), s0, 6);
                int v3 = k.getCurrentCompositeKeyHash(s0, 0);
                F f3 = s0.getCurrentCompositionLocalMap();
                w w5 = n.materializeModifier(s0, t0);
                a a2 = f1.getConstructor();
                if(s0.getApplier() == null) {
                    k.invalidApplier();
                }
                s0.startReusableNode();
                if(s0.getInserting()) {
                    s0.createNode(a2);
                }
                else {
                    s0.useNode();
                }
                p p2 = z.e(f1, s0, n02, s0, f3);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                    z.w(v3, s0, v3, p2);
                }
                Updater.set-impl(s0, w5, f1.getSetModifier());
                TextKt.Text--4IGK_g(Z.k.stringResource(Z0.OcafeProfileCreateGuideBottomSheetDialog_example_name, s0, 0), null, c0.getColors(s0, 6).getType1(s0, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ud.k.bold$default(c0.getTypography(s0, 6).getTitle3(), false, 1, null), s0, 0, 0, 0xFFFA);
                TextKt.Text--4IGK_g(Z.k.stringResource(Z0.OcafeProfileCreateGuideBottomSheetDialog_example_description, s0, 0), null, c0.getColors(s0, 6).getType2(s0, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c0.getTypography(s0, 6).getBody5(), s0, 0, 0, 0xFFFA);
                s0.endNode();
                s0.endNode();
                n0 n03 = W0.rowMeasurePolicy(arrangement0.spacedBy-0680j_4(8.0f), d0.getTop(), s0, 6);
                int v4 = k.getCurrentCompositeKeyHash(s0, 0);
                F f4 = s0.getCurrentCompositionLocalMap();
                w w6 = n.materializeModifier(s0, t0);
                a a3 = f1.getConstructor();
                if(s0.getApplier() == null) {
                    k.invalidApplier();
                }
                s0.startReusableNode();
                if(s0.getInserting()) {
                    s0.createNode(a3);
                }
                else {
                    s0.useNode();
                }
                p p3 = z.e(f1, s0, n03, s0, f4);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                    z.w(v4, s0, v4, p3);
                }
                Updater.set-impl(s0, w6, f1.getSetModifier());
                net.daum.android.cafe.v5.presentation.screen.ocafe.main.profileguide.d.b(Z.k.stringResource(Z0.OcafeProfileCreateGuideBottomSheetDialog_btn_later, s0, 0), c0.getColors(s0, 6).getBg1White(s0, 0), c0.getColors(s0, 6).getType1(s0, 0), ((a)this.d), s0, 0);
                net.daum.android.cafe.v5.presentation.screen.ocafe.main.profileguide.d.b(Z.k.stringResource(Z0.OcafeProfileCreateGuideBottomSheetDialog_btn_create, s0, 0), c0.getColors(s0, 6).getBtnRed(s0, 0), c0.getColors(s0, 6).getTypeOnlyWhite(s0, 0), ((a)this.e), s0, 0);
                boolean z = !j0.B(s0);
                return L.INSTANCE;
            }
        }
    }
}

