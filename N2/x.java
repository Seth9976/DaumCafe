package n2;

import com.airbnb.lottie.model.content.ShapeTrimPath.Type;
import java.util.ArrayList;
import java.util.List;
import o2.a;
import o2.f;
import o2.j;
import s2.t;
import t2.c;

public final class x implements d, a {
    public final String a;
    public final boolean b;
    public final ArrayList c;
    public final ShapeTrimPath.Type d;
    public final j e;
    public final j f;
    public final j g;

    public x(c c0, t t0) {
        super();
        this.c = new ArrayList();
        this.a = t0.getName();
        this.b = t0.isHidden();
        this.d = t0.getType();
        j j0 = t0.getStart().createAnimation();
        this.e = j0;
        j j1 = t0.getEnd().createAnimation();
        this.f = j1;
        j j2 = t0.getOffset().createAnimation();
        this.g = j2;
        c0.addAnimation(j0);
        c0.addAnimation(j1);
        c0.addAnimation(j2);
        j0.addUpdateListener(this);
        j1.addUpdateListener(this);
        j2.addUpdateListener(this);
    }

    public final void a(a a0) {
        this.c.add(a0);
    }

    public f getEnd() {
        return this.f;
    }

    @Override  // n2.d
    public String getName() {
        return this.a;
    }

    public f getOffset() {
        return this.g;
    }

    public f getStart() {
        return this.e;
    }

    public boolean isHidden() {
        return this.b;
    }

    @Override  // o2.a
    public void onValueChanged() {
        for(int v = 0; true; ++v) {
            ArrayList arrayList0 = this.c;
            if(v >= arrayList0.size()) {
                break;
            }
            ((a)arrayList0.get(v)).onValueChanged();
        }
    }

    @Override  // n2.d
    public void setContents(List list0, List list1) {
    }
}

