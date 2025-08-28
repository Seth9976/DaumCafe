package net.daum.android.cafe.v5.presentation.screen.otable.home.latest;

import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import net.daum.android.cafe.external.tiara.c;
import net.daum.android.cafe.v5.presentation.model.LatestPost;
import net.daum.android.cafe.v5.presentation.model.LatestPostItem.AdItem.Ad;
import net.daum.android.cafe.v5.presentation.model.LatestPostItem.AdItem.Placeholder;
import net.daum.android.cafe.v5.presentation.model.LatestPostItem.Notice;
import net.daum.android.cafe.v5.presentation.model.LatestPostItem;
import net.daum.android.cafe.v5.presentation.model.NoticePost;

public final class b implements p {
    public final int b;

    public b(int v) {
        this.b = v;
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
                D.a(null, new Notice(new NoticePost(0L, "", "공지사항입니다.")), ((o)object0), 0, 1);
                return L.INSTANCE;
            }
            case 1: {
                ((Integer)object0).intValue();
                A.checkNotNullParameter(((LatestPostItem)object1), "item");
                if(((LatestPostItem)object1) instanceof Ad) {
                    return ((Ad)(((LatestPostItem)object1))).getId();
                }
                if(((LatestPostItem)object1) instanceof Placeholder) {
                    return ((Placeholder)(((LatestPostItem)object1))).getId();
                }
                if(((LatestPostItem)object1) instanceof Notice) {
                    return ((Notice)(((LatestPostItem)object1))).hashCode();
                }
                if(!(((LatestPostItem)object1) instanceof LatestPost)) {
                    throw new NoWhenBranchMatchedException();
                }
                return ((LatestPost)(((LatestPostItem)object1))).getPostId();
            }
            case 2: {
                ((Integer)object0).intValue();
                A.checkNotNullParameter(((LatestPostItem)object1), "item");
                return G.getOrCreateKotlinClass(((LatestPostItem)object1).getClass()).getSimpleName();
            }
            default: {
                int v = (int)(((Integer)object0));
                A.checkNotNullParameter(((LatestPostItem)object1), "item");
                return ((LatestPostItem)object1) instanceof LatestPost ? new c(null, null, null, null, null, null, ((LatestPost)(((LatestPostItem)object1))).getTitle(), null, null, String.valueOf(((LatestPost)(((LatestPostItem)object1))).getTableId()), ((LatestPost)(((LatestPostItem)object1))).getPostId(), null, null, null, String.valueOf(v), null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFB9BF, null) : null;
            }
        }
    }
}

