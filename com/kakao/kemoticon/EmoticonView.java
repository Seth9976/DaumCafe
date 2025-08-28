package com.kakao.kemoticon;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bumptech.glide.c;
import com.bumptech.glide.q;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000F\u0010\u000B\u001A\u00020\nH\u0002¢\u0006\u0004\b\u000B\u0010\fJ\u0015\u0010\u000E\u001A\u00020\n2\u0006\u0010\r\u001A\u00020\u0006¢\u0006\u0004\b\u000E\u0010\u000FR\u0014\u0010\u0011\u001A\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R.\u0010\u0015\u001A\u0004\u0018\u00010\u00132\b\u0010\u0014\u001A\u0004\u0018\u00010\u00138\u0006@FX\u0086\u000E¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001A\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001A¨\u0006\u001B"}, d2 = {"Lcom/kakao/kemoticon/EmoticonView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/L;", "onEmoticonChanged", "()V", "sizePx", "setImageViewSize", "(I)V", "Landroid/widget/ImageView;", "imageView", "Landroid/widget/ImageView;", "Lcom/kakao/kemoticon/Emoticon;", "value", "emoticon", "Lcom/kakao/kemoticon/Emoticon;", "getEmoticon", "()Lcom/kakao/kemoticon/Emoticon;", "setEmoticon", "(Lcom/kakao/kemoticon/Emoticon;)V", "kemoticon_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class EmoticonView extends FrameLayout {
    private Emoticon emoticon;
    private final ImageView imageView;

    public EmoticonView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public EmoticonView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public EmoticonView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        ImageView imageView0 = new ImageView(context0);
        this.imageView = imageView0;
        this.addView(imageView0, -1, -1);
    }

    public EmoticonView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public final Emoticon getEmoticon() {
        return this.emoticon;
    }

    private final void onEmoticonChanged() {
        ((q)((q)c.with(this).load((this.emoticon == null ? null : this.emoticon.getSrc())).override(0x80000000)).placeholder(null)).into(this.imageView);
    }

    public final void setEmoticon(Emoticon emoticon0) {
        this.emoticon = emoticon0;
        this.onEmoticonChanged();
    }

    public final void setImageViewSize(int v) {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.imageView.getLayoutParams();
        A.checkNotNull(viewGroup$LayoutParams0, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams)viewGroup$LayoutParams0).width = v;
        ((FrameLayout.LayoutParams)viewGroup$LayoutParams0).height = v;
    }
}

