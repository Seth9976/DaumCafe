package net.daum.android.cafe.activity.myfeed.subscribe;

import U7.a;
import U7.l;
import androidx.compose.runtime.A0;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.List;
import kotlin.L;
import kotlin.text.N;
import net.daum.android.cafe.activity.write.article.data.dto.KeGrammarCheckRequest;
import net.daum.android.cafe.extension.B;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem;
import net.daum.android.cafe.v5.presentation.screen.otable.post.OpenPostItemType;
import net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostJavascriptInterface;
import net.daum.android.cafe.v5.presentation.screen.otable.post.P;
import sb.b;

public final class q implements a {
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public q(int v, Object object0, Object object1, Object object2, Object object3) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        this.e = object2;
        this.f = object3;
        super();
    }

    public q(String s, b b0, a a0, l l0) {
        this.b = 3;
        super();
        this.d = s;
        this.c = b0;
        this.e = a0;
        this.f = l0;
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                w.access$getViewModel(((w)this.c)).unsubscribeKeyword(((String)this.d), ((String)this.e), ((String)this.f));
                t.click$default(Section.top, Page.my_feed, Layer.unsubscribe_btn, null, null, null, 56, null);
                return L.INSTANCE;
            }
            case 1: {
                int v = B.randomIndex(((HomeRecommendFanCafeItem)this.c).getRecommendFanCafes());
                ((A0)this.f).setIntValue(v);
                List list0 = B.randomIndexes(((HomeRecommendFanCafeItem)this.c).getFandomCafes(), 3);
                B.addAll(((SnapshotStateList)this.d), list0, true);
                ((a)this.e).invoke();
                return L.INSTANCE;
            }
            case 2: {
                OpenPostItemType openPostItemType0 = OpenPostItemType.Companion.from(((String)this.f));
                ((P)((OtablePostJavascriptInterface)this.c).b).openPost(((String)this.d), ((String)this.e), openPostItemType0);
                return L.INSTANCE;
            }
            default: {
                KeGrammarCheckRequest keGrammarCheckRequest0 = new KeGrammarCheckRequest(N.replace$default(((String)this.d), "&", " ", false, 4, null));
                ((b)this.c).b.getGrammarErrors(keGrammarCheckRequest0).enqueue(new sb.a(((a)this.e), ((b)this.c), ((l)this.f)));
                return L.INSTANCE;
            }
        }
    }
}

