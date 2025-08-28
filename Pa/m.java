package pa;

import Jd.a;
import android.content.Context;
import android.view.View.OnClickListener;
import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.myfeed.subscribe.entity.FeedItemType;
import net.daum.android.cafe.activity.myfeed.subscribe.s;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.util.z0;
import qa.g;
import ta.e;
import ta.i;

public final class m implements View.OnClickListener {
    public final int b;
    public final u c;
    public final g d;

    public m(u u0, g g0, int v) {
        this.b = v;
        this.c = u0;
        this.d = g0;
        super();
    }

    public m(g g0, u u0, int v) {
        this.b = v;
        this.d = g0;
        this.c = u0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        switch(this.b) {
            case 0: {
                ((s)this.c.c).onCafeInfoClick(this.d.getGrpCode());
                return;
            }
            case 1: {
                ((s)this.c.c).onCafeInfoClick(this.d.getGrpCode());
                return;
            }
            case 2: {
                g g1 = this.d;
                if(g1.getType().isBoard()) {
                    ((s)this.c.c).onBoardNameClick(g1.getGrpCode(), g1.getFldId());
                }
                return;
            }
            case 3: {
                g g2 = this.d;
                u u1 = this.c;
                if(g2.getType().isKeyword()) {
                    A.checkNotNull(view0);
                    u1.getClass();
                    String s = g2.getKeyword().length() <= 0 ? u1.d[FeedItemType.KEYWORD.ordinal()] : g2.getKeyword();
                    A.checkNotNull(s);
                    a.show$default(i.Companion.create(view0, s, g2.getHasKeyword(), g2.getHasKeywordAll()).setOnClickListener(new t(u1, g2)), z0.dp2px(-3), 0, 2, null);
                }
                else {
                    A.checkNotNull(view0);
                    u1.getClass();
                    a.show$default(e.Companion.create(view0, g2.getType()).setOnClickListener(new pa.s(u1, g2)), z0.dp2px(-3), 0, 2, null);
                }
                net.daum.android.cafe.external.tiara.t.click$default(Section.top, Page.my_feed, Layer.more_btn, null, null, null, 56, null);
                return;
            }
            default: {
                g g0 = this.d;
                u u0 = this.c;
                if(g0.isValid()) {
                    boolean z = g0.getArticleType().isArticle();
                    ((s)u0.c).onClick(z, g0.getGrpCode(), g0.getFldId(), g0.getDataId(), g0.getBoardName(), g0.getType(), g0.getTitle());
                    return;
                }
                Context context0 = u0.itemView.getContext();
                A.checkNotNullExpressionValue(context0, "getContext(...)");
                new xd.m(context0, 0, 2, null).setTitle(Z0.AlertDialog_confirm_title_hide_invalid_item).setPositiveButton(Z0.hide, new Bb.m(27, u0, g0)).setNegativeButton(Z0.cancel, new n(0)).show();
            }
        }
    }
}

