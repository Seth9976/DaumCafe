package androidx.collection;

import B.e;
import java.util.Arrays;
import kotlin.collections.G;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.widget.errorlayout.d;

public final class M extends m {
    public M() {
        this(0, 1, null);
    }

    public M(int v) {
        super(v, null);
    }

    public M(int v, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 16;
        }
        this(v);
    }

    public final void add(int v, float f) {
        if(v >= 0) {
            int v1 = this._size;
            if(v <= v1) {
                this.ensureCapacity(v1 + 1);
                float[] arr_f = this.content;
                int v2 = this._size;
                if(v != v2) {
                    G.copyInto(arr_f, arr_f, v + 1, v, v2);
                }
                arr_f[v] = f;
                ++this._size;
                return;
            }
        }
        StringBuilder stringBuilder0 = d.f(v, "Index ", " must be in 0..");
        stringBuilder0.append(this._size);
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public final boolean add(float f) {
        this.ensureCapacity(this._size + 1);
        int v = this._size;
        this.content[v] = f;
        this._size = v + 1;
        return true;
    }

    public final boolean addAll(int v, m m0) {
        A.checkNotNullParameter(m0, "elements");
        if(v >= 0 && v <= this._size) {
            if(m0.isEmpty()) {
                return false;
            }
            this.ensureCapacity(this._size + m0._size);
            float[] arr_f = this.content;
            int v1 = this._size;
            if(v != v1) {
                G.copyInto(arr_f, arr_f, m0._size + v, v, v1);
            }
            G.copyInto(m0.content, arr_f, v, 0, m0._size);
            this._size += m0._size;
            return true;
        }
        StringBuilder stringBuilder0 = d.f(v, "Index ", " must be in 0..");
        stringBuilder0.append(this._size);
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public final boolean addAll(int v, float[] arr_f) {
        A.checkNotNullParameter(arr_f, "elements");
        if(v >= 0) {
            int v1 = this._size;
            if(v <= v1) {
                if(arr_f.length == 0) {
                    return false;
                }
                this.ensureCapacity(v1 + arr_f.length);
                float[] arr_f1 = this.content;
                int v2 = this._size;
                if(v != v2) {
                    G.copyInto(arr_f1, arr_f1, arr_f.length + v, v, v2);
                }
                G.copyInto$default(arr_f, arr_f1, v, 0, 0, 12, null);
                this._size += arr_f.length;
                return true;
            }
        }
        StringBuilder stringBuilder0 = d.f(v, "Index ", " must be in 0..");
        stringBuilder0.append(this._size);
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public final boolean addAll(m m0) {
        A.checkNotNullParameter(m0, "elements");
        return this.addAll(this._size, m0);
    }

    public final boolean addAll(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "elements");
        return this.addAll(this._size, arr_f);
    }

    public final void clear() {
        this._size = 0;
    }

    public final void ensureCapacity(int v) {
        float[] arr_f = this.content;
        if(arr_f.length < v) {
            float[] arr_f1 = Arrays.copyOf(arr_f, Math.max(v, arr_f.length * 3 / 2));
            A.checkNotNullExpressionValue(arr_f1, "copyOf(this, newSize)");
            this.content = arr_f1;
        }
    }

    public final int getCapacity() {
        return this.content.length;
    }

    public final void minusAssign(float f) {
        this.remove(f);
    }

    public final void minusAssign(m m0) {
        A.checkNotNullParameter(m0, "elements");
        float[] arr_f = m0.content;
        int v = m0._size;
        for(int v1 = 0; v1 < v; ++v1) {
            this.remove(arr_f[v1]);
        }
    }

    public final void minusAssign(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "elements");
        for(int v = 0; v < arr_f.length; ++v) {
            this.remove(arr_f[v]);
        }
    }

    public final void plusAssign(float f) {
        this.add(f);
    }

    public final void plusAssign(m m0) {
        A.checkNotNullParameter(m0, "elements");
        this.addAll(this._size, m0);
    }

    public final void plusAssign(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "elements");
        this.addAll(this._size, arr_f);
    }

    public final boolean remove(float f) {
        int v = this.indexOf(f);
        if(v >= 0) {
            this.removeAt(v);
            return true;
        }
        return false;
    }

    public final boolean removeAll(m m0) {
        A.checkNotNullParameter(m0, "elements");
        int v = this._size;
        int v1 = m0._size - 1;
        if(v1 >= 0) {
            for(int v2 = 0; true; ++v2) {
                this.remove(m0.get(v2));
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v != this._size;
    }

    public final boolean removeAll(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "elements");
        int v = this._size;
        for(int v1 = 0; v1 < arr_f.length; ++v1) {
            this.remove(arr_f[v1]);
        }
        return v != this._size;
    }

    public final float removeAt(int v) {
        if(v >= 0) {
            int v1 = this._size;
            if(v < v1) {
                float[] arr_f = this.content;
                float f = arr_f[v];
                if(v != v1 - 1) {
                    G.copyInto(arr_f, arr_f, v, v + 1, v1);
                }
                --this._size;
                return f;
            }
        }
        StringBuilder stringBuilder0 = d.f(v, "Index ", " must be in 0..");
        stringBuilder0.append(this._size - 1);
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public final void removeRange(int v, int v1) {
        if(v >= 0) {
            int v2 = this._size;
            if(v <= v2 && v1 >= 0 && v1 <= v2) {
                if(v1 < v) {
                    throw new IllegalArgumentException("Start (" + v + ") is more than end (" + v1 + ')');
                }
                if(v1 != v) {
                    if(v1 < v2) {
                        G.copyInto(this.content, this.content, v, v1, v2);
                    }
                    this._size -= v1 - v;
                }
                return;
            }
        }
        StringBuilder stringBuilder0 = e.t(v, v1, "Start (", ") and end (", ") must be in 0..");
        stringBuilder0.append(this._size);
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public final boolean retainAll(m m0) {
        A.checkNotNullParameter(m0, "elements");
        int v = this._size;
        float[] arr_f = this.content;
        for(int v1 = v - 1; -1 < v1; --v1) {
            if(!m0.contains(arr_f[v1])) {
                this.removeAt(v1);
            }
        }
        return v != this._size;
    }

    public final boolean retainAll(float[] arr_f) {
        int v2;
        A.checkNotNullParameter(arr_f, "elements");
        int v = this._size;
        float[] arr_f1 = this.content;
        for(int v1 = v - 1; true; --v1) {
            v2 = 0;
            int v3 = -1;
            if(-1 >= v1) {
                break;
            }
            float f = arr_f1[v1];
            while(v2 < arr_f.length) {
                if(arr_f[v2] == f) {
                    v3 = v2;
                    break;
                }
                ++v2;
            }
            if(v3 < 0) {
                this.removeAt(v1);
            }
        }
        if(v != this._size) {
            v2 = 1;
        }
        return v2 != 0;
    }

    public final float set(int v, float f) {
        if(v >= 0 && v < this._size) {
            float[] arr_f = this.content;
            float f1 = arr_f[v];
            arr_f[v] = f;
            return f1;
        }
        StringBuilder stringBuilder0 = d.f(v, "set index ", " must be between 0 .. ");
        stringBuilder0.append(this._size - 1);
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public final void sort() {
        int v = this._size;
        if(v == 0) {
            return;
        }
        G.sort(this.content, 0, v);
    }

    public final void sortDescending() {
        int v = this._size;
        if(v == 0) {
            return;
        }
        b0.sortDescending(this.content, 0, v);
    }

    public final void trim(int v) {
        int v1 = Math.max(v, this._size);
        float[] arr_f = this.content;
        if(arr_f.length > v1) {
            float[] arr_f1 = Arrays.copyOf(arr_f, v1);
            A.checkNotNullExpressionValue(arr_f1, "copyOf(this, newSize)");
            this.content = arr_f1;
        }
    }

    public static void trim$default(M m0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = m0._size;
        }
        m0.trim(v);
    }
}

