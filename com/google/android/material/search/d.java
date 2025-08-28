package com.google.android.material.search;

import F9.r;
import Fd.c;
import O4.e;
import O4.f;
import O4.k;
import O4.l;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.G0;
import androidx.core.view.K1;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.K;
import com.google.android.material.internal.M;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.internal.V;
import com.google.android.material.internal.i;
import g5.a;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import k5.b;
import k5.h;
import o5.m;
import o5.n;
import o5.o;
import o5.p;
import o5.x;
import r.c2;

public final class d extends FrameLayout implements b, q0.b {
    public boolean A;
    public boolean B;
    public SearchView.TransitionState C;
    public HashMap D;
    public static final int E;
    public final View b;
    public final ClippableRoundedCornerLayout c;
    public final View d;
    public final View e;
    public final FrameLayout f;
    public final FrameLayout g;
    public final MaterialToolbar h;
    public final Toolbar i;
    public final TextView j;
    public final EditText k;
    public final ImageButton l;
    public final View m;
    public final TouchObserverFrameLayout n;
    public final boolean o;
    public final x p;
    public final h q;
    public final boolean r;
    public final a s;
    public final LinkedHashSet t;
    public com.google.android.material.search.b u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public final int z;

    static {
        d.E = k.Widget_Material3_SearchView;
    }

    public d(Context context0) {
        this(context0, null);
    }

