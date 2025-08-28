package androidx.appcompat.widget;

import L0.c;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View.MeasureSpec;
import android.view.View.OnClickListener;
import android.view.View.OnFocusChangeListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import androidx.core.view.G0;
import com.bumptech.glide.load.engine.o;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import k.a;
import k.g;
import k.h;
import k.j;
import p.d;
import r.A1;
import r.B1;
import r.C1;
import r.D1;
import r.E1;
import r.F1;
import r.G1;
import r.H1;
import r.I1;
import r.J1;
import r.L1;
import r.N1;
import r.T1;
import r.h2;
import r.w1;
import r.x1;
import r.y1;
import r.z1;

public final class f extends LinearLayoutCompat implements d {
    public final Rect A;
    public final Rect B;
    public final int[] C;
    public final int[] D;
    public final ImageView E;
    public final Drawable F;
    public final int G;
    public final int H;
    public final Intent I;
    public final Intent J;
    public final CharSequence K;
    public View.OnFocusChangeListener L;
    public View.OnClickListener M;
    public boolean N;
    public boolean O;
    public c P;
    public boolean Q;
    public CharSequence R;
    public boolean S;
    public boolean T;
    public int U;
    public boolean V;
    public CharSequence W;
    public boolean a0;
    public int b0;
    public SearchableInfo c0;
    public Bundle d0;
    public final x1 e0;
    public final y1 f0;
    public final WeakHashMap g0;
    public static final o h0;
    public final SearchView.SearchAutoComplete q;
    public final View r;
    public final View s;
    public final View t;
    public final ImageView u;
    public final ImageView v;
    public final ImageView w;
    public final ImageView x;
    public final View y;
    public L1 z;

    static {
        o o0 = null;
        if(Build.VERSION.SDK_INT < 29) {
            Class class0 = AutoCompleteTextView.class;
            o o1 = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
            o1.a = null;
            o1.b = null;
            o1.c = null;
            o.b();
            try {
                Method method0 = class0.getDeclaredMethod("doBeforeTextChanged", null);
                o1.a = method0;
                method0.setAccessible(true);
            }
            catch(NoSuchMethodException unused_ex) {
            }
            try {
                Method method1 = class0.getDeclaredMethod("doAfterTextChanged", null);
                o1.b = method1;
                method1.setAccessible(true);
            }
            catch(NoSuchMethodException unused_ex) {
            }
            try {
                Method method2 = class0.getMethod("ensureImeVisible", Boolean.TYPE);
                o1.c = method2;
                method2.setAccessible(true);
            }
            catch(NoSuchMethodException unused_ex) {
            }
            o0 = o1;
        }
        f.h0 = o0;
    }

    public f(Context context0) {
        this(context0, null);
    }

