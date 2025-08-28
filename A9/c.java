package A9;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import android.content.Context;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.U2;
import androidx.compose.runtime.A0;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.Z0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.w;
import androidx.glance.appwidget.GlanceAppWidget;
import androidx.glance.appwidget.y0;
import cd.u;
import com.google.common.base.z;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.jvm.internal.Ref.ObjectRef;
import net.daum.android.cafe.activity.popular.table.PopularTableItemListScreenKt;
import net.daum.android.cafe.activity.profile.view.I;
import net.daum.android.cafe.activity.search.result.post.D;
import net.daum.android.cafe.appwidget.trend.TrendWidget;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.favorite.FavoriteToggleType;
import net.daum.android.cafe.favorite.d;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem;
import net.daum.android.cafe.v5.presentation.screen.composable.common.CafeTabLayoutKt;
import net.daum.android.cafe.v5.presentation.screen.composable.common.CafeTopBarLayoutContent;
import net.daum.android.cafe.v5.presentation.screen.composable.common.G0;
import net.daum.android.cafe.v5.presentation.screen.composable.common.I0;
import net.daum.android.cafe.v5.presentation.screen.view.t;

public final class c implements p {
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public c(int v, String s, Object object0, Object object1) {
        this.b = v;
        this.e = s;
        this.c = object0;
        this.d = object1;
        super();
    }

    public c(Painter painter0, String s, d0 d00) {
        this.b = 7;
        super();
        this.c = painter0;
        this.e = s;
        this.d = d00;
    }

