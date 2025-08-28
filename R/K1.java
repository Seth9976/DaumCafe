package r;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View.OnTouchListener;
import android.view.View;
import k.a;
import p.k;
import q.B;
import q.p;

public final class k1 {
    public final Context a;
    public final p b;
    public final View c;
    public final B d;
    public j1 e;
    public h1 f;

    public k1(Context context0, View view0) {
        this(context0, view0, 0);
    }

    public k1(Context context0, View view0, int v) {
        this(context0, view0, v, a.popupMenuStyle, 0);
    }

    public k1(Context context0, View view0, int v, int v1, int v2) {
        super();
        this.a = context0;
        this.c = view0;
        p p0 = new p(context0);
        this.b = p0;
        p0.setCallback(new f1(this));
        B b0 = new B(context0, p0, view0, false, v1, v2);
        this.d = b0;
        b0.setGravity(v);
        b0.setOnDismissListener(new g1(this));
    }

    public void dismiss() {
        this.d.dismiss();
    }

    public View.OnTouchListener getDragToOpenListener() {
        if(this.f == null) {
            this.f = new h1(this, this.c);
        }
        return this.f;
    }

    public int getGravity() {
        return this.d.getGravity();
    }

    public Menu getMenu() {
        return this.b;
    }

    public MenuInflater getMenuInflater() {
        return new k(this.a);
    }

    public void inflate(int v) {
        this.getMenuInflater().inflate(v, this.b);
    }

    public void setForceShowIcon(boolean z) {
        this.d.setForceShowIcon(z);
    }

    public void setGravity(int v) {
        this.d.setGravity(v);
    }

    public void setOnDismissListener(i1 i10) {
    }

    public void setOnMenuItemClickListener(j1 j10) {
        this.e = j10;
    }

    public void show() {
        this.d.show();
    }
}

