package com.airbnb.lottie;

import android.graphics.Rect;
import androidx.collection.A0;
import androidx.collection.G;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import q2.h;
import t2.g;
import w2.d;
import w2.i;

public final class j {
    public final P a;
    public final HashSet b;
    public Map c;
    public Map d;
    public float e;
    public Map f;
    public List g;
    public A0 h;
    public G i;
    public List j;
    public Rect k;
    public float l;
    public float m;
    public float n;
    public boolean o;
    public int p;
    public int q;
    public int r;

    public j() {
        super();
        this.a = new P();
        this.b = new HashSet();
        this.p = 0;
    }

    public void addWarning(String s) {
        d.warning(s);
        this.b.add(s);
    }

    public Rect getBounds() {
        return this.k;
    }

    public A0 getCharacters() {
        return this.h;
    }

    public float getDuration() {
        return (float)(((long)(this.getDurationFrames() / this.n * 1000.0f)));
    }

    public float getDurationFrames() {
        return this.m - this.l;
    }

    public float getEndFrame() {
        return this.m;
    }

    public Map getFonts() {
        return this.f;
    }

    public float getFrameForProgress(float f) {
        return i.lerp(this.l, this.m, f);
    }

    public float getFrameRate() {
        return this.n;
    }

    public Map getImages() {
        float f = w2.j.dpScale();
        if(f != this.e) {
            for(Object object0: this.d.entrySet()) {
                this.d.put(((String)((Map.Entry)object0).getKey()), ((E)((Map.Entry)object0).getValue()).copyWithScale(this.e / f));
            }
        }
        this.e = f;
        return this.d;
    }

    public List getLayers() {
        return this.j;
    }

    public h getMarker(String s) {
        int v = this.g.size();
        for(int v1 = 0; v1 < v; ++v1) {
            h h0 = (h)this.g.get(v1);
            if(h0.matchesName(s)) {
                return h0;
            }
        }
        return null;
    }

    public List getMarkers() {
        return this.g;
    }

    public int getMaskAndMatteCount() {
        return this.p;
    }

    public P getPerformanceTracker() {
        return this.a;
    }

    public List getPrecomps(String s) {
        return (List)this.c.get(s);
    }

    public float getProgressForFrame(float f) {
        return (f - this.l) / (this.m - this.l);
    }

    public float getStartFrame() {
        return this.l;
    }

    public int getUnscaledHeight() {
        return this.r;
    }

    public int getUnscaledWidth() {
        return this.q;
    }

    public ArrayList getWarnings() {
        return new ArrayList(Arrays.asList(((String[])this.b.toArray(new String[this.b.size()]))));
    }

    public boolean hasDashPattern() {
        return this.o;
    }

    public boolean hasImages() {
        return !this.d.isEmpty();
    }

    public void incrementMatteOrMaskCount(int v) {
        this.p += v;
    }

    public void init(Rect rect0, float f, float f1, float f2, List list0, G g0, Map map0, Map map1, float f3, A0 a00, Map map2, List list1, int v, int v1) {
        this.k = rect0;
        this.l = f;
        this.m = f1;
        this.n = f2;
        this.j = list0;
        this.i = g0;
        this.c = map0;
        this.d = map1;
        this.e = f3;
        this.h = a00;
        this.f = map2;
        this.g = list1;
        this.q = v;
        this.r = v1;
    }

    public g layerModelForId(long v) {
        return (g)this.i.get(v);
    }

    public void setHasDashPattern(boolean z) {
        this.o = z;
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.a.a = z;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("LottieComposition:\n");
        for(Object object0: this.j) {
            stringBuilder0.append(((g)object0).toString("\t"));
        }
        return stringBuilder0.toString();
    }
}

