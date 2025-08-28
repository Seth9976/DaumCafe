package net.daum.android.cafe.widget.cafelayout.navigationbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.util.E;
import net.daum.android.cafe.util.z0;
import u0.h;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u001D\u001A\u0004\u0018\u00010\u001E2\u0006\u0010\u001F\u001A\u00020 J\u000E\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020$J\u000E\u0010%\u001A\u00020\"2\u0006\u0010&\u001A\u00020\'J\f\u0010(\u001A\u00020\u0007*\u00020\u000BH\u0002J\u000E\u0010)\u001A\u00020\"2\u0006\u0010*\u001A\u00020+J\u0010\u0010)\u001A\u00020\"2\b\b\u0001\u0010,\u001A\u00020\u0007J\u0006\u0010-\u001A\u00020\"J\u0006\u0010.\u001A\u00020\"J\u000E\u0010/\u001A\u00020\"2\u0006\u00100\u001A\u000201J\u0018\u00102\u001A\u00020\"2\b\b\u0001\u00103\u001A\u00020\u00072\u0006\u00104\u001A\u00020\u0007J\u000E\u00105\u001A\u00020\"2\u0006\u0010#\u001A\u00020$R\u0010\u0010\n\u001A\u0004\u0018\u00010\u000BX\u0082\u000E¢\u0006\u0002\n\u0000R\u0013\u0010\f\u001A\u0004\u0018\u00010\r8F¢\u0006\u0006\u001A\u0004\b\u000E\u0010\u000FR(\u0010\u0012\u001A\u0004\u0018\u00010\u00112\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011@FX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R(\u0010\u0018\u001A\u0004\u0018\u00010\u00172\b\u0010\u0010\u001A\u0004\u0018\u00010\u0017@FX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0019\u0010\u001A\"\u0004\b\u001B\u0010\u001C¨\u00066"}, d2 = {"Lnet/daum/android/cafe/widget/cafelayout/navigationbar/CafeSimpleTopNavigationBar;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "navigationBar", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "titleTextView", "Landroid/widget/TextView;", "getTitleTextView", "()Landroid/widget/TextView;", "value", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "menuClickListener", "getMenuClickListener", "()Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "setMenuClickListener", "(Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;)V", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "titleClickListener", "getTitleClickListener", "()Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "setTitleClickListener", "(Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;)V", "findButtonByType", "Landroid/view/View;", "type", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonType;", "setTitleTextAlpha", "", "alpha", "", "setTemplate", "template", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "layoutParamsHeight", "setTitleText", "text", "", "stringRes", "showTitleTextLeftDrawable", "hideTitleTextLeftDrawable", "setTitleVisibility", "visible", "", "setTitleWithCount", "titleRes", "count", "setSubIconsAlpha", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeSimpleTopNavigationBar extends FrameLayout {
    public static final int $stable = 8;
    public i b;
    public e c;
    public g d;

    public CafeSimpleTopNavigationBar(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public CafeSimpleTopNavigationBar(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public CafeSimpleTopNavigationBar(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
    }

    public CafeSimpleTopNavigationBar(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public final View findButtonByType(NavigationButtonType navigationButtonType0) {
        A.checkNotNullParameter(navigationButtonType0, "type");
        return this.b == null ? null : this.b.findButtonByType(navigationButtonType0);
    }

    public final e getMenuClickListener() {
        return this.c;
    }

    public final g getTitleClickListener() {
        return this.d;
    }

    public final TextView getTitleTextView() {
        return this.b == null ? null : this.b.getTitleTextView();
    }

    public final void hideTitleTextLeftDrawable() {
        i i0 = this.b;
        if(i0 != null) {
            i0.hideTitleTextLeftDrawable();
        }
    }

    public final void setMenuClickListener(e e0) {
        i i0 = this.b;
        if(i0 != null) {
            i0.setMenuClickListener(e0);
        }
        this.c = e0;
    }

    public final void setSubIconsAlpha(float f) {
        i i0 = this.b;
        if(i0 != null) {
            List list0 = i0.getSubButtons();
            if(list0 != null) {
                for(Object object0: list0) {
                    ((View)object0).setAlpha(f);
                    ViewKt.setVisibleOrInVisible(((View)object0), f > 0.0f);
                }
            }
        }
    }

    public final void setTemplate(NavigationBarTemplate navigationBarTemplate0) {
        A.checkNotNullParameter(navigationBarTemplate0, "template");
        this.removeAllViews();
        if(navigationBarTemplate0 != NavigationBarTemplate.NONE) {
            Context context0 = this.getContext();
            A.checkNotNullExpressionValue(context0, "getContext(...)");
            i i0 = navigationBarTemplate0.create(context0, this.c, this.d);
            i0.setLayoutParams(new FrameLayout.LayoutParams(-1, i0.getResources().getDimensionPixelSize(R0.navigation_bar_height) + (i0.useStatusbarPadding() ? z0.getStatusBarHeight() : 0)));
            i0.setTitleClickListener(this.d);
            i0.setMenuClickListener(this.c);
            this.b = i0;
            this.addView(i0);
        }
    }

    public final void setTitleClickListener(g g0) {
        i i0 = this.b;
        if(i0 != null) {
            i0.setTitleClickListener(g0);
        }
        this.d = g0;
    }

    public final void setTitleText(int v) {
        i i0 = this.b;
        if(i0 != null) {
            TextView textView0 = i0.getTitleTextView();
            if(textView0 != null) {
                textView0.setText(v);
            }
        }
    }

    public final void setTitleText(CharSequence charSequence0) {
        A.checkNotNullParameter(charSequence0, "text");
        i i0 = this.b;
        if(i0 != null) {
            TextView textView0 = i0.getTitleTextView();
            if(textView0 != null) {
                textView0.setText(charSequence0);
            }
        }
    }

    public final void setTitleTextAlpha(float f) {
        i i0 = this.b;
        if(i0 != null) {
            TextView textView0 = i0.getTitleTextView();
            if(textView0 != null) {
                textView0.setAlpha(f);
                ViewKt.setVisibleOrInVisible(textView0, f > 0.0f);
            }
        }
    }

    public final void setTitleVisibility(boolean z) {
        i i0 = this.b;
        if(i0 != null) {
            TextView textView0 = i0.getTitleTextView();
            if(textView0 != null) {
                ViewKt.setVisibleOrInVisible(textView0, z);
            }
        }
    }

    public final void setTitleWithCount(int v, int v1) {
        E e0 = new E().appendColored(this.getContext().getString(v), h.getColor(this.getContext(), Q0.type_1));
        if(v1 >= 0) {
            e0.appendSpaceDp(this.getContext(), 2).appendColored(String.valueOf(v1), h.getColor(this.getContext(), Q0.type_red));
        }
        TextView textView0 = this.getTitleTextView();
        if(textView0 != null) {
            textView0.setText(e0.build());
        }
    }

    public final void showTitleTextLeftDrawable() {
        i i0 = this.b;
        if(i0 != null) {
            i0.showTitleTextLeftDrawable();
        }
    }
}

