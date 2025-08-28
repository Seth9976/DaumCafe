package u5;

import R4.b;
import R4.i;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import com.google.android.material.tabs.TabLayout;
import m.a;

public final class j {
    public static final int INVALID_POSITION = -1;
    public Object a;
    public Drawable b;
    public CharSequence c;
    public CharSequence d;
    public int e;
    public View f;
    public int g;
    public int h;
    public TabLayout parent;
    public m view;

    public j() {
        super();
        this.e = -1;
        this.g = 1;
        this.h = -1;
    }

    public final void a() {
        m m0 = this.view;
        if(m0 != null) {
            m0.h();
            m0.setSelected(m0.b != null && m0.b.isSelected());
        }
    }

    public b getBadge() {
        return m.a(this.view);
    }

    public CharSequence getContentDescription() {
        return this.view == null ? null : this.view.getContentDescription();
    }

    public View getCustomView() {
        return this.f;
    }

    public Drawable getIcon() {
        return this.b;
    }

    public int getId() {
        return this.h;
    }

    public b getOrCreateBadge() {
        return m.b(this.view);
    }

    public int getPosition() {
        return this.e;
    }

    public int getTabLabelVisibility() {
        return this.g;
    }

    public Object getTag() {
        return this.a;
    }

    public CharSequence getText() {
        return this.c;
    }

    public boolean isSelected() {
        TabLayout tabLayout0 = this.parent;
        if(tabLayout0 == null) {
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }
        int v = tabLayout0.getSelectedTabPosition();
        return v != -1 && v == this.e;
    }

    public void removeBadge() {
        m m0 = this.view;
        if(m0.e != null) {
            m0.d();
        }
        m0.f = null;
    }

    public void select() {
        TabLayout tabLayout0 = this.parent;
        if(tabLayout0 == null) {
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }
        tabLayout0.selectTab(this);
    }

    public j setContentDescription(int v) {
        TabLayout tabLayout0 = this.parent;
        if(tabLayout0 == null) {
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }
        return this.setContentDescription(tabLayout0.getResources().getText(v));
    }

    public j setContentDescription(CharSequence charSequence0) {
        this.d = charSequence0;
        this.a();
        return this;
    }

    public j setCustomView(int v) {
        return this.setCustomView(LayoutInflater.from(this.view.getContext()).inflate(v, this.view, false));
    }

    public j setCustomView(View view0) {
        this.f = view0;
        this.a();
        return this;
    }

    public j setIcon(int v) {
        TabLayout tabLayout0 = this.parent;
        if(tabLayout0 == null) {
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }
        return this.setIcon(a.getDrawable(tabLayout0.getContext(), v));
    }

    public j setIcon(Drawable drawable0) {
        this.b = drawable0;
        TabLayout tabLayout0 = this.parent;
        if(tabLayout0.A == 1 || tabLayout0.D == 2) {
            tabLayout0.l(true);
        }
        this.a();
        if(i.USE_COMPAT_PARENT && this.view.c() && this.view.f.isVisible()) {
            this.view.invalidate();
        }
        return this;
    }

    public j setId(int v) {
        this.h = v;
        m m0 = this.view;
        if(m0 != null) {
            m0.setId(v);
        }
        return this;
    }

    public j setTabLabelVisibility(int v) {
        this.g = v;
        TabLayout tabLayout0 = this.parent;
        if(tabLayout0.A == 1 || tabLayout0.D == 2) {
            tabLayout0.l(true);
        }
        this.a();
        if(i.USE_COMPAT_PARENT && this.view.c() && this.view.f.isVisible()) {
            this.view.invalidate();
        }
        return this;
    }

    public j setTag(Object object0) {
        this.a = object0;
        return this;
    }

    public j setText(int v) {
        TabLayout tabLayout0 = this.parent;
        if(tabLayout0 == null) {
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }
        return this.setText(tabLayout0.getResources().getText(v));
    }

    public j setText(CharSequence charSequence0) {
        if(TextUtils.isEmpty(this.d) && !TextUtils.isEmpty(charSequence0)) {
            this.view.setContentDescription(charSequence0);
        }
        this.c = charSequence0;
        this.a();
        return this;
    }
}

