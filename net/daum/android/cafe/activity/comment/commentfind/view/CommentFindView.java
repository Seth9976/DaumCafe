package net.daum.android.cafe.activity.comment.commentfind.view;

import Bb.h;
import Fa.W;
import S9.a;
import S9.b;
import S9.f;
import U9.c;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup.LayoutParams;
import androidx.compose.runtime.A0;
import androidx.compose.runtime.D1;
import androidx.compose.runtime.o;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.e;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.widget.cafelayout.tabbar.CafeBottomTabBarComposeView;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0010\u000E\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\'\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001A\u00020\b\u00A2\u0006\u0004\b\t\u0010\nJ\u0010\u0010!\u001A\u00020\"2\u0006\u0010\u001D\u001A\u00020\u001EH\u0016J\u0010\u0010#\u001A\u00020\"2\u0006\u0010\u001F\u001A\u00020 H\u0016J\b\u0010$\u001A\u00020\"H\u0016J\b\u0010%\u001A\u00020\"H\u0016J\u0010\u0010&\u001A\u00020\"2\u0006\u0010\'\u001A\u00020(H\u0016J\b\u0010)\u001A\u00020\"H\u0016J\u0018\u0010*\u001A\u00020\"2\u0006\u0010\f\u001A\u00020\b2\u0006\u0010\u0013\u001A\u00020\bH\u0016J\b\u0010+\u001A\u00020\"H\u0016J\b\u0010,\u001A\u00020(H\u0016J\u0010\u0010-\u001A\u00020\"2\u0006\u0010.\u001A\u00020\bH\u0016J\u0010\u0010-\u001A\u00020\"2\u0006\u0010/\u001A\u000200H\u0016J\b\u00101\u001A\u00020\"H\u0002J\b\u00102\u001A\u00020\"H\u0002R+\u0010\f\u001A\u00020\b2\u0006\u0010\u000B\u001A\u00020\b8B@BX\u0082\u008E\u0002\u00A2\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010R+\u0010\u0013\u001A\u00020\b2\u0006\u0010\u000B\u001A\u00020\b8B@BX\u0082\u008E\u0002\u00A2\u0006\u0012\n\u0004\b\u0016\u0010\u0012\u001A\u0004\b\u0014\u0010\u000E\"\u0004\b\u0015\u0010\u0010R\u000E\u0010\u0017\u001A\u00020\u0018X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0019\u001A\u00020\u001AX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001B\u001A\u00020\u001CX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u001D\u001A\u0004\u0018\u00010\u001EX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001F\u001A\u00020 X\u0082\u000E\u00A2\u0006\u0002\n\u0000\u00A8\u00063"}, d2 = {"Lnet/daum/android/cafe/activity/comment/commentfind/view/CommentFindView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lnet/daum/android/cafe/activity/comment/commentfind/CommentFindContract$View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "<set-?>", "keyIndex", "getKeyIndex", "()I", "setKeyIndex", "(I)V", "keyIndex$delegate", "Landroidx/compose/runtime/MutableIntState;", "size", "getSize", "setSize", "size$delegate", "clickListener", "Landroid/view/View$OnClickListener;", "finderLayout", "Lnet/daum/android/cafe/activity/comment/commentfind/view/CommentFinderLayout;", "moveBarLayout", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/CafeBottomTabBarComposeView;", "presenter", "Lnet/daum/android/cafe/activity/comment/commentfind/CommentFindContract$Presenter;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/Section;", "setPresenter", "", "setTiaraSection", "show", "hideBar", "displayMoveBar", "display", "", "requestFocusToEditBox", "updateIndexView", "foldKeyboard", "isShowing", "showToast", "messageId", "message", "", "requestSearch", "jumpLogToTiara", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CommentFindView extends ConstraintLayout implements b {
    public static final int $stable = 8;
    public final A0 b;
    public final A0 c;
    public final T9.b d;
    public final CafeBottomTabBarComposeView e;
    public a f;
    public Section g;

    public CommentFindView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public CommentFindView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public CommentFindView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.b = D1.mutableIntStateOf(0);
        this.c = D1.mutableIntStateOf(0);
        h h0 = new h(this, 5);
        T9.b b0 = new T9.b(context0);
        this.addView(b0);
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = b0.getLayoutParams();
        if(viewGroup$LayoutParams0 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ((e)viewGroup$LayoutParams0).topToTop = 0;
        b0.setLayoutParams(((e)viewGroup$LayoutParams0));
        b0.setClickListener(h0);
        this.d = b0;
        CafeBottomTabBarComposeView cafeBottomTabBarComposeView0 = new CafeBottomTabBarComposeView(context0, null, 0, 6, null);
        cafeBottomTabBarComposeView0.setContent(androidx.compose.runtime.internal.b.composableLambdaInstance(0x73B56B19, true, new W(this, 1)));
        this.addView(cafeBottomTabBarComposeView0);
        ViewGroup.LayoutParams viewGroup$LayoutParams1 = cafeBottomTabBarComposeView0.getLayoutParams();
        if(viewGroup$LayoutParams1 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ((e)viewGroup$LayoutParams1).bottomToBottom = 0;
        cafeBottomTabBarComposeView0.setLayoutParams(((e)viewGroup$LayoutParams1));
        this.e = cafeBottomTabBarComposeView0;
        this.g = Section.general;
    }

    public CommentFindView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public static L c(CommentFindView commentFindView0, o o0, int v) {
        if((v & 3) == 2 && ((androidx.compose.runtime.s)o0).getSkipping()) {
            ((androidx.compose.runtime.s)o0).skipToGroupEnd();
            return L.INSTANCE;
        }
        int v1 = commentFindView0.getKeyIndex();
        int v2 = commentFindView0.getSize();
        boolean z = ((androidx.compose.runtime.s)o0).changedInstance(commentFindView0);
        Object object0 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = new T9.a(commentFindView0, 0);
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object0);
        }
        boolean z1 = ((androidx.compose.runtime.s)o0).changedInstance(commentFindView0);
        Object object1 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if(z1 || object1 == o.Companion.getEmpty()) {
            object1 = new T9.a(commentFindView0, 1);
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object1);
        }
        c.CommentFindMoveBottomBar(v1, v2, ((U7.a)object0), ((U7.a)object1), ((androidx.compose.runtime.s)o0), 0);
        return L.INSTANCE;
    }

    @Override  // S9.b
    public void displayMoveBar(boolean z) {
        ViewKt.setVisibleOrGone(this.e, z);
    }

    @Override  // S9.b
    public void foldKeyboard() {
        this.d.hideKeyboard();
    }

    private final int getKeyIndex() {
        return this.b.getIntValue();
    }

    private final int getSize() {
        return this.c.getIntValue();
    }

    @Override  // S9.b
    public void hideBar() {
        ViewKt.setGone(this);
        this.displayMoveBar(false);
    }

    @Override  // S9.b
    public boolean isShowing() {
        return this.getVisibility() == 0;
    }

    @Override  // S9.b
    public void requestFocusToEditBox() {
        this.d.requestFocusSearchEdit();
    }

    private final void setKeyIndex(int v) {
        this.b.setIntValue(v);
    }

    @Override  // S9.b
    public void setPresenter(a a0) {
        A.checkNotNullParameter(a0, "presenter");
        this.f = a0;
    }

    private final void setSize(int v) {
        this.c.setIntValue(v);
    }

    @Override  // S9.b
    public void setTiaraSection(Section section0) {
        A.checkNotNullParameter(section0, "tiaraSection");
        this.g = section0;
    }

    @Override  // S9.b
    public void show() {
        a a0 = this.f;
        if(a0 != null) {
            ((f)a0).sendTiaraPageView(this.g);
        }
        ViewKt.setVisible(this);
        a a1 = this.f;
        if(a1 != null) {
            ((f)a1).requestFocusToEditBoxWhenNoSearchResult();
        }
        a a2 = this.f;
        if(a2 != null) {
            ((f)a2).setHighlightForPreviousSearchQuery();
        }
    }

    @Override  // S9.b
    public void showToast(int v) {
        x0.showToast(this.getContext(), v);
    }

    @Override  // S9.b
    public void showToast(String s) {
        A.checkNotNullParameter(s, "message");
        x0.showToast(this.getContext(), s);
    }

    @Override  // S9.b
    public void updateIndexView(int v, int v1) {
        this.setKeyIndex(v);
        this.setSize(v1);
    }
}

