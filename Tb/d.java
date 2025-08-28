package tb;

import Nb.f;
import Ob.i;
import U7.a;
import U7.l;
import android.app.Activity;
import com.kakao.keditor.plugin.itemspec.opengraph.OpenGraphItem;
import com.kakao.keditor.plugin.itemspec.opengraph.loader.OpenGraphAsyncLoader;
import kotlin.jvm.internal.A;

public final class d implements OpenGraphAsyncLoader {
    public static final int $stable;
    public final a a;
    public final l b;

    public d(a a0, l l0) {
        A.checkNotNullParameter(a0, "activity");
        A.checkNotNullParameter(l0, "onLoadFail");
        super();
        this.a = a0;
        this.b = l0;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.opengraph.loader.OpenGraphAsyncLoader
    public void loadAsync(OpenGraphItem openGraphItem0, l l0) {
        A.checkNotNullParameter(openGraphItem0, "item");
        A.checkNotNullParameter(l0, "callback");
        Activity activity0 = (Activity)this.a.invoke();
        if(activity0 instanceof i) {
            ((i)activity0).loadOpenGraph(openGraphItem0.getSourceUrl(), new f(openGraphItem0, 25, l0, this));
        }
    }
}

