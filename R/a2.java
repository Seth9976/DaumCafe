package r;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import p.d;
import q.C;
import q.D;
import q.F;
import q.L;
import q.p;
import q.t;

public final class a2 implements D {
    public p b;
    public t c;
    public final Toolbar d;

    public a2(Toolbar toolbar0) {
        super();
        this.d = toolbar0;
    }

    @Override  // q.D
    public boolean collapseItemActionView(p p0, t t0) {
        Toolbar toolbar0 = this.d;
        View view0 = toolbar0.j;
        if(view0 instanceof d) {
            ((d)view0).onActionViewCollapsed();
        }
        toolbar0.removeView(toolbar0.j);
        toolbar0.removeView(toolbar0.i);
        toolbar0.j = null;
        ArrayList arrayList0 = toolbar0.F;
        for(int v = arrayList0.size() - 1; v >= 0; --v) {
            toolbar0.addView(((View)arrayList0.get(v)));
        }
        arrayList0.clear();
        this.c = null;
        toolbar0.requestLayout();
        t0.setActionViewExpanded(false);
        toolbar0.s();
        return true;
    }

    @Override  // q.D
    public boolean expandItemActionView(p p0, t t0) {
        Toolbar toolbar0 = this.d;
        toolbar0.c();
        ViewParent viewParent0 = toolbar0.i.getParent();
        if(viewParent0 != toolbar0) {
            if(viewParent0 instanceof ViewGroup) {
                ((ViewGroup)viewParent0).removeView(toolbar0.i);
            }
            toolbar0.addView(toolbar0.i);
        }
        View view0 = t0.getActionView();
        toolbar0.j = view0;
        this.c = t0;
        ViewParent viewParent1 = view0.getParent();
        if(viewParent1 != toolbar0) {
            if(viewParent1 instanceof ViewGroup) {
                ((ViewGroup)viewParent1).removeView(toolbar0.j);
            }
            b2 b20 = Toolbar.h();
            b20.gravity = toolbar0.o & 0x70 | 0x800003;
            b20.a = 2;
            toolbar0.j.setLayoutParams(b20);
            toolbar0.addView(toolbar0.j);
        }
        for(int v = toolbar0.getChildCount() - 1; v >= 0; --v) {
            View view1 = toolbar0.getChildAt(v);
            if(((b2)view1.getLayoutParams()).a != 2 && view1 != toolbar0.b) {
                toolbar0.removeViewAt(v);
                toolbar0.F.add(view1);
            }
        }
        toolbar0.requestLayout();
        t0.setActionViewExpanded(true);
        View view2 = toolbar0.j;
        if(view2 instanceof d) {
            ((d)view2).onActionViewExpanded();
        }
        toolbar0.s();
        return true;
    }

    @Override  // q.D
    public boolean flagActionItems() {
        return false;
    }

    @Override  // q.D
    public int getId() {
        return 0;
    }

    @Override  // q.D
    public F getMenuView(ViewGroup viewGroup0) {
        return null;
    }

    @Override  // q.D
    public void initForMenu(Context context0, p p0) {
        p p1 = this.b;
        if(p1 != null) {
            t t0 = this.c;
            if(t0 != null) {
                p1.collapseItemActionView(t0);
            }
        }
        this.b = p0;
    }

    @Override  // q.D
    public void onCloseMenu(p p0, boolean z) {
    }

    @Override  // q.D
    public void onRestoreInstanceState(Parcelable parcelable0) {
    }

    @Override  // q.D
    public Parcelable onSaveInstanceState() {
        return null;
    }

    @Override  // q.D
    public boolean onSubMenuSelected(L l0) {
        return false;
    }

    @Override  // q.D
    public void setCallback(C c0) {
    }

    @Override  // q.D
    public void updateMenuView(boolean z) {
        if(this.c != null) {
            p p0 = this.b;
            if(p0 != null) {
                int v = p0.size();
                for(int v1 = 0; v1 < v; ++v1) {
                    if(this.b.getItem(v1) == this.c) {
                        return;
                    }
                }
            }
            this.collapseItemActionView(this.b, this.c);
        }
    }
}

