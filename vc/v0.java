package Vc;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.G;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.layout.i1;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.t;
import androidx.compose.ui.text.k0;
import androidx.glance.ImageKt;
import androidx.glance.appwidget.B;
import androidx.glance.layout.PaddingKt;
import androidx.glance.layout.SpacerKt;
import androidx.glance.layout.j;
import androidx.glance.layout.u;
import androidx.glance.layout.v;
import androidx.glance.text.i;
import androidx.glance.text.m;
import androidx.glance.w;
import androidx.glance.y;
import com.google.common.base.z;
import g0.E;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.appwidget.composable.CafeGlanceAsyncImageKt;
import net.daum.android.cafe.appwidget.composable.d;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.model.popular.PopularContent;
import net.daum.android.cafe.v5.presentation.model.OcafeGuidance;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;
import net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.LoggedIn;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem;
import net.daum.android.cafe.v5.presentation.screen.composable.common.F0;
import net.daum.android.cafe.v5.presentation.screen.composable.common.Z;
import net.daum.android.cafe.v5.presentation.screen.composable.common.e;
import net.daum.android.cafe.v5.presentation.screen.composable.common.o0;
import ud.c;

public final class v0 implements q {
    public final int b;
    public final boolean c;
    public final Object d;

    public v0(Object object0, boolean z, int v) {
        this.b = v;
        this.d = object0;
        this.c = z;
        super();
    }

