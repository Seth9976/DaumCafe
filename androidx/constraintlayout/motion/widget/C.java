package androidx.constraintlayout.motion.widget;

import android.graphics.RectF;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.r;
import java.util.HashMap;
import java.util.Objects;
import m0.A;

public final class c {
    public final H a;
    public String b;
    public String c;
    public int d;
    public int e;
    public static final HashMap f;
    public static final HashMap g;

    static {
        HashMap hashMap0 = new HashMap();
        c.f = hashMap0;
        HashMap hashMap1 = new HashMap();
        c.g = hashMap1;
        hashMap0.put(Pair.create(4, 4), "layout_constraintBottom_toBottomOf");
        hashMap0.put(Pair.create(4, 3), "layout_constraintBottom_toTopOf");
        hashMap0.put(Pair.create(3, 4), "layout_constraintTop_toBottomOf");
        hashMap0.put(Pair.create(3, 3), "layout_constraintTop_toTopOf");
        hashMap0.put(Pair.create(6, 6), "layout_constraintStart_toStartOf");
        hashMap0.put(Pair.create(6, 7), "layout_constraintStart_toEndOf");
        hashMap0.put(Pair.create(7, 6), "layout_constraintEnd_toStartOf");
        hashMap0.put(Pair.create(7, 7), "layout_constraintEnd_toEndOf");
        hashMap0.put(Pair.create(1, 1), "layout_constraintLeft_toLeftOf");
        hashMap0.put(Pair.create(1, 2), "layout_constraintLeft_toRightOf");
        hashMap0.put(Pair.create(2, 2), "layout_constraintRight_toRightOf");
        hashMap0.put(Pair.create(2, 1), "layout_constraintRight_toLeftOf");
        hashMap0.put(Pair.create(5, 5), "layout_constraintBaseline_toBaselineOf");
        hashMap1.put("layout_constraintBottom_toBottomOf", "layout_marginBottom");
        hashMap1.put("layout_constraintBottom_toTopOf", "layout_marginBottom");
        hashMap1.put("layout_constraintTop_toBottomOf", "layout_marginTop");
        hashMap1.put("layout_constraintTop_toTopOf", "layout_marginTop");
        hashMap1.put("layout_constraintStart_toStartOf", "layout_marginStart");
        hashMap1.put("layout_constraintStart_toEndOf", "layout_marginStart");
        hashMap1.put("layout_constraintEnd_toStartOf", "layout_marginEnd");
        hashMap1.put("layout_constraintEnd_toEndOf", "layout_marginEnd");
        hashMap1.put("layout_constraintLeft_toLeftOf", "layout_marginLeft");
        hashMap1.put("layout_constraintLeft_toRightOf", "layout_marginLeft");
        hashMap1.put("layout_constraintRight_toRightOf", "layout_marginRight");
        hashMap1.put("layout_constraintRight_toLeftOf", "layout_marginRight");
    }

    public c(H h0) {
        super();
        this.b = null;
        this.c = null;
        this.d = -1;
        this.e = -1;
        this.a = h0;
    }

    public static void a(int v, r r0, View view0, HashMap hashMap0, int v1, int v2) {
        Pair pair0 = Pair.create(v1, v2);
        String s = (String)c.f.get(pair0);
        String s1 = (String)hashMap0.get(s);
        if(s1 != null) {
            String s2 = (String)c.g.get(s);
            int v3 = s2 == null ? 0 : c.b(v, ((String)hashMap0.get(s2)));
            int v4 = Integer.parseInt(s1);
            r0.connect(view0.getId(), v1, v4, v2, v3);
        }
    }

    public static int b(int v, String s) {
        if(s == null) {
            return 0;
        }
        int v1 = s.indexOf(100);
        return v1 == -1 ? 0 : ((int)(((float)(((int)Integer.valueOf(s.substring(0, v1))) * v)) / 160.0f));
    }

    public static void c(r r0, View view0, HashMap hashMap0, int v) {
        String s = (String)hashMap0.get((v == 1 ? "layout_constraintVertical_bias" : "layout_constraintHorizontal_bias"));
        if(s != null) {
            if(v == 0) {
                r0.setHorizontalBias(view0.getId(), Float.parseFloat(s));
                return;
            }
            if(v == 1) {
                r0.setVerticalBias(view0.getId(), Float.parseFloat(s));
            }
        }
    }

