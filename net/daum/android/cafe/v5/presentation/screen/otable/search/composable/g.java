package net.daum.android.cafe.v5.presentation.screen.otable.search.composable;

import U7.p;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.text.style.Q;
import kotlin.L;
import net.daum.android.cafe.activity.search.result.post.y;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.composable.d;

public final class g implements p {
    public final int b;
    public final y c;

    public g(y y0, int v) {
        this.b = v;
        this.c = y0;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if(this.b != 0) {
            if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                ((s)(((o)object0))).skipToGroupEnd();
                return L.INSTANCE;
            }
            d.CommentTableText(null, this.c.getTitle(), ((o)object0), 0, 1);
            return L.INSTANCE;
        }
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        TextKt.Text-IbK3jfQ(U.toAnnotatedString(U.rawContentToHtml(this.c.getContent())), null, 0L, 0L, null, null, null, 0L, null, null, 0L, Q.Companion.getEllipsis-gIe3tQ8(), false, 3, 0, null, null, null, ((o)object0), 0, 0xC30, 0x3D7FE);
        return L.INSTANCE;
    }
}

