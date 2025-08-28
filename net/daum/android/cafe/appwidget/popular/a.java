package net.daum.android.cafe.appwidget.popular;

import Ad.h;
import Ca.c;
import Tc.j;
import U7.l;
import U7.p;
import Vc.u0;
import Z.g;
import a1.b;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.i1;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.draw.f;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.t;
import androidx.glance.ImageKt;
import androidx.glance.layout.SpacerKt;
import androidx.glance.layout.v;
import androidx.glance.y;
import com.google.common.base.z;
import g0.x;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.domain.feature.d;
import net.daum.android.cafe.v5.domain.model.OcafeSideMenuSectionKt;
import net.daum.android.cafe.v5.domain.model.ProfileStatusModel;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.model.ProfileType;
import net.daum.android.cafe.v5.presentation.model.SideMenuTableInfo;
import net.daum.android.cafe.v5.presentation.model.TableRestrictionStatus;
import net.daum.android.cafe.v5.presentation.model.TableType;
import net.daum.android.cafe.v5.presentation.model.UserSideMenu;
import net.daum.android.cafe.v5.presentation.model.home.HomeAdItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeAllCafePopularArticleItem;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.e;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.k;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.m;
import net.daum.android.cafe.v5.presentation.screen.composable.common.F0;
import net.daum.android.cafe.v5.presentation.screen.composable.common.I;
import net.daum.android.cafe.v5.presentation.screen.composable.common.U0;
import net.daum.android.cafe.v5.presentation.screen.composable.common.X0;
import net.daum.android.cafe.v5.presentation.screen.composable.common.d0;
import net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.ComposableSingletons.CafePagingLazyColumnKt.lambda__792620642.lambda.9.lambda.8.lambda.7..inlined.items.default.1;
import net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.ComposableSingletons.CafePagingLazyColumnKt.lambda__792620642.lambda.9.lambda.8.lambda.7..inlined.items.default.3;
import net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.ComposableSingletons.CafePagingLazyColumnKt.lambda__792620642.lambda.9.lambda.8.lambda.7..inlined.items.default.4;
import net.daum.android.cafe.v5.presentation.screen.composable.common.o0;
import net.daum.android.cafe.v5.presentation.screen.composable.common.pager.CafeHorizontalPagerKt;
import net.daum.android.cafe.v5.presentation.screen.composable.common.pager.q;
import net.daum.android.cafe.v5.presentation.screen.composable.common.w;
import net.daum.android.cafe.v5.presentation.screen.drawer.E;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.u;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

public final class a implements p {
    public final int b;

