package net.daum.android.cafe.v5.presentation.screen.home.composable.item;

import U7.p;
import Wc.e;
import Z.k;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.text.style.Q;
import kotlin.L;
import kotlin.text.T;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendTablePost;

public final class k0 implements p {
    public final int b;
    public final HomeRecommendTablePost c;

    public k0(HomeRecommendTablePost homeRecommendTablePost0, int v) {
        this.b = v;
        this.c = homeRecommendTablePost0;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                e.HomeArticleThumbnailImage(this.c.getRepresentationImage(), S0.img_placeholder_table_rectangle_52_52, ((o)object0), 0, 0);
                return L.INSTANCE;
            }
            case 1: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                TextKt.Text--4IGK_g(this.c.getTitle(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, null, ((o)object0), 0, 0xC00, 0x1DFFE);
                return L.INSTANCE;
            }
            default: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                ((s)(((o)object0))).startReplaceGroup(0x25004BDD);
                String s = this.c.getContentSummary().getContent();
                if(T.isBlank(s)) {
                    s = k.stringResource(Z0.subscribe_content_default, ((s)(((o)object0))), 0);
                }
                ((s)(((o)object0))).endReplaceGroup();
                TextKt.Text--4IGK_g(s, null, 0L, 0L, null, null, null, 0L, null, null, 0L, Q.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, null, null, ((s)(((o)object0))), 0, 0xC30, 120830);
                return L.INSTANCE;
            }
        }
    }
}

