package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.input.j;
import androidx.compose.runtime.collection.e;
import androidx.compose.ui.text.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class m implements j {
    public static final int $stable = 8;
    public e a;
    public e b;

    public m() {
        this(null, 1, null);
    }

    public m(m m0) {
        super();
        int v = 0;
        this.a = new e(new l[16], 0);
        this.b = new e(new l[16], 0);
        if(m0 != null) {
            e e0 = m0.a;
            if(e0 != null) {
                int v1 = e0.getSize();
                if(v1 > 0) {
                    Object[] arr_object = e0.getContent();
                    while(true) {
                        l l0 = (l)arr_object[v];
                        this.a.add(new l(l0.getPreStart(), l0.getPreEnd(), l0.getOriginalStart(), l0.getOriginalEnd()));
                        ++v;
                        if(v >= v1) {
                            break;
                        }
                    }
                }
            }
        }
    }

    public m(m m0, int v, s s0) {
        if((v & 1) != 0) {
            m0 = null;
        }
        this(m0);
    }

    public final void a(l l0, int v, int v1, int v2) {
        int v3;
        if(this.b.isEmpty()) {
            v3 = 0;
        }
        else {
            l l1 = (l)this.b.last();
            v3 = l1.getPreEnd() - l1.getOriginalEnd();
        }
        if(l0 == null) {
            l0 = new l(v, v1 + v2, v - v3, v1 - v3);
        }
        else {
            if(l0.getPreStart() > v) {
                l0.setPreStart(v);
                l0.setOriginalStart(v);
            }
            if(v1 > l0.getPreEnd()) {
                l0.setPreEnd(v1);
                l0.setOriginalEnd(v1 - (l0.getPreEnd() - l0.getOriginalEnd()));
            }
            l0.setPreEnd(l0.getPreEnd() + v2);
        }
        this.b.add(l0);
    }

    public final void clearChanges() {
        this.a.clear();
    }

    @Override  // androidx.compose.foundation.text.input.j
    public int getChangeCount() {
        return this.a.getSize();
    }

    @Override  // androidx.compose.foundation.text.input.j
    public long getOriginalRange--jx7JFs(int v) {
        l l0 = (l)this.a.getContent()[v];
        return i0.TextRange(l0.getOriginalStart(), l0.getOriginalEnd());
    }

    @Override  // androidx.compose.foundation.text.input.j
    public long getRange--jx7JFs(int v) {
        l l0 = (l)this.a.getContent()[v];
        return i0.TextRange(l0.getPreStart(), l0.getPreEnd());
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ChangeList(changes=[");
        e e0 = this.a;
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            while(true) {
                l l0 = (l)arr_object[v1];
                stringBuilder0.append("(" + l0.getOriginalStart() + ',' + l0.getOriginalEnd() + ")->(" + l0.getPreStart() + ',' + l0.getPreEnd() + ')');
                if(v1 < this.getChangeCount() - 1) {
                    stringBuilder0.append(", ");
                }
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
        stringBuilder0.append("])");
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "StringBuilder().apply(builderAction).toString()");
        return s;
    }

    public final void trackChange(int v, int v1, int v2) {
        if(v == v1 && v2 == 0) {
            return;
        }
        int v3 = Math.min(v, v1);
        int v4 = Math.max(v, v1);
        int v5 = v2 - (v4 - v3);
        l l0 = null;
        boolean z = false;
        for(int v6 = 0; v6 < this.a.getSize(); ++v6) {
            l l1 = (l)this.a.getContent()[v6];
            int v7 = l1.getPreStart();
            if(v3 > v7 || v7 > v4) {
                int v8 = l1.getPreEnd();
                if((v3 > v8 || v8 > v4) && (v3 > l1.getPreEnd() || l1.getPreStart() > v3) && (v4 > l1.getPreEnd() || l1.getPreStart() > v4)) {
                    if(l1.getPreStart() > v4 && !z) {
                        this.a(l0, v3, v4, v5);
                        z = true;
                    }
                    if(z) {
                        l1.setPreStart(l1.getPreStart() + v5);
                        l1.setPreEnd(l1.getPreEnd() + v5);
                    }
                    this.b.add(l1);
                }
            }
            else if(l0 == null) {
                l0 = l1;
            }
            else {
                l0.setPreEnd(l1.getPreEnd());
                l0.setOriginalEnd(l1.getOriginalEnd());
            }
        }
        if(!z) {
            this.a(l0, v3, v4, v5);
        }
        e e0 = this.a;
        this.a = this.b;
        this.b = e0;
        e0.clear();
    }
}