    public a(int v) {
        this.b = v;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                y y0 = v.fillMaxWidth(y.Companion);
                Object object5 = ((s)(((o)object0))).rememberedValue();
                if(object5 == o.Companion.getEmpty()) {
                    object5 = new c(26);
                    ((s)(((o)object0))).updateRememberedValue(object5);
                }
                y y1 = b.clickable(y0, ((U7.a)object5), ((s)(((o)object0))), 0x30);
                ImageKt.Image-GCr5PR4(ImageKt.ImageProvider(S0.search_trend_skeleton), "", y1, 0, null, ((s)(((o)object0))), 0x30, 24);
                return L.INSTANCE;
            }
            case 1: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                SpacerKt.Spacer(androidx.glance.c.background-4WTKRHQ(v.height-3ABfNKs(v.fillMaxWidth(y.Companion), 1.0f), b0.copy-wmQWz5c$default(ud.c.INSTANCE.getColors(((o)object0), 6).getBgOnlyWhite(((o)object0), 0), 0.1f, 0.0f, 0.0f, 0.0f, 14, null)), ((o)object0), 0, 0);
                return L.INSTANCE;
            }
            case 2: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                ImageKt.Image-GCr5PR4(ImageKt.ImageProvider(S0.ico_56_cafe_only_white), "", null, 0, null, ((o)object0), 0x30, 28);
                return L.INSTANCE;
            }
            case 3: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                net.daum.android.cafe.v5.presentation.screen.composable.ad.b.AdPlaceHolder(((o)object0), 0);
                return L.INSTANCE;
            }
            case 4: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                k.CafeAsyncAd(null, null, null, 1L, null, m.c, ((o)object0), 0x30C00, 23);
                return L.INSTANCE;
            }
            case 5: {
                ((Long)object0).longValue();
                A.checkNotNullParameter(((FavoriteState)object1), "<unused var>");
                return L.INSTANCE;
            }
            case 6: {
                ((Long)object0).longValue();
                A.checkNotNullParameter(((FavoriteState)object1), "<unused var>");
                return L.INSTANCE;
            }
            case 7: {
                ((Long)object0).longValue();
                A.checkNotNullParameter(((FavoriteState)object1), "<unused var>");
                return L.INSTANCE;
            }
            case 8: {
                ((Long)object0).longValue();
                A.checkNotNullParameter(((FavoriteState)object1), "<unused var>");
                return L.INSTANCE;
            }
            case 9: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                d d0 = new d(false, null, null, 7, null);
                Object object6 = ((s)(((o)object0))).rememberedValue();
                if(object6 == o.Companion.getEmpty()) {
                    object6 = new e(3);
                    ((s)(((o)object0))).updateRememberedValue(object6);
                }
                w.CafeBottomTabBar(d0, ((U7.a)object6), U0.a, ((s)(((o)object0))), 0x1B0);
                return L.INSTANCE;
            }
            case 10: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                w.CafeBottomBar(U0.c, ((o)object0), 6);
                return L.INSTANCE;
            }
            case 11: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                IconKt.Icon-ww6aTOc(g.painterResource(S0.btn_h48_top, ((o)object0), 0), Z.k.stringResource(Z0.acc_move_up, ((o)object0), 0), null, 0L, ((o)object0), 0, 12);
                return L.INSTANCE;
            }
            case 12: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                kotlin.enums.a a0 = MainTab.getEntries();
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(a0, 10));
                for(Object object7: a0) {
                    arrayList0.add(new h(((MainTab)object7), true));
                }
                d0.CafeMainTabBar(null, new d(false, arrayList0, MainTab.OCAFE, 1, null), null, ((o)object0), 0, 5);
                return L.INSTANCE;
            }
            case 13: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                o0.CafeNavigationBar-zij-EGk(0L, 0L, null, true, true, false, true, 0.0f, X0.d, X0.e, X0.f, ((o)object0), 0x36186C00, 6, 0xA7);
                return L.INSTANCE;
            }
            case 14: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(f.clip(androidx.compose.ui.w.Companion, B.k.getCircleShape()), ud.c.INSTANCE.getColors(((o)object0), 6).getIcWhite(((o)object0), 0), null, 2, null), ((o)object0), 0);
                return L.INSTANCE;
            }
            case 15: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), androidx.compose.ui.g.Companion.getStart(), ((o)object0), 0);
                int v = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((o)object0), 0);
                androidx.compose.runtime.F f0 = ((s)(((o)object0))).getCurrentCompositionLocalMap();
                androidx.compose.ui.w w0 = n.materializeModifier(((s)(((o)object0))), androidx.compose.ui.w.Companion);
                androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
                U7.a a1 = f1.getConstructor();
                if(((s)(((o)object0))).getApplier() == null) {
                    androidx.compose.runtime.k.invalidApplier();
                }
                ((s)(((o)object0))).startReusableNode();
                if(((s)(((o)object0))).getInserting()) {
                    ((s)(((o)object0))).createNode(a1);
                }
                else {
                    ((s)(((o)object0))).useNode();
                }
                o o0 = Updater.constructor-impl(((s)(((o)object0))));
                p p0 = z.e(f1, o0, n00, o0, f0);
                if(((s)o0).getInserting() || !A.areEqual(((s)o0).rememberedValue(), v)) {
                    z.w(v, ((s)o0), v, p0);
                }
                Updater.set-impl(((s)o0), w0, f1.getSetModifier());
                F0.CafeSwitch(null, "TEST1", null, true, true, null, ((s)(((o)object0))), 0x6C30, 37);
                F0.CafeSwitch(null, "TEST2", null, true, false, null, ((s)(((o)object0))), 0x6C30, 37);
                F0.CafeSwitch(null, "TEST3", null, false, true, null, ((s)(((o)object0))), 0x6C30, 37);
                F0.CafeSwitch(null, "TEST4", null, false, false, null, ((s)(((o)object0))), 0x6C30, 37);
                ((s)(((o)object0))).endNode();
                return L.INSTANCE;
            }
            case 16: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                }
                return L.INSTANCE;
            }
            case 17: {
                A.checkNotNullParameter(((x)object0), "<unused var>");
                A.checkNotNullParameter(((x)object1), "<unused var>");
                return L.INSTANCE;
            }
            case 18: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                androidx.compose.ui.w w1 = SizeKt.fillMaxWidth$default(androidx.compose.ui.w.Companion, 0.0f, 1, null);
                Tc.n n1 = new Tc.n(null, null, 3, null);
                ArrayList arrayList1 = new ArrayList(100);
                int v1 = 0;
                while(v1 < 100) {
                    ++v1;
                    arrayList1.add(v1);
                }
                j j0 = n1.addAll(arrayList1);
                Object object8 = ((s)(((o)object0))).rememberedValue();
                androidx.compose.runtime.n n2 = o.Companion;
                if(object8 == n2.getEmpty()) {
                    object8 = new e(7);
                    ((s)(((o)object0))).updateRememberedValue(object8);
                }
                Object object9 = ((s)(((o)object0))).rememberedValue();
                if(object9 == n2.getEmpty()) {
                    object9 = new I(6);
                    ((s)(((o)object0))).updateRememberedValue(object9);
                }
                Object object10 = ((s)(((o)object0))).rememberedValue();
                if(object10 == n2.getEmpty()) {
                    object10 = new a(19);
                    ((s)(((o)object0))).updateRememberedValue(object10);
                }
                net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.e.CafePagingLazyColumn(w1, null, null, ((Tc.n)j0), ((U7.a)object8), null, null, ((l)object9), null, ((p)object10), ((s)(((o)object0))), 0x30C06006, 358);
                return L.INSTANCE;
            }
            case 19: {
                A.checkNotNullParameter(((LazyListScope)object0), "$this$CafePagingLazyColumn");
                A.checkNotNullParameter(((List)object1), "items");
                ((LazyListIntervalContent)(((LazyListScope)object0))).items(((List)object1).size(), null, new ComposableSingletons.CafePagingLazyColumnKt.lambda__792620642.lambda.9.lambda.8.lambda.7..inlined.items.default.3(ComposableSingletons.CafePagingLazyColumnKt.lambda__792620642.lambda.9.lambda.8.lambda.7..inlined.items.default.1.INSTANCE, ((List)object1)), androidx.compose.runtime.internal.b.composableLambdaInstance(0xDA480CDF, true, new ComposableSingletons.CafePagingLazyColumnKt.lambda__792620642.lambda.9.lambda.8.lambda.7..inlined.items.default.4(((List)object1))));
                return L.INSTANCE;
            }
            case 20: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                }
                return L.INSTANCE;
            }
            case 21: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                }
                return L.INSTANCE;
            }
            case 22: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                List list0 = h0.listOf(new String[]{"test1", "test2", "test3", "test4", "test5", "test6"});
                androidx.compose.runtime.internal.a a2 = q.e;
                t t0 = androidx.compose.ui.w.Companion;
                n0 n01 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), androidx.compose.ui.g.Companion.getStart(), ((o)object0), 0);
                int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((o)object0), 0);
                androidx.compose.runtime.F f2 = ((s)(((o)object0))).getCurrentCompositionLocalMap();
                androidx.compose.ui.w w2 = n.materializeModifier(((s)(((o)object0))), t0);
                androidx.compose.ui.node.f f3 = androidx.compose.ui.node.g.Companion;
                U7.a a3 = f3.getConstructor();
                if(((s)(((o)object0))).getApplier() == null) {
                    androidx.compose.runtime.k.invalidApplier();
                }
                ((s)(((o)object0))).startReusableNode();
                if(((s)(((o)object0))).getInserting()) {
                    ((s)(((o)object0))).createNode(a3);
                }
                else {
                    ((s)(((o)object0))).useNode();
                }
                o o1 = Updater.constructor-impl(((s)(((o)object0))));
                p p1 = z.e(f3, o1, n01, o1, f2);
                if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v2)) {
                    z.w(v2, ((s)o1), v2, p1);
                }
                Updater.set-impl(((s)o1), w2, f3.getSetModifier());
                CafeHorizontalPagerKt.CafeHorizontalPagerWithIndicator-PfoAEA0(null, list0, null, null, null, 0.0f, androidx.compose.runtime.internal.b.rememberComposableLambda(0xFC72CBC, true, new u0(a2, 7), ((s)(((o)object0))), 54), ((s)(((o)object0))), 0x180030, 61);
                i1.Spacer(SizeKt.height-3ABfNKs(t0, 40.0f), ((s)(((o)object0))), 6);
                androidx.compose.runtime.internal.a a4 = androidx.compose.runtime.internal.b.rememberComposableLambda(0x74F56208, true, new androidx.sqlite.db.framework.a(a2, 1), ((s)(((o)object0))), 54);
                CafeHorizontalPagerKt.CafeHorizontalPagerWithScrollableTabs-WSk2ftU(null, list0, null, 0.0f, null, null, 0, null, null, q.f, a4, ((s)(((o)object0))), 0x30000030, 6, 509);
                ((s)(((o)object0))).endNode();
                return L.INSTANCE;
            }
            case 23: {
                A.checkNotNullParameter(((androidx.compose.runtime.saveable.l)object0), "$this$listSaver");
                A.checkNotNullParameter(((SnapshotStateList)object1), "it");
                return ((SnapshotStateList)object1).toList();
            }
            case 24: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                Map map0 = OcafeSideMenuSectionKt.createSideMenuFoldedInfo(false, false, false);
                OcafeProfile ocafeProfile0 = new OcafeProfile("", OcafeImage.Companion.empty(), "", "", ProfileType.PUBLIC, false, ProfileStatusModel.NORMAL);
                OcafeImage ocafeImage0 = OcafeImage.Companion.empty();
                FavoriteState favoriteState0 = FavoriteState.Companion.from(true, true);
                TableRestrictionStatus tableRestrictionStatus0 = new TableRestrictionStatus(null, null);
                List list1 = f0.listOf(new SideMenuTableInfo(0L, "ABC", ocafeImage0, TableType.Public, favoriteState0, true, tableRestrictionStatus0, 0, 0, 0x180, null));
                OcafeImage ocafeImage1 = OcafeImage.Companion.empty();
                FavoriteState favoriteState1 = FavoriteState.Companion.from(true, true);
                TableRestrictionStatus tableRestrictionStatus1 = new TableRestrictionStatus(null, null);
                List list2 = f0.listOf(new SideMenuTableInfo(0L, "ABC", ocafeImage1, TableType.Public, favoriteState1, true, tableRestrictionStatus1, 0, 0, 0x180, null));
                OcafeImage ocafeImage2 = OcafeImage.Companion.empty();
                FavoriteState favoriteState2 = FavoriteState.Companion.from(true, true);
                TableRestrictionStatus tableRestrictionStatus2 = new TableRestrictionStatus(null, null);
                E e0 = new E(map0, new Sc.a(new UserSideMenu(ocafeProfile0, list2, f0.listOf(new SideMenuTableInfo(0L, "ABC", ocafeImage2, TableType.Public, favoriteState2, true, tableRestrictionStatus2, 0, 0, 0x180, null)), list1), null, 2, null), false, 4, null);
                Object object11 = ((s)(((o)object0))).rememberedValue();
                if(object11 == o.Companion.getEmpty()) {
                    object11 = new I(12);
                    ((s)(((o)object0))).updateRememberedValue(object11);
                }
                net.daum.android.cafe.v5.presentation.screen.drawer.A.OcafeDrawerScreen(e0, ((l)object11), ((s)(((o)object0))), 0x30);
                return L.INSTANCE;
            }
            case 25: {
                ((Long)object0).longValue();
                A.checkNotNullParameter(((FavoriteState)object1), "<unused var>");
                return L.INSTANCE;
            }
            case 26: {
                ((Long)object0).longValue();
                A.checkNotNullParameter(((FavoriteState)object1), "<unused var>");
                return L.INSTANCE;
            }
            case 27: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                net.daum.android.cafe.v5.presentation.screen.home.composable.item.p.HomeAdLIstItem(new HomeAdItem(1L), null, ((o)object0), 0, 2);
                return L.INSTANCE;
            }
            case 28: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                Wc.t.HomeTitleEmoji(S0.ic_emoji_hot, ((o)object0), 0);
                return L.INSTANCE;
            }
            default: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                HomeAllCafePopularArticleItem homeAllCafePopularArticleItem0 = new HomeAllCafePopularArticleItem(h0.emptyList());
                Object object2 = ((s)(((o)object0))).rememberedValue();
                androidx.compose.runtime.n n0 = o.Companion;
                if(object2 == n0.getEmpty()) {
                    object2 = new e(12);
                    ((s)(((o)object0))).updateRememberedValue(object2);
                }
                Object object3 = ((s)(((o)object0))).rememberedValue();
                if(object3 == n0.getEmpty()) {
                    object3 = new e(13);
                    ((s)(((o)object0))).updateRememberedValue(object3);
                }
                Object object4 = ((s)(((o)object0))).rememberedValue();
                if(object4 == n0.getEmpty()) {
                    object4 = new I(15);
                    ((s)(((o)object0))).updateRememberedValue(object4);
                }
                u.HomeAllCafePopularListItem(homeAllCafePopularArticleItem0, ((U7.a)object2), ((U7.a)object3), ((l)object4), ((s)(((o)object0))), 0xDB0);
                return L.INSTANCE;
            }
        }
    }
}

