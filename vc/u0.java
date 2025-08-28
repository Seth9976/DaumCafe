package Vc;

import U7.l;
import U7.q;
import Z.g;
import Z.k;
import android.content.Context;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.C;
import androidx.compose.foundation.layout.G;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.text.style.x;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.e;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.home.D;
import net.daum.android.cafe.activity.cafe.home.FanCafeHomeDelegate;
import net.daum.android.cafe.activity.cafe.home.GeneralCafeHomeDelegate;
import net.daum.android.cafe.activity.cafe.home.base.CafeHomeViewModel;
import net.daum.android.cafe.activity.cafe.home.edit.EditCafeHomeViewModel;
import net.daum.android.cafe.activity.cafe.home.edit.p;
import net.daum.android.cafe.activity.cafe.home.v;
import net.daum.android.cafe.activity.myfeed.MyFeedFragment;
import net.daum.android.cafe.activity.search.result.post.y;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.v5.domain.feature.d;
import net.daum.android.cafe.v5.presentation.model.CertifiedTableGender;
import net.daum.android.cafe.v5.presentation.model.CertifiedTableYearOfBirth;
import net.daum.android.cafe.v5.presentation.model.LatestPostItem.AdItem.Ad;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;
import net.daum.android.cafe.v5.presentation.model.OcafeLabel;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.model.TableJoinBirthConditionOfUser;
import net.daum.android.cafe.v5.presentation.model.TableJoinGenderConditionOfUser;
import net.daum.android.cafe.v5.presentation.model.TableJoinUniversityConditionOfUser;
import net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem.HomeHotPlace;
import net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.QuickIcon;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendCafeItem.Recommend;
import net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.LoggedIn;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem;
import net.daum.android.cafe.v5.presentation.screen.composable.common.o0;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.K;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.N;
import net.daum.android.cafe.v5.presentation.screen.ocafe.certified.CertifiedTableCertifyFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.certified.CertifiedTableEnterFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.H;
import net.daum.android.cafe.v5.presentation.screen.otable.search.composable.h;
import net.daum.android.cafe.v5.presentation.screen.view.s;
import net.daum.android.cafe.v5.presentation.screen.view.t;
import p9.a;
import p9.b;
import ud.c;

public final class u0 implements q {
    public final int b;
    public final Object c;

