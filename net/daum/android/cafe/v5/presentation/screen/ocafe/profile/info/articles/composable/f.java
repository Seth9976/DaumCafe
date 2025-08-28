package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.composable;

import Tc.n;
import U7.p;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.i1;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.m;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.t;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.search.result.post.D;
import net.daum.android.cafe.activity.search.result.post.y;
import net.daum.android.cafe.model.Cafe;
import net.daum.android.cafe.v5.domain.feature.r;
import net.daum.android.cafe.v5.domain.model.OcafeSearchShotResultOrder;
import net.daum.android.cafe.v5.domain.model.SuspendProfileModel;
import net.daum.android.cafe.v5.presentation.model.OcafeShotSearchPost;
import net.daum.android.cafe.v5.presentation.model.Shot.Normal;
import net.daum.android.cafe.v5.presentation.model.Shot.User;
import net.daum.android.cafe.v5.presentation.model.Shots;
import net.daum.android.cafe.v5.presentation.model.UserCreatedTable;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.i;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.c;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.l;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.e;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.a;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.v;
import net.daum.android.cafe.v5.presentation.screen.otable.shot.g;
import net.daum.android.cafe.v5.presentation.screen.otable.shot.q;
import net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.B;
import wa.b;

public final class f implements p {
    public final int b;

