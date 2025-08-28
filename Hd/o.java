package hd;

import U7.l;
import U7.p;
import U7.q;
import Vc.j;
import android.widget.LinearLayout;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.recyclerview.widget.s;
import ka.b;
import ka.c;
import ka.f;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.myfeed.bookmark.BookmarkFragment;
import net.daum.android.cafe.activity.myfeed.bookmark.Mode;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.d;
import net.daum.android.cafe.extension.e;
import net.daum.android.cafe.extension.g;
import net.daum.android.cafe.extension.h;
import net.daum.android.cafe.v5.presentation.model.LatestPost;
import net.daum.android.cafe.v5.presentation.model.OcafeErrorKt;
import net.daum.android.cafe.v5.presentation.model.OcafeShotSearchPost;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class o implements l {
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public o(l l0, Object object0, l l1, l l2, l l3, int v) {
        this.b = v;
        this.c = l0;
        this.g = object0;
        this.d = l1;
        this.e = l2;
        this.f = l3;
        super();
    }

    public o(q q0, ErrorLayoutType errorLayoutType0, p p0, Tc.l l0, l l1) {
        this.b = 2;
        super();
        this.d = q0;
        this.e = errorLayoutType0;
        this.f = p0;
        this.g = l0;
        this.c = l1;
    }

    public o(BookmarkFragment bookmarkFragment0, f f0, b b0, c c0, s s0) {
        this.b = 1;
        super();
        this.c = bookmarkFragment0;
        this.d = f0;
        this.e = b0;
        this.f = c0;
        this.g = s0;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((h)object0), "it");
                OcafeShotSearchPost ocafeShotSearchPost0 = (OcafeShotSearchPost)this.g;
                if(((h)object0) instanceof g) {
                    ((l)this.c).invoke(ocafeShotSearchPost0);
                    return L.INSTANCE;
                }
                if(((h)object0) instanceof e) {
                    ((l)this.d).invoke(ocafeShotSearchPost0);
                    return L.INSTANCE;
                }
                if(((h)object0) instanceof d) {
                    ((l)this.e).invoke(ocafeShotSearchPost0);
                    return L.INSTANCE;
                }
                if(!(((h)object0) instanceof net.daum.android.cafe.extension.f)) {
                    throw new NoWhenBranchMatchedException();
                }
                ((l)this.f).invoke(ocafeShotSearchPost0);
                return L.INSTANCE;
            }
            case 1: {
                BookmarkFragment bookmarkFragment0 = (BookmarkFragment)this.c;
                Mode mode0 = Mode.Edit;
                boolean z = false;
                bookmarkFragment0.t.setEnabled(((Mode)object0) == mode0);
                bookmarkFragment0.m().attachTabBar(((Mode)object0).toTabBarEvent());
                Mode mode1 = Mode.List;
                if(((Mode)object0) == mode1) {
                    bookmarkFragment0.m().clearSelectedIds();
                }
                bookmarkFragment0.getBinding().bookmarksSwipeRefreshLayout.setEnabled(((Mode)object0) == mode1);
                LinearLayout linearLayout0 = bookmarkFragment0.getBinding().bookmarksHeaderEditModeLayout;
                if(((Mode)object0) == mode0) {
                    z = true;
                }
                ViewKt.setVisibleOrGone(linearLayout0, z);
                A.checkNotNull(((Mode)object0));
                ((f)this.d).setMode(((Mode)object0));
                ((b)this.e).setMode(((Mode)object0));
                ((c)this.f).setMode(((Mode)object0));
                ((s)this.g).notifyDataSetChanged();
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((LazyListScope)object0), "$this$LazyColumn");
                q q0 = (q)this.d;
                if(q0 != null) {
                    LazyListScope.item$default(((LazyListScope)object0), null, null, androidx.compose.runtime.internal.b.composableLambdaInstance(0x6BE6F423, true, new j(q0, 2)), 3, null);
                }
                boolean z1 = OcafeErrorKt.hasLayout(((ErrorLayoutType)this.e));
                Tc.l l0 = (Tc.l)this.g;
                if(!z1) {
                    ((p)this.f).invoke(((LazyListScope)object0), l0.getItems());
                }
                l l1 = (l)this.c;
                if(l1 != null && l0.isLoading() && l0.isEmpty()) {
                    l1.invoke(((LazyListScope)object0));
                }
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((h)object0), "it");
                LatestPost latestPost0 = (LatestPost)this.g;
                if(((h)object0) instanceof g) {
                    ((l)this.c).invoke(latestPost0);
                    return L.INSTANCE;
                }
                if(((h)object0) instanceof e) {
                    ((l)this.d).invoke(latestPost0);
                    return L.INSTANCE;
                }
                if(((h)object0) instanceof d) {
                    ((l)this.e).invoke(latestPost0);
                    return L.INSTANCE;
                }
                if(!(((h)object0) instanceof net.daum.android.cafe.extension.f)) {
                    throw new NoWhenBranchMatchedException();
                }
                ((l)this.f).invoke(latestPost0);
                return L.INSTANCE;
            }
        }
    }
}