    public d(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, O4.b.materialSearchViewStyle);
    }

    public d(Context context0, AttributeSet attributeSet0, int v) {
        super(x5.a.wrap(context0, attributeSet0, v, d.E), attributeSet0, v);
        this.q = new h(this);
        this.t = new LinkedHashSet();
        this.v = 16;
        this.C = SearchView.TransitionState.HIDDEN;
        Context context1 = this.getContext();
        TypedArray typedArray0 = K.obtainStyledAttributes(context1, attributeSet0, l.SearchView, v, d.E, new int[0]);
        this.z = typedArray0.getColor(l.SearchView_backgroundTint, 0);
        int v1 = typedArray0.getResourceId(l.SearchView_headerLayout, -1);
        int v2 = typedArray0.getResourceId(l.SearchView_android_textAppearance, -1);
        String s = typedArray0.getString(l.SearchView_android_text);
        String s1 = typedArray0.getString(l.SearchView_android_hint);
        String s2 = typedArray0.getString(l.SearchView_searchPrefixText);
        boolean z = typedArray0.getBoolean(l.SearchView_useDrawerArrowDrawable, false);
        this.w = typedArray0.getBoolean(l.SearchView_animateNavigationIcon, true);
        this.x = typedArray0.getBoolean(l.SearchView_animateMenuItems, true);
        boolean z1 = typedArray0.getBoolean(l.SearchView_hideNavigationIcon, false);
        this.y = typedArray0.getBoolean(l.SearchView_autoShowKeyboard, true);
        this.r = typedArray0.getBoolean(l.SearchView_backHandlingEnabled, true);
        typedArray0.recycle();
        LayoutInflater.from(context1).inflate(O4.h.mtrl_search_view, this);
        this.o = true;
        this.b = this.findViewById(f.open_search_view_scrim);
        ClippableRoundedCornerLayout clippableRoundedCornerLayout0 = (ClippableRoundedCornerLayout)this.findViewById(f.open_search_view_root);
        this.c = clippableRoundedCornerLayout0;
        this.d = this.findViewById(f.open_search_view_background);
        View view0 = this.findViewById(f.open_search_view_status_bar_spacer);
        this.e = view0;
        this.f = (FrameLayout)this.findViewById(f.open_search_view_header_container);
        this.g = (FrameLayout)this.findViewById(f.open_search_view_toolbar_container);
        MaterialToolbar materialToolbar0 = (MaterialToolbar)this.findViewById(f.open_search_view_toolbar);
        this.h = materialToolbar0;
        this.i = (Toolbar)this.findViewById(f.open_search_view_dummy_toolbar);
        this.j = (TextView)this.findViewById(f.open_search_view_search_prefix);
        EditText editText0 = (EditText)this.findViewById(f.open_search_view_edit_text);
        this.k = editText0;
        ImageButton imageButton0 = (ImageButton)this.findViewById(f.open_search_view_clear_button);
        this.l = imageButton0;
        View view1 = this.findViewById(f.open_search_view_divider);
        this.m = view1;
        TouchObserverFrameLayout touchObserverFrameLayout0 = (TouchObserverFrameLayout)this.findViewById(f.open_search_view_content_container);
        this.n = touchObserverFrameLayout0;
        this.p = new x(this);
        this.s = new a(context1);
        clippableRoundedCornerLayout0.setOnTouchListener(new c(5));
        this.setUpBackgroundViewElevationOverlay(this.getOverlayElevation());
        this.setUpHeaderLayout(v1);
        this.setSearchPrefixText(s2);
        if(v2 != -1) {
            androidx.core.widget.K.setTextAppearance(editText0, v2);
        }
        editText0.setText(s);
        editText0.setHint(s1);
        if(z1) {
            materialToolbar0.setNavigationIcon(null);
        }
        else {
            materialToolbar0.setNavigationOnClickListener(new o5.k(this, 0));
            if(z) {
                n.b b0 = new n.b(this.getContext());
                b0.setColor(d5.b.getColor(this, O4.b.colorOnSurface));
                materialToolbar0.setNavigationIcon(b0);
            }
        }
        imageButton0.setOnClickListener(new o5.k(this, 1));
        editText0.addTextChangedListener(new o(this));
        touchObserverFrameLayout0.setOnTouchListener(new r(this, 4));
        V.doOnApplyWindowInsets(materialToolbar0, new n(this));
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)view1.getLayoutParams();
        G0.setOnApplyWindowInsetsListener(view1, new m(viewGroup$MarginLayoutParams0, viewGroup$MarginLayoutParams0.leftMargin, viewGroup$MarginLayoutParams0.rightMargin));
        this.setUpStatusBarSpacer(this.getStatusBarHeight());
        G0.setOnApplyWindowInsetsListener(view0, new n(this));
    }

    public static void a(d d0, K1 k10) {
        d0.getClass();
        int v = k10.getSystemWindowInsetTop();
        d0.setUpStatusBarSpacer(v);
        if(!d0.B) {
            d0.setStatusBarSpacerEnabledInternal(v > 0);
        }
    }

    public void addHeaderView(View view0) {
        this.f.addView(view0);
        this.f.setVisibility(0);
    }

    public void addTransitionListener(p p0) {
        this.t.add(p0);
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0, int v, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        if(this.o) {
            this.n.addView(view0, v, viewGroup$LayoutParams0);
            return;
        }
        super.addView(view0, v, viewGroup$LayoutParams0);
    }

    public final boolean b() {
        return this.v == 0x30;
    }

    // 去混淆评级： 低(20)
    public final boolean c() {
        return this.C.equals(SearchView.TransitionState.HIDDEN) || this.C.equals(SearchView.TransitionState.HIDING);
    }

    @Override  // k5.b
    public void cancelBackProgress() {
        if(!this.c() && this.u != null && Build.VERSION.SDK_INT >= 34) {
            this.p.cancelBackProgress();
        }
    }

    public void clearFocusAndHideKeyboard() {
        o5.l l0 = new o5.l(this, 0);
        this.k.post(l0);
    }

    public void clearText() {
        this.k.setText("");
    }

    public final void d(SearchView.TransitionState searchView$TransitionState0, boolean z) {
        if(this.C.equals(searchView$TransitionState0)) {
            return;
        }
        if(z) {
            if(searchView$TransitionState0 == SearchView.TransitionState.SHOWN) {
                this.setModalForAccessibility(true);
            }
            else if(searchView$TransitionState0 == SearchView.TransitionState.HIDDEN) {
                this.setModalForAccessibility(false);
            }
        }
        this.C = searchView$TransitionState0;
        Iterator iterator0 = new LinkedHashSet(this.t).iterator();
        if(!iterator0.hasNext()) {
            this.f(searchView$TransitionState0);
            return;
        }
        Object object0 = iterator0.next();
        object0.getClass();
        throw new ClassCastException();
    }

    public final void e(ViewGroup viewGroup0, boolean z) {
        for(int v = 0; v < viewGroup0.getChildCount(); ++v) {
            View view0 = viewGroup0.getChildAt(v);
            if(view0 != this) {
                if(view0.findViewById(this.c.getId()) != null) {
                    this.e(((ViewGroup)view0), z);
                }
                else if(z) {
                    this.D.put(view0, view0.getImportantForAccessibility());
                    G0.setImportantForAccessibility(view0, 4);
                }
                else if(this.D != null && this.D.containsKey(view0)) {
                    G0.setImportantForAccessibility(view0, ((int)(((Integer)this.D.get(view0)))));
                }
            }
        }
    }

    public final void f(SearchView.TransitionState searchView$TransitionState0) {
        if(this.u != null && this.r) {
            boolean z = searchView$TransitionState0.equals(SearchView.TransitionState.SHOWN);
            h h0 = this.q;
            if(z) {
                h0.startListeningForBackCallbacks();
                return;
            }
            if(searchView$TransitionState0.equals(SearchView.TransitionState.HIDDEN)) {
                h0.stopListeningForBackCallbacks();
            }
        }
    }

    public final void g() {
        ImageButton imageButton0 = M.getNavigationIconButton(this.h);
        if(imageButton0 == null) {
            return;
        }
        int v = this.c.getVisibility() == 0 ? 1 : 0;
        Drawable drawable0 = y0.c.unwrap(imageButton0.getDrawable());
        if(drawable0 instanceof n.b) {
            ((n.b)drawable0).setProgress(((float)v));
        }
        if(drawable0 instanceof com.google.android.material.internal.o) {
            ((com.google.android.material.internal.o)drawable0).setProgress(((float)v));
        }
    }

    private Window getActivityWindow() {
        Activity activity0 = i.getActivity(this.getContext());
        return activity0 == null ? null : activity0.getWindow();
    }

    public k5.l getBackHelper() {
        return this.p.m;
    }

    @Override  // q0.b
    public q0.c getBehavior() {
        return new SearchView.Behavior();
    }

    public SearchView.TransitionState getCurrentTransitionState() {
        return this.C;
    }

    public int getDefaultNavigationIconResource() {
        return e.ic_arrow_back_black_24;
    }

    public EditText getEditText() {
        return this.k;
    }

    public CharSequence getHint() {
        return this.k.getHint();
    }

    private float getOverlayElevation() {
        com.google.android.material.search.b b0 = this.u;
        return b0 == null ? this.getResources().getDimension(O4.d.m3_searchview_elevation) : b0.getCompatElevation();
    }

    public TextView getSearchPrefix() {
        return this.j;
    }

    public CharSequence getSearchPrefixText() {
        return this.j.getText();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int getSoftInputMode() {
        return this.v;
    }

    private int getStatusBarHeight() {
        int v = this.getResources().getIdentifier("status_bar_height", "dimen", "android");
        return v <= 0 ? 0 : this.getResources().getDimensionPixelSize(v);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public Editable getText() {
        return this.k.getText();
    }

    public Toolbar getToolbar() {
        return this.h;
    }

    @Override  // k5.b
    public void handleBackInvoked() {
        if(this.c()) {
            return;
        }
        x x0 = this.p;
        androidx.activity.d d0 = x0.onHandleBackInvoked();
        if(Build.VERSION.SDK_INT >= 34 && this.u != null && d0 != null) {
            x0.finishBackProgress();
            return;
        }
        this.hide();
    }

    public void hide() {
        if(!this.C.equals(SearchView.TransitionState.HIDDEN) && !this.C.equals(SearchView.TransitionState.HIDING)) {
            this.p.j();
        }
    }

    public void inflateMenu(int v) {
        this.h.inflateMenu(v);
    }

    public boolean isAnimatedNavigationIcon() {
        return this.w;
    }

    public boolean isAutoShowKeyboard() {
        return this.y;
    }

    public boolean isMenuItemsAnimated() {
        return this.x;
    }

    public boolean isSetupWithSearchBar() {
        return this.u != null;
    }

    // 去混淆评级： 低(20)
    public boolean isShowing() {
        return this.C.equals(SearchView.TransitionState.SHOWN) || this.C.equals(SearchView.TransitionState.SHOWING);
    }

    public boolean isUseWindowInsetsController() {
        return this.A;
    }

    @Override  // android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q5.k.setParentAbsoluteElevation(this);
    }

    @Override  // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.updateSoftInputMode();
    }

    @Override  // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable0) {
        if(!(parcelable0 instanceof SearchView.SavedState)) {
            super.onRestoreInstanceState(parcelable0);
            return;
        }
        super.onRestoreInstanceState(((SearchView.SavedState)parcelable0).getSuperState());
        this.setText(((SearchView.SavedState)parcelable0).c);
        this.setVisible(((SearchView.SavedState)parcelable0).d == 0);
    }

    @Override  // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelable0 = new SearchView.SavedState(super.onSaveInstanceState());
        Editable editable0 = this.getText();
        parcelable0.c = editable0 == null ? null : editable0.toString();
        parcelable0.d = this.c.getVisibility();
        return parcelable0;
    }

    public void removeAllHeaderViews() {
        this.f.removeAllViews();
        this.f.setVisibility(8);
    }

    public void removeHeaderView(View view0) {
        FrameLayout frameLayout0 = this.f;
        frameLayout0.removeView(view0);
        if(frameLayout0.getChildCount() == 0) {
            frameLayout0.setVisibility(8);
        }
    }

    public void removeTransitionListener(p p0) {
        this.t.remove(p0);
    }

    public void requestFocusAndShowKeyboard() {
        o5.l l0 = new o5.l(this, 1);
        this.k.postDelayed(l0, 100L);
    }

    public void setAnimatedNavigationIcon(boolean z) {
        this.w = z;
    }

    public void setAutoShowKeyboard(boolean z) {
        this.y = z;
    }

    @Override  // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        this.setUpBackgroundViewElevationOverlay(f);
    }

    public void setHint(int v) {
        this.k.setHint(v);
    }

    public void setHint(CharSequence charSequence0) {
        this.k.setHint(charSequence0);
    }

    public void setMenuItemsAnimated(boolean z) {
        this.x = z;
    }

    public void setModalForAccessibility(boolean z) {
        ViewGroup viewGroup0 = (ViewGroup)this.getRootView();
        if(z) {
            this.D = new HashMap(viewGroup0.getChildCount());
        }
        this.e(viewGroup0, z);
        if(!z) {
            this.D = null;
        }
    }

    public void setOnMenuItemClickListener(c2 c20) {
        this.h.setOnMenuItemClickListener(c20);
    }

    public void setSearchPrefixText(CharSequence charSequence0) {
        this.j.setText(charSequence0);
        int v = TextUtils.isEmpty(charSequence0) ? 8 : 0;
        this.j.setVisibility(v);
    }

    public void setStatusBarSpacerEnabled(boolean z) {
        this.B = true;
        this.setStatusBarSpacerEnabledInternal(z);
    }

    private void setStatusBarSpacerEnabledInternal(boolean z) {
        this.e.setVisibility((z ? 0 : 8));
    }

    public void setText(int v) {
        this.k.setText(v);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void setText(CharSequence charSequence0) {
        this.k.setText(charSequence0);
    }

    public void setToolbarTouchscreenBlocksFocus(boolean z) {
        this.h.setTouchscreenBlocksFocus(z);
    }

    public void setTransitionState(SearchView.TransitionState searchView$TransitionState0) {
        this.d(searchView$TransitionState0, true);
    }

    private void setUpBackgroundViewElevationOverlay(float f) {
        a a0 = this.s;
        if(a0 != null) {
            View view0 = this.d;
            if(view0 != null) {
                view0.setBackgroundColor(a0.compositeOverlayIfNeeded(this.z, f));
            }
        }
    }

    private void setUpHeaderLayout(int v) {
        if(v != -1) {
            this.addHeaderView(LayoutInflater.from(this.getContext()).inflate(v, this.f, false));
        }
    }

    private void setUpStatusBarSpacer(int v) {
        View view0 = this.e;
        if(view0.getLayoutParams().height != v) {
            view0.getLayoutParams().height = v;
            view0.requestLayout();
        }
    }

    public void setUseWindowInsetsController(boolean z) {
        this.A = z;
    }

    public void setVisible(boolean z) {
        boolean z1 = true;
        boolean z2 = this.c.getVisibility() == 0;
        this.c.setVisibility((z ? 0 : 8));
        this.g();
        SearchView.TransitionState searchView$TransitionState0 = z ? SearchView.TransitionState.SHOWN : SearchView.TransitionState.HIDDEN;
        if(z2 == z) {
            z1 = false;
        }
        this.d(searchView$TransitionState0, z1);
    }

    public void setupWithSearchBar(com.google.android.material.search.b b0) {
        this.u = b0;
        this.p.o = b0;
        if(b0 != null) {
            b0.setOnClickListener(new o5.k(this, 2));
            if(Build.VERSION.SDK_INT >= 34) {
                try {
                    b0.setHandwritingDelegatorCallback(new o5.l(this, 2));
                    androidx.privacysandbox.ads.adservices.topics.h.A(this.k);
                }
                catch(LinkageError unused_ex) {
                }
            }
        }
        MaterialToolbar materialToolbar0 = this.h;
        if(materialToolbar0 != null && !(y0.c.unwrap(materialToolbar0.getNavigationIcon()) instanceof n.b)) {
            int v = this.getDefaultNavigationIconResource();
            if(this.u == null) {
                materialToolbar0.setNavigationIcon(v);
            }
            else {
                Drawable drawable0 = y0.c.wrap(m.a.getDrawable(this.getContext(), v).mutate());
                if(materialToolbar0.getNavigationIconTint() != null) {
                    y0.c.setTint(drawable0, ((int)materialToolbar0.getNavigationIconTint()));
                }
                materialToolbar0.setNavigationIcon(new com.google.android.material.internal.o(this.u.getNavigationIcon(), drawable0));
                this.g();
            }
        }
        this.setUpBackgroundViewElevationOverlay(this.getOverlayElevation());
        this.f(this.getCurrentTransitionState());
    }

    public void show() {
        if(!this.C.equals(SearchView.TransitionState.SHOWN)) {
            SearchView.TransitionState searchView$TransitionState0 = SearchView.TransitionState.SHOWING;
            if(!this.C.equals(searchView$TransitionState0)) {
                x x0 = this.p;
                ClippableRoundedCornerLayout clippableRoundedCornerLayout0 = x0.c;
                d d0 = x0.a;
                if(x0.o != null) {
                    if(d0.b() && d0.y) {
                        d0.requestFocusAndShowKeyboard();
                    }
                    d0.setTransitionState(searchView$TransitionState0);
                    Toolbar toolbar0 = x0.g;
                    Menu menu0 = toolbar0.getMenu();
                    if(menu0 != null) {
                        menu0.clear();
                    }
                    if(x0.o.getMenuResId() == -1 || !d0.isMenuItemsAnimated()) {
                        toolbar0.setVisibility(8);
                    }
                    else {
                        toolbar0.inflateMenu(x0.o.getMenuResId());
                        ActionMenuView actionMenuView0 = M.getActionMenuView(toolbar0);
                        if(actionMenuView0 != null) {
                            for(int v = 0; v < actionMenuView0.getChildCount(); ++v) {
                                View view0 = actionMenuView0.getChildAt(v);
                                view0.setClickable(false);
                                view0.setFocusable(false);
                                view0.setFocusableInTouchMode(false);
                            }
                        }
                        toolbar0.setVisibility(0);
                    }
                    CharSequence charSequence0 = x0.o.getText();
                    x0.i.setText(charSequence0);
                    int v1 = x0.i.getText().length();
                    x0.i.setSelection(v1);
                    clippableRoundedCornerLayout0.setVisibility(4);
                    clippableRoundedCornerLayout0.post(new o5.r(x0, 0));
                    return;
                }
                if(d0.b()) {
                    d0.postDelayed(new o5.l(d0, 3), 150L);
                }
                clippableRoundedCornerLayout0.setVisibility(4);
                clippableRoundedCornerLayout0.post(new o5.r(x0, 1));
            }
        }
    }

    @Override  // k5.b
    public void startBackProgress(androidx.activity.d d0) {
        if(!this.c() && this.u != null) {
            this.p.m.startBackProgress(d0, this.p.o);
        }
    }

    @Override  // k5.b
    public void updateBackProgress(androidx.activity.d d0) {
        if(!this.c() && this.u != null && Build.VERSION.SDK_INT >= 34) {
            this.p.updateBackProgress(d0);
        }
    }

    public void updateSoftInputMode() {
        Window window0 = this.getActivityWindow();
        if(window0 != null) {
            this.v = window0.getAttributes().softInputMode;
        }
    }
}

