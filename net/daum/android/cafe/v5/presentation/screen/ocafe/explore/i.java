package net.daum.android.cafe.v5.presentation.screen.ocafe.explore;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.reflect.h;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingPageKt;
import net.daum.android.cafe.v5.presentation.screen.otable.TableFavoriteStateInfo;

public final class i implements p {
    public final int b;
    public final OcafeTableExploreFragment c;
    public final a2 d;

    public i(OcafeTableExploreFragment ocafeTableExploreFragment0, a2 a20, int v) {
        this.b = v;
        this.c = ocafeTableExploreFragment0;
        this.d = a20;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        a2 a20 = this.d;
        OcafeTableExploreFragment ocafeTableExploreFragment0 = this.c;
        if(this.b != 0) {
            if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                ((s)(((o)object0))).skipToGroupEnd();
                return L.INSTANCE;
            }
            boolean z = ((s)(((o)object0))).changedInstance(ocafeTableExploreFragment0);
            Object object2 = ((s)(((o)object0))).rememberedValue();
            if(z || object2 == o.Companion.getEmpty()) {
                object2 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.3.1.1(ocafeTableExploreFragment0);
                ((s)(((o)object0))).updateRememberedValue(object2);
            }
            boolean z1 = ((s)(((o)object0))).changedInstance(ocafeTableExploreFragment0);
            Object object3 = ((s)(((o)object0))).rememberedValue();
            if(z1 || object3 == o.Companion.getEmpty()) {
                object3 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.3.2.1(ocafeTableExploreFragment0);
                ((s)(((o)object0))).updateRememberedValue(object3);
            }
            boolean z2 = ((s)(((o)object0))).changedInstance(ocafeTableExploreFragment0);
            Object object4 = ((s)(((o)object0))).rememberedValue();
            if(z2 || object4 == o.Companion.getEmpty()) {
                object4 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.3.3.1(ocafeTableExploreFragment0);
                ((s)(((o)object0))).updateRememberedValue(object4);
            }
            boolean z3 = ((s)(((o)object0))).changedInstance(ocafeTableExploreFragment0);
            Object object5 = ((s)(((o)object0))).rememberedValue();
            if(z3 || object5 == o.Companion.getEmpty()) {
                object5 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.3.4.1(ocafeTableExploreFragment0);
                ((s)(((o)object0))).updateRememberedValue(object5);
            }
            boolean z4 = ((C)a20.getValue()).getScrollTop();
            TableFavoriteStateInfo tableFavoriteStateInfo0 = ((C)a20.getValue()).getChangedFavoriteState();
            OcafeTableExploreViewModel ocafeTableExploreViewModel0 = ocafeTableExploreFragment0.q();
            boolean z5 = ((s)(((o)object0))).changedInstance(ocafeTableExploreViewModel0);
            Object object6 = ((s)(((o)object0))).rememberedValue();
            if(z5 || object6 == o.Companion.getEmpty()) {
                object6 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.3.5.1(ocafeTableExploreViewModel0);
                ((s)(((o)object0))).updateRememberedValue(object6);
            }
            OcafeTableExploreViewModel ocafeTableExploreViewModel1 = ocafeTableExploreFragment0.q();
            boolean z6 = ((s)(((o)object0))).changedInstance(ocafeTableExploreViewModel1);
            Object object7 = ((s)(((o)object0))).rememberedValue();
            if(z6 || object7 == o.Companion.getEmpty()) {
                object7 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.3.6.1(ocafeTableExploreViewModel1);
                ((s)(((o)object0))).updateRememberedValue(object7);
            }
            OcafeTableRankingPageKt.OcafeTableRankingPageRoute(null, null, tableFavoriteStateInfo0, ((a)(((h)object7))), ((l)(((h)object3))), ((l)(((h)object2))), ((p)(((h)object4))), ((p)(((h)object5))), z4, ((l)(((h)object6))), ((s)(((o)object0))), 0, 3);
            return L.INSTANCE;
        }
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        Object object8 = a20.getValue();
        OcafeTableExploreViewModel ocafeTableExploreViewModel2 = ocafeTableExploreFragment0.q();
        boolean z7 = ((s)(((o)object0))).changedInstance(ocafeTableExploreViewModel2);
        Object object9 = ((s)(((o)object0))).rememberedValue();
        if(z7 || object9 == o.Companion.getEmpty()) {
            object9 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.1.1(ocafeTableExploreViewModel2);
            ((s)(((o)object0))).updateRememberedValue(object9);
        }
        boolean z8 = ((s)(((o)object0))).changedInstance(ocafeTableExploreFragment0);
        Object object10 = ((s)(((o)object0))).rememberedValue();
        if(z8 || object10 == o.Companion.getEmpty()) {
            object10 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.2.1(ocafeTableExploreFragment0);
            ((s)(((o)object0))).updateRememberedValue(object10);
        }
        OcafeTableExploreScreenKt.OcafeTableExploreScreen(null, ((C)object8), ((a)object9), ((a)object10), b.rememberComposableLambda(0xE6055D0D, true, new i(ocafeTableExploreFragment0, a20, 1), ((s)(((o)object0))), 54), b.rememberComposableLambda(0x748DF2F8, true, new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.l(ocafeTableExploreFragment0, a20), ((s)(((o)object0))), 54), ((s)(((o)object0))), 0x36000, 1);
        return L.INSTANCE;
    }
}

