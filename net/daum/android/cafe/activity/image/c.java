package net.daum.android.cafe.activity.image;

import Ib.m3;
import U7.a;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;

public final class c implements a {
    public final int b;
    public final ImageCommentView c;

    public c(ImageCommentView imageCommentView0, int v) {
        this.b = v;
        this.c = imageCommentView0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                ImageCommentView imageCommentView1 = this.c;
                if(imageCommentView1.f) {
                    imageCommentView1.f = false;
                    m3 m30 = imageCommentView1.b;
                    imageCommentView1.d = m30.tvCommentText.getMeasuredHeight();
                    imageCommentView1.setMoreButtonEnabled(false);
                    Drawable drawable0 = m30.getRoot().getBackground();
                    if(drawable0 != null && drawable0 instanceof TransitionDrawable) {
                        ((TransitionDrawable)drawable0).startTransition(300);
                    }
                    int v = imageCommentView1.getContext().getColor(Q0.transparent);
                    m30.llCommentArea.setBackgroundColor(v);
                    m30.getRoot().setClickable(true);
                    A.checkNotNullExpressionValue(m30.llMore, "llMore");
                    m30.llMore.setVisibility(8);
                    m30.tvCommentText.setMaxLines(0x7FFFFFFF);
                    m30.tvCommentWriterText.setSingleLine(false);
                    d d0 = null;
                    m30.tvCommentWriterText.setEllipsize(null);
                    m30.tvCommentText.setEllipsize(null);
                    A.checkNotNullExpressionValue(m30.llLandingArea, "llLandingArea");
                    m30.llLandingArea.setVisibility(0);
                    d d1 = imageCommentView1.e;
                    if(d1 == null) {
                        A.throwUninitializedPropertyAccessException("listener");
                    }
                    else {
                        d0 = d1;
                    }
                    d0.onExpand();
                }
                return L.INSTANCE;
            }
            case 1: {
                d d2 = this.c.e;
                if(d2 == null) {
                    A.throwUninitializedPropertyAccessException("listener");
                    d2 = null;
                }
                d2.onClickLanding();
                return L.INSTANCE;
            }
            case 2: {
                ImageCommentView imageCommentView2 = this.c;
                if(!imageCommentView2.f) {
                    imageCommentView2.collapse();
                }
                return L.INSTANCE;
            }
            default: {
                ImageCommentView imageCommentView0 = this.c;
                if(!imageCommentView0.f) {
                    imageCommentView0.collapse();
                }
                return L.INSTANCE;
            }
        }
    }
}