    public static void d(int v, r r0, View view0, HashMap hashMap0, int v1) {
        String s = (String)hashMap0.get((v1 == 1 ? "layout_height" : "layout_width"));
        if(s != null) {
            int v2 = s.equalsIgnoreCase("wrap_content") ? -2 : c.b(v, s);
            if(v1 == 0) {
                r0.constrainWidth(view0.getId(), v2);
                return;
            }
            r0.constrainHeight(view0.getId(), v2);
        }
    }

    public int designAccess(int v, String s, Object object0, float[] arr_f, int v1, float[] arr_f1, int v2) {
        s s1;
        H h0 = this.a;
        if(v == 0) {
            s1 = null;
        }
        else {
            if(h0.b == null) {
                return -1;
            }
            if(((View)object0) == null) {
                return -1;
            }
            s1 = (s)h0.l.get(((View)object0));
            if(s1 == null) {
                return -1;
            }
        }
        switch(v) {
            case 0: {
                return 1;
            }
            case 1: {
                int v3 = h0.b.getDuration();
                s1.b(arr_f1, v3 / 16);
                return v3 / 16;
            }
            case 2: {
                int v4 = h0.b.getDuration();
                s1.a(arr_f1, null);
                return v4 / 16;
            }
            case 3: {
                h0.b.getDuration();
                A a0 = (A)s1.y.get(s);
                if(a0 != null) {
                    for(int v5 = 0; v5 < arr_f1.length; ++v5) {
                        arr_f1[v5] = a0.get(((float)(v5 / (arr_f1.length - 1))));
                    }
                    return arr_f1.length;
                }
                return -1;
            }
            default: {
                return -1;
            }
        }
    }

    public void disableAutoTransition(boolean z) {
        M m0 = this.a.b;
        if(m0 != null) {
            m0.disableAutoTransition(z);
        }
    }

    public void dumpConstraintSet(String s) {
        H h0 = this.a;
        if(h0.b == null) {
            h0.b = null;
        }
        int v = h0.b == null ? 0 : h0.b.lookUpConstraintId(s);
        System.out.println(" dumping  " + s + " (" + v + ")");
        try {
            h0.b.b(v).dump(h0.b, new int[0]);
        }
        catch(Exception exception0) {
            Log.e("DesignTool", "Error while dumping: " + s + " (" + v + ")", exception0);
        }
    }

    public int getAnimationKeyFrames(Object object0, float[] arr_f) {
        H h0 = this.a;
        M m0 = h0.b;
        if(m0 == null) {
            return -1;
        }
        int v = m0.getDuration();
        s s0 = (s)h0.l.get(object0);
        if(s0 == null) {
            return 0;
        }
        s0.a(arr_f, null);
        return v / 16;
    }

    public int getAnimationPath(Object object0, float[] arr_f, int v) {
        H h0 = this.a;
        if(h0.b == null) {
            return -1;
        }
        s s0 = (s)h0.l.get(object0);
        if(s0 == null) {
            return 0;
        }
        s0.b(arr_f, v);
        return v;
    }

    public void getAnimationRectangles(Object object0, float[] arr_f) {
        H h0 = this.a;
        M m0 = h0.b;
        if(m0 == null) {
            return;
        }
        int v = m0.getDuration();
        s s0 = (s)h0.l.get(object0);
        if(s0 == null) {
            return;
        }
        for(int v1 = 0; v1 < v / 16; ++v1) {
            float f = s0.c(((float)v1) * (1.0f / ((float)(v / 16 - 1))), null);
            s0.j[0].getPos(((double)f), s0.p);
            s0.f.c(s0.o, s0.p, arr_f, v1 * 8);
        }
    }

    public String getEndState() {
        H h0 = this.a;
        int v = h0.getEndState();
        if(this.e == v) {
            return this.c;
        }
        String s = h0.b == null ? null : h0.b.lookUpConstraintName(v);
        if(s != null) {
            this.c = s;
            this.e = v;
        }
        return s;
    }

    public int getKeyFrameInfo(Object object0, int v, int[] arr_v) {
        s s0 = (s)this.a.l.get(((View)object0));
        return s0 == null ? 0 : s0.getKeyFrameInfo(v, arr_v);
    }

    public float getKeyFramePosition(Object object0, int v, float f, float f1) {
        if(!(object0 instanceof View)) {
            return 0.0f;
        }
        s s0 = (s)this.a.l.get(((View)object0));
        return s0 == null ? 0.0f : s0.e(f, f1, v);
    }

    public int getKeyFramePositions(Object object0, int[] arr_v, float[] arr_f) {
        s s0 = (s)this.a.l.get(((View)object0));
        return s0 == null ? 0 : s0.getKeyFramePositions(arr_v, arr_f);
    }

