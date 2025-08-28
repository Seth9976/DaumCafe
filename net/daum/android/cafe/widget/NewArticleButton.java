package net.daum.android.cafe.widget;

import android.animation.AnimatorInflater;
import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.O0;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.util.z0;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0013B\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000E\u0010\n\u001A\u00020\u000B2\u0006\u0010\f\u001A\u00020\rJ\u0010\u0010\u000E\u001A\u00020\u000B2\u0006\u0010\u000F\u001A\u00020\u0007H\u0016J\u0010\u0010\u0010\u001A\u00020\u000B2\u0006\u0010\u0011\u001A\u00020\u0012H\u0002¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/widget/NewArticleButton;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "bind", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "setVisibility", "visibility", "setShowState", "state", "Lnet/daum/android/cafe/widget/NewArticleButton$State;", "State", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NewArticleButton extends AppCompatTextView {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001A\u00020\u0007j\u0002\b\u0004j\u0002\b\u0005¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/widget/NewArticleButton$State;", "", "<init>", "(Ljava/lang/String;I)V", "SHOW", "HIDE", "isHide", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class State extends Enum {
        private static final a $ENTRIES;
        private static final State[] $VALUES;
        public static final enum State HIDE;
        public static final enum State SHOW;

        private static final State[] $values() [...] // Inlined contents

        static {
            State.SHOW = new State("SHOW", 0);
            State.HIDE = new State("HIDE", 1);
            State[] arr_newArticleButton$State = {State.SHOW, State.HIDE};
            State.$VALUES = arr_newArticleButton$State;
            A.checkNotNullParameter(arr_newArticleButton$State, "entries");
            State.$ENTRIES = new EnumEntriesList(arr_newArticleButton$State);
        }

        private State(String s, int v) {
            super(s, v);
        }

        public static a getEntries() {
            return State.$ENTRIES;
        }

        public final boolean isHide() {
            return this == State.HIDE;
        }

        public static State valueOf(String s) {
            return (State)Enum.valueOf(State.class, s);
        }

        public static State[] values() {
            return (State[])State.$VALUES.clone();
        }
    }

    public static final int $stable = 8;

    public NewArticleButton(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public NewArticleButton(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public NewArticleButton(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.setBackgroundResource(S0.shape_rectangle_solid_btnred_radius_21);
        this.setGravity(17);
        this.setMinWidth(z0.dp2px(87));
        this.setMinHeight(z0.dp2px(36));
        this.setText(Z0.new_article_button_text);
        this.setTextColor(context0.getColor(Q0.type_only_white));
        this.setTextSize(14.0f);
        this.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context0, O0.new_article_button));
    }

    public NewArticleButton(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0x1010084;
        }
        this(context0, attributeSet0, v);
    }

    public final void bind(RecyclerView recyclerView0) {
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        recyclerView0.addOnScrollListener(new net.daum.android.cafe.widget.a(this));
    }

    private final void setShowState(State newArticleButton$State0) {
        if(this.getVisibility() == 0) {
            this.setSelected(newArticleButton$State0.isHide());
        }
    }

    @Override  // android.view.View
    public void setVisibility(int v) {
        super.setVisibility(v);
        this.setShowState(State.SHOW);
    }
}