    public u0(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        String s11;
        int v = 4;
        s s0 = null;
        Object object3 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((C)object0), "$this$HomeTopLayout");
                if((((int)(((Integer)object2))) & 17) == 16 && ((androidx.compose.runtime.s)(((o)object1))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                TextKt.Text--4IGK_g(((LoggedIn)object3).getText(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, null, ((o)object1), 0, 0xC00, 0x1DFFE);
                return L.INSTANCE;
            }
            case 1: {
                int v1 = (int)(((Integer)object2));
                A.checkNotNullParameter(((d)object0), "mainTabBarState");
                b b0 = (b)FlowKt.collectAsStateWithLifecycle(((CafeHomeViewModel)((FanCafeHomeDelegate)object3).d.getValue()).getBottomTabBarState(), null, null, ((o)object1), 0, 3).getValue();
                boolean z = ((androidx.compose.runtime.s)(((o)object1))).changedInstance(((FanCafeHomeDelegate)object3));
                Object object4 = ((androidx.compose.runtime.s)(((o)object1))).rememberedValue();
                if(z || object4 == o.Companion.getEmpty()) {
                    object4 = new v(((FanCafeHomeDelegate)object3), 1);
                    ((androidx.compose.runtime.s)(((o)object1))).updateRememberedValue(object4);
                }
                a.CafeHomeBottomTabBar(b0, ((d)object0), ((l)object4), ((androidx.compose.runtime.s)(((o)object1))), v1 << 3 & 0x70);
                return L.INSTANCE;
            }
            case 2: {
                int v2 = (int)(((Integer)object2));
                A.checkNotNullParameter(((d)object0), "mainTabBarState");
                b b1 = (b)FlowKt.collectAsStateWithLifecycle(((CafeHomeViewModel)((GeneralCafeHomeDelegate)object3).d.getValue()).getBottomTabBarState(), null, null, ((o)object1), 0, 3).getValue();
                boolean z1 = ((androidx.compose.runtime.s)(((o)object1))).changedInstance(((GeneralCafeHomeDelegate)object3));
                Object object5 = ((androidx.compose.runtime.s)(((o)object1))).rememberedValue();
                if(z1 || object5 == o.Companion.getEmpty()) {
                    object5 = new D(((GeneralCafeHomeDelegate)object3), 1);
                    ((androidx.compose.runtime.s)(((o)object1))).updateRememberedValue(object5);
                }
                a.CafeHomeBottomTabBar(b1, ((d)object0), ((l)object5), ((androidx.compose.runtime.s)(((o)object1))), v2 << 3 & 0x70);
                return L.INSTANCE;
            }
            case 3: {
                p p0 = new p(((int)(((Integer)object0))), ((int)(((Integer)object1))), ((int)(((Integer)object2))));
                ((EditCafeHomeViewModel)object3).s.setValue(p0);
                return L.INSTANCE;
            }
            case 4: {
                A.checkNotNullParameter(((X0)object0), "$this$CafeNavigationBar");
                if((((int)(((Integer)object2))) & 17) == 16 && ((androidx.compose.runtime.s)(((o)object1))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                Painter painter0 = g.painterResource(S0.ic_nav_44_search, ((o)object1), 0);
                String s1 = k.stringResource(Z0.search, ((o)object1), 0);
                boolean z2 = ((Boolean)((MyFeedFragment)object3).t.getValue()).booleanValue();
                boolean z3 = ((androidx.compose.runtime.s)(((o)object1))).changedInstance(((MyFeedFragment)object3));
                Object object6 = ((androidx.compose.runtime.s)(((o)object1))).rememberedValue();
                if(z3 || object6 == o.Companion.getEmpty()) {
                    object6 = new net.daum.android.cafe.activity.myfeed.p(((MyFeedFragment)object3), 1);
                    ((androidx.compose.runtime.s)(((o)object1))).updateRememberedValue(object6);
                }
                o0.CafeNavigationIconButton-sTxsimY(null, painter0, s1, false, 0L, 0L, 0L, z2, ((U7.a)object6), ((androidx.compose.runtime.s)(((o)object1))), 0, 0x79);
                return L.INSTANCE;
            }
            case 5: {
                ((Integer)object2).intValue();
                A.checkNotNullParameter(((androidx.glance.layout.g)object0), "$this$Column");
                net.daum.android.cafe.appwidget.trend.k.c(s0.take(((HomeTrendKeywordItem)object3).getSearchTerms(), 5), 6, false, false, ((o)object1), 0x30, 12);
                return L.INSTANCE;
            }
            case 6: {
                A.checkNotNullParameter(((G)object0), "$this$OcafeMainCard");
                if((((int)(((Integer)object2))) & 17) == 16 && ((androidx.compose.runtime.s)(((o)object1))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                w w0 = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), null, false, 3, null);
                boolean z4 = ((androidx.compose.runtime.s)(((o)object1))).changedInstance(((Ad)object3));
                Object object7 = ((androidx.compose.runtime.s)(((o)object1))).rememberedValue();
                if(z4 || object7 == o.Companion.getEmpty()) {
                    object7 = new ld.a(((Ad)object3), 1);
                    ((androidx.compose.runtime.s)(((o)object1))).updateRememberedValue(object7);
                }
                AndroidView_androidKt.AndroidView(((l)object7), w0, null, ((androidx.compose.runtime.s)(((o)object1))), 0x30, 4);
                return L.INSTANCE;
            }
            case 7: {
                int v3 = (int)(((Integer)object2));
                A.checkNotNullParameter(((String)object0), "it");
                if((v3 & 6) == 0) {
                    if(!((androidx.compose.runtime.s)(((o)object1))).changed(((String)object0))) {
                        v = 2;
                    }
                    v3 |= v;
                }
                if((v3 & 19) == 18 && ((androidx.compose.runtime.s)(((o)object1))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                ((androidx.compose.runtime.internal.a)object3).invoke(((String)object0), ((o)object1), ((int)(v3 & 14 | 0x30)));
                return L.INSTANCE;
            }
            case 8: {
                ((Integer)object2).intValue();
                A.checkNotNullParameter(((w)object0), "$this$conditional");
                ((androidx.compose.runtime.s)(((o)object1))).startReplaceGroup(0x523AFD05);
                Object object8 = SizeKt.height-3ABfNKs(((w)object0), ((e)((androidx.compose.runtime.s)(((o)object1))).consume(CompositionLocalsKt.getLocalDensity())).toDp-u2uoSUM(((Number)((D0)object3).getValue()).intValue()));
                ((androidx.compose.runtime.s)(((o)object1))).endReplaceGroup();
                return object8;
            }
            case 9: {
                A.checkNotNullParameter(((X0)object0), "$this$HomeHorizontalPagerTab");
                if((((int)(((Integer)object2))) & 17) == 16 && ((androidx.compose.runtime.s)(((o)object1))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                TextKt.Text--4IGK_g(((HomeHotPlace)object3).getTitle(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, Q.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, null, null, ((o)object1), 0, 0xC30, 120830);
                return L.INSTANCE;
            }
            case 10: {
                A.checkNotNullParameter(((X0)object0), "$this$HomeHorizontalPagerTab");
                if((((int)(((Integer)object2))) & 17) == 16 && ((androidx.compose.runtime.s)(((o)object1))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                TextKt.Text--4IGK_g(((Recommend)object3).getName(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, Q.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, null, null, ((o)object1), 0, 0xC30, 120830);
                return L.INSTANCE;
            }
            case 11: {
                A.checkNotNullParameter(((G)object0), "$this$HomeLayout");
                if((((int)(((Integer)object2))) & 17) == 16 && ((androidx.compose.runtime.s)(((o)object1))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                N.h(((HomeHotPlaceItem)object3).getHour(), ((o)object1), 0);
                return L.INSTANCE;
            }
            case 12: {
                A.checkNotNullParameter(((G)object0), "$this$HomeQuickIconGridItemLayout");
                if((((int)(((Integer)object2))) & 17) == 16 && ((androidx.compose.runtime.s)(((o)object1))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                i i0 = U.toAnnotatedString(U.fromHtml$default(((QuickIcon)object3).getName(), null, 1, null));
                int v4 = Q.Companion.getEllipsis-gIe3tQ8();
                long v5 = c.INSTANCE.getColors(((o)object1), 6).getTypeMildBlack(((o)object1), 0);
                k0 k00 = ud.k.nonScaledSp(c.INSTANCE.getTypography(((o)object1), 6).getBody4(), false, ((o)object1), 0, 1);
                TextKt.Text-IbK3jfQ(i0, null, v5, 0L, null, null, null, 0L, null, x.box-impl(x.Companion.getCenter-e0LSkKk()), 0L, v4, false, 2, 0, null, null, k00, ((o)object1), 0, 0xC30, 0x1D5FA);
                return L.INSTANCE;
            }
            case 13: {
                A.checkNotNullParameter(((G)object0), "$this$CertifiedTableContent");
                if((((int)(((Integer)object2))) & 17) == 16 && ((androidx.compose.runtime.s)(((o)object1))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                TableJoinGenderConditionOfUser tableJoinGenderConditionOfUser0 = ((CertifiedTableCertifyFragment)object3).k().getGenderCondition();
                if(tableJoinGenderConditionOfUser0 == null) {
                    ((androidx.compose.runtime.s)(((o)object1))).startReplaceGroup(0x4CF548A4);
                }
                else {
                    ((androidx.compose.runtime.s)(((o)object1))).startReplaceGroup(0x4CF548A5);
                    w w1 = SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null);
                    String s2 = k.stringResource(Z0.CertifiedTableEnterConditionFragment_gender, ((androidx.compose.runtime.s)(((o)object1))), 0);
                    Context context0 = ((CertifiedTableCertifyFragment)object3).requireContext();
                    A.checkNotNullExpressionValue(context0, "requireContext(...)");
                    Xc.c.CertifiedTableListItem(w1, s2, CertifiedTableGender.Companion.getGenderString(context0, tableJoinGenderConditionOfUser0.getGender()), null, ((CertifiedTableCertifyFragment)object3).j(tableJoinGenderConditionOfUser0.isCertified()), tableJoinGenderConditionOfUser0.isCertified(), ((androidx.compose.runtime.s)(((o)object1))), 6, 8);
                }
                ((androidx.compose.runtime.s)(((o)object1))).endReplaceGroup();
                TableJoinBirthConditionOfUser tableJoinBirthConditionOfUser0 = ((CertifiedTableCertifyFragment)object3).k().getBirthYearCondition();
                if(tableJoinBirthConditionOfUser0 == null) {
                    ((androidx.compose.runtime.s)(((o)object1))).startReplaceGroup(0x4CFCE8CB);
                }
                else {
                    ((androidx.compose.runtime.s)(((o)object1))).startReplaceGroup(0x4CFCE8CC);
                    if(tableJoinBirthConditionOfUser0.getFrom() != null || tableJoinBirthConditionOfUser0.getTo() != null) {
                        ((androidx.compose.runtime.s)(((o)object1))).startReplaceGroup(0x9B81BFC9);
                        String s3 = k.stringResource(Z0.CertifiedTableEnterConditionFragment_year_of_birth, ((androidx.compose.runtime.s)(((o)object1))), 0);
                        Context context1 = ((CertifiedTableCertifyFragment)object3).requireContext();
                        A.checkNotNullExpressionValue(context1, "requireContext(...)");
                        String s4 = CertifiedTableYearOfBirth.Companion.getYearOfBirthContentDescription(context1, tableJoinBirthConditionOfUser0.getFrom(), tableJoinBirthConditionOfUser0.getTo());
                        Context context2 = ((CertifiedTableCertifyFragment)object3).requireContext();
                        A.checkNotNullExpressionValue(context2, "requireContext(...)");
                        Xc.c.CertifiedTableListItem(null, s3, CertifiedTableYearOfBirth.Companion.getYearOfBirthString(context2, tableJoinBirthConditionOfUser0.getFrom(), tableJoinBirthConditionOfUser0.getTo()), s4, ((CertifiedTableCertifyFragment)object3).j(tableJoinBirthConditionOfUser0.isCertified()), tableJoinBirthConditionOfUser0.isCertified(), ((androidx.compose.runtime.s)(((o)object1))), 0, 1);
                    }
                    else {
                        ((androidx.compose.runtime.s)(((o)object1))).startReplaceGroup(0x9B5805FC);
                    }
                    ((androidx.compose.runtime.s)(((o)object1))).endReplaceGroup();
                }
                ((androidx.compose.runtime.s)(((o)object1))).endReplaceGroup();
                TableJoinUniversityConditionOfUser tableJoinUniversityConditionOfUser0 = ((CertifiedTableCertifyFragment)object3).k().getUniversityCondition();
                if(tableJoinUniversityConditionOfUser0 == null) {
                    ((androidx.compose.runtime.s)(((o)object1))).startReplaceGroup(0x4D0AD1EB);
                }
                else {
                    ((androidx.compose.runtime.s)(((o)object1))).startReplaceGroup(0x4D0AD1EC);
                    w w2 = SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null);
                    String s5 = k.stringResource(Z0.CertifiedTableEnterConditionFragment_university, ((androidx.compose.runtime.s)(((o)object1))), 0);
                    Context context3 = ((CertifiedTableCertifyFragment)object3).requireContext();
                    A.checkNotNullExpressionValue(context3, "requireContext(...)");
                    Xc.c.CertifiedTableListItem(w2, s5, tableJoinUniversityConditionOfUser0.universityAndEducationLevel(context3), null, ((CertifiedTableCertifyFragment)object3).j(tableJoinUniversityConditionOfUser0.isCertified()), tableJoinUniversityConditionOfUser0.isCertified(), ((androidx.compose.runtime.s)(((o)object1))), 6, 8);
                }
                ((androidx.compose.runtime.s)(((o)object1))).endReplaceGroup();
                return L.INSTANCE;
            }
            case 14: {
                A.checkNotNullParameter(((G)object0), "$this$CertifiedTableContent");
                if((((int)(((Integer)object2))) & 17) == 16 && ((androidx.compose.runtime.s)(((o)object1))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                TableJoinGenderConditionOfUser tableJoinGenderConditionOfUser1 = ((CertifiedTableEnterFragment)object3).k().getGenderCondition();
                if(tableJoinGenderConditionOfUser1 == null) {
                    ((androidx.compose.runtime.s)(((o)object1))).startReplaceGroup(300781067);
                }
                else {
                    ((androidx.compose.runtime.s)(((o)object1))).startReplaceGroup(300781068);
                    w w3 = SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null);
                    String s6 = k.stringResource(Z0.CertifiedTableEnterConditionFragment_gender, ((androidx.compose.runtime.s)(((o)object1))), 0);
                    Context context4 = ((CertifiedTableEnterFragment)object3).requireContext();
                    A.checkNotNullExpressionValue(context4, "requireContext(...)");
                    Xc.c.CertifiedTableListItem(w3, s6, CertifiedTableGender.Companion.getGenderString(context4, tableJoinGenderConditionOfUser1.getGender()), null, ((CertifiedTableEnterFragment)object3).j(tableJoinGenderConditionOfUser1.isMatched()), tableJoinGenderConditionOfUser1.isMatched(), ((androidx.compose.runtime.s)(((o)object1))), 6, 8);
                }
                ((androidx.compose.runtime.s)(((o)object1))).endReplaceGroup();
                TableJoinBirthConditionOfUser tableJoinBirthConditionOfUser1 = ((CertifiedTableEnterFragment)object3).k().getBirthYearCondition();
                if(tableJoinBirthConditionOfUser1 == null) {
                    ((androidx.compose.runtime.s)(((o)object1))).startReplaceGroup(301274060);
                }
                else {
                    ((androidx.compose.runtime.s)(((o)object1))).startReplaceGroup(301274061);
                    if(tableJoinBirthConditionOfUser1.getFrom() != null || tableJoinBirthConditionOfUser1.getTo() != null) {
                        ((androidx.compose.runtime.s)(((o)object1))).startReplaceGroup(0x33C061EA);
                        w w4 = SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null);
                        Context context5 = ((CertifiedTableEnterFragment)object3).requireContext();
                        A.checkNotNullExpressionValue(context5, "requireContext(...)");
                        String s7 = CertifiedTableYearOfBirth.Companion.getYearOfBirthContentDescription(context5, tableJoinBirthConditionOfUser1.getFrom(), tableJoinBirthConditionOfUser1.getTo());
                        String s8 = k.stringResource(Z0.CertifiedTableEnterConditionFragment_year_of_birth, ((androidx.compose.runtime.s)(((o)object1))), 0);
                        Context context6 = ((CertifiedTableEnterFragment)object3).requireContext();
                        A.checkNotNullExpressionValue(context6, "requireContext(...)");
                        Xc.c.CertifiedTableListItem(w4, s8, CertifiedTableYearOfBirth.Companion.getYearOfBirthString(context6, tableJoinBirthConditionOfUser1.getFrom(), tableJoinBirthConditionOfUser1.getTo()), s7, ((CertifiedTableEnterFragment)object3).j(tableJoinBirthConditionOfUser1.isMatched()), tableJoinBirthConditionOfUser1.isMatched(), ((androidx.compose.runtime.s)(((o)object1))), 6, 0);
                    }
                    else {
                        ((androidx.compose.runtime.s)(((o)object1))).startReplaceGroup(865686076);
                    }
                    ((androidx.compose.runtime.s)(((o)object1))).endReplaceGroup();
                }
                ((androidx.compose.runtime.s)(((o)object1))).endReplaceGroup();
                TableJoinUniversityConditionOfUser tableJoinUniversityConditionOfUser1 = ((CertifiedTableEnterFragment)object3).k().getUniversityCondition();
                if(tableJoinUniversityConditionOfUser1 == null) {
                    ((androidx.compose.runtime.s)(((o)object1))).startReplaceGroup(0x1202F852);
                }
                else {
                    ((androidx.compose.runtime.s)(((o)object1))).startReplaceGroup(0x1202F853);
                    w w5 = SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null);
                    String s9 = k.stringResource(Z0.CertifiedTableEnterConditionFragment_university, ((androidx.compose.runtime.s)(((o)object1))), 0);
                    Context context7 = ((CertifiedTableEnterFragment)object3).requireContext();
                    A.checkNotNullExpressionValue(context7, "requireContext(...)");
                    Xc.c.CertifiedTableListItem(w5, s9, tableJoinUniversityConditionOfUser1.universityAndEducationLevel(context7), null, ((CertifiedTableEnterFragment)object3).j(tableJoinUniversityConditionOfUser1.isMatched()), tableJoinUniversityConditionOfUser1.isMatched(), ((androidx.compose.runtime.s)(((o)object1))), 6, 8);
                }
                ((androidx.compose.runtime.s)(((o)object1))).endReplaceGroup();
                return L.INSTANCE;
            }
            case 15: {
                A.checkNotNullParameter(((X0)object0), "$this$CafeButton");
                if((((int)(((Integer)object2))) & 17) == 16 && ((androidx.compose.runtime.s)(((o)object1))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(4.0f), androidx.compose.ui.g.Companion.getCenterVertically(), ((o)object1), 54);
                int v6 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((o)object1), 0);
                F f0 = ((androidx.compose.runtime.s)(((o)object1))).getCurrentCompositionLocalMap();
                w w6 = n.materializeModifier(((androidx.compose.runtime.s)(((o)object1))), w.Companion);
                f f1 = androidx.compose.ui.node.g.Companion;
                U7.a a0 = f1.getConstructor();
                if(((androidx.compose.runtime.s)(((o)object1))).getApplier() == null) {
                    androidx.compose.runtime.k.invalidApplier();
                }
                ((androidx.compose.runtime.s)(((o)object1))).startReusableNode();
                if(((androidx.compose.runtime.s)(((o)object1))).getInserting()) {
                    ((androidx.compose.runtime.s)(((o)object1))).createNode(a0);
                }
                else {
                    ((androidx.compose.runtime.s)(((o)object1))).useNode();
                }
                o o0 = Updater.constructor-impl(((androidx.compose.runtime.s)(((o)object1))));
                U7.p p1 = z.e(f1, o0, n00, o0, f0);
                if(((androidx.compose.runtime.s)o0).getInserting() || !A.areEqual(((androidx.compose.runtime.s)o0).rememberedValue(), v6)) {
                    z.w(v6, ((androidx.compose.runtime.s)o0), v6, p1);
                }
                Updater.set-impl(((androidx.compose.runtime.s)o0), w6, f1.getSetModifier());
                Integer integer0 = ((OcafeLabel)object3).getAction().icon();
                if(integer0 == null) {
                    ((androidx.compose.runtime.s)(((o)object1))).startReplaceGroup(0x449F6DD1);
                }
                else {
                    ((androidx.compose.runtime.s)(((o)object1))).startReplaceGroup(0x449F6DD2);
                    IconKt.Icon-ww6aTOc(g.painterResource(integer0.intValue(), ((androidx.compose.runtime.s)(((o)object1))), 0), "", null, c.INSTANCE.getColors(((androidx.compose.runtime.s)(((o)object1))), 6).getIc1(((androidx.compose.runtime.s)(((o)object1))), 0), ((androidx.compose.runtime.s)(((o)object1))), 0x30, 4);
                }
                ((androidx.compose.runtime.s)(((o)object1))).endReplaceGroup();
                String s10 = k.stringResource(((OcafeLabel)object3).getAction().label(), ((androidx.compose.runtime.s)(((o)object1))), 0);
                int v7 = x.Companion.getCenter-e0LSkKk();
                T t0 = T.Companion.getW400();
                TextKt.Text--4IGK_g(s10, null, 0L, net.daum.android.cafe.extension.o.getTextDp(12, ((androidx.compose.runtime.s)(((o)object1))), 6), null, t0, null, 0L, null, x.box-impl(v7), 0L, 0, false, 0, 0, null, null, ((androidx.compose.runtime.s)(((o)object1))), 0x30000, 0, 0x1FDD6);
                ((androidx.compose.runtime.s)(((o)object1))).endNode();
                return L.INSTANCE;
            }
            case 16: {
                ((Integer)object2).intValue();
                A.checkNotNullParameter(((AnimatedVisibilityScope)object0), "$this$CafeAnimationSlideInOutVertically");
                H.OcafeRecommendFeedbackLayout(null, ((cd.v)object3).getCount(), ((o)object1), 0, 1);
                return L.INSTANCE;
            }
            case 17: {
                A.checkNotNullParameter(((C)object0), "$this$CafeNavigationButton");
                if((((int)(((Integer)object2))) & 17) == 16 && ((androidx.compose.runtime.s)(((o)object1))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                w w7 = SizeKt.size-3ABfNKs(w.Companion, 29.0f);
                if(((t)object3) instanceof s) {
                    s0 = (s)(((t)object3));
                }
                if(s0 == null) {
                    s11 = "";
                }
                else {
                    OcafeProfile ocafeProfile0 = s0.getProfile();
                    if(ocafeProfile0 == null) {
                        s11 = "";
                        K.SquircleProfileImage(w7, s11, (((t)object3) == null ? S0.ic_nav_27_table_profile : ((t)object3).getResDefaultImage()), k.stringResource(Z0.NavigationBar_string_button_ocafe_profile, ((o)object1), 0), ((o)object1), 6, 0);
                        return L.INSTANCE;
                    }
                    else {
                        OcafeImage ocafeImage0 = ocafeProfile0.getImage();
                        if(ocafeImage0 == null) {
                            s11 = "";
                            K.SquircleProfileImage(w7, s11, (((t)object3) == null ? S0.ic_nav_27_table_profile : ((t)object3).getResDefaultImage()), k.stringResource(Z0.NavigationBar_string_button_ocafe_profile, ((o)object1), 0), ((o)object1), 6, 0);
                            return L.INSTANCE;
                        }
                        else {
                            s11 = ocafeImage0.getSmall();
                            if(s11 == null) {
                                s11 = "";
                            }
                        }
                    }
                }
                K.SquircleProfileImage(w7, s11, (((t)object3) == null ? S0.ic_nav_27_table_profile : ((t)object3).getResDefaultImage()), k.stringResource(Z0.NavigationBar_string_button_ocafe_profile, ((o)object1), 0), ((o)object1), 6, 0);
                return L.INSTANCE;
            }
            case 18: {
                A.checkNotNullParameter(((C)object0), "$this$OcafeTablePostListItem");
                if((((int)(((Integer)object2))) & 17) == 16 && ((androidx.compose.runtime.s)(((o)object1))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                net.daum.android.cafe.v5.presentation.screen.composable.common.e.CafeAsyncImage(null, ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.c)object3).getRepresentationImage().getSmall(), S0.img_placeholder_table_rectangle_52_52, null, false, null, net.daum.android.cafe.v5.presentation.screen.composable.common.e.getDefaultImageBorder(((o)object1), 0), net.daum.android.cafe.v5.presentation.screen.composable.common.e.getDefaultImageBorderShape(), null, ((o)object1), 0xC00, 305);
                return L.INSTANCE;
            }
            case 19: {
                A.checkNotNullParameter(((C)object0), "$this$let");
                if((((int)(((Integer)object2))) & 17) == 16 && ((androidx.compose.runtime.s)(((o)object1))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.composable.d.a(((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.i)object3), ((o)object1), 0);
                return L.INSTANCE;
            }
            case 20: {
                A.checkNotNullParameter(((androidx.compose.foundation.lazy.b)object0), "$this$CafeLazyColumn");
                if((((int)(((Integer)object2))) & 17) == 16 && ((androidx.compose.runtime.s)(((o)object1))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.composable.b.a(((Tc.l)object3).getItems().size(), ((o)object1), 0);
                return L.INSTANCE;
            }
            case 21: {
                A.checkNotNullParameter(((C)object0), "$this$OcafeTablePostListItem");
                if((((int)(((Integer)object2))) & 17) == 16 && ((androidx.compose.runtime.s)(((o)object1))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                h.CommentThumbnail(((y)object3).getImage(), ((y)object3).getEmoticonUrl(), ((o)object1), 0);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((C)object0), "$this$OcafeTablePostListItem");
                if((((int)(((Integer)object2))) & 17) == 16 && ((androidx.compose.runtime.s)(((o)object1))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                net.daum.android.cafe.v5.presentation.screen.composable.common.e.CafeAsyncImage(null, ((net.daum.android.cafe.activity.search.result.post.D)object3).getImage().getSmall(), S0.img_placeholder_table_rectangle_52_52, null, false, null, net.daum.android.cafe.v5.presentation.screen.composable.common.e.getDefaultImageBorder(((o)object1), 0), net.daum.android.cafe.v5.presentation.screen.composable.common.e.getDefaultImageBorderShape(), null, ((o)object1), 0xC00, 305);
                return L.INSTANCE;
            }
        }
    }
}

