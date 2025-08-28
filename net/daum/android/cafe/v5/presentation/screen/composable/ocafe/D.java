package net.daum.android.cafe.v5.presentation.screen.composable.ocafe;

import U7.l;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.text.selection.W;
import androidx.compose.ui.text.input.Y;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.model.OcafeSideMenuSection;
import net.daum.android.cafe.v5.presentation.model.UserSideMenu;
import net.daum.android.cafe.v5.presentation.screen.composable.util.w;
import net.daum.android.cafe.v5.presentation.screen.drawer.composable.n;
import wc.e;

public final class d implements l {
    public final int b;
    public final boolean c;
    public final l d;
    public final Object e;
    public final Object f;

    public d(List list0, l l0, boolean z, W w0) {
        this.b = 0;
        super();
        this.e = list0;
        this.d = l0;
        this.c = z;
        this.f = w0;
    }

    public d(UserSideMenu userSideMenu0, Map map0, boolean z, l l0) {
        this.b = 1;
        super();
        this.e = userSideMenu0;
        this.f = map0;
        this.c = z;
        this.d = l0;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            A.checkNotNullParameter(((LazyListScope)object0), "$this$LazyColumn");
            UserSideMenu userSideMenu0 = (UserSideMenu)this.e;
            List list0 = userSideMenu0.getRecentVisitTables();
            Map map0 = (Map)this.f;
            boolean z = this.c;
            l l0 = this.d;
            if(!list0.isEmpty()) {
                Boolean boolean0 = (Boolean)map0.get(OcafeSideMenuSection.RecentlyVisited);
                n.a(((LazyListScope)object0), OcafeSideMenuSection.RecentlyVisited, list0, false, (boolean0 == null ? false : boolean0.booleanValue()), z, l0);
            }
            List list1 = userSideMenu0.getFavoriteTables();
            if(!list1.isEmpty()) {
                Boolean boolean1 = (Boolean)map0.get(OcafeSideMenuSection.Favorite);
                n.a(((LazyListScope)object0), OcafeSideMenuSection.Favorite, list1, true, (boolean1 == null ? false : boolean1.booleanValue()), z, l0);
            }
            List list2 = userSideMenu0.getCreatedTables();
            if(!list2.isEmpty()) {
                Boolean boolean2 = (Boolean)map0.get(OcafeSideMenuSection.CreatedTables);
                n.a(((LazyListScope)object0), OcafeSideMenuSection.CreatedTables, list2, true, (boolean2 == null ? false : boolean2.booleanValue()), z, l0);
            }
            return L.INSTANCE;
        }
        Y y0 = (Y)object0;
        A.checkNotNullParameter(y0, "newValue");
        Iterable iterable0 = (List)this.e;
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object1: iterable0) {
                if(!((w)object1).filter(y0.getText())) {
                    return L.INSTANCE;
                }
                if(false) {
                    break;
                }
            }
        }
        if(this.c) {
            String s = y0.getText();
            long v = ((W)this.f).getHandleColor-0d7_KjU();
            y0 = Y.copy-3r_uNRQ$default(y0, e.INSTANCE.buildAnnotatedStringWithWebLinks-mxwnekA(s, false, v), 0L, null, 6, null);
        }
        this.d.invoke(y0);
        return L.INSTANCE;
    }
}

