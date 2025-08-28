package net.daum.android.cafe.v5.presentation.screen.ocafe.explore;

import U7.p;
import U7.q;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.lifecycle.D0;
import androidx.lifecycle.J0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import androidx.lifecycle.viewmodel.compose.a;
import dagger.hilt.android.lifecycle.HiltViewModelExtensions;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.reflect.h;
import n1.c;
import net.daum.android.cafe.v5.domain.model.OtableCategoryModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryPageKt;
import net.daum.android.cafe.v5.presentation.screen.otable.TableFavoriteStateInfo;

public final class l implements q {
    public final OcafeTableExploreFragment b;
    public final a2 c;

    public l(OcafeTableExploreFragment ocafeTableExploreFragment0, a2 a20) {
        super();
        this.b = ocafeTableExploreFragment0;
        this.c = a20;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        int v = (int)(((Integer)object2));
        A.checkNotNullParameter(((OtableCategoryModel)object0), "category");
        if((v & 6) == 0) {
            v |= (((s)(((o)object1))).changed(((OtableCategoryModel)object0)) ? 4 : 2);
        }
        if((v & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        s s0 = (s)(((o)object1));
        OcafeTableExploreFragment ocafeTableExploreFragment0 = this.b;
        boolean z = s0.changedInstance(ocafeTableExploreFragment0);
        Object object3 = s0.rememberedValue();
        if(z || object3 == o.Companion.getEmpty()) {
            object3 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.4.1.1(ocafeTableExploreFragment0);
            s0.updateRememberedValue(object3);
        }
        boolean z1 = s0.changedInstance(ocafeTableExploreFragment0);
        Object object4 = s0.rememberedValue();
        if(z1 || object4 == o.Companion.getEmpty()) {
            object4 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.4.2.1(ocafeTableExploreFragment0);
            s0.updateRememberedValue(object4);
        }
        boolean z2 = s0.changedInstance(ocafeTableExploreFragment0);
        Object object5 = s0.rememberedValue();
        if(z2 || object5 == o.Companion.getEmpty()) {
            object5 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.4.3.1(ocafeTableExploreFragment0);
            s0.updateRememberedValue(object5);
        }
        boolean z3 = s0.changedInstance(ocafeTableExploreFragment0);
        Object object6 = s0.rememberedValue();
        if(z3 || object6 == o.Companion.getEmpty()) {
            object6 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.4.4.1(ocafeTableExploreFragment0);
            s0.updateRememberedValue(object6);
        }
        String s1 = String.valueOf(((OtableCategoryModel)object0).getId());
        Object object7 = s0.rememberedValue();
        if((v & 14) == 4 || object7 == o.Companion.getEmpty()) {
            object7 = new n(((OtableCategoryModel)object0), 1);
            s0.updateRememberedValue(object7);
        }
        s0.startReplaceableGroup(0xFB046115);
        P0 p00 = a.INSTANCE.getCurrent(s0, a.$stable);
        if(p00 == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        J0 j00 = i1.a.createHiltViewModelFactory(p00, s0, 0);
        c c0 = p00 instanceof r ? HiltViewModelExtensions.withCreationCallback(((r)p00).getDefaultViewModelCreationExtras(), ((U7.l)object7)) : HiltViewModelExtensions.withCreationCallback(n1.a.INSTANCE, ((U7.l)object7));
        s0.startReplaceableGroup(0x671A9C9B);
        D0 d00 = androidx.lifecycle.viewmodel.compose.c.viewModel(net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.l.class, p00, s1, j00, c0, s0, 0x9048, 0);
        s0.endReplaceableGroup();
        s0.endReplaceableGroup();
        boolean z4 = ((C)this.c.getValue()).getScrollTop();
        TableFavoriteStateInfo tableFavoriteStateInfo0 = ((C)this.c.getValue()).getChangedFavoriteState();
        OcafeTableExploreViewModel ocafeTableExploreViewModel0 = ocafeTableExploreFragment0.q();
        boolean z5 = s0.changedInstance(ocafeTableExploreViewModel0);
        Object object8 = s0.rememberedValue();
        if(z5 || object8 == o.Companion.getEmpty()) {
            object8 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.4.6.1(ocafeTableExploreViewModel0);
            s0.updateRememberedValue(object8);
        }
        OcafeTableExploreViewModel ocafeTableExploreViewModel1 = ocafeTableExploreFragment0.q();
        boolean z6 = s0.changedInstance(ocafeTableExploreViewModel1);
        Object object9 = s0.rememberedValue();
        if(z6 || object9 == o.Companion.getEmpty()) {
            object9 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.4.7.1(ocafeTableExploreViewModel1);
            s0.updateRememberedValue(object9);
        }
        OcafeTableCategoryPageKt.OcafeTableCategoryPageRoute(null, ((net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.l)d00), z4, ((U7.l)(((h)object8))), tableFavoriteStateInfo0, ((U7.a)(((h)object9))), ((U7.l)(((h)object4))), ((U7.l)(((h)object3))), ((p)(((h)object5))), ((p)(((h)object6))), s0, 0, 1);
        return L.INSTANCE;
    }
}