    public Object getKeyframe(int v, int v1, int v2) {
        H h0 = this.a;
        M m0 = h0.b;
        if(m0 == null) {
            return null;
        }
        h0.getContext();
        return m0.e(v, v1, v2);
    }

    public Object getKeyframe(Object object0, int v, int v1) {
        H h0 = this.a;
        if(h0.b == null) {
            return null;
        }
        int v2 = ((View)object0).getId();
        M m0 = h0.b;
        h0.getContext();
        return m0.e(v, v2, v1);
    }

    public Object getKeyframeAtLocation(Object object0, float f, float f1) {
        H h0 = this.a;
        if(h0.b == null) {
            return -1;
        }
        if(((View)object0) != null) {
            s s0 = (s)h0.l.get(((View)object0));
            if(s0 == null) {
                return null;
            }
            ViewGroup viewGroup0 = (ViewGroup)((View)object0).getParent();
            int v = viewGroup0.getWidth();
            int v1 = viewGroup0.getHeight();
            RectF rectF0 = new RectF();
            rectF0.left = s0.f.f;
            rectF0.top = s0.f.g;
            rectF0.right = s0.f.f + s0.f.h;
            rectF0.bottom = s0.f.g + s0.f.i;
            RectF rectF1 = new RectF();
            rectF1.left = s0.g.f;
            rectF1.top = s0.g.g;
            rectF1.right = s0.g.f + s0.g.h;
            rectF1.bottom = s0.g.g + s0.g.i;
            for(Object object1: s0.w) {
                d d0 = (d)object1;
                if(d0 instanceof l && ((l)d0).intersects(v, v1, rectF0, rectF1, f, f1)) {
                    return (l)d0;
                }
                if(false) {
                    break;
                }
            }
        }
        return null;
    }

    public Boolean getPositionKeyframe(Object object0, Object object1, float f, float f1, String[] arr_s, float[] arr_f) {
        if(object0 instanceof l) {
            s s0 = (s)this.a.l.get(((View)object1));
            s0.getClass();
            RectF rectF0 = new RectF();
            rectF0.left = s0.f.f;
            rectF0.top = s0.f.g;
            rectF0.right = s0.f.f + s0.f.h;
            rectF0.bottom = s0.f.g + s0.f.i;
            RectF rectF1 = new RectF();
            rectF1.left = s0.g.f;
            rectF1.top = s0.g.g;
            rectF1.right = s0.g.f + s0.g.h;
            rectF1.bottom = s0.g.g + s0.g.i;
            ((l)object0).positionAttributes(((View)object1), rectF0, rectF1, f, f1, arr_s, arr_f);
            this.a.rebuildScene();
            this.a.t = true;
            return true;
        }
        return false;
    }

    public float getProgress() {
        return this.a.getProgress();
    }

    public String getStartState() {
        H h0 = this.a;
        int v = h0.getStartState();
        if(this.d == v) {
            return this.b;
        }
        String s = h0.b == null ? null : h0.b.lookUpConstraintName(v);
        if(s != null) {
            this.b = s;
            this.d = v;
        }
        return h0.b == null ? null : h0.b.lookUpConstraintName(v);
    }

    public String getState() {
        if(this.b != null && this.c != null) {
            float f = this.getProgress();
            if(f <= 0.01f) {
                return this.b;
            }
            return f >= 0.99f ? this.c : this.b;
        }
        return this.b;
    }

    public long getTransitionTimeMs() {
        return this.a.getTransitionTimeMs();
    }

    public boolean isInTransition() {
        return this.b != null && this.c != null;
    }

