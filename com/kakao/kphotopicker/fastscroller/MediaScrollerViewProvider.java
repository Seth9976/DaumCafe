package com.kakao.kphotopicker.fastscroller;

import a3.c;
import a3.d;
import a3.g;
import a3.h;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.kakao.kphotopicker.R.layout;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001A\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\n\u0010\u000BJ\u0017\u0010\f\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\bJ\u0011\u0010\r\u001A\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\r\u0010\u000BJ\u0011\u0010\u000F\u001A\u0004\u0018\u00010\u000EH\u0016¢\u0006\u0004\b\u000F\u0010\u0010J\u000F\u0010\u0012\u001A\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001A\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/kakao/kphotopicker/fastscroller/MediaScrollerViewProvider;", "La3/c;", "<init>", "()V", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "provideHandleView", "(Landroid/view/ViewGroup;)Landroid/view/View;", "La3/d;", "provideHandleBehavior", "()La3/d;", "provideBubbleView", "provideBubbleBehavior", "Landroid/widget/TextView;", "provideBubbleTextView", "()Landroid/widget/TextView;", "", "getBubbleOffset", "()I", "handle", "Landroid/view/View;", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class MediaScrollerViewProvider extends c {
    private View handle;

    public MediaScrollerViewProvider() {
        super();
    }

    @Override  // a3.c
    public int getBubbleOffset() {
        return 0;
    }

    @Override  // a3.c
    public d provideBubbleBehavior() {
        return null;
    }

    @Override  // a3.c
    public TextView provideBubbleTextView() {
        return null;
    }

    @Override  // a3.c
    public View provideBubbleView(ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "container");
        View view0 = LayoutInflater.from(this.getContext()).inflate(layout.kphotopicker_media_fastscroller_title_indicator_layout, null, false);
        A.checkNotNullExpressionValue(view0, "inflate(...)");
        return view0;
    }

    @Override  // a3.c
    public d provideHandleBehavior() {
        View view0 = this.handle;
        if(view0 == null) {
            A.throwUninitializedPropertyAccessException("handle");
            view0 = null;
        }
        h h0 = new g(view0).withHideDelay(2000).build();
        A.checkNotNullExpressionValue(h0, "build(...)");
        View view1 = this.handle;
        if(view1 == null) {
            A.throwUninitializedPropertyAccessException("handle");
            return new MediaHandleBehavior(h0, new Builder(null).withGrabAnimator(-1).withReleaseAnimator(-1).build());
        }
        return new MediaHandleBehavior(h0, new Builder(view1).withGrabAnimator(-1).withReleaseAnimator(-1).build());
    }

    @Override  // a3.c
    public View provideHandleView(ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "container");
        View view0 = LayoutInflater.from(this.getContext()).inflate(layout.kphotopicker_media_fastscroller_handle_layout, null, false);
        view0.setVisibility(4);
        A.checkNotNullExpressionValue(view0, "apply(...)");
        this.handle = view0;
        return view0;
    }
}

