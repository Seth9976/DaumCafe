package net.daum.android.cafe.v5.presentation.screen.otable.search;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;

public final class o implements l {
    public final int b;
    public final CafeStateViewModel c;
    public final Enum d;

    public o(CafeStateViewModel cafeStateViewModel0, Enum enum0, int v) {
        this.b = v;
        this.c = cafeStateViewModel0;
        this.d = enum0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        CafeStateViewModel cafeStateViewModel0 = this.c;
        Enum enum0 = this.d;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((j)object0), "it");
                f f0 = ((j)object0).getFilter().copy(((OcafeCommentSearchFilter.SortOrder)enum0));
                ((s)cafeStateViewModel0).getClass();
                CafeStateViewModel.launchWithState$default(((s)cafeStateViewModel0), null, new OtableSearchCommentsResultViewModel.searchComments.2(1, ((s)cafeStateViewModel0), f0, null), 1, null);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((G)object0), "it");
                i i1 = i.copy$default(((G)object0).getFilter(), ((OcafePostSearchFilter.SearchRange)enum0), null, 2, null);
                ((O)cafeStateViewModel0).getClass();
                CafeStateViewModel.launchWithState$default(((O)cafeStateViewModel0), null, new OtableSearchPostsResultViewModel.searchPosts.2(1, ((O)cafeStateViewModel0), i1, null), 1, null);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((G)object0), "it");
                i i0 = i.copy$default(((G)object0).getFilter(), null, ((OcafePostSearchFilter.SortOrder)enum0), 1, null);
                ((O)cafeStateViewModel0).getClass();
                CafeStateViewModel.launchWithState$default(((O)cafeStateViewModel0), null, new OtableSearchPostsResultViewModel.searchPosts.2(1, ((O)cafeStateViewModel0), i0, null), 1, null);
                return L.INSTANCE;
            }
        }
    }
}