    public void setAttributes(int v, String s, Object object0, Object object1) {
        HashMap hashMap0 = object1 instanceof HashMap ? ((HashMap)object1) : new HashMap();
        H h0 = this.a;
        int v1 = h0.b == null ? 0 : h0.b.lookUpConstraintId(s);
        r r0 = h0.b.b(v1);
        if(r0 == null) {
            return;
        }
        r0.clear(((View)object0).getId());
        c.d(v, r0, ((View)object0), hashMap0, 0);
        c.d(v, r0, ((View)object0), hashMap0, 1);
        c.a(v, r0, ((View)object0), hashMap0, 6, 6);
        c.a(v, r0, ((View)object0), hashMap0, 6, 7);
        c.a(v, r0, ((View)object0), hashMap0, 7, 7);
        c.a(v, r0, ((View)object0), hashMap0, 7, 6);
        c.a(v, r0, ((View)object0), hashMap0, 1, 1);
        c.a(v, r0, ((View)object0), hashMap0, 1, 2);
        c.a(v, r0, ((View)object0), hashMap0, 2, 2);
        c.a(v, r0, ((View)object0), hashMap0, 2, 1);
        c.a(v, r0, ((View)object0), hashMap0, 3, 3);
        c.a(v, r0, ((View)object0), hashMap0, 3, 4);
        c.a(v, r0, ((View)object0), hashMap0, 4, 3);
        c.a(v, r0, ((View)object0), hashMap0, 4, 4);
        c.a(v, r0, ((View)object0), hashMap0, 5, 5);
        c.c(r0, ((View)object0), hashMap0, 0);
        c.c(r0, ((View)object0), hashMap0, 1);
        String s1 = (String)hashMap0.get("layout_editor_absoluteX");
        if(s1 != null) {
            r0.setEditorAbsoluteX(((View)object0).getId(), c.b(v, s1));
        }
        String s2 = (String)hashMap0.get("layout_editor_absoluteY");
        if(s2 != null) {
            r0.setEditorAbsoluteY(((View)object0).getId(), c.b(v, s2));
        }
        h0.updateState(v1, r0);
        h0.requestLayout();
    }

    public void setKeyFrame(Object object0, int v, String s, Object object1) {
        H h0 = this.a;
        M m0 = h0.b;
        if(m0 != null) {
            m0.setKeyframe(((View)object0), v, s, object1);
            h0.r = ((float)v) / 100.0f;
            h0.p = 0.0f;
            h0.rebuildScene();
            h0.j(true);
        }
    }

    public boolean setKeyFramePosition(Object object0, int v, int v1, float f, float f1) {
        if(!(object0 instanceof View)) {
            return false;
        }
        H h0 = this.a;
        if(h0.b != null) {
            s s0 = (s)h0.l.get(object0);
            int v2 = (int)(h0.o * 100.0f);
            if(s0 != null) {
                L l0 = h0.b.c;
                if(l0 != null) {
                    for(Object object1: l0.k) {
                        for(Object object2: ((i)object1).getKeyFramesForView(((View)object0).getId())) {
                            if(((d)object2).a == v2) {
                                float f2 = s0.e(f, f1, 2);
                                float f3 = s0.e(f, f1, 5);
                                h0.b.setKeyframe(((View)object0), v2, "motion:percentX", f2);
                                h0.b.setKeyframe(((View)object0), v2, "motion:percentY", f3);
                                h0.rebuildScene();
                                h0.j(true);
                                h0.invalidate();
                                return true;
                            }
                            if(false) {
                                break;
                            }
                        }
                        if(false) {
                            break;
                        }
                    }
                }
            }
        }
        return false;
    }

    public void setKeyframe(Object object0, String s, Object object1) {
        if(object0 instanceof d) {
            ((d)object0).setValue(s, object1);
            this.a.rebuildScene();
            this.a.t = true;
        }
    }

    public void setState(String s) {
        if(s == null) {
            s = "motion_base";
        }
        if(Objects.equals(this.b, s)) {
            return;
        }
        this.b = s;
        this.c = null;
        H h0 = this.a;
        if(h0.b == null) {
            h0.b = null;
        }
        int v = h0.b == null ? 0 : h0.b.lookUpConstraintId(s);
        this.d = v;
        if(v != 0) {
            if(v == h0.getStartState()) {
                h0.setProgress(0.0f);
            }
            else {
                if(v != h0.getEndState()) {
                    h0.transitionToState(v);
                }
                h0.setProgress(1.0f);
            }
        }
        h0.requestLayout();
    }

    public void setToolPosition(float f) {
        H h0 = this.a;
        if(h0.b == null) {
            h0.b = null;
        }
        h0.setProgress(f);
        h0.j(true);
        h0.requestLayout();
        h0.invalidate();
    }

    public void setTransition(String s, String s1) {
        H h0 = this.a;
        if(h0.b == null) {
            h0.b = null;
        }
        int v = 0;
        int v1 = h0.b == null ? 0 : h0.b.lookUpConstraintId(s);
        M m0 = h0.b;
        if(m0 != null) {
            v = m0.lookUpConstraintId(s1);
        }
        h0.setTransition(v1, v);
        this.d = v1;
        this.e = v;
        this.b = s;
        this.c = s1;
    }

    public void setViewDebug(Object object0, int v) {
        if(!(object0 instanceof View)) {
            return;
        }
        H h0 = this.a;
        s s0 = (s)h0.l.get(object0);
        if(s0 != null) {
            s0.setDrawPath(v);
            h0.invalidate();
        }
    }
}

