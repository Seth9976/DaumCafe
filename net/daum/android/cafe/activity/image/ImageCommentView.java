package net.daum.android.cafe.activity.image;

import Ib.m3;
import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils.TruncateAt;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup.LayoutParams;
import android.widget.RelativeLayout;
import android.widget.TextView;
import gb.m;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.util.E;
import net.daum.android.cafe.util.z;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000B\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001%B\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000E\u0010\u0015\u001A\u00020\u00162\u0006\u0010\u0017\u001A\u00020\u0010J\b\u0010\u0018\u001A\u00020\u0016H\u0002J\u000E\u0010\u0019\u001A\u00020\u00162\u0006\u0010\f\u001A\u00020\rJ\b\u0010\u001A\u001A\u00020\u0016H\u0002J\b\u0010\u001B\u001A\u00020\u0016H\u0002J\u000E\u0010\u001D\u001A\u00020\u00162\u0006\u0010\u001E\u001A\u00020\u0012J\b\u0010\u001F\u001A\u00020\u0016H\u0002J\u0006\u0010 \u001A\u00020\u0016J\u0010\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020$H\u0002R\u000E\u0010\n\u001A\u00020\u000BX\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000E\u0010\u000E\u001A\u00020\u0007X\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\u000F\u001A\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u001E\u0010\u0013\u001A\u00020\u00122\u0006\u0010\u0011\u001A\u00020\u0012@BX\u0086\u000E¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0014\u0010\u001C\u001A\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001A\u0004\b\u001C\u0010\u0014¨\u0006&"}, d2 = {"Lnet/daum/android/cafe/activity/image/ImageCommentView;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lnet/daum/android/cafe/databinding/ViewImageViewerCommentBinding;", "comment", "Lnet/daum/android/cafe/model/Comment;", "collapsedHeight", "listener", "Lnet/daum/android/cafe/activity/image/ImageCommentView$CommentViewEventListener;", "value", "", "isCollapsed", "()Z", "setEventListener", "", "commentViewEventListener", "initAnimation", "setComment", "drawCommentText", "initTextView", "isCommentEmpty", "setMoreButtonEnabled", "isEnabled", "expand", "collapse", "rawContentToHtml", "", "rawContent", "", "CommentViewEventListener", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ImageCommentView extends RelativeLayout {
    public static final int $stable = 8;
    public final m3 b;
    public Comment c;
    public int d;
    public d e;
    public boolean f;

    public ImageCommentView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public ImageCommentView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public ImageCommentView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        m3 m30 = m3.inflate(LayoutInflater.from(context0), this, true);
        A.checkNotNullExpressionValue(m30, "inflate(...)");
        this.b = m30;
        this.f = true;
        A.checkNotNullExpressionValue(m30.llMore, "llMore");
        c c0 = new c(this, 0);
        ViewKt.onClick$default(m30.llMore, 0L, 0, false, false, false, c0, 0x1F, null);
        A.checkNotNullExpressionValue(m30.llLandingBtn, "llLandingBtn");
        c c1 = new c(this, 1);
        ViewKt.onClick$default(m30.llLandingBtn, 0L, 0, false, false, false, c1, 0x1F, null);
        A.checkNotNullExpressionValue(m30.llLandingArea, "llLandingArea");
        c c2 = new c(this, 2);
        ViewKt.onClick$default(m30.llLandingArea, 0L, 0, false, false, false, c2, 0x1F, null);
        RelativeLayout relativeLayout0 = m30.getRoot();
        A.checkNotNullExpressionValue(relativeLayout0, "getRoot(...)");
        ViewKt.onClick$default(relativeLayout0, 0L, 0, false, false, false, new c(this, 3), 0x1F, null);
        m30.getRoot().setClickable(false);
        LayoutTransition layoutTransition0 = m30.llCommentArea.getLayoutTransition();
        layoutTransition0.setDuration(150L);
        layoutTransition0.setStartDelay(1, 80L);
    }

    public ImageCommentView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public final void a() {
        m3 m30 = this.b;
        if(this.f) {
            this.setMoreButtonEnabled(true);
            m30.tvCommentText.setEllipsize(TextUtils.TruncateAt.END);
            m30.tvCommentText.setMaxLines(1);
        }
        else {
            this.setMoreButtonEnabled(false);
            m30.tvCommentText.setEllipsize(null);
            m30.tvCommentText.setMaxLines(0x7FFFFFFF);
        }
        A.checkNotNullExpressionValue(m30.tvCommentText, "tvCommentText");
        int v = this.b() ? 8 : 0;
        m30.tvCommentText.setVisibility(v);
        TextView textView0 = m30.tvCommentText;
        A.checkNotNullExpressionValue(textView0, "tvCommentText");
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = textView0.getLayoutParams();
        if(viewGroup$LayoutParams0 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        viewGroup$LayoutParams0.width = -1;
        viewGroup$LayoutParams0.height = -2;
        textView0.setLayoutParams(viewGroup$LayoutParams0);
        m30.svCommentText.scrollTo(0, 0);
    }

    public final boolean b() {
        Comment comment0 = this.c;
        if(comment0 == null) {
            A.throwUninitializedPropertyAccessException("comment");
            comment0 = null;
        }
        String s = ImageCommentView.c(comment0.getContent()).toString();
        int v = s.length() - 1;
        int v1 = 0;
        boolean z = false;
        while(v1 <= v) {
            boolean z1 = A.compare(s.charAt((z ? v : v1)), 0x20) <= 0;
            if(z) {
                if(!z1) {
                    break;
                }
                --v;
            }
            else if(z1) {
                ++v1;
            }
            else {
                z = true;
            }
        }
        return z.isEmpty(s.subSequence(v1, v + 1).toString());
    }

    public static SpannableString c(String s) {
        return new SpannableString(U.fromHtml$default(N.replace$default(N.replace$default(s, "\n", "<br/>", false, 4, null), "&num", "&amp;num", false, 4, null), null, 1, null));
    }

    public final void collapse() {
        this.f = true;
        this.setMoreButtonEnabled(true);
        this.b.tvCommentWriterText.setSingleLine(true);
        this.b.tvCommentWriterText.setEllipsize(TextUtils.TruncateAt.END);
        A.checkNotNullExpressionValue(this.b.llLandingArea, "llLandingArea");
        this.b.llLandingArea.setVisibility(8);
        ObjectAnimator objectAnimator0 = ObjectAnimator.ofInt(this.b.tvCommentText, "height", new int[]{this.d});
        objectAnimator0.setDuration(300L);
        objectAnimator0.addListener(new e(this));
        objectAnimator0.start();
        m m0 = new m(this, 11);
        this.b.getRoot().postDelayed(m0, 200L);
        d d0 = this.e;
        if(d0 == null) {
            A.throwUninitializedPropertyAccessException("listener");
            d0 = null;
        }
        d0.onCollapse();
    }

    public final boolean isCollapsed() {
        return this.f;
    }

    public final void setComment(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        this.c = comment0;
        boolean z = z.isEmpty(comment0.username);
        m3 m30 = this.b;
        if(z) {
            A.checkNotNullExpressionValue(m30.llCommentWriter, "llCommentWriter");
            m30.llCommentWriter.setVisibility(8);
        }
        else {
            this.setMoreButtonEnabled(true);
            A.checkNotNullExpressionValue(m30.llCommentWriter, "llCommentWriter");
            m30.llCommentWriter.setVisibility(0);
            A.checkNotNullExpressionValue(m30.ivCommentWriterPic, "ivCommentWriterPic");
            String s = comment0.userProfileImg;
            Qb.z z1 = Qb.z.Companion.getProfileCircleIcon();
            Qb.m.loadBitmap$default(m30.ivCommentWriterPic, s, z1, null, null, 12, null);
            m30.tvCommentWriterText.setText(comment0.username);
        }
        E e0 = new E();
        Comment comment1 = this.c;
        if(comment1 == null) {
            A.throwUninitializedPropertyAccessException("comment");
            comment1 = null;
        }
        SpannableString spannableString0 = ImageCommentView.c(comment1.getContent());
        if(this.b()) {
            A.checkNotNullExpressionValue(m30.tvCommentText, "tvCommentText");
            m30.tvCommentText.setVisibility(8);
            return;
        }
        e0.append(spannableString0);
        m30.tvCommentText.setText(e0.build());
        this.a();
    }

    public final void setEventListener(d d0) {
        A.checkNotNullParameter(d0, "commentViewEventListener");
        this.e = d0;
    }

    public final void setMoreButtonEnabled(boolean z) {
        this.b.llMore.setEnabled(z);
    }
}