    public f(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, a.searchViewStyle);
    }

    public f(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.A = new Rect();
        this.B = new Rect();
        this.C = new int[2];
        this.D = new int[2];
        this.e0 = new x1(this);
        this.f0 = new y1(this);
        this.g0 = new WeakHashMap();
        B1 b10 = new B1(this);
        C1 c10 = new C1(this);
        D1 d10 = new D1(this);
        E1 e10 = new E1(this);
        F1 f10 = new F1(this);
        w1 w10 = new w1(this);
        T1 t10 = T1.obtainStyledAttributes(context0, attributeSet0, j.SearchView, v, 0);
        G0.saveAttributeDataForStyleable(this, context0, j.SearchView, attributeSet0, t10.getWrappedTypeArray(), v, 0);
        LayoutInflater.from(context0).inflate(t10.getResourceId(j.SearchView_layout, g.abc_search_view), this, true);
        SearchView.SearchAutoComplete searchView$SearchAutoComplete0 = (SearchView.SearchAutoComplete)this.findViewById(k.f.search_src_text);
        this.q = searchView$SearchAutoComplete0;
        searchView$SearchAutoComplete0.setSearchView(this);
        this.r = this.findViewById(k.f.search_edit_frame);
        View view0 = this.findViewById(k.f.search_plate);
        this.s = view0;
        View view1 = this.findViewById(k.f.submit_area);
        this.t = view1;
        ImageView imageView0 = (ImageView)this.findViewById(k.f.search_button);
        this.u = imageView0;
        ImageView imageView1 = (ImageView)this.findViewById(k.f.search_go_btn);
        this.v = imageView1;
        ImageView imageView2 = (ImageView)this.findViewById(k.f.search_close_btn);
        this.w = imageView2;
        ImageView imageView3 = (ImageView)this.findViewById(k.f.search_voice_btn);
        this.x = imageView3;
        ImageView imageView4 = (ImageView)this.findViewById(k.f.search_mag_icon);
        this.E = imageView4;
        G0.setBackground(view0, t10.getDrawable(j.SearchView_queryBackground));
        G0.setBackground(view1, t10.getDrawable(j.SearchView_submitBackground));
        imageView0.setImageDrawable(t10.getDrawable(j.SearchView_searchIcon));
        imageView1.setImageDrawable(t10.getDrawable(j.SearchView_goIcon));
        imageView2.setImageDrawable(t10.getDrawable(j.SearchView_closeIcon));
        imageView3.setImageDrawable(t10.getDrawable(j.SearchView_voiceIcon));
        imageView4.setImageDrawable(t10.getDrawable(j.SearchView_searchIcon));
        this.F = t10.getDrawable(j.SearchView_searchHintIcon);
        h2.setTooltipText(imageView0, this.getResources().getString(h.abc_searchview_description_search));
        this.G = t10.getResourceId(j.SearchView_suggestionRowLayout, g.abc_search_dropdown_item_icons_2line);
        this.H = t10.getResourceId(j.SearchView_commitIcon, 0);
        imageView0.setOnClickListener(b10);
        imageView2.setOnClickListener(b10);
        imageView1.setOnClickListener(b10);
        imageView3.setOnClickListener(b10);
        searchView$SearchAutoComplete0.setOnClickListener(b10);
        searchView$SearchAutoComplete0.addTextChangedListener(w10);
        searchView$SearchAutoComplete0.setOnEditorActionListener(d10);
        searchView$SearchAutoComplete0.setOnItemClickListener(e10);
        searchView$SearchAutoComplete0.setOnItemSelectedListener(f10);
        searchView$SearchAutoComplete0.setOnKeyListener(c10);
        searchView$SearchAutoComplete0.setOnFocusChangeListener(new z1(this));
        this.setIconifiedByDefault(t10.getBoolean(j.SearchView_iconifiedByDefault, true));
        int v1 = t10.getDimensionPixelSize(j.SearchView_android_maxWidth, -1);
        if(v1 != -1) {
            this.setMaxWidth(v1);
        }
        this.K = t10.getText(j.SearchView_defaultQueryHint);
        this.R = t10.getText(j.SearchView_queryHint);
        int v2 = t10.getInt(j.SearchView_android_imeOptions, -1);
        if(v2 != -1) {
            this.setImeOptions(v2);
        }
        int v3 = t10.getInt(j.SearchView_android_inputType, -1);
        if(v3 != -1) {
            this.setInputType(v3);
        }
        this.setFocusable(t10.getBoolean(j.SearchView_android_focusable, true));
        t10.recycle();
        Intent intent0 = new Intent("android.speech.action.WEB_SEARCH");
        this.I = intent0;
        intent0.addFlags(0x10000000);
        intent0.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent1 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.J = intent1;
        intent1.addFlags(0x10000000);
        View view2 = this.findViewById(searchView$SearchAutoComplete0.getDropDownAnchor());
        this.y = view2;
        if(view2 != null) {
            view2.addOnLayoutChangeListener(new A1(this));
        }
        this.s(this.N);
        this.p();
    }

    @Override  // android.view.ViewGroup
    public void clearFocus() {
        this.T = true;
        super.clearFocus();
        this.q.clearFocus();
        this.q.setImeVisibility(false);
        this.T = false;
    }

    public final Intent f(Uri uri0, String s, String s1, String s2) {
        Intent intent0 = new Intent(s);
        intent0.addFlags(0x10000000);
        if(uri0 != null) {
            intent0.setData(uri0);
        }
        intent0.putExtra("user_query", this.W);
        if(s2 != null) {
            intent0.putExtra("query", s2);
        }
        if(s1 != null) {
            intent0.putExtra("intent_extra_data_key", s1);
        }
        Bundle bundle0 = this.d0;
        if(bundle0 != null) {
            intent0.putExtra("app_data", bundle0);
        }
        intent0.setComponent(this.c0.getSearchActivity());
        return intent0;
    }

    public final Intent g(Intent intent0, SearchableInfo searchableInfo0) {
        ComponentName componentName0 = searchableInfo0.getSearchActivity();
        Intent intent1 = new Intent("android.intent.action.SEARCH");
        intent1.setComponent(componentName0);
        PendingIntent pendingIntent0 = PendingIntent.getActivity(this.getContext(), 0, intent1, 0x42000000);
        Bundle bundle0 = new Bundle();
        Bundle bundle1 = this.d0;
        if(bundle1 != null) {
            bundle0.putParcelable("app_data", bundle1);
        }
        Intent intent2 = new Intent(intent0);
        Resources resources0 = this.getResources();
        String s = searchableInfo0.getVoiceLanguageModeId() == 0 ? "free_form" : resources0.getString(searchableInfo0.getVoiceLanguageModeId());
        String s1 = null;
        String s2 = searchableInfo0.getVoicePromptTextId() == 0 ? null : resources0.getString(searchableInfo0.getVoicePromptTextId());
        String s3 = searchableInfo0.getVoiceLanguageId() == 0 ? null : resources0.getString(searchableInfo0.getVoiceLanguageId());
        int v = searchableInfo0.getVoiceMaxResults() == 0 ? 1 : searchableInfo0.getVoiceMaxResults();
        intent2.putExtra("android.speech.extra.LANGUAGE_MODEL", s);
        intent2.putExtra("android.speech.extra.PROMPT", s2);
        intent2.putExtra("android.speech.extra.LANGUAGE", s3);
        intent2.putExtra("android.speech.extra.MAX_RESULTS", v);
        if(componentName0 != null) {
            s1 = componentName0.flattenToShortString();
        }
        intent2.putExtra("calling_package", s1);
        intent2.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", pendingIntent0);
        intent2.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle0);
        return intent2;
    }

    public int getImeOptions() {
        return this.q.getImeOptions();
    }

    public int getInputType() {
        return this.q.getInputType();
    }

    public int getMaxWidth() {
        return this.U;
    }

    private int getPreferredHeight() {
        return this.getContext().getResources().getDimensionPixelSize(k.d.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return this.getContext().getResources().getDimensionPixelSize(k.d.abc_search_view_preferred_width);
    }

    public CharSequence getQuery() {
        return this.q.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence0 = this.R;
        if(charSequence0 == null) {
            return this.c0 == null || this.c0.getHintId() == 0 ? this.K : this.getContext().getText(this.c0.getHintId());
        }
        return charSequence0;
    }

    public int getSuggestionCommitIconResId() {
        return this.H;
    }

    public int getSuggestionRowLayout() {
        return this.G;
    }

    public c getSuggestionsAdapter() {
        return this.P;
    }

    public final void h() {
        SearchView.SearchAutoComplete searchView$SearchAutoComplete0 = this.q;
        if(Build.VERSION.SDK_INT >= 29) {
            G1.a(searchView$SearchAutoComplete0);
            return;
        }
        o o0 = f.h0;
        o0.getClass();
        o.b();
        Method method0 = (Method)o0.a;
        if(method0 != null) {
            try {
                method0.invoke(searchView$SearchAutoComplete0, null);
            }
            catch(Exception unused_ex) {
            }
        }
        o0.getClass();
        o.b();
        Method method1 = (Method)o0.b;
        if(method1 != null) {
            try {
                method1.invoke(searchView$SearchAutoComplete0, null);
            }
            catch(Exception unused_ex) {
            }
        }
    }

    public final void i() {
        SearchView.SearchAutoComplete searchView$SearchAutoComplete0 = this.q;
        if(!TextUtils.isEmpty(searchView$SearchAutoComplete0.getText())) {
            searchView$SearchAutoComplete0.setText("");
            searchView$SearchAutoComplete0.requestFocus();
            searchView$SearchAutoComplete0.setImeVisibility(true);
        }
        else if(this.N) {
            this.clearFocus();
            this.s(true);
        }
    }

    public boolean isIconfiedByDefault() {
        return this.N;
    }

    public boolean isIconified() {
        return this.O;
    }

    public boolean isQueryRefinementEnabled() {
        return this.S;
    }

    public boolean isSubmitButtonEnabled() {
        return this.Q;
    }

    public final void j(int v) {
        int v1;
        Intent intent0;
        Cursor cursor0 = this.P.getCursor();
        if(cursor0 != null && cursor0.moveToPosition(v)) {
            try {
                intent0 = null;
                String s = N1.getColumnString(cursor0, "suggest_intent_action");
                if(s == null) {
                    s = this.c0.getSuggestIntentAction();
                }
                if(s == null) {
                    s = "android.intent.action.SEARCH";
                }
                String s1 = N1.getColumnString(cursor0, "suggest_intent_data");
                if(s1 == null) {
                    s1 = this.c0.getSuggestIntentData();
                }
                if(s1 != null) {
                    String s2 = N1.getColumnString(cursor0, "suggest_intent_data_id");
                    if(s2 != null) {
                        s1 = s1 + "/" + Uri.encode(s2);
                    }
                }
                Uri uri0 = s1 == null ? null : Uri.parse(s1);
                String s3 = N1.getColumnString(cursor0, "suggest_intent_query");
                intent0 = this.f(uri0, s, N1.getColumnString(cursor0, "suggest_intent_extra_data"), s3);
                goto label_23;
            }
            catch(RuntimeException runtimeException0) {
            }
            try {
                v1 = -1;
                v1 = cursor0.getPosition();
            }
            catch(RuntimeException unused_ex) {
            }
            Log.w("SearchView", "Search suggestions cursor at row " + v1 + " returned exception.", runtimeException0);
        label_23:
            if(intent0 != null) {
                try {
                    this.getContext().startActivity(intent0);
                }
                catch(RuntimeException runtimeException1) {
                    Log.e("SearchView", "Failed launch activity: " + intent0, runtimeException1);
                }
            }
        }
        this.q.setImeVisibility(false);
        this.q.dismissDropDown();
    }

    public final void k(int v) {
        Editable editable0 = this.q.getText();
        Cursor cursor0 = this.P.getCursor();
        if(cursor0 != null) {
            if(cursor0.moveToPosition(v)) {
                CharSequence charSequence0 = this.P.convertToString(cursor0);
                if(charSequence0 != null) {
                    this.setQuery(charSequence0);
                    return;
                }
                this.setQuery(editable0);
                return;
            }
            this.setQuery(editable0);
        }
    }

    public final void l(CharSequence charSequence0) {
        this.setQuery(charSequence0);
    }

    public final void m() {
        SearchView.SearchAutoComplete searchView$SearchAutoComplete0 = this.q;
        Editable editable0 = searchView$SearchAutoComplete0.getText();
        if(editable0 != null && TextUtils.getTrimmedLength(editable0) > 0) {
            if(this.c0 != null) {
                Intent intent0 = this.f(null, "android.intent.action.SEARCH", null, editable0.toString());
                this.getContext().startActivity(intent0);
            }
            searchView$SearchAutoComplete0.setImeVisibility(false);
            searchView$SearchAutoComplete0.dismissDropDown();
        }
    }

    public final void n() {
        boolean z = TextUtils.isEmpty(this.q.getText());
        this.w.setVisibility((!z || this.N && !this.a0 ? 0 : 8));
        Drawable drawable0 = this.w.getDrawable();
        if(drawable0 != null) {
            drawable0.setState((z ? ViewGroup.EMPTY_STATE_SET : ViewGroup.ENABLED_STATE_SET));
        }
    }

    public final void o() {
        int[] arr_v = this.q.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable drawable0 = this.s.getBackground();
        if(drawable0 != null) {
            drawable0.setState(arr_v);
        }
        Drawable drawable1 = this.t.getBackground();
        if(drawable1 != null) {
            drawable1.setState(arr_v);
        }
        this.invalidate();
    }

    @Override  // p.d
    public void onActionViewCollapsed() {
        this.setQuery("", false);
        this.clearFocus();
        this.s(true);
        this.q.setImeOptions(this.b0);
        this.a0 = false;
    }

    @Override  // p.d
    public void onActionViewExpanded() {
        if(this.a0) {
            return;
        }
        this.a0 = true;
        int v = this.q.getImeOptions();
        this.b0 = v;
        this.q.setImeOptions(v | 0x2000000);
        this.q.setText("");
        this.setIconified(false);
    }

    @Override  // android.view.ViewGroup
    public final void onDetachedFromWindow() {
        this.removeCallbacks(this.e0);
        this.post(this.f0);
        super.onDetachedFromWindow();
    }

    @Override  // androidx.appcompat.widget.LinearLayoutCompat
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        if(z) {
            SearchView.SearchAutoComplete searchView$SearchAutoComplete0 = this.q;
            searchView$SearchAutoComplete0.getLocationInWindow(this.C);
            this.getLocationInWindow(this.D);
            int v4 = this.C[1] - this.D[1];
            int v5 = this.C[0] - this.D[0];
            int v6 = searchView$SearchAutoComplete0.getWidth();
            int v7 = searchView$SearchAutoComplete0.getHeight();
            Rect rect0 = this.A;
            rect0.set(v5, v4, v6 + v5, v7 + v4);
            Rect rect1 = this.B;
            rect1.set(rect0.left, 0, rect0.right, v3 - v1);
            L1 l10 = this.z;
            if(l10 == null) {
                L1 l11 = new L1(rect1, rect0, searchView$SearchAutoComplete0);
                this.z = l11;
                this.setTouchDelegate(l11);
                return;
            }
            l10.setBounds(rect1, rect0);
        }
    }

    @Override  // androidx.appcompat.widget.LinearLayoutCompat
    public final void onMeasure(int v, int v1) {
        if(this.isIconified()) {
            super.onMeasure(v, v1);
            return;
        }
        int v2 = View.MeasureSpec.getMode(v);
        int v3 = View.MeasureSpec.getSize(v);
        switch(v2) {
            case 0x80000000: {
                int v4 = this.U;
                v3 = v4 <= 0 ? Math.min(this.getPreferredWidth(), v3) : Math.min(v4, v3);
                break;
            }
            case 0: {
                v3 = this.U;
                if(v3 <= 0) {
                    v3 = this.getPreferredWidth();
                }
                break;
            }
            case 0x40000000: {
                int v5 = this.U;
                if(v5 > 0) {
                    v3 = Math.min(v5, v3);
                }
            }
        }
        int v6 = View.MeasureSpec.getMode(v1);
        int v7 = View.MeasureSpec.getSize(v1);
        switch(v6) {
            case 0x80000000: {
                v7 = Math.min(this.getPreferredHeight(), v7);
                break;
            }
            case 0: {
                v7 = this.getPreferredHeight();
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(v3, 0x40000000), View.MeasureSpec.makeMeasureSpec(v7, 0x40000000));
    }

    @Override  // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable0) {
        if(!(parcelable0 instanceof SearchView.SavedState)) {
            super.onRestoreInstanceState(parcelable0);
            return;
        }
        super.onRestoreInstanceState(((SearchView.SavedState)parcelable0).getSuperState());
        this.s(((SearchView.SavedState)parcelable0).c);
        this.requestLayout();
    }

    @Override  // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelable0 = new SearchView.SavedState(super.onSaveInstanceState());  // 初始化器: Landroidx/customview/view/AbsSavedState;-><init>(Landroid/os/Parcelable;)V
        parcelable0.c = this.isIconified();
        return parcelable0;
    }

    @Override  // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        this.post(this.e0);
    }

    public final void p() {
        CharSequence charSequence0 = this.getQueryHint();
        if(charSequence0 == null) {
            charSequence0 = "";
        }
        SearchView.SearchAutoComplete searchView$SearchAutoComplete0 = this.q;
        if(this.N) {
            Drawable drawable0 = this.F;
            if(drawable0 != null) {
                int v = (int)(((double)searchView$SearchAutoComplete0.getTextSize()) * 1.25);
                drawable0.setBounds(0, 0, v, v);
                SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder("   ");
                spannableStringBuilder0.setSpan(new ImageSpan(drawable0), 1, 2, 33);
                spannableStringBuilder0.append(charSequence0);
                charSequence0 = spannableStringBuilder0;
            }
        }
        searchView$SearchAutoComplete0.setHint(charSequence0);
    }

    public final void q() {
        int v = !this.Q && !this.V || this.isIconified() || this.v.getVisibility() != 0 && this.x.getVisibility() != 0 ? 8 : 0;
        this.t.setVisibility(v);
    }

    // 去混淆评级： 低(23)
    public final void r(boolean z) {
        int v = !this.Q || this.isIconified() || !this.hasFocus() || !z && this.V ? 8 : 0;
        this.v.setVisibility(v);
    }

    @Override  // android.view.ViewGroup
    public boolean requestFocus(int v, Rect rect0) {
        if(this.T) {
            return false;
        }
        if(!this.isFocusable()) {
            return false;
        }
        if(!this.isIconified()) {
            boolean z = this.q.requestFocus(v, rect0);
            if(z) {
                this.s(false);
            }
            return z;
        }
        return super.requestFocus(v, rect0);
    }

    public final void s(boolean z) {
        this.O = z;
        int v = 8;
        boolean z1 = TextUtils.isEmpty(this.q.getText());
        this.u.setVisibility((z ? 0 : 8));
        this.r(!z1);
        this.r.setVisibility((z ? 8 : 0));
        ImageView imageView0 = this.E;
        if(imageView0.getDrawable() != null && !this.N) {
            v = 0;
        }
        imageView0.setVisibility(v);
        this.n();
        this.t(z1);
        this.q();
    }

    public void setAppSearchData(Bundle bundle0) {
        this.d0 = bundle0;
    }

    public void setIconified(boolean z) {
        if(z) {
            this.i();
            return;
        }
        this.s(false);
        this.q.requestFocus();
        this.q.setImeVisibility(true);
        View.OnClickListener view$OnClickListener0 = this.M;
        if(view$OnClickListener0 != null) {
            view$OnClickListener0.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z) {
        if(this.N == z) {
            return;
        }
        this.N = z;
        this.s(z);
        this.p();
    }

    public void setImeOptions(int v) {
        this.q.setImeOptions(v);
    }

    public void setInputType(int v) {
        this.q.setInputType(v);
    }

    public void setMaxWidth(int v) {
        this.U = v;
        this.requestLayout();
    }

    public void setOnCloseListener(H1 h10) {
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener view$OnFocusChangeListener0) {
        this.L = view$OnFocusChangeListener0;
    }

    public void setOnQueryTextListener(I1 i10) {
    }

    public void setOnSearchClickListener(View.OnClickListener view$OnClickListener0) {
        this.M = view$OnClickListener0;
    }

    public void setOnSuggestionListener(J1 j10) {
    }

    private void setQuery(CharSequence charSequence0) {
        this.q.setText(charSequence0);
        int v = TextUtils.isEmpty(charSequence0) ? 0 : charSequence0.length();
        this.q.setSelection(v);
    }

    public void setQuery(CharSequence charSequence0, boolean z) {
        SearchView.SearchAutoComplete searchView$SearchAutoComplete0 = this.q;
        searchView$SearchAutoComplete0.setText(charSequence0);
        if(charSequence0 != null) {
            searchView$SearchAutoComplete0.setSelection(searchView$SearchAutoComplete0.length());
            this.W = charSequence0;
        }
        if(z && !TextUtils.isEmpty(charSequence0)) {
            this.m();
        }
    }

    public void setQueryHint(CharSequence charSequence0) {
        this.R = charSequence0;
        this.p();
    }

    public void setQueryRefinementEnabled(boolean z) {
        this.S = z;
        c c0 = this.P;
        if(c0 instanceof N1) {
            ((N1)c0).setQueryRefinement((z ? 2 : 1));
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo0) {
        this.c0 = searchableInfo0;
        Intent intent0 = null;
        boolean z = true;
        SearchView.SearchAutoComplete searchView$SearchAutoComplete0 = this.q;
        if(searchableInfo0 != null) {
            searchView$SearchAutoComplete0.setThreshold(searchableInfo0.getSuggestThreshold());
            searchView$SearchAutoComplete0.setImeOptions(this.c0.getImeOptions());
            int v = this.c0.getInputType();
            if((v & 15) == 1) {
                v &= 0xFFFEFFFF;
                if(this.c0.getSuggestAuthority() != null) {
                    v |= 0x90000;
                }
            }
            searchView$SearchAutoComplete0.setInputType(v);
            c c0 = this.P;
            if(c0 != null) {
                c0.changeCursor(null);
            }
            if(this.c0.getSuggestAuthority() != null) {
                N1 n10 = new N1(this.getContext(), this, this.c0, this.g0);
                this.P = n10;
                searchView$SearchAutoComplete0.setAdapter(n10);
                ((N1)this.P).setQueryRefinement((this.S ? 2 : 1));
            }
            this.p();
        }
        boolean z1 = false;
        if(this.c0 != null && this.c0.getVoiceSearchEnabled()) {
            if(this.c0.getVoiceSearchLaunchWebSearch()) {
                intent0 = this.I;
            }
            else if(this.c0.getVoiceSearchLaunchRecognizer()) {
                intent0 = this.J;
            }
            if(intent0 != null) {
                if(this.getContext().getPackageManager().resolveActivity(intent0, 0x10000) == null) {
                    z = false;
                }
                z1 = z;
            }
        }
        this.V = z1;
        if(z1) {
            searchView$SearchAutoComplete0.setPrivateImeOptions("nm");
        }
        this.s(this.isIconified());
    }

    public void setSubmitButtonEnabled(boolean z) {
        this.Q = z;
        this.s(this.isIconified());
    }

    public void setSuggestionsAdapter(c c0) {
        this.P = c0;
        this.q.setAdapter(c0);
    }

    public final void t(boolean z) {
        int v = 8;
        if(this.V && !this.isIconified() && z) {
            this.v.setVisibility(8);
            v = 0;
        }
        this.x.setVisibility(v);
    }
}

