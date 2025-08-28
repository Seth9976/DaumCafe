package Tc;

import Jd.m;
import U7.a;
import U7.p;
import android.widget.ImageView;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.c;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.Cafe;
import net.daum.android.cafe.util.z0;
import net.daum.android.cafe.v5.domain.model.OcafeSideMenuSection;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;
import net.daum.android.cafe.v5.presentation.model.WriterSuspendStatus;
import net.daum.android.cafe.v5.presentation.screen.drawer.l;
import net.daum.android.cafe.v5.presentation.screen.otable.post.q;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;
import va.h;

public final class e implements a {
    public final int b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public e(Object object0, Object object1, boolean z, int v) {
        this.b = v;
        this.d = object0;
        this.e = object1;
        this.c = z;
        super();
    }

    public e(boolean z, j j0, List list0) {
        this.b = 0;
        super();
        this.c = z;
        this.d = j0;
        this.e = list0;
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                j j0 = (j)this.d;
                if(this.c) {
                    j0.a.clear();
                }
                j0.a.addAll(((List)this.e));
                return L.INSTANCE;
            }
            case 1: {
                p p0 = (p)this.d;
                if(p0 != null) {
                    p0.invoke(((MainTab)this.e), Boolean.valueOf(this.c));
                }
                return L.INSTANCE;
            }
            case 2: {
                l l0 = new l(((OcafeSideMenuSection)this.e), this.c);
                ((U7.l)this.d).invoke(l0);
                return L.INSTANCE;
            }
            case 3: {
                ImageView imageView0 = ((net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter.e)this.d).b.ivMore;
                A.checkNotNullExpressionValue(imageView0, "ivMore");
                WriterSuspendStatus writerSuspendStatus0 = ((OtablePostComment)this.e).getWriter().getSuspendStatus();
                q q0 = new q(this.c, writerSuspendStatus0, ((OtablePostComment)this.e).getDidIWrite());
                m.Companion.create(imageView0, ((OtablePostComment)this.e), q0, ((net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter.e)this.d).e).show(z0.dp2px(-15), z0.dp2px(4));
                t.click$default(Section.table, Page.comment_view, Layer.comment_more_btn, null, null, null, 56, null);
                return L.INSTANCE;
            }
            default: {
                ((net.daum.android.cafe.activity.myhome.t)((h)this.d).b).onClickCafeLayout(((Cafe)this.e));
                Map map0 = new c(null, ((Cafe)this.e).getGrpid(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFFFFD, null).toMap();
                t.click(Section.top, Page.my_cafe, (this.c ? Layer.favorite_cafe_title : Layer.my_cafe_title), map0);
                return L.INSTANCE;
            }
        }
    }
}

