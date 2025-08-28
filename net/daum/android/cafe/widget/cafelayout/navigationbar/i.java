package net.daum.android.cafe.widget.cafelayout.navigationbar;

import U7.l;
import android.content.Context;
import android.text.TextUtils.TruncateAt;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.FrameLayout.LayoutParams;
import android.widget.LinearLayout;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.M;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.extension.B;
import net.daum.android.cafe.extension.D;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.util.setting.a;
import net.daum.android.cafe.util.z0;
import w0.t;

public final class i extends RelativeLayout {
    public static final int $stable = 8;
    public final int b;
    public final int c;
    public boolean d;
    public boolean e;
    public NavigationBar.TitleSurroundIconCount f;
    public View g;
    public final ArrayList h;
    public final ArrayList i;
    public NavigationBar.TitleArrangement j;
    public final List k;
    public TextView l;
    public TextView m;
    public final LinearLayout n;
    public Integer o;
    public boolean p;
    public e q;
    public g r;
    public final int s;
    public final int t;

    public i(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public i(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public i(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.b = t.getColor(context0.getResources(), Q0.line_3, context0.getTheme());
        this.c = this.getResources().getDimensionPixelSize(R0.navigation_bar_bottom_height);
        this.d = true;
        this.f = NavigationBar.TitleSurroundIconCount.AUTOMATIC;
        ArrayList arrayList0 = new ArrayList();
        this.h = arrayList0;
        ArrayList arrayList1 = new ArrayList();
        this.i = arrayList1;
        this.j = NavigationBar.TitleArrangement.CENTER_PARENT;
        this.k = h0.listOfNotNull(new f[]{s0.firstOrNull(arrayList0), s0.firstOrNull(arrayList1)});
        this.p = true;
        this.s = Q0.type_1;
        this.t = Q0.type_3;
        FrameLayout.LayoutParams frameLayout$LayoutParams0 = new FrameLayout.LayoutParams(-1, this.getResources().getDimensionPixelOffset(R0.navigation_bar_height));
        frameLayout$LayoutParams0.gravity = 0x30;
        this.setLayoutParams(frameLayout$LayoutParams0);
        LinearLayout linearLayout0 = new LinearLayout(context0);
        linearLayout0.setOrientation(1);
        RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = new RelativeLayout.LayoutParams(-2, -1);
        linearLayout0.setGravity(17);
        linearLayout0.setLayoutParams(relativeLayout$LayoutParams0);
        this.n = linearLayout0;
        this.d();
        if(a.INSTANCE.isDevOrInhouse()) {
            TextView textView0 = new TextView(this.getContext());
            textView0.setTextSize(1, 11.0f);
            RelativeLayout.LayoutParams relativeLayout$LayoutParams1 = new RelativeLayout.LayoutParams(-2, -2);
            relativeLayout$LayoutParams1.topMargin = z0.dp2px(3.0f);
            relativeLayout$LayoutParams1.addRule(14);
            textView0.setLayoutParams(relativeLayout$LayoutParams1);
            textView0.setText("301635");
            textView0.setTextColor(textView0.getContext().getColor(Q0.type_red));
            this.addView(textView0);
        }
    }

    public i(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public final void a(int v, String s, boolean z) {
        TextView textView0 = new TextView(this.getContext());
        RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = new RelativeLayout.LayoutParams(-2, -2);
        textView0.setGravity(1);
        textView0.setLayoutParams(relativeLayout$LayoutParams0);
        textView0.setEllipsize(TextUtils.TruncateAt.END);
        textView0.setGravity(17);
        textView0.setHorizontallyScrolling(false);
        textView0.setSingleLine();
        textView0.setText(s);
        textView0.setTextColor(textView0.getContext().getColor(v));
        textView0.setTextSize(2, 16.0f);
        if(z) {
            textView0.setTypeface(textView0.getTypeface(), 1);
        }
        textView0.setId(T0.navigation_bar_title_text);
        this.setTitleTextView(textView0);
        this.n.addView(this.l);
    }

    public static final void access$addTitleView(i i0) {
        LinearLayout linearLayout0 = i0.n;
        i0.addView(linearLayout0);
        ArrayList arrayList0 = i0.i;
        ArrayList arrayList1 = i0.h;
        if(i0.j == NavigationBar.TitleArrangement.CENTER_BLANK) {
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = linearLayout0.getLayoutParams();
            if(viewGroup$LayoutParams0 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            }
            ((RelativeLayout.LayoutParams)viewGroup$LayoutParams0).addRule(1, ((f)s0.last(arrayList1)).getView().getId());
            ((RelativeLayout.LayoutParams)viewGroup$LayoutParams0).addRule(0, ((f)s0.last(arrayList0)).getView().getId());
            linearLayout0.setLayoutParams(((RelativeLayout.LayoutParams)viewGroup$LayoutParams0));
        }
        else {
            ViewGroup.LayoutParams viewGroup$LayoutParams1 = linearLayout0.getLayoutParams();
            if(viewGroup$LayoutParams1 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            }
            ((RelativeLayout.LayoutParams)viewGroup$LayoutParams1).addRule(14);
            linearLayout0.setLayoutParams(((RelativeLayout.LayoutParams)viewGroup$LayoutParams1));
        }
        if(i0.j == NavigationBar.TitleArrangement.CENTER_PARENT) {
            switch(h.$EnumSwitchMapping$0[i0.f.ordinal()]) {
                case 1: {
                    if(arrayList1.size() <= 1 && arrayList0.size() <= 1) {
                        i0.b();
                        return;
                    }
                    i0.c();
                    break;
                }
                case 2: {
                    i0.b();
                    return;
                }
                case 3: {
                    i0.c();
                    return;
                }
                case 4: {
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
    }

    public static final void access$setTitleTextSurroundIconCount$p(i i0, NavigationBar.TitleSurroundIconCount navigationBar$TitleSurroundIconCount0) {
        i0.f = navigationBar$TitleSurroundIconCount0;
    }

    public final void addLeftButton(NavigationButtonType navigationButtonType0, NavigationButtonIcon navigationButtonIcon0, Integer integer0, Integer integer1, Integer integer2) {
        A.checkNotNullParameter(navigationButtonType0, "type");
        A.checkNotNullParameter(navigationButtonIcon0, "viewType");
        Context context0 = this.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        View view0 = navigationButtonIcon0.create(context0);
        view0.setId(this.getNextLeftButtonResourceId());
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
        if(viewGroup$LayoutParams0 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        }
        ((RelativeLayout.LayoutParams)viewGroup$LayoutParams0).rightMargin = 0;
        ((RelativeLayout.LayoutParams)viewGroup$LayoutParams0).leftMargin = integer2 == null ? this.getContext().getResources().getDimensionPixelSize(R0.navigation_bar_button_spacing) : ((int)integer2);
        if(integer1 != null) {
            ((RelativeLayout.LayoutParams)viewGroup$LayoutParams0).width = (int)integer1;
            ((RelativeLayout.LayoutParams)viewGroup$LayoutParams0).height = (int)integer1;
        }
        if(this.e) {
            ((RelativeLayout.LayoutParams)viewGroup$LayoutParams0).addRule(12, -1);
            ((RelativeLayout.LayoutParams)viewGroup$LayoutParams0).bottomMargin = z0.dp2px(2);
        }
        else {
            ((RelativeLayout.LayoutParams)viewGroup$LayoutParams0).addRule(15, -1);
        }
        ArrayList arrayList0 = this.h;
        if(arrayList0.isEmpty()) {
            ((RelativeLayout.LayoutParams)viewGroup$LayoutParams0).addRule(9, -1);
        }
        else {
            ((RelativeLayout.LayoutParams)viewGroup$LayoutParams0).addRule(1, ((f)s0.last(arrayList0)).getView().getId());
        }
        view0.setLayoutParams(((RelativeLayout.LayoutParams)viewGroup$LayoutParams0));
        ViewKt.onClick$default(view0, 0L, 0, false, false, false, new c(this, navigationButtonType0, view0, 0), 0x1F, null);
        if(integer0 != null) {
            view0.setVisibility(integer0.intValue());
        }
        arrayList0.add(new f(navigationButtonType0, view0));
        this.addView(view0);
    }

    public static void addLeftButton$default(i i0, NavigationButtonType navigationButtonType0, NavigationButtonIcon navigationButtonIcon0, Integer integer0, Integer integer1, Integer integer2, int v, Object object0) {
        i0.addLeftButton(navigationButtonType0, navigationButtonIcon0, integer0, ((v & 8) == 0 ? integer1 : null), ((v & 16) == 0 ? integer2 : null));
    }

    public final void addRightButton(NavigationButtonType navigationButtonType0, NavigationButtonIcon navigationButtonIcon0, Integer integer0, Integer integer1, Integer integer2) {
        A.checkNotNullParameter(navigationButtonType0, "type");
        A.checkNotNullParameter(navigationButtonIcon0, "viewType");
        Context context0 = this.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        View view0 = navigationButtonIcon0.create(context0);
        view0.setId(this.getNextRightButtonResourceId());
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
        if(viewGroup$LayoutParams0 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        }
        ((RelativeLayout.LayoutParams)viewGroup$LayoutParams0).leftMargin = 0;
        if(integer1 != null) {
            ((RelativeLayout.LayoutParams)viewGroup$LayoutParams0).width = (int)integer1;
            ((RelativeLayout.LayoutParams)viewGroup$LayoutParams0).height = (int)integer1;
        }
        ((RelativeLayout.LayoutParams)viewGroup$LayoutParams0).rightMargin = integer2 == null ? this.getContext().getResources().getDimensionPixelSize(R0.navigation_bar_button_spacing) : ((int)integer2);
        if(this.e) {
            ((RelativeLayout.LayoutParams)viewGroup$LayoutParams0).addRule(12, -1);
            ((RelativeLayout.LayoutParams)viewGroup$LayoutParams0).bottomMargin = z0.dp2px(2);
        }
        else {
            ((RelativeLayout.LayoutParams)viewGroup$LayoutParams0).addRule(15, -1);
        }
        ArrayList arrayList0 = this.i;
        if(arrayList0.isEmpty()) {
            ((RelativeLayout.LayoutParams)viewGroup$LayoutParams0).addRule(11, -1);
        }
        else {
            ((RelativeLayout.LayoutParams)viewGroup$LayoutParams0).addRule(0, ((f)s0.last(arrayList0)).getView().getId());
        }
        view0.setLayoutParams(((RelativeLayout.LayoutParams)viewGroup$LayoutParams0));
        ViewKt.onClick$default(view0, 0L, 0, false, false, false, new c(this, navigationButtonType0, view0, 1), 0x1F, null);
        if(integer0 != null) {
            view0.setVisibility(integer0.intValue());
        }
        arrayList0.add(new f(navigationButtonType0, view0));
        this.addView(view0);
    }

    public static void addRightButton$default(i i0, NavigationButtonType navigationButtonType0, NavigationButtonIcon navigationButtonIcon0, Integer integer0, Integer integer1, Integer integer2, int v, Object object0) {
        i0.addRightButton(navigationButtonType0, navigationButtonIcon0, integer0, ((v & 8) == 0 ? integer1 : null), ((v & 16) == 0 ? integer2 : null));
    }

    public final void addSubTitle(String s, Integer integer0, boolean z) {
        A.checkNotNullParameter(s, "title");
        TextView textView0 = new TextView(this.getContext());
        RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = new RelativeLayout.LayoutParams(-2, -2);
        relativeLayout$LayoutParams0.setMargins(0, D.dp2px(3), 0, 0);
        textView0.setGravity(1);
        textView0.setLayoutParams(relativeLayout$LayoutParams0);
        textView0.setEllipsize(TextUtils.TruncateAt.END);
        textView0.setHorizontallyScrolling(false);
        textView0.setSingleLine();
        textView0.setText(s);
        textView0.setTextColor(textView0.getContext().getColor((integer0 == null ? this.t : ((int)integer0))));
        textView0.setTextSize(2, 11.0f);
        if(z) {
            textView0.setTypeface(textView0.getTypeface(), 1);
        }
        textView0.setId(T0.navigation_bar_sub_title_text);
        this.m = textView0;
        this.n.addView(textView0);
    }

    public static void addSubTitle$default(i i0, String s, Integer integer0, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            integer0 = null;
        }
        if((v & 4) != 0) {
            z = false;
        }
        i0.addSubTitle(s, integer0, z);
    }

    public final void addTitle(String s, Integer integer0, boolean z, NavigationBar.TitleArrangement navigationBar$TitleArrangement0) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(navigationBar$TitleArrangement0, "titleArrangement");
        this.j = navigationBar$TitleArrangement0;
        this.a((integer0 == null ? this.s : ((int)integer0)), s, z);
    }

    public static void addTitle$default(i i0, String s, Integer integer0, boolean z, NavigationBar.TitleArrangement navigationBar$TitleArrangement0, int v, Object object0) {
        if((v & 2) != 0) {
            integer0 = null;
        }
        if((v & 4) != 0) {
            z = false;
        }
        i0.addTitle(s, integer0, z, navigationBar$TitleArrangement0);
    }

    public final void addTitleWithLeftDrawable(String s, Integer integer0, int v, boolean z) {
        A.checkNotNullParameter(s, "title");
        this.a((integer0 == null ? this.s : ((int)integer0)), s, z);
        this.o = v;
        this.showTitleTextLeftDrawable();
    }

    public static void addTitleWithLeftDrawable$default(i i0, String s, Integer integer0, int v, boolean z, int v1, Object object0) {
        if((v1 & 8) != 0) {
            z = false;
        }
        i0.addTitleWithLeftDrawable(s, integer0, v, z);
    }

    public final void addTitleWithRightDrawable(String s, Integer integer0, int v, boolean z) {
        A.checkNotNullParameter(s, "title");
        this.a((integer0 == null ? this.s : ((int)integer0)), s, z);
        this.o = v;
        this.showTitleTextRightDrawable();
    }

    public static void addTitleWithRightDrawable$default(i i0, String s, Integer integer0, int v, boolean z, int v1, Object object0) {
        if((v1 & 8) != 0) {
            z = false;
        }
        i0.addTitleWithRightDrawable(s, integer0, v, z);
    }

    public final void b() {
        int v = (int)TypedValue.applyDimension(1, 52.0f, this.getContext().getResources().getDisplayMetrics());
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = null;
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.l == null ? null : this.l.getLayoutParams();
        if(viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams) {
            viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0;
        }
        if(viewGroup$MarginLayoutParams0 != null) {
            viewGroup$MarginLayoutParams0.width = -2;
            viewGroup$MarginLayoutParams0.setMargins(v, viewGroup$MarginLayoutParams0.topMargin, v, viewGroup$MarginLayoutParams0.bottomMargin);
            TextView textView0 = this.l;
            if(textView0 != null) {
                textView0.setLayoutParams(viewGroup$MarginLayoutParams0);
            }
        }
    }

    public final void c() {
        TextView textView0 = this.l;
        if(textView0 != null) {
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = textView0.getLayoutParams();
            if(viewGroup$LayoutParams0 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            viewGroup$LayoutParams0.width = z0.dp2px(0xA0);
            textView0.setLayoutParams(viewGroup$LayoutParams0);
        }
        TextView textView1 = this.l;
        if(textView1 != null) {
            textView1.setPadding(0, 0, 0, 0);
        }
    }

    public final void d() {
        if(this.isInEditMode()) {
            return;
        }
        if(A.areEqual((this.g == null ? null : this.g.getParent()), this)) {
            this.removeView(this.g);
        }
        if(this.d) {
            View view0 = new View(this.getContext());
            RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = new RelativeLayout.LayoutParams(-1, this.c);
            relativeLayout$LayoutParams0.addRule(12);
            view0.setLayoutParams(relativeLayout$LayoutParams0);
            view0.setBackgroundColor(this.b);
            this.g = view0;
            this.addView(view0);
            return;
        }
        this.g = null;
    }

    public final View findButtonByType(NavigationButtonType navigationButtonType0) {
        A.checkNotNullParameter(navigationButtonType0, "type");
        for(Object object0: this.getButtons()) {
            if(((f)object0).getType() == navigationButtonType0) {
                return ((f)object0) == null ? null : ((f)object0).getView();
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public final List findButtons(l l0) {
        A.checkNotNullParameter(l0, "filter");
        Iterable iterable0 = this.getButtons();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            if(((Boolean)l0.invoke(((f)object0))).booleanValue()) {
                arrayList0.add(object0);
            }
        }
        List list0 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
        for(Object object1: arrayList0) {
            list0.add(((f)object1).getView());
        }
        return list0;
    }

    public final View getBorder() {
        return this.g;
    }

    private final List getButtons() {
        return B.join(this.h, this.i);
    }

    public final List getMainButtons() {
        return this.k;
    }

    public final e getMenuClickListener() {
        return this.q;
    }

    private final int getNextLeftButtonResourceId() {
        int v = this.h.size();
        switch(v) {
            case 0: {
                return T0.navigation_bar_left_button_0;
            }
            case 1: {
                return T0.navigation_bar_left_button_1;
            }
            case 2: {
                return T0.navigation_bar_left_button_2;
            }
            case 3: {
                return T0.navigation_bar_left_button_3;
            }
            default: {
                throw new RuntimeException("Maximum 4 left buttons are supported for Daum Cafe navigation bar, but " + (v + 1) + "\'th button was created.");
            }
        }
    }

    private final int getNextRightButtonResourceId() {
        int v = this.i.size();
        switch(v) {
            case 0: {
                return T0.navigation_bar_right_button_0;
            }
            case 1: {
                return T0.navigation_bar_right_button_1;
            }
            case 2: {
                return T0.navigation_bar_right_button_2;
            }
            case 3: {
                return T0.navigation_bar_right_button_3;
            }
            default: {
                throw new RuntimeException("Maximum 4 right buttons are supported for Daum Cafe navigation bar, but " + (v + 1) + "\'th button was created.");
            }
        }
    }

    public final List getSubButtons() {
        List list0 = s0.toMutableList(this.getButtons());
        Object object0 = s0.firstOrNull(this.h);
        M.asMutableCollection(list0).remove(object0);
        Object object1 = s0.firstOrNull(this.i);
        M.asMutableCollection(list0).remove(object1);
        List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object2: list0) {
            ((ArrayList)list1).add(((f)object2).getView());
        }
        return list1;
    }

    public final TextView getSubTitleTextView() {
        return this.m;
    }

    public final g getTitleClickListener() {
        return this.r;
    }

    public final Integer getTitleDrawableRes() {
        return this.o;
    }

    public final TextView getTitleTextView() {
        return this.l;
    }

    public final void hideTitleTextLeftDrawable() {
        TextView textView0 = this.l;
        if(textView0 != null) {
            textView0.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }
    }

    public final boolean isTitleAsButtonForAccessibility() {
        return this.p;
    }

    public final void setBorder(View view0) {
        this.g = view0;
    }

    public final void setBorderVisible(boolean z) {
        if(A.areEqual((this.g == null ? null : this.g.getParent()), this)) {
            this.removeView(this.g);
        }
        if(z) {
            View view0 = new View(this.getContext());
            RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = new RelativeLayout.LayoutParams(-1, this.c);
            relativeLayout$LayoutParams0.addRule(12);
            view0.setLayoutParams(relativeLayout$LayoutParams0);
            view0.setBackgroundColor(this.b);
            this.g = view0;
            this.addView(view0);
        }
    }

    public final void setFixedBackground(boolean z) {
        this.d();
    }

    public final void setHasBorder(boolean z) {
        this.d = z;
        this.d();
    }

    public final void setMenuClickListener(e e0) {
        this.q = e0;
    }

    public final void setSubTitleTextView(TextView textView0) {
        this.m = textView0;
    }

    public final void setTitleAsButtonForAccessibility(boolean z) {
        this.p = z;
    }

    public final void setTitleClickListener(g g0) {
        if(g0 != null) {
            TextView textView0 = this.l;
            if(textView0 != null) {
                ViewKt.onClick$default(textView0, 0L, 0, false, this.p, false, new b(g0, textView0, 0), 23, null);
            }
        }
        this.r = g0;
    }

    public final void setTitleDrawableRes(Integer integer0) {
        this.o = integer0;
    }

    public final void setTitleTextView(TextView textView0) {
        if(textView0 == null) {
            textView0 = null;
        }
        else {
            textView0.setFocusable(1);
            textView0.setAccessibilityHeading(true);
            g g0 = this.r;
            if(g0 != null) {
                ViewKt.onClick$default(textView0, 0L, 0, false, false, false, new b(g0, textView0, 1), 0x1F, null);
            }
        }
        this.l = textView0;
    }

    public final void setUseStatusbarPadding(boolean z) {
        if(this.isInEditMode()) {
            return;
        }
        this.e = z;
        if(z) {
            int v = z0.getStatusBarHeight();
            FrameLayout.LayoutParams frameLayout$LayoutParams0 = new FrameLayout.LayoutParams(-1, this.getResources().getDimensionPixelOffset(R0.navigation_bar_height) + v);
            frameLayout$LayoutParams0.gravity = 80;
            this.setLayoutParams(frameLayout$LayoutParams0);
            this.setPadding(0, v, 0, 0);
        }
    }

    public final void showTitleTextLeftDrawable() {
        Integer integer0 = this.o;
        if(integer0 != null) {
            int v = (int)integer0;
            TextView textView0 = this.l;
            if(textView0 != null) {
                textView0.setCompoundDrawablePadding(z0.getPx(4));
                textView0.setCompoundDrawablesWithIntrinsicBounds(v, 0, 0, 0);
            }
        }
    }

    public final void showTitleTextRightDrawable() {
        Integer integer0 = this.o;
        if(integer0 != null) {
            int v = (int)integer0;
            TextView textView0 = this.l;
            if(textView0 != null) {
                textView0.setCompoundDrawablePadding(z0.getPx(4));
                textView0.setCompoundDrawablesWithIntrinsicBounds(0, 0, v, 0);
            }
        }
    }

    public final boolean useStatusbarPadding() {
        return this.e;
    }
}

