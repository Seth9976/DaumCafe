package Vc;

import B1.d;
import U7.l;
import androidx.compose.ui.focus.D;
import androidx.compose.ui.text.a0;
import androidx.room.g;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.CommentShort;
import net.daum.android.cafe.v5.presentation.model.LatestPost;
import net.daum.android.cafe.v5.presentation.model.OcafeBanner;
import net.daum.android.cafe.v5.presentation.model.OcafeLabel;
import net.daum.android.cafe.v5.presentation.model.OtableExploreNewPostItem;
import net.daum.android.cafe.v5.presentation.model.RecommendTable;
import net.daum.android.cafe.v5.presentation.model.RecommendTablePost;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem.Keyword;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.m;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.o;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.p;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.q;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.s;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.t;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.w;

public final class m0 implements l {
    public final int b;
    public final l c;

    public m0(l l0, int v) {
        this.b = v;
        this.c = l0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((g0)object0), "it");
                this.c.invoke(((g0)object0));
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((d)object0), "it");
                g g0 = new g(((d)object0));
                this.c.invoke(g0);
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((D)object0), "it");
                Boolean boolean0 = Boolean.valueOf(((D)object0).getHasFocus());
                this.c.invoke(boolean0);
                return L.INSTANCE;
            }
            case 3: {
                this.c.invoke(object0);
                return object0;
            }
            case 4: {
                A.checkNotNullParameter(((CommentShort)object0), "it");
                this.c.invoke(((CommentShort)object0));
                return L.INSTANCE;
            }
            case 5: {
                ((Integer)object0).intValue();
                this.c.invoke(((Integer)object0));
                return L.INSTANCE;
            }
            case 6: {
                ((Integer)object0).intValue();
                this.c.invoke(((Integer)object0));
                return L.INSTANCE;
            }
            case 7: {
                A.checkNotNullParameter(((Keyword)object0), "it");
                l l0 = this.c;
                if(l0 != null) {
                    l0.invoke(((Keyword)object0));
                }
                return L.INSTANCE;
            }
            case 8: {
                A.checkNotNull(((Throwable)object0));
                this.c.invoke(((Throwable)object0));
                return L.INSTANCE;
            }
            case 9: {
                A.checkNotNullParameter(((a0)object0), "it");
                this.c.invoke(((a0)object0));
                return L.INSTANCE;
            }
            case 10: {
                A.checkNotNullParameter(((OcafeBanner)object0), "it");
                if(((OcafeBanner)object0).getUrl().length() > 0) {
                    net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.l l1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.l(((OcafeBanner)object0).getUrl());
                    this.c.invoke(l1);
                }
                return L.INSTANCE;
            }
            case 11: {
                A.checkNotNullParameter(((RecommendTable)object0), "it");
                w w0 = new w(((RecommendTable)object0));
                this.c.invoke(w0);
                return L.INSTANCE;
            }
            case 12: {
                A.checkNotNullParameter(((RecommendTablePost)object0), "it");
                s s0 = new s(((RecommendTablePost)object0));
                this.c.invoke(s0);
                return L.INSTANCE;
            }
            case 13: {
                p p0 = new p(((long)(((Long)object0))));
                this.c.invoke(p0);
                return L.INSTANCE;
            }
            case 14: {
                A.checkNotNullParameter(((OcafeLabel)object0), "it");
                if(((OcafeLabel)object0).getAction() != null) {
                    o o1 = new o(((OcafeLabel)object0).getAction());
                    this.c.invoke(o1);
                }
                return L.INSTANCE;
            }
            case 15: {
                A.checkNotNullParameter(((LatestPost)object0), "it");
                t t0 = new t(((LatestPost)object0));
                this.c.invoke(t0);
                return L.INSTANCE;
            }
            case 16: {
                A.checkNotNullParameter(((LatestPost)object0), "it");
                m m0 = new m(((LatestPost)object0));
                this.c.invoke(m0);
                return L.INSTANCE;
            }
            case 17: {
                A.checkNotNullParameter(((OtableExploreNewPostItem)object0), "it");
                q q0 = new q(((OtableExploreNewPostItem)object0));
                this.c.invoke(q0);
                return L.INSTANCE;
            }
            case 18: {
                p p1 = new p(((long)(((Long)object0))));
                this.c.invoke(p1);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((net.daum.android.cafe.activity.search.result.post.D)object0), "it");
                net.daum.android.cafe.v5.presentation.screen.otable.search.composable.o o0 = new net.daum.android.cafe.v5.presentation.screen.otable.search.composable.o(((net.daum.android.cafe.activity.search.result.post.D)object0));
                this.c.invoke(o0);
                return L.INSTANCE;
            }
        }
    }
}

