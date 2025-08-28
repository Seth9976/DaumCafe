package net.daum.android.cafe.activity.comment;

import Ib.Z;
import Q9.v;
import U7.l;
import Y9.b;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.f1;
import id.c;
import id.d;
import id.e;
import id.g;
import id.h;
import java.util.List;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.s0;
import kotlin.collections.x0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.Comment;

public final class f implements l {
    public final int b;
    public final CommentsFragment c;

    public f(CommentsFragment commentsFragment0, int v) {
        this.b = v;
        this.c = commentsFragment0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        boolean z2;
        View view0;
        Object object1 = null;
        CommentsFragment commentsFragment0 = this.c;
        switch(this.b) {
            case 0: {
                List list0 = (List)object0;
                int v = commentsFragment0.F;
                if(v != 0) {
                    Z z0 = commentsFragment0.s;
                    if(z0 == null) {
                        A.throwUninitializedPropertyAccessException("binding");
                        z0 = null;
                    }
                    f1 f10 = z0.recyclerView.getLayoutManager();
                    A.checkNotNull(f10, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    int v1 = ((LinearLayoutManager)f10).findFirstVisibleItemPosition();
                    int v2 = ((LinearLayoutManager)f10).findLastVisibleItemPosition();
                    v v3 = commentsFragment0.u;
                    if(v1 >= 0 && v2 >= 0 && v1 <= v2) {
                        while(true) {
                            if(v3.getItemId(v1) == ((long)v)) {
                                view0 = ((LinearLayoutManager)f10).findViewByPosition(v1);
                                goto label_47;
                            }
                            if(v1 == v2) {
                                break;
                            }
                            ++v1;
                        }
                    }
                    view0 = null;
                    v1 = -1;
                label_47:
                    if(view0 == null) {
                        List list1 = v3.getCurrentList();
                        A.checkNotNullExpressionValue(list1, "getCurrentList(...)");
                        for(Object object2: s0.withIndex(list1)) {
                            Object object3 = ((x0)object2).getValue();
                            b b0 = object3 instanceof b ? ((b)object3) : null;
                            if(b0 != null) {
                                Comment comment0 = b0.getComment();
                                if(comment0 != null && comment0.seq == v) {
                                    object1 = object2;
                                    break;
                                }
                                if(false) {
                                    break;
                                }
                            }
                        }
                        int v6 = ((x0)object1) == null ? -1 : ((x0)object1).getIndex();
                        if(v6 >= 0) {
                            v1 = v6;
                        }
                        z2 = false;
                    }
                    else {
                        int[] arr_v = new int[2];
                        view0.getLocationOnScreen(arr_v);
                        int v4 = arr_v[1];
                        int v5 = view0.getHeight();
                        Z z1 = commentsFragment0.s;
                        if(z1 == null) {
                            A.throwUninitializedPropertyAccessException("binding");
                        }
                        else {
                            object1 = z1;
                        }
                        object1.writerView.getLocationOnScreen(arr_v);
                        z2 = v5 + v4 - arr_v[1] <= 0;
                    }
                    if(v1 != -1) {
                        if(z2) {
                            v3.setHighlightCommentId(v);
                        }
                        else {
                            commentsFragment0.q(v1, true, commentsFragment0.G);
                        }
                        commentsFragment0.G = false;
                    }
                }
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((List)object0), "it");
                commentsFragment0.o().attachImage(((String)((List)object0).get(0)));
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((Long)object0), "it");
                Z z3 = commentsFragment0.s;
                if(z3 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                    throw new NullPointerException();
                }
                return Boolean.valueOf(z3.writerView.hasWindowFocus());
            }
            default: {
                A.checkNotNullParameter(((h)object0), "it");
                commentsFragment0.getClass();
                if(((h)object0) instanceof d) {
                    t.click$default(commentsFragment0.H, Page.comment_view_tab, Layer.quickmenu_btn, null, null, null, 56, null);
                }
                else {
                    if(((h)object0) instanceof g) {
                        commentsFragment0.n().openArticle();
                        t.click$default(commentsFragment0.H, Page.comment_view_tab, Layer.article_view_btn, null, null, null, 56, null);
                        commentsFragment0.getMainTabBarController().toggleOrGone(A.areEqual(((h)object0), d.INSTANCE));
                        return L.INSTANCE;
                    }
                    if(((h)object0) instanceof id.f) {
                        commentsFragment0.n().toFirstComment();
                        t.click$default(commentsFragment0.H, Page.comment_view_tab, Layer.first_comment_btn, null, null, null, 56, null);
                        commentsFragment0.getMainTabBarController().toggleOrGone(A.areEqual(((h)object0), d.INSTANCE));
                        return L.INSTANCE;
                    }
                    if(((h)object0) instanceof c) {
                        commentsFragment0.n().openWriteForm();
                        t.click$default(commentsFragment0.H, Page.comment_view_tab, Layer.comment_write_btn, null, null, null, 56, null);
                    }
                    else if(((h)object0) instanceof e) {
                        commentsFragment0.n().refreshAll();
                        t.click$default(commentsFragment0.H, Page.comment_view_tab, Layer.refresh_btn_2, null, null, null, 56, null);
                    }
                    else {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                commentsFragment0.getMainTabBarController().toggleOrGone(A.areEqual(((h)object0), d.INSTANCE));
                return L.INSTANCE;
            }
        }
    }
}

