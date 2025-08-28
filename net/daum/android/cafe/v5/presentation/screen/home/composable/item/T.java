package net.daum.android.cafe.v5.presentation.screen.home.composable.item;

import U7.p;
import Wc.e;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.model.home.HomeAllCafePopularArticle;

public final class t implements p {
    public final int b;
    public final HomeAllCafePopularArticle c;

    public t(HomeAllCafePopularArticle homeAllCafePopularArticle0, int v) {
        this.b = v;
        this.c = homeAllCafePopularArticle0;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        int v = (int)(((Integer)object1));
        switch(this.b) {
            case 0: {
                if((v & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                e.HomeArticleText(this.c.getTitle(), 2, ((o)object0), 0x30);
                return L.INSTANCE;
            }
            case 1: {
                if((v & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                e.HomeArticleText(this.c.getGrpName(), 1, ((o)object0), 0x30);
                return L.INSTANCE;
            }
            default: {
                if((v & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                e.HomeArticleThumbnailImage(this.c.getImage(), 0, ((o)object0), 0, 2);
                return L.INSTANCE;
            }
        }
    }
}