    public v0(boolean z, Object object0, int v) {
        this.b = v;
        this.c = z;
        this.d = object0;
        super();
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        w w4;
        s s0;
        switch(this.b) {
            case 0: {
                int v = (int)(((Integer)object2));
                A.checkNotNullParameter(((X0)object0), "$this$HomeTopLayout");
                if((v & 6) == 0) {
                    v |= (((s)(((o)object1))).changed(((X0)object0)) ? 4 : 2);
                }
                if((v & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                t t0 = androidx.compose.ui.w.Companion;
                androidx.compose.ui.w w0 = ((X0)object0).align(SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(t0, 120.0f), 0.0f, 1, null), g.Companion.getBottom());
                n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getBottomCenter(), false);
                int v1 = k.getCurrentCompositeKeyHash(((o)object1), 0);
                F f0 = ((s)(((o)object1))).getCurrentCompositionLocalMap();
                androidx.compose.ui.w w1 = n.materializeModifier(((s)(((o)object1))), w0);
                f f1 = androidx.compose.ui.node.g.Companion;
                a a0 = f1.getConstructor();
                if(((s)(((o)object1))).getApplier() == null) {
                    k.invalidApplier();
                }
                ((s)(((o)object1))).startReusableNode();
                if(((s)(((o)object1))).getInserting()) {
                    ((s)(((o)object1))).createNode(a0);
                }
                else {
                    ((s)(((o)object1))).useNode();
                }
                o o0 = Updater.constructor-impl(((s)(((o)object1))));
                p p0 = z.e(f1, o0, n00, o0, f0);
                if(((s)o0).getInserting() || !A.areEqual(((s)o0).rememberedValue(), v1)) {
                    z.w(v1, ((s)o0), v1, p0);
                }
                Updater.set-impl(((s)o0), w1, f1.getSetModifier());
                LoggedIn homeTopItem$LoggedIn0 = (LoggedIn)this.d;
                switch(y0.$EnumSwitchMapping$0[homeTopItem$LoggedIn0.getFileType().ordinal()]) {
                    case 1: {
                        ((s)(((o)object1))).startReplaceGroup(0x811DD51B);
                        e.CafeAsyncImage(SizeKt.fillMaxSize$default(t0, 0.0f, 1, null), homeTopItem$LoggedIn0.getFileUrl(), null, "", false, null, null, null, null, ((s)(((o)object1))), 0xD86, 0x1F0);
                        ((s)(((o)object1))).endReplaceGroup();
                        break;
                    }
                    case 2: {
                        ((s)(((o)object1))).startReplaceGroup(0x81233800);
                        Z.CafeLottieAnimation(SizeKt.fillMaxSize$default(t0, 0.0f, 1, null), homeTopItem$LoggedIn0.getFileUrl(), this.c, false, 0, null, null, 0.0f, ((s)(((o)object1))), 6, 0xF8);
                        ((s)(((o)object1))).endReplaceGroup();
                        break;
                    }
                    default: {
                        ((s)(((o)object1))).startReplaceGroup(0x35B6F3FE);
                        ((s)(((o)object1))).endReplaceGroup();
                    }
                }
                ((s)(((o)object1))).endNode();
                return L.INSTANCE;
            }
            case 1: {
                int v2 = (int)(((Integer)object2));
                A.checkNotNullParameter(((X0)object0), "$this$CafeSelectableChip");
                if((v2 & 6) == 0) {
                    v2 |= (((s)(((o)object1))).changed(((X0)object0)) ? 4 : 2);
                }
                if((v2 & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                TextKt.ProvideTextStyle(ud.k.bold(c.INSTANCE.getTypography(((o)object1), 6).getBody2(), this.c), b.rememberComposableLambda(0xF1EA71A3, true, new Id.f(3, ((q)this.d), ((X0)object0)), ((o)object1), 54), ((o)object1), 0x30);
                return L.INSTANCE;
            }
            case 2: {
                ((Integer)object2).intValue();
                A.checkNotNullParameter(((androidx.glance.layout.t)object0), "$this$Row");
                w w2 = y.Companion;
                CafeGlanceAsyncImageKt.CafeGlanceAsyncImage-GOa9KEI(B.cornerRadius-3ABfNKs(v.size-3ABfNKs(w2, 42.0f), 8.0f), new OcafeImage(((PopularContent)this.d).getImgurl()).getSmall(), S0.img_placeholder_cafe_56, "", 0, ((o)object1), 0xC00, 16);
                SpacerKt.Spacer(v.width-3ABfNKs(w2, 10.0f), ((o)object1), 0, 0);
                androidx.glance.text.TextKt.Text(String.valueOf(((PopularContent)this.d).getRnum()), PaddingKt.padding-qDBjuR0$default(w2, 0.0f, 1.0f, 0.0f, 0.0f, 13, null), new m(f1.c.ColorProvider(Q0.type_1), E.box-impl(g0.F.getSp(16)), androidx.glance.text.g.box-impl(androidx.glance.text.g.Companion.getBold-WjrlUT0()), null, i.box-impl(i.Companion.getCenter-ROrN78o()), null, null, 104, null), 1, ((o)object1), 0xC00, 0);
                SpacerKt.Spacer(v.width-3ABfNKs(w2, 10.0f), ((o)object1), 0, 0);
                m m0 = new m(f1.c.ColorProvider(Q0.type_1), E.box-impl(g0.F.getSp(16)), androidx.glance.text.g.box-impl(androidx.glance.text.g.Companion.getBold-WjrlUT0()), null, null, null, null, 120, null);
                androidx.glance.text.TextKt.Text(((PopularContent)this.d).title, null, m0, 1, ((o)object1), 0xC00, 2);
                SpacerKt.Spacer(v.width-3ABfNKs(w2, 5.0f), ((o)object1), 0, 0);
                if(this.c) {
                    ((s)(((o)object1))).startReplaceGroup(2055602108);
                    y y0 = v.size-VpY3zN4(w2, 18.0f, 9.0f);
                    ImageKt.Image-GCr5PR4(ImageKt.ImageProvider(S0.ico_new_9), "", y0, 0, null, ((s)(((o)object1))), 0x30, 24);
                }
                else {
                    ((s)(((o)object1))).startReplaceGroup(2051207827);
                }
                ((s)(((o)object1))).endReplaceGroup();
                return L.INSTANCE;
            }
            case 3: {
                ((Integer)object2).intValue();
                A.checkNotNullParameter(((androidx.glance.layout.t)object0), "$this$Row");
                w w3 = y.Companion;
                y y1 = v.size-3ABfNKs(w3, 24.0f);
                ImageKt.Image-GCr5PR4(ImageKt.ImageProvider(S0.ic_24_cafelogo), "", y1, j.Companion.getFit-Ae3V0ko(), null, ((o)object1), 0x30, 16);
                if(this.c) {
                    s0 = (s)(((o)object1));
                    s0.startReplaceGroup(0xFEB289AD);
                    w4 = w3;
                    y y2 = PaddingKt.padding-qDBjuR0$default(w3, 8.0f, 0.0f, 0.0f, 0.0f, 14, null);
                    String s1 = ((Context)s0.consume(AndroidCompositionLocals_androidKt.getLocalContext())).getString(Z0.search_keyword_trend);
                    A.checkNotNullExpressionValue(s1, "getString(...)");
                    k0 k00 = ud.k.bold$default(Db.a.INSTANCE.getTypography(s0, 6).getBody1(), false, 1, null);
                    d.CafeGlanceText-ok3c9kE(y2, s1, c.INSTANCE.getColors(s0, 6).getTypeOnlyWhite(s0, 0), k00, null, null, 1, s0, 0x180000, 0x30);
                }
                else {
                    w4 = w3;
                    s0 = (s)(((o)object1));
                    s0.startReplaceGroup(0xFE61BE9F);
                }
                s0.endReplaceGroup();
                SpacerKt.Spacer(((u)(((androidx.glance.layout.t)object0))).defaultWeight(w4), ((o)object1), 0, 0);
                Context context0 = (Context)((s)(((o)object1))).consume(AndroidCompositionLocals_androidKt.getLocalContext());
                String s2 = ((HomeTrendKeywordItem)this.d).toTimeText(context0);
                k0 k01 = Db.a.INSTANCE.getTypography(((s)(((o)object1))), 6).getCaption();
                d.CafeGlanceText-ok3c9kE(null, s2, b0.copy-wmQWz5c$default(c.INSTANCE.getColors(((s)(((o)object1))), 6).getTypeOnlyWhite(((s)(((o)object1))), 0), 0.7f, 0.0f, 0.0f, 0.0f, 14, null), k01, null, null, 1, ((s)(((o)object1))), 0x180000, 49);
                return L.INSTANCE;
            }
            case 4: {
                A.checkNotNullParameter(((G)object0), "$this$Card");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                t t1 = androidx.compose.ui.w.Companion;
                androidx.compose.ui.w w5 = SizeKt.fillMaxWidth$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(SizeKt.height-3ABfNKs(t1, 64.0f), 0.0f, 12.0f, 0.0f, 14.0f, 5, null), 16.0f, 0.0f, 2, null), 0.0f, 1, null);
                n0 n01 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), g.Companion.getCenterVertically(), ((o)object1), 0x30);
                int v3 = k.getCurrentCompositeKeyHash(((o)object1), 0);
                F f2 = ((s)(((o)object1))).getCurrentCompositionLocalMap();
                androidx.compose.ui.w w6 = n.materializeModifier(((s)(((o)object1))), w5);
                f f3 = androidx.compose.ui.node.g.Companion;
                a a1 = f3.getConstructor();
                if(((s)(((o)object1))).getApplier() == null) {
                    k.invalidApplier();
                }
                ((s)(((o)object1))).startReusableNode();
                if(((s)(((o)object1))).getInserting()) {
                    ((s)(((o)object1))).createNode(a1);
                }
                else {
                    ((s)(((o)object1))).useNode();
                }
                o o1 = Updater.constructor-impl(((s)(((o)object1))));
                p p1 = z.e(f3, o1, n01, o1, f2);
                if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v3)) {
                    z.w(v3, ((s)o1), v3, p1);
                }
                Updater.set-impl(((s)o1), w6, f3.getSetModifier());
                androidx.compose.ui.w w7 = X0.weight$default(Y0.INSTANCE, t1, 1.0f, false, 2, null);
                String s3 = Z.k.stringResource(Z0.OcafeCreateOtableActivity_personal_type_desc, ((s)(((o)object1))), 0);
                k0 k02 = ud.k.nonScaledSp(c.INSTANCE.getTypography(((s)(((o)object1))), 6).getBody5(), false, ((s)(((o)object1))), 0, 1);
                TextKt.Text--4IGK_g(s3, w7, c.INSTANCE.getColors(((s)(((o)object1))), 6).getType3(((s)(((o)object1))), 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k02, ((s)(((o)object1))), 0, 0, 0xFFF8);
                F0.CafeSwitch(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(t1, 0.0f, 2.0f, 0.0f, 0.0f, 13, null), null, null, false, this.c, ((l)this.d), ((s)(((o)object1))), 6, 14);
                ((s)(((o)object1))).endNode();
                return L.INSTANCE;
            }
            case 5: {
                A.checkNotNullParameter(((X0)object0), "$this$OcafeMainRow");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                t t2 = androidx.compose.ui.w.Companion;
                androidx.compose.ui.w w8 = SizeKt.size-3ABfNKs(t2, 52.0f);
                androidx.compose.foundation.ImageKt.Image(Z.g.painterResource(S0.img_144_scappy_profile, ((o)object1), 0), "", w8, null, null, 0.0f, null, ((o)object1), 0x1B0, 120);
                i1.Spacer(SizeKt.size-3ABfNKs(t2, 12.0f), ((o)object1), 6);
                if(!this.c) {
                    SizeKt.fillMaxWidth$default(t2, 0.0f, 1, null);
                }
                TextKt.Text-IbK3jfQ(U.toAnnotatedString(U.fromHtml$default(((OcafeGuidance)this.d).getText(), null, 1, null)), t2, c.INSTANCE.getColors(((o)object1), 6).getType1(((o)object1), 0), g0.F.getSp(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, ((o)object1), 0xC00, 0, 0x3FFF0);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((X0)object0), "$this$CafeNavigationBar");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                o0.CafeNavigationIconButton-sTxsimY(null, Z.g.painterResource(S0.ic_nav_44_search, ((o)object1), 0), Z.k.stringResource(Z0.search, ((o)object1), 0), false, 0L, 0L, 0L, this.c, ((a)this.d), ((o)object1), 0, 0x79);
                return L.INSTANCE;
            }
        }
    }
}

