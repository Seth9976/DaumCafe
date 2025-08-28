package net.daum.android.cafe.activity.myfeed.subscribe;

import F9.n;
import Ib.h1;
import Ja.i;
import Ld.e;
import Md.c;
import U7.l;
import U7.p;
import android.content.Context;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.lifecycle.D0;
import androidx.recyclerview.widget.F;
import androidx.recyclerview.widget.y0;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.profile.ProfileActivityViewModel;
import net.daum.android.cafe.activity.profile.ProfileFollowerViewModel;
import net.daum.android.cafe.activity.profile.ProfileFollowingViewModel;
import net.daum.android.cafe.activity.profile.X;
import net.daum.android.cafe.activity.profile.entity.ProfileFriendTab;
import net.daum.android.cafe.v5.presentation.model.SideMenuTableInfo;
import net.daum.android.cafe.v5.presentation.screen.drawer.composable.q;
import net.daum.android.cafe.v5.presentation.screen.drawer.composable.r;

public final class g implements l {
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public g(D0 d00, c c0, y0 y00, ProfileActivityViewModel profileActivityViewModel0, X x0, e e0, int v) {
        this.b = v;
        this.e = d00;
        this.c = c0;
        this.f = y00;
        this.g = profileActivityViewModel0;
        this.h = x0;
        this.d = e0;
        super();
    }

    public g(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, int v) {
        this.b = v;
        this.e = object0;
        this.f = object1;
        this.g = object2;
        this.c = object3;
        this.h = object4;
        this.d = object5;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        Object object1 = this.d;
        boolean z = false;
        Object object2 = this.h;
        Object object3 = this.g;
        Object object4 = this.c;
        Object object5 = this.f;
        Object object6 = this.e;
        switch(this.b) {
            case 0: {
                if(((w)object6).m().isShowItemListAnimation()) {
                    ((h1)object5).recyclerView.setItemAnimator(((F)object3));
                }
                else {
                    ((h1)object5).recyclerView.setItemAnimator(null);
                }
                boolean z1 = ((w)object6).m().hasMoreFeed();
                ArrayList arrayList0 = new ArrayList();
                A.checkNotNull(((List)object0));
                if(!(s0.firstOrNull(((List)object0)) instanceof qa.l)) {
                    arrayList0.add(0);
                }
                if(z1) {
                    arrayList0.add(((int)(((List)object0).size() + 1)));
                }
                ((c)object4).setIgnorePosition(arrayList0);
                ((oa.e)object2).submitList(((List)object0), new k(((e)object1), z1, 0));
                return L.INSTANCE;
            }
            case 1: {
                int v = ((ProfileFollowerViewModel)object6).getFollowListCnt();
                if(((List)object0).size() < v) {
                    z = true;
                    ((c)object4).setIgnorePosition(h0.mutableListOf(new Integer[]{((List)object0).size()}));
                }
                else {
                    ((c)object4).clearIgnorePosition();
                }
                ((i)object5).submitList(((List)object0), new k(((e)object1), z, 2));
                ((ProfileActivityViewModel)object3).updateFriendCount(ProfileFriendTab.FOLLOWER, v);
                ((X)object2).setFollowerTabCount(v);
                return L.INSTANCE;
            }
            case 2: {
                int v1 = ((ProfileFollowingViewModel)object6).getFollowListCnt();
                if(((List)object0).size() < v1) {
                    ((c)object4).setIgnorePosition(h0.mutableListOf(new Integer[]{((List)object0).size()}));
                }
                else {
                    ((c)object4).clearIgnorePosition();
                }
                ((Ja.k)object5).submitList(((List)object0), new n(((e)object1), ((List)object0), v1, 5));
                ((ProfileActivityViewModel)object3).updateFriendCount(ProfileFriendTab.FOLLOWING, v1);
                ((X)object2).setFollowingTabCount(v1);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((androidx.compose.ui.semantics.w)object0), "$this$clearAndSetSemantics");
                SemanticsPropertiesKt.setContentDescription(((androidx.compose.ui.semantics.w)object0), ((String)object6));
                String s = ((Context)object5).getString(Z0.acc_otable_move_to_otable);
                A.checkNotNullExpressionValue(s, "getString(...)");
                androidx.compose.ui.semantics.e e0 = new androidx.compose.ui.semantics.e(s, new r(((l)object4), ((SideMenuTableInfo)object3), 1));
                String s1 = ((Context)object5).getString((((SideMenuTableInfo)object3).getFavoriteState().isFavorite() ? Z0.acc_toggle_favorite_unset : Z0.acc_toggle_favorite_set));
                A.checkNotNullExpressionValue(s1, "getString(...)");
                androidx.compose.ui.semantics.e e1 = new androidx.compose.ui.semantics.e(s1, new q(((p)object2), ((SideMenuTableInfo)object3), 0));
                String s2 = ((Context)object5).getString((((SideMenuTableInfo)object3).getFavoriteState().isSubscribed() ? Z0.acc_toggle_subscribe_unset : Z0.acc_toggle_subscribe_set));
                A.checkNotNullExpressionValue(s2, "getString(...)");
                SemanticsPropertiesKt.setCustomActions(((androidx.compose.ui.semantics.w)object0), h0.listOf(new androidx.compose.ui.semantics.e[]{e0, e1, new androidx.compose.ui.semantics.e(s2, new q(((p)object1), ((SideMenuTableInfo)object3), 1))}));
                return L.INSTANCE;
            }
        }
    }
}