    public c(Object object0, int v, Object object1, Object object2) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        this.e = object2;
        super();
    }

    public c(FavoriteState favoriteState0, I i0, String s) {
        this.b = 5;
        super();
        this.d = favoriteState0;
        this.c = i0;
        this.e = s;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        int v11;
        Object object12;
        Object object9;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((FavoriteState)object0), "<unused var>");
                A.checkNotNullParameter(((FavoriteToggleType)object1), "toggleType");
                ((e)this.c).d.invoke(((FavoriteState)this.d), ((FavoriteToggleType)object1), ((String)this.e));
                return L.INSTANCE;
            }
            case 1: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                q q0 = (q)this.c;
                Y0 y00 = (Y0)this.d;
                if(q0 == null) {
                    ((s)(((o)object0))).startReplaceGroup(0x50D5DC8C);
                }
                else {
                    ((s)(((o)object0))).startReplaceGroup(0x51634A7D);
                    w w0 = y00.weight(w.Companion, 1.0f, false);
                    n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                    int v = k.getCurrentCompositeKeyHash(((s)(((o)object0))), 0);
                    F f0 = ((s)(((o)object0))).getCurrentCompositionLocalMap();
                    w w1 = n.materializeModifier(((s)(((o)object0))), w0);
                    f f1 = androidx.compose.ui.node.g.Companion;
                    a a0 = f1.getConstructor();
                    if(((s)(((o)object0))).getApplier() == null) {
                        k.invalidApplier();
                    }
                    ((s)(((o)object0))).startReusableNode();
                    if(((s)(((o)object0))).getInserting()) {
                        ((s)(((o)object0))).createNode(a0);
                    }
                    else {
                        ((s)(((o)object0))).useNode();
                    }
                    o o0 = Updater.constructor-impl(((s)(((o)object0))));
                    p p0 = z.e(f1, o0, n00, o0, f0);
                    if(((s)o0).getInserting() || !A.areEqual(((s)o0).rememberedValue(), v)) {
                        z.w(v, ((s)o0), v, p0);
                    }
                    Updater.set-impl(((s)o0), w1, f1.getSetModifier());
                    q0.invoke(BoxScopeInstance.INSTANCE, ((s)(((o)object0))), 6);
                    ((s)(((o)object0))).endNode();
                }
                ((s)(((o)object0))).endReplaceGroup();
                ((androidx.compose.runtime.internal.a)this.e).invoke(y00, ((o)object0), 0);
                return L.INSTANCE;
            }
            case 2: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                t t0 = ((net.daum.android.cafe.v5.presentation.screen.ocafe.t)this.c).getProfile();
                boolean z = ((net.daum.android.cafe.v5.presentation.screen.ocafe.t)this.c).isVisibleBadge();
                boolean z1 = ((net.daum.android.cafe.v5.presentation.screen.ocafe.t)this.c).isVisibleWriteFirstTooltip();
                u.OcafeMainTopBar(null, ((U2)this.d), t0, z, z1, ((l)this.e), ((o)object0), 0, 1);
                return L.INSTANCE;
            }
            case 3: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                androidx.compose.ui.t t1 = w.Companion;
                a a1 = (a)this.c;
                boolean z2 = ((s)(((o)object0))).changed(a1);
                Object object2 = ((s)(((o)object0))).rememberedValue();
                if(z2 || object2 == o.Companion.getEmpty()) {
                    object2 = new Fa.F(a1, 10);
                    ((s)(((o)object0))).updateRememberedValue(object2);
                }
                w w2 = PaddingKt.padding(net.daum.android.cafe.extension.I.buttonClickable-Vn3bF5k$default(t1, null, null, ((a)object2), 3, null), ((O0)this.d));
                n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                int v1 = k.getCurrentCompositeKeyHash(((s)(((o)object0))), 0);
                F f2 = ((s)(((o)object0))).getCurrentCompositionLocalMap();
                w w3 = n.materializeModifier(((s)(((o)object0))), w2);
                f f3 = androidx.compose.ui.node.g.Companion;
                a a2 = f3.getConstructor();
                if(((s)(((o)object0))).getApplier() == null) {
                    k.invalidApplier();
                }
                ((s)(((o)object0))).startReusableNode();
                if(((s)(((o)object0))).getInserting()) {
                    ((s)(((o)object0))).createNode(a2);
                }
                else {
                    ((s)(((o)object0))).useNode();
                }
                o o1 = Updater.constructor-impl(((s)(((o)object0))));
                p p1 = z.e(f3, o1, n01, o1, f2);
                if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                    z.w(v1, ((s)o1), v1, p1);
                }
                Updater.set-impl(((s)o1), w3, f3.getSetModifier());
                TextKt.ProvideTextStyle(ud.c.INSTANCE.getTypography(((s)(((o)object0))), 6).getBody4(), b.rememberComposableLambda(-2014821464, true, new Id.f(5, ((q)this.e), BoxScopeInstance.INSTANCE), ((s)(((o)object0))), 54), ((s)(((o)object0))), 0x30);
                ((s)(((o)object0))).endNode();
                return L.INSTANCE;
            }
            case 4: {
                A.checkNotNullParameter(((LazyListScope)object0), "$this$CafeLazyColumn");
                A.checkNotNullParameter(((List)object1), "items");
                PopularTableItemListScreenKt.bindPopularTableItem(((LazyListScope)object0), ((net.daum.android.cafe.activity.popular.read.b)this.c), ((List)object1), ((l)this.d), ((FocusRequester)this.e));
                return L.INSTANCE;
            }
            case 5: {
                A.checkNotNullParameter(((FavoriteState)object0), "<unused var>");
                A.checkNotNullParameter(((FavoriteToggleType)object1), "toggleType");
                String s3 = ((I)this.c).c.getGrpCode();
                d d0 = new d(((FavoriteState)this.d), ((FavoriteToggleType)object1), s3, ((String)this.e));
                ((net.daum.android.cafe.activity.profile.e)((I)this.c).d).onClickFavorite(d0);
                return L.INSTANCE;
            }
            case 6: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                if(!((Ref.BooleanRef)this.c).element) {
                    Ref.ObjectRef ref$ObjectRef0 = (Ref.ObjectRef)this.d;
                    if(ref$ObjectRef0.element != null && !((HomeTrendKeywordItem)ref$ObjectRef0.element).getSearchTerms().isEmpty()) {
                        ((s)(((o)object0))).startReplaceGroup(1366407650);
                        net.daum.android.cafe.appwidget.trend.k.TrendWidgetList(((HomeTrendKeywordItem)ref$ObjectRef0.element), ((s)(((o)object0))), 0);
                        ((s)(((o)object0))).endReplaceGroup();
                        return L.INSTANCE;
                    }
                }
                ((s)(((o)object0))).startReplaceGroup(0x5170D78F);
                ((TrendWidget)this.e).b(((s)(((o)object0))), y0.$stable | GlanceAppWidget.$stable);
                ((s)(((o)object0))).endReplaceGroup();
                return L.INSTANCE;
            }
            case 7: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                ImageKt.Image(((Painter)this.c), ((String)this.e), null, null, null, 0.0f, ((d0)this.d), ((o)object0), 0, 60);
                return L.INSTANCE;
            }
            case 8: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                int v2 = 0;
                for(Object object3: ((List)this.c)) {
                    if(v2 < 0) {
                        h0.throwIndexOverflow();
                    }
                    w w4 = X0.weight$default(((Y0)this.d), w.Companion, 1.0f, false, 2, null);
                    String s4 = ((G0)object3).getText();
                    int v3 = ((G0)object3).getCount();
                    A0 a00 = (A0)this.e;
                    boolean z3 = a00.getIntValue() == v2;
                    boolean z4 = ((G0)object3).getBadge();
                    boolean z5 = ((s)(((o)object0))).changed(a00);
                    boolean z6 = ((s)(((o)object0))).changed(v2);
                    Object object4 = ((s)(((o)object0))).rememberedValue();
                    if((z5 | z6) != 0 || object4 == o.Companion.getEmpty()) {
                        object4 = new net.daum.android.cafe.activity.image.u(a00, v2);
                        ((s)(((o)object0))).updateRememberedValue(object4);
                    }
                    CafeTabLayoutKt.CafeTab2DepthButton(w4, s4, v3, v2, z3, z4, ((a)object4), ((s)(((o)object0))), 0, 0);
                    ++v2;
                }
                return L.INSTANCE;
            }
            case 9: {
                A.checkNotNullParameter(((Z0)object0), "$this$SubcomposeLayout");
                int v4 = g0.c.getMaxWidth-impl(((g0.c)object1).unbox-impl());
                int v5 = g0.c.getMaxHeight-impl(((g0.c)object1).unbox-impl());
                List list0 = ((Z0)object0).subcompose("content", ((p)this.c));
                int v6 = g0.c.getMaxWidth-impl(((g0.c)object1).unbox-impl()) / list0.size();
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                for(Object object5: list0) {
                    arrayList0.add(((m0)object5).measure-BRTryo0(g0.c.copy-Zbe2FdA$default(((g0.c)object1).unbox-impl(), v6, v6, 0, 0, 12, null)));
                }
                Iterator iterator2 = arrayList0.iterator();
                if(!iterator2.hasNext()) {
                    throw new NoSuchElementException();
                }
                Object object6 = iterator2.next();
                Integer integer0 = ((N0)object6).getWidth();
                while(iterator2.hasNext()) {
                    Object object7 = iterator2.next();
                    Integer integer1 = ((N0)object7).getWidth();
                    if(integer0.compareTo(integer1) < 0) {
                        integer0 = integer1;
                    }
                }
                g0.q q1 = g0.q.box-impl(g0.k.DpSize-YgX7TsA(((g0.e)this.d).toDp-u2uoSUM(integer0.intValue()), ((g0.e)this.d).toDp-u2uoSUM(v5)));
                ((D0)this.e).setValue(q1);
                return q0.layout$default(((Z0)object0), v4, v5, null, new I0(arrayList0, 0), 4, null);
            }
            case 10: {
                A.checkNotNullParameter(((Z0)object0), "$this$SubcomposeLayout");
                Iterable iterable0 = ((Z0)object0).subcompose(CafeTopBarLayoutContent.Collapsing, ((p)this.c));
                ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                for(Object object8: iterable0) {
                    arrayList1.add(((m0)object8).measure-BRTryo0(((g0.c)object1).unbox-impl()));
                }
                Iterator iterator4 = arrayList1.iterator();
                Integer integer2 = null;
                if(iterator4.hasNext()) {
                    object9 = iterator4.next();
                    if(iterator4.hasNext()) {
                        Integer integer3 = ((N0)object9).getHeight();
                        while(true) {
                            Object object10 = iterator4.next();
                            Integer integer4 = ((N0)object10).getHeight();
                            if(integer3.compareTo(integer4) < 0) {
                                object9 = object10;
                                integer3 = integer4;
                            }
                            if(!iterator4.hasNext()) {
                                break;
                            }
                        }
                    }
                }
                else {
                    object9 = null;
                }
                int v7 = 0;
                int v8 = ((N0)object9) == null ? 0 : ((N0)object9).getHeight();
                p p2 = (p)this.d;
                if(p2 == null) {
                    v11 = 0;
                }
                else {
                    Iterable iterable1 = ((Z0)object0).subcompose(CafeTopBarLayoutContent.Pinned, p2);
                    ArrayList arrayList2 = new ArrayList(i0.collectionSizeOrDefault(iterable1, 10));
                    for(Object object11: iterable1) {
                        arrayList2.add(((m0)object11).measure-BRTryo0(((g0.c)object1).unbox-impl()));
                    }
                    Iterator iterator6 = arrayList2.iterator();
                    if(iterator6.hasNext()) {
                        object12 = iterator6.next();
                        if(iterator6.hasNext()) {
                            int v9 = ((N0)object12).getHeight();
                            while(true) {
                                Object object13 = iterator6.next();
                                int v10 = ((N0)object13).getHeight();
                                if(v9 < v10) {
                                    object12 = object13;
                                    v9 = v10;
                                }
                                if(!iterator6.hasNext()) {
                                    break;
                                }
                            }
                        }
                    }
                    else {
                        object12 = null;
                    }
                    v11 = ((N0)object12) == null ? 0 : ((N0)object12).getHeight();
                }
                ArrayList arrayList3 = new ArrayList();
                androidx.compose.runtime.internal.a a3 = b.composableLambdaInstance(0x39F95FA6, true, new Wc.d(v8, v11, 1, ((androidx.compose.runtime.internal.a)this.e)));
                for(Object object14: ((Z0)object0).subcompose(CafeTopBarLayoutContent.TopBar, a3)) {
                    arrayList3.add(((m0)object14).measure-BRTryo0(((g0.c)object1).unbox-impl()));
                }
                Iterator iterator8 = arrayList3.iterator();
                if(iterator8.hasNext()) {
                    Object object15 = iterator8.next();
                    Integer integer5 = ((N0)object15).getHeight();
                    while(true) {
                        integer2 = integer5;
                    label_232:
                        if(!iterator8.hasNext()) {
                            break;
                        }
                        Object object16 = iterator8.next();
                        Integer integer6 = ((N0)object16).getHeight();
                        if(integer2.compareTo(integer6) < 0) {
                            integer5 = integer6;
                            continue;
                        }
                        if(false) {
                            break;
                        }
                        goto label_232;
                    }
                }
                if(integer2 != null) {
                    v7 = (int)integer2;
                }
                return q0.layout$default(((Z0)object0), g0.c.getMaxWidth-impl(((g0.c)object1).unbox-impl()), v7, null, new I0(arrayList3, 1), 4, null);
            }
            case 11: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                p p3 = (p)this.c;
                if(p3 == null || ((Y)this.d).getText().length() != 0) {
                    ((s)(((o)object0))).startReplaceGroup(-1920500675);
                }
                else {
                    ((s)(((o)object0))).startReplaceGroup(-1910090720);
                    p3.invoke(((s)(((o)object0))), 0);
                }
                ((s)(((o)object0))).endReplaceGroup();
                ((p)this.e).invoke(((o)object0), 0);
                return L.INSTANCE;
            }
            case 12: {
                A.checkNotNullParameter(((LazyListScope)object0), "$this$CafePagingLazyColumn");
                A.checkNotNullParameter(((List)object1), "items");
                TiaraSectionKt.itemsIndexedWithTiaraSection(((LazyListScope)object0), ((List)object1), new Fa.t(((String)this.e), 4), new net.daum.android.cafe.v5.presentation.screen.home.composable.item.c(27), new net.daum.android.cafe.v5.presentation.screen.home.composable.item.c(28), b.composableLambdaInstance(0x16AE1040, true, new net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.A(((l)this.d), ((net.daum.android.cafe.activity.popular.read.b)this.c))));
                return L.INSTANCE;
            }
            case 13: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                String s5 = Z.k.stringResource(net.daum.android.cafe.Z0.recommend_count, new Object[]{((String)this.e)}, ((o)object0), 0);
                String s6 = Z.k.stringResource(net.daum.android.cafe.Z0.acc_recommend_count, new Object[]{((String)this.e)}, ((o)object0), 0);
                Date date1 = Tb.l.toDate(((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.c)this.d).getPost().getCreatedAt());
                String s7 = K.formatTimeline(((Context)this.c), date1);
                A.checkNotNullExpressionValue(s7, "formatTimeline(...)");
                dd.d.OcafeTextWithDate(null, null, s5, s6, s7, ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.c)this.d).getPost().isNew(), ((o)object0), 0, 3);
                return L.INSTANCE;
            }
            default: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                String s = Z.k.stringResource(net.daum.android.cafe.Z0.recommend_count, new Object[]{((String)this.e)}, ((o)object0), 0);
                String s1 = Z.k.stringResource(net.daum.android.cafe.Z0.acc_recommend_count, new Object[]{((String)this.e)}, ((o)object0), 0);
                Date date0 = Tb.l.toDate(((D)this.d).getCreatedAt());
                String s2 = K.formatTimeline(((Context)this.c), date0);
                A.checkNotNullExpressionValue(s2, "formatTimeline(...)");
                dd.d.OcafeTextWithDate(null, null, s, s1, s2, ((D)this.d).isNew(), ((o)object0), 0, 3);
                return L.INSTANCE;
            }
        }
    }
}

