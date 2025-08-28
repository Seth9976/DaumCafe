package net.daum.android.cafe.widget.cafelayout.tabbar.sub;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import java.util.ArrayList;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.extension.D;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.widget.cafelayout.tabbar.TabBarButton.Type;
import net.daum.android.cafe.widget.cafelayout.tabbar.TabBarTextButton;

public final class e extends a {
    public static final int $stable = 8;
    public final ArrayList d;
    public c e;

    public e(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public e(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public e(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.d = new ArrayList();
        this.setLayoutParams(new androidx.constraintlayout.widget.e(-1, this.getResources().getDimensionPixelOffset(R0.tab_bar_height_default)));
    }

    public e(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public static final void access$addTextButton(e e0, TabBarButton.Type tabBarButton$Type0, int v, Integer integer0, Integer integer1, Integer integer2) {
        e0.getClass();
        Context context0 = e0.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        TabBarTextButton tabBarTextButton0 = new TabBarTextButton(context0, null, 0, 6, null);
        tabBarTextButton0.setText(v);
        if(integer0 != null) {
            tabBarTextButton0.setTextColor(((int)integer0));
        }
        if(integer1 != null) {
            tabBarTextButton0.setLeftDrawable(((int)integer1));
        }
        if(integer2 != null) {
            tabBarTextButton0.setRightDrawable(((int)integer2));
        }
        d d0 = new d(tabBarButton$Type0, tabBarTextButton0);
        e0.d.add(d0);
        tabBarTextButton0.setId(e0.getNextButtonResourceId());
        e0.addView(tabBarTextButton0);
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = tabBarTextButton0.getLayoutParams();
        if(viewGroup$LayoutParams0 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ((androidx.constraintlayout.widget.e)viewGroup$LayoutParams0).topToTop = 0;
        ((androidx.constraintlayout.widget.e)viewGroup$LayoutParams0).bottomToBottom = 0;
        tabBarTextButton0.setLayoutParams(((androidx.constraintlayout.widget.e)viewGroup$LayoutParams0));
        ViewKt.onClick$default(tabBarTextButton0, 0L, 0, false, false, true, new Tc.d(e0, 8, tabBarButton$Type0, tabBarTextButton0), 15, null);
    }

    public static final void access$onBuild(e e0, boolean z) {
        if(!z) {
            e0.setBackgroundResource(S0.shape_rectangle_solid_tabbarsubbg_stroke_line2_top);
        }
        int v = e0.getContext().getResources().getDimensionPixelSize(R0.tab_bar_horizontal_padding);
        e0.setPadding(v, D.dp2px(0.5), v, 0);
        ArrayList arrayList0 = e0.d;
        int v1 = 0;
        for(Object object0: arrayList0) {
            if(v1 < 0) {
                h0.throwIndexOverflow();
            }
            View view0 = ((d)object0).getView();
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
            if(viewGroup$LayoutParams0 == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            if(arrayList0.size() == 1) {
                ((androidx.constraintlayout.widget.e)viewGroup$LayoutParams0).startToStart = 0;
                ((androidx.constraintlayout.widget.e)viewGroup$LayoutParams0).endToEnd = 0;
            }
            else if(v1 == 0) {
                ((androidx.constraintlayout.widget.e)viewGroup$LayoutParams0).startToStart = 0;
                ((androidx.constraintlayout.widget.e)viewGroup$LayoutParams0).endToStart = ((d)arrayList0.get(1)).getView().getId();
            }
            else if(v1 == h0.getLastIndex(arrayList0)) {
                ((androidx.constraintlayout.widget.e)viewGroup$LayoutParams0).startToEnd = ((d)arrayList0.get(v1 - 1)).getView().getId();
                ((androidx.constraintlayout.widget.e)viewGroup$LayoutParams0).endToEnd = 0;
            }
            else {
                ((androidx.constraintlayout.widget.e)viewGroup$LayoutParams0).startToEnd = ((d)arrayList0.get(v1 - 1)).getView().getId();
                ((androidx.constraintlayout.widget.e)viewGroup$LayoutParams0).endToStart = ((d)arrayList0.get(v1 + 1)).getView().getId();
            }
            view0.setLayoutParams(((androidx.constraintlayout.widget.e)viewGroup$LayoutParams0));
            ++v1;
        }
    }

    public final View findButtonByType(TabBarButton.Type tabBarButton$Type0) {
        A.checkNotNullParameter(tabBarButton$Type0, "type");
        for(Object object0: this.d) {
            if(((d)object0).getActionType() == tabBarButton$Type0) {
                return ((d)object0) == null ? null : ((d)object0).getView();
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public final c getClickListener() {
        return this.e;
    }

    private final int getNextButtonResourceId() {
        int v = this.d.size();
        switch(v) {
            case 0: {
                return T0.sub_tab_bar_button_0;
            }
            case 1: {
                return T0.sub_tab_bar_button_1;
            }
            case 2: {
                return T0.sub_tab_bar_button_2;
            }
            case 3: {
                return T0.sub_tab_bar_button_3;
            }
            case 4: {
                return T0.sub_tab_bar_button_4;
            }
            case 5: {
                return T0.sub_tab_bar_button_5;
            }
            case 6: {
                return T0.sub_tab_bar_button_6;
            }
            case 7: {
                return T0.sub_tab_bar_button_7;
            }
            default: {
                throw new RuntimeException("Maximum 8 buttons are supported for Daum Cafe sub tab bar, but " + (v + 1) + "\'th button was created.");
            }
        }
    }

    public final void setClickListener(c c0) {
        this.e = c0;
    }
}

