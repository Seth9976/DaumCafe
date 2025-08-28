package p;

import A0.a;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import q.G;

public final class h extends ActionMode {
    public final Context a;
    public final c b;

    public h(Context context0, c c0) {
        super();
        this.a = context0;
        this.b = c0;
    }

    @Override  // android.view.ActionMode
    public void finish() {
        this.b.finish();
    }

    @Override  // android.view.ActionMode
    public View getCustomView() {
        return this.b.getCustomView();
    }

    @Override  // android.view.ActionMode
    public Menu getMenu() {
        a a0 = (a)this.b.getMenu();
        return new G(this.a, a0);
    }

    @Override  // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.b.getMenuInflater();
    }

    @Override  // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.b.getSubtitle();
    }

    @Override  // android.view.ActionMode
    public Object getTag() {
        return this.b.getTag();
    }

    @Override  // android.view.ActionMode
    public CharSequence getTitle() {
        return this.b.getTitle();
    }

    @Override  // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.b.getTitleOptionalHint();
    }

    @Override  // android.view.ActionMode
    public void invalidate() {
        this.b.invalidate();
    }

    @Override  // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.b.isTitleOptional();
    }

    @Override  // android.view.ActionMode
    public void setCustomView(View view0) {
        this.b.setCustomView(view0);
    }

    @Override  // android.view.ActionMode
    public void setSubtitle(int v) {
        this.b.setSubtitle(v);
    }

    @Override  // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence0) {
        this.b.setSubtitle(charSequence0);
    }

    @Override  // android.view.ActionMode
    public void setTag(Object object0) {
        this.b.setTag(object0);
    }

    @Override  // android.view.ActionMode
    public void setTitle(int v) {
        this.b.setTitle(v);
    }

    @Override  // android.view.ActionMode
    public void setTitle(CharSequence charSequence0) {
        this.b.setTitle(charSequence0);
    }

    @Override  // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.b.setTitleOptionalHint(z);
    }
}

