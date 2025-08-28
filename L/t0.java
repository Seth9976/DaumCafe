package l;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import m.a;

public final class t0 extends d {
    public Object a;
    public Drawable b;
    public CharSequence c;
    public CharSequence d;
    public int e;
    public View f;
    public final u0 g;

    public t0(u0 u00) {
        this.g = u00;
        super();
        this.e = -1;
    }

    public e getCallback() [...] // Inlined contents

    @Override  // l.d
    public CharSequence getContentDescription() {
        return this.d;
    }

    @Override  // l.d
    public View getCustomView() {
        return this.f;
    }

    @Override  // l.d
    public Drawable getIcon() {
        return this.b;
    }

    @Override  // l.d
    public int getPosition() {
        return this.e;
    }

    @Override  // l.d
    public Object getTag() {
        return this.a;
    }

    @Override  // l.d
    public CharSequence getText() {
        return this.c;
    }

    @Override  // l.d
    public void select() {
        this.g.selectTab(this);
    }

    @Override  // l.d
    public d setContentDescription(int v) {
        return this.setContentDescription(this.g.a.getResources().getText(v));
    }

    @Override  // l.d
    public d setContentDescription(CharSequence charSequence0) {
        this.d = charSequence0;
        int v = this.e;
        if(v >= 0) {
            this.g.i.updateTab(v);
        }
        return this;
    }

    @Override  // l.d
    public d setCustomView(int v) {
        return this.setCustomView(LayoutInflater.from(this.g.getThemedContext()).inflate(v, null));
    }

    @Override  // l.d
    public d setCustomView(View view0) {
        this.f = view0;
        int v = this.e;
        if(v >= 0) {
            this.g.i.updateTab(v);
        }
        return this;
    }

    @Override  // l.d
    public d setIcon(int v) {
        return this.setIcon(a.getDrawable(this.g.a, v));
    }

    @Override  // l.d
    public d setIcon(Drawable drawable0) {
        this.b = drawable0;
        int v = this.e;
        if(v >= 0) {
            this.g.i.updateTab(v);
        }
        return this;
    }

    public void setPosition(int v) {
        this.e = v;
    }

    @Override  // l.d
    public d setTabListener(e e0) {
        return this;
    }

    @Override  // l.d
    public d setTag(Object object0) {
        this.a = object0;
        return this;
    }

    @Override  // l.d
    public d setText(int v) {
        return this.setText(this.g.a.getResources().getText(v));
    }

    @Override  // l.d
    public d setText(CharSequence charSequence0) {
        this.c = charSequence0;
        int v = this.e;
        if(v >= 0) {
            this.g.i.updateTab(v);
        }
        return this;
    }
}

