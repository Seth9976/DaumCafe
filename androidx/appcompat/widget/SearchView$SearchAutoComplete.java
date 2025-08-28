package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.KeyEvent.DispatcherState;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import com.bumptech.glide.load.engine.o;
import java.lang.reflect.Method;
import k.a;
import r.G1;
import r.K1;
import r.z;

public class SearchView.SearchAutoComplete extends z {
    public int f;
    public f g;
    public boolean h;
    public final K1 i;

    public SearchView.SearchAutoComplete(Context context0) {
        this(context0, null);
    }

    public SearchView.SearchAutoComplete(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, a.autoCompleteTextViewStyle);
    }

    public SearchView.SearchAutoComplete(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.i = new K1(this);
        this.f = this.getThreshold();
    }

    public final void a() {
        if(Build.VERSION.SDK_INT >= 29) {
            G1.b(this, 1);
            if(this.enoughToFilter()) {
                this.showDropDown();
            }
        }
        else {
            f.h0.getClass();
            o.b();
            Method method0 = (Method)f.h0.c;
            if(method0 != null) {
                try {
                    method0.invoke(this, Boolean.TRUE);
                }
                catch(Exception unused_ex) {
                }
            }
        }
    }

    @Override  // android.widget.AutoCompleteTextView
    public boolean enoughToFilter() {
        return this.f <= 0 || super.enoughToFilter();
    }

    private int getSearchViewTextMinWidthDp() {
        Configuration configuration0 = this.getResources().getConfiguration();
        int v = configuration0.screenWidthDp;
        int v1 = configuration0.screenHeightDp;
        if(v >= 960 && v1 >= 720 && configuration0.orientation == 2) {
            return 0x100;
        }
        return v >= 600 || v >= 640 && v1 >= 480 ? 0xC0 : 0xA0;
    }

    @Override  // r.z
    public InputConnection onCreateInputConnection(EditorInfo editorInfo0) {
        InputConnection inputConnection0 = super.onCreateInputConnection(editorInfo0);
        if(this.h) {
            this.removeCallbacks(this.i);
            this.post(this.i);
        }
        return inputConnection0;
    }

    @Override  // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        DisplayMetrics displayMetrics0 = this.getResources().getDisplayMetrics();
        this.setMinWidth(((int)TypedValue.applyDimension(1, ((float)this.getSearchViewTextMinWidthDp()), displayMetrics0)));
    }

    @Override  // android.widget.AutoCompleteTextView
    public final void onFocusChanged(boolean z, int v, Rect rect0) {
        super.onFocusChanged(z, v, rect0);
        f f0 = this.g;
        f0.s(f0.isIconified());
        f0.post(f0.e0);
        if(f0.q.hasFocus()) {
            f0.h();
        }
    }

    @Override  // android.widget.AutoCompleteTextView
    public boolean onKeyPreIme(int v, KeyEvent keyEvent0) {
        if(v == 4) {
            if(keyEvent0.getAction() == 0 && keyEvent0.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyEvent$DispatcherState0 = this.getKeyDispatcherState();
                if(keyEvent$DispatcherState0 != null) {
                    keyEvent$DispatcherState0.startTracking(keyEvent0, this);
                }
                return true;
            }
            if(keyEvent0.getAction() == 1) {
                KeyEvent.DispatcherState keyEvent$DispatcherState1 = this.getKeyDispatcherState();
                if(keyEvent$DispatcherState1 != null) {
                    keyEvent$DispatcherState1.handleUpEvent(keyEvent0);
                }
                if(keyEvent0.isTracking() && !keyEvent0.isCanceled()) {
                    this.g.clearFocus();
                    this.setImeVisibility(false);
                    return true;
                }
            }
        }
        return super.onKeyPreIme(v, keyEvent0);
    }

    @Override  // android.widget.AutoCompleteTextView
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if(z && this.g.hasFocus() && this.getVisibility() == 0) {
            this.h = true;
            if(this.getContext().getResources().getConfiguration().orientation == 2) {
                this.a();
            }
        }
    }

    @Override  // android.widget.AutoCompleteTextView
    public void performCompletion() {
    }

    @Override  // android.widget.AutoCompleteTextView
    public final void replaceText(CharSequence charSequence0) {
    }

    public void setImeVisibility(boolean z) {
        InputMethodManager inputMethodManager0 = (InputMethodManager)this.getContext().getSystemService("input_method");
        K1 k10 = this.i;
        if(!z) {
            this.h = false;
            this.removeCallbacks(k10);
            inputMethodManager0.hideSoftInputFromWindow(this.getWindowToken(), 0);
            return;
        }
        if(inputMethodManager0.isActive(this)) {
            this.h = false;
            this.removeCallbacks(k10);
            inputMethodManager0.showSoftInput(this, 0);
            return;
        }
        this.h = true;
    }

    public void setSearchView(f f0) {
        this.g = f0;
    }

    @Override  // android.widget.AutoCompleteTextView
    public void setThreshold(int v) {
        super.setThreshold(v);
        this.f = v;
    }
}

