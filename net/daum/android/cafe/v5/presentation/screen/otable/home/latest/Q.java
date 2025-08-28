package net.daum.android.cafe.v5.presentation.screen.otable.home.latest;

import U7.a;
import U7.l;
import android.os.Bundle;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.c;
import net.daum.android.cafe.external.tiara.s;
import net.daum.android.cafe.v5.presentation.model.LatestPost;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;

public final class q implements l {
    public final int b;
    public final Object c;
    public final Object d;

    public q(int v, Object object0, Object object1) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        Object object1 = this.d;
        Object object2 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((G)object0), "it");
                if(((G)object0).getNeedFirstLoad()) {
                    ((OtableLatestPostFragment)object2).refresh();
                    return L.INSTANCE;
                }
                if(((Bundle)object1) != null) {
                    ((OtableLatestPostFragment)object2).o().setReloadAdEvent();
                }
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((OcafeProfile)object0), "it");
                ((OtableLatestPostFragment)object2).o().toggleRecommendPost(((k)(((n)object1))).getPost());
                return L.INSTANCE;
            }
            case 2: {
                if(((Integer)object0) != null && ((int)(((Integer)object0))) == T0.error_layout_button_write) {
                    ((l)object2).invoke(m.INSTANCE);
                    return L.INSTANCE;
                }
                if(((Integer)object0) != null && ((int)(((Integer)object0))) == T0.error_layout_button_retry) {
                    ((a)object1).invoke();
                }
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((LatestPost)object0), "it");
                ((l)object2).invoke(new k(((LatestPost)object0)));
                c c0 = new c(null, null, null, null, null, null, null, null, null, String.valueOf(((LatestPost)object0).getTableId()), ((LatestPost)object0).getPostId(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFF9FF, null);
                s.clickUserAction$default(((net.daum.android.cafe.external.tiara.n)object1), null, Layer.post_recommend_btn, c0, 1, null);
                return L.INSTANCE;
            }
        }
    }
}