    public f(int v) {
        this.b = v;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                ((Integer)object0).intValue();
                A.checkNotNullParameter(((c)object1), "item");
                return ((c)object1).getPost().getPostId();
            }
            case 1: {
                ((Integer)object0).intValue();
                A.checkNotNullParameter(((l)object1), "item");
                return ((l)object1).getProfileId();
            }
            case 2: {
                ((Integer)object0).intValue();
                A.checkNotNullParameter(((e)object1), "item");
                return ((e)object1).getComment().hashCode();
            }
            case 3: {
                ((Integer)object0).intValue();
                A.checkNotNullParameter(((UserCreatedTable)object1), "item");
                return ((UserCreatedTable)object1).getTable().hashCode();
            }
            case 4: {
                ((Integer)object0).intValue();
                A.checkNotNullParameter(((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.c)object1), "item");
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.c)object1).hashCode();
            }
            case 5: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                n n0 = new n(null, null, 3, null);
                v v0 = new v("", OcafeSearchShotResultOrder.RECENCY, 1, n0, 0, null, null, 0x70, null);
                Object object2 = ((s)(((o)object0))).rememberedValue();
                androidx.compose.runtime.n n1 = o.Companion;
                if(object2 == n1.getEmpty()) {
                    object2 = new net.daum.android.cafe.v5.presentation.screen.composable.ad.e(28);
                    ((s)(((o)object0))).updateRememberedValue(object2);
                }
                Object object3 = ((s)(((o)object0))).rememberedValue();
                if(object3 == n1.getEmpty()) {
                    object3 = new net.daum.android.cafe.v5.presentation.screen.composable.ad.e(29);
                    ((s)(((o)object0))).updateRememberedValue(object3);
                }
                Object object4 = ((s)(((o)object0))).rememberedValue();
                if(object4 == n1.getEmpty()) {
                    object4 = new a(0);
                    ((s)(((o)object0))).updateRememberedValue(object4);
                }
                Object object5 = ((s)(((o)object0))).rememberedValue();
                if(object5 == n1.getEmpty()) {
                    object5 = new i(21);
                    ((s)(((o)object0))).updateRememberedValue(object5);
                }
                Object object6 = ((s)(((o)object0))).rememberedValue();
                if(object6 == n1.getEmpty()) {
                    object6 = new i(22);
                    ((s)(((o)object0))).updateRememberedValue(object6);
                }
                Object object7 = ((s)(((o)object0))).rememberedValue();
                if(object7 == n1.getEmpty()) {
                    object7 = new i(23);
                    ((s)(((o)object0))).updateRememberedValue(object7);
                }
                Object object8 = ((s)(((o)object0))).rememberedValue();
                if(object8 == n1.getEmpty()) {
                    object8 = new a(1);
                    ((s)(((o)object0))).updateRememberedValue(object8);
                }
                Object object9 = ((s)(((o)object0))).rememberedValue();
                if(object9 == n1.getEmpty()) {
                    object9 = new a(2);
                    ((s)(((o)object0))).updateRememberedValue(object9);
                }
                net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.l.OcafeSearchShotResultScreen(v0, ((U7.a)object2), ((U7.a)object3), ((U7.a)object4), ((U7.l)object5), ((U7.l)object6), ((U7.l)object7), ((U7.a)object8), ((U7.a)object9), ((s)(((o)object0))), 115043760);
                return L.INSTANCE;
            }
            case 6: {
                ((Integer)object0).intValue();
                A.checkNotNullParameter(((OcafeShotSearchPost)object1), "item");
                return ((OcafeShotSearchPost)object1).getPostId();
            }
            case 7: {
                A.checkNotNullParameter(((OcafeShotSearchPost)object1), "item");
                return new net.daum.android.cafe.external.tiara.c(null, null, null, null, null, null, ((OcafeShotSearchPost)object1).getTitle(), null, null, String.valueOf(((OcafeShotSearchPost)object1).getTableId()), ((OcafeShotSearchPost)object1).getPostId(), null, null, s0.joinToString$default(((OcafeShotSearchPost)object1).getShots(), ",", null, null, 0, null, null, 62, null), String.valueOf(((int)(((Integer)object0)))), null, null, null, null, null, null, null, null, null, null, null, null, 0x7FF99BF, null);
            }
            case 8: {
                ((Integer)object0).intValue();
                A.checkNotNullParameter(((SuspendProfileModel)object1), "item");
                return ((SuspendProfileModel)object1).hashCode();
            }
            case 9: {
                ((Integer)object0).intValue();
                A.checkNotNullParameter(((y)object1), "item");
                return ((y)object1).getCommentId();
            }
            case 10: {
                ((Integer)object0).intValue();
                A.checkNotNullParameter(((D)object1), "item");
                return ((D)object1).getPostId();
            }
            case 11: {
                A.checkNotNullParameter(((D)object1), "item");
                return new net.daum.android.cafe.external.tiara.c(null, null, null, null, null, null, ((D)object1).getTitle(), null, null, String.valueOf(((D)object1).getTableId()), ((D)object1).getPostId(), null, null, null, String.valueOf(((int)(((Integer)object0)))), null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFB9BF, null);
            }
            case 12: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                Y y0 = new Y("", 0L, null, 6, null);
                Shots shots0 = new Shots(h0.mutableListOf(new Normal[]{new Normal("돈"), new Normal("판교역")}), h0.mutableListOf(new User[]{new User("돈가스"), new User("라면"), new User("떡볶이"), new User("나는 이 세상 돈가스가 제일 좋아")}));
                g g0 = g.INSTANCE;
                sd.a a0 = new sd.a("", ((m)((s)(((o)object0))).consume(CompositionLocalsKt.getLocalFocusManager())), new FocusRequester());
                r r0 = new r(null, null, 3, null);
                Object object10 = ((s)(((o)object0))).rememberedValue();
                androidx.compose.runtime.n n2 = o.Companion;
                if(object10 == n2.getEmpty()) {
                    object10 = new net.daum.android.cafe.v5.presentation.screen.otable.shot.a(0);
                    ((s)(((o)object0))).updateRememberedValue(object10);
                }
                Object object11 = ((s)(((o)object0))).rememberedValue();
                if(object11 == n2.getEmpty()) {
                    object11 = new net.daum.android.cafe.v5.presentation.screen.otable.shot.a(1);
                    ((s)(((o)object0))).updateRememberedValue(object11);
                }
                Object object12 = ((s)(((o)object0))).rememberedValue();
                if(object12 == n2.getEmpty()) {
                    object12 = new net.daum.android.cafe.v5.presentation.screen.otable.shot.a(2);
                    ((s)(((o)object0))).updateRememberedValue(object12);
                }
                Object object13 = ((s)(((o)object0))).rememberedValue();
                if(object13 == n2.getEmpty()) {
                    object13 = new net.daum.android.cafe.v5.presentation.screen.otable.shot.a(3);
                    ((s)(((o)object0))).updateRememberedValue(object13);
                }
                Object object14 = ((s)(((o)object0))).rememberedValue();
                if(object14 == n2.getEmpty()) {
                    object14 = new net.daum.android.cafe.v5.presentation.screen.otable.shot.a(4);
                    ((s)(((o)object0))).updateRememberedValue(object14);
                }
                q.OtableAddShotScreen(y0, ((U7.l)object10), a0, shots0, 10, g0, true, ((U7.l)object11), ((U7.l)object12), ((U7.l)object13), r0, ((U7.l)object14), ((s)(((o)object0))), 0x36DB6036, 0x30);
                return L.INSTANCE;
            }
            case 13: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                t t0 = w.Companion;
                n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), androidx.compose.ui.g.Companion.getTop(), ((o)object0), 0);
                int v1 = k.getCurrentCompositeKeyHash(((o)object0), 0);
                F f0 = ((s)(((o)object0))).getCurrentCompositionLocalMap();
                w w0 = androidx.compose.ui.n.materializeModifier(((s)(((o)object0))), t0);
                androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
                U7.a a1 = f1.getConstructor();
                if(((s)(((o)object0))).getApplier() == null) {
                    k.invalidApplier();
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
                if(((s)o0).getInserting() || !A.areEqual(((s)o0).rememberedValue(), v1)) {
                    z.w(v1, ((s)o0), v1, p0);
                }
                Updater.set-impl(((s)o0), w0, f1.getSetModifier());
                w w1 = SizeKt.size-3ABfNKs(t0, 24.0f);
                ImageKt.Image(Z.g.painterResource(S0.ic_24_search, ((s)(((o)object0))), 0), "", w1, null, null, 0.0f, null, ((s)(((o)object0))), 0x1B0, 120);
                i1.Spacer(SizeKt.size-3ABfNKs(t0, 4.0f), ((s)(((o)object0))), 6);
                TextKt.Text--4IGK_g(Z.k.stringResource(Z0.WriteSelectTableSearchBar_description, ((s)(((o)object0))), 0), null, ud.c.INSTANCE.getColors(((s)(((o)object0))), 6).getType4(((s)(((o)object0))), 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ud.c.INSTANCE.getTypography(((s)(((o)object0))), 6).getBody2(), ((s)(((o)object0))), 0, 0, 0xFFFA);
                ((s)(((o)object0))).endNode();
                return L.INSTANCE;
            }
            case 14: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                n0 n01 = androidx.compose.foundation.layout.F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), androidx.compose.ui.g.Companion.getStart(), ((o)object0), 0);
                int v2 = k.getCurrentCompositeKeyHash(((o)object0), 0);
                s s0 = (s)(((o)object0));
                F f2 = s0.getCurrentCompositionLocalMap();
                w w2 = androidx.compose.ui.n.materializeModifier(s0, w.Companion);
                androidx.compose.ui.node.f f3 = androidx.compose.ui.node.g.Companion;
                U7.a a2 = f3.getConstructor();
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
                p p1 = z.e(f3, s0, n01, s0, f2);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
                    z.w(v2, s0, v2, p1);
                }
                Updater.set-impl(s0, w2, f3.getSetModifier());
                Y y1 = new Y("", 0L, null, 6, null);
                Object object15 = s0.rememberedValue();
                androidx.compose.runtime.n n3 = o.Companion;
                if(object15 == n3.getEmpty()) {
                    object15 = new net.daum.android.cafe.v5.presentation.screen.otable.shot.a(5);
                    s0.updateRememberedValue(object15);
                }
                Object object16 = s0.rememberedValue();
                if(object16 == n3.getEmpty()) {
                    object16 = new a(4);
                    s0.updateRememberedValue(object16);
                }
                Object object17 = s0.rememberedValue();
                if(object17 == n3.getEmpty()) {
                    object17 = new a(5);
                    s0.updateRememberedValue(object17);
                }
                B.WriteSelectTableSearchBar(y1, ((U7.l)object15), ((U7.a)object16), ((U7.a)object17), s0, 3510);
                Y y2 = new Y("검색 하고 싶은 테이블 이름을 입력 했을때", 0L, null, 6, null);
                Object object18 = s0.rememberedValue();
                if(object18 == n3.getEmpty()) {
                    object18 = new net.daum.android.cafe.v5.presentation.screen.otable.shot.a(6);
                    s0.updateRememberedValue(object18);
                }
                Object object19 = s0.rememberedValue();
                if(object19 == n3.getEmpty()) {
                    object19 = new a(6);
                    s0.updateRememberedValue(object19);
                }
                Object object20 = s0.rememberedValue();
                if(object20 == n3.getEmpty()) {
                    object20 = new a(7);
                    s0.updateRememberedValue(object20);
                }
                B.WriteSelectTableSearchBar(y2, ((U7.l)object18), ((U7.a)object19), ((U7.a)object20), s0, 3510);
                s0.endNode();
                return L.INSTANCE;
            }
            case 15: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                }
                return L.INSTANCE;
            }
            case 16: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                Object object21 = ((s)(((o)object0))).rememberedValue();
                androidx.compose.runtime.n n4 = o.Companion;
                if(object21 == n4.getEmpty()) {
                    object21 = new a(11);
                    ((s)(((o)object0))).updateRememberedValue(object21);
                }
                Object object22 = ((s)(((o)object0))).rememberedValue();
                if(object22 == n4.getEmpty()) {
                    object22 = new a(12);
                    ((s)(((o)object0))).updateRememberedValue(object22);
                }
                b.MyHomeNavigationBar(false, ((U7.a)object21), ((U7.a)object22), ((s)(((o)object0))), 438, 0);
                return L.INSTANCE;
            }
            case 17: {
                A.checkNotNullParameter(((Cafe)object0), "lhs");
                A.checkNotNullParameter(((Cafe)object1), "rhs");
                return (int)(((Cafe)object0).getDispord() - ((Cafe)object1).getDispord());
            }
            default: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                }
                return L.INSTANCE;
            }
        }
    }
}

