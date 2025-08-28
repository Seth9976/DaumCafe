package net.daum.android.cafe.activity.search.result;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.external.tiara.Layer;
import u5.f;
import u5.j;

public final class d implements f {
    public final SearchResultFragment a;

    public d(SearchResultFragment searchResultFragment0) {
        super();
        this.a = searchResultFragment0;
    }

    @Override  // u5.f
    public void onTabReselected(j j0) {
        A.checkNotNullParameter(j0, "tab");
        SearchResultFragment.access$getActivityViewModel(this.a).onTabReselected();
    }

    @Override  // u5.f
    public void onTabSelected(j j0) {
        Layer layer0;
        A.checkNotNullParameter(j0, "tab");
        switch(j0.getPosition()) {
            case 0: {
                layer0 = Layer.name_tab;
                break;
            }
            case 1: {
                layer0 = Layer.post_tab;
                break;
            }
            default: {
                layer0 = Layer.comment_tab;
            }
        }
        CafeBaseFragment.clickCode$default(this.a, layer0, null, null, null, 14, null);
    }

    @Override  // u5.f
    public void onTabUnselected(j j0) {
        A.checkNotNullParameter(j0, "tab");
    }
}

