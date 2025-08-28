package kotlin.collections;

import L7.h;
import L7.i;
import M7.c;
import M7.d;
import M7.e;
import U7.l;
import U7.p;
import U7.q;
import Z7.B;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Pair;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.random.g;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.t;
import kotlin.text.F;

public class b0 extends G {
    public b0() {
        super();
    }

    public static final boolean all(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_b.length; ++v) {
            if(!((Boolean)l0.invoke(((byte)arr_b[v]))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean all(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_c.length; ++v) {
            if(!((Boolean)l0.invoke(Character.valueOf(arr_c[v]))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean all(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_f.length; ++v) {
            if(!((Boolean)l0.invoke(((double)arr_f[v]))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean all(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_f.length; ++v) {
            if(!((Boolean)l0.invoke(((float)arr_f[v]))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean all(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_v.length; ++v) {
            if(!((Boolean)l0.invoke(((int)arr_v[v]))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean all(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_v.length; ++v) {
            if(!((Boolean)l0.invoke(((long)arr_v[v]))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean all(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_object.length; ++v) {
            if(!((Boolean)l0.invoke(arr_object[v])).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean all(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_v.length; ++v) {
            if(!((Boolean)l0.invoke(((short)arr_v[v]))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean all(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_z.length; ++v) {
            if(!((Boolean)l0.invoke(Boolean.valueOf(arr_z[v]))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean any(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        return arr_b.length == 0 ? 0 : 1;
    }

    public static final boolean any(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_b.length; ++v) {
            if(((Boolean)l0.invoke(((byte)arr_b[v]))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean any(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        return arr_c.length == 0 ? 0 : 1;
    }

    public static final boolean any(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_c.length; ++v) {
            if(((Boolean)l0.invoke(Character.valueOf(arr_c[v]))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean any(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return arr_f.length == 0 ? 0 : 1;
    }

    public static final boolean any(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_f.length; ++v) {
            if(((Boolean)l0.invoke(((double)arr_f[v]))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean any(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return arr_f.length == 0 ? 0 : 1;
    }

    public static final boolean any(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_f.length; ++v) {
            if(((Boolean)l0.invoke(((float)arr_f[v]))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean any(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return arr_v.length == 0 ? 0 : 1;
    }

    public static final boolean any(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_v.length; ++v) {
            if(((Boolean)l0.invoke(((int)arr_v[v]))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean any(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return arr_v.length == 0 ? 0 : 1;
    }

    public static final boolean any(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_v.length; ++v) {
            if(((Boolean)l0.invoke(((long)arr_v[v]))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean any(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "<this>");
        return arr_object.length == 0 ? 0 : 1;
    }

    public static final boolean any(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_object.length; ++v) {
            if(((Boolean)l0.invoke(arr_object[v])).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean any(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return arr_v.length == 0 ? 0 : 1;
    }

    public static final boolean any(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_v.length; ++v) {
            if(((Boolean)l0.invoke(((short)arr_v[v]))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean any(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "<this>");
        return arr_z.length == 0 ? 0 : 1;
    }

    public static final boolean any(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_z.length; ++v) {
            if(((Boolean)l0.invoke(Boolean.valueOf(arr_z[v]))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final Iterable asIterable(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        return arr_b.length == 0 ? h0.emptyList() : new I(arr_b);
    }

    public static final Iterable asIterable(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        return arr_c.length == 0 ? h0.emptyList() : new P(arr_c);
    }

    public static Iterable asIterable(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return arr_f.length == 0 ? h0.emptyList() : new N(arr_f);
    }

    public static Iterable asIterable(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return arr_f.length == 0 ? h0.emptyList() : new M(arr_f);
    }

    public static Iterable asIterable(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return arr_v.length == 0 ? h0.emptyList() : new K(arr_v);
    }

    public static Iterable asIterable(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return arr_v.length == 0 ? h0.emptyList() : new L(arr_v);
    }

    public static Iterable asIterable(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "<this>");
        return arr_object.length == 0 ? h0.emptyList() : new H(arr_object);
    }

    public static final Iterable asIterable(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return arr_v.length == 0 ? h0.emptyList() : new J(arr_v);
    }

    public static final Iterable asIterable(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "<this>");
        return arr_z.length == 0 ? h0.emptyList() : new O(arr_z);
    }

    public static final t asSequence(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        return arr_b.length == 0 ? SequencesKt__SequencesKt.emptySequence() : new S(arr_b);
    }

    public static final t asSequence(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        return arr_c.length == 0 ? SequencesKt__SequencesKt.emptySequence() : new Z(arr_c);
    }

    public static final t asSequence(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return arr_f.length == 0 ? SequencesKt__SequencesKt.emptySequence() : new X(arr_f);
    }

    public static final t asSequence(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return arr_f.length == 0 ? SequencesKt__SequencesKt.emptySequence() : new W(arr_f);
    }

    public static final t asSequence(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return arr_v.length == 0 ? SequencesKt__SequencesKt.emptySequence() : new U(arr_v);
    }

    public static final t asSequence(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return arr_v.length == 0 ? SequencesKt__SequencesKt.emptySequence() : new V(arr_v);
    }

    public static t asSequence(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "<this>");
        return arr_object.length == 0 ? SequencesKt__SequencesKt.emptySequence() : new Q(arr_object);
    }

    public static final t asSequence(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return arr_v.length == 0 ? SequencesKt__SequencesKt.emptySequence() : new T(arr_v);
    }

    public static final t asSequence(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "<this>");
        return arr_z.length == 0 ? SequencesKt__SequencesKt.emptySequence() : new Y(arr_z);
    }

    public static final Map associate(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "transform");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_b.length), 16));
        for(int v = 0; v < arr_b.length; ++v) {
            Pair pair0 = (Pair)l0.invoke(((byte)arr_b[v]));
            map0.put(pair0.getFirst(), pair0.getSecond());
        }
        return map0;
    }

    public static final Map associate(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "transform");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_c.length), 16));
        for(int v = 0; v < arr_c.length; ++v) {
            Pair pair0 = (Pair)l0.invoke(Character.valueOf(arr_c[v]));
            map0.put(pair0.getFirst(), pair0.getSecond());
        }
        return map0;
    }

    public static final Map associate(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "transform");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_f.length), 16));
        for(int v = 0; v < arr_f.length; ++v) {
            Pair pair0 = (Pair)l0.invoke(((double)arr_f[v]));
            map0.put(pair0.getFirst(), pair0.getSecond());
        }
        return map0;
    }

    public static final Map associate(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "transform");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_f.length), 16));
        for(int v = 0; v < arr_f.length; ++v) {
            Pair pair0 = (Pair)l0.invoke(((float)arr_f[v]));
            map0.put(pair0.getFirst(), pair0.getSecond());
        }
        return map0;
    }

    public static final Map associate(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "transform");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_v.length), 16));
        for(int v = 0; v < arr_v.length; ++v) {
            Pair pair0 = (Pair)l0.invoke(((int)arr_v[v]));
            map0.put(pair0.getFirst(), pair0.getSecond());
        }
        return map0;
    }

    public static final Map associate(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "transform");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_v.length), 16));
        for(int v = 0; v < arr_v.length; ++v) {
            Pair pair0 = (Pair)l0.invoke(((long)arr_v[v]));
            map0.put(pair0.getFirst(), pair0.getSecond());
        }
        return map0;
    }

    public static final Map associate(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "transform");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_object.length), 16));
        for(int v = 0; v < arr_object.length; ++v) {
            Pair pair0 = (Pair)l0.invoke(arr_object[v]);
            map0.put(pair0.getFirst(), pair0.getSecond());
        }
        return map0;
    }

    public static final Map associate(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "transform");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_v.length), 16));
        for(int v = 0; v < arr_v.length; ++v) {
            Pair pair0 = (Pair)l0.invoke(((short)arr_v[v]));
            map0.put(pair0.getFirst(), pair0.getSecond());
        }
        return map0;
    }

    public static final Map associate(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "transform");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_z.length), 16));
        for(int v = 0; v < arr_z.length; ++v) {
            Pair pair0 = (Pair)l0.invoke(Boolean.valueOf(arr_z[v]));
            map0.put(pair0.getFirst(), pair0.getSecond());
        }
        return map0;
    }

    public static final Map associateBy(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_b.length), 16));
        for(int v = 0; v < arr_b.length; ++v) {
            int v1 = arr_b[v];
            map0.put(l0.invoke(((byte)v1)), ((byte)v1));
        }
        return map0;
    }

    public static final Map associateBy(byte[] arr_b, l l0, l l1) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_b.length), 16));
        for(int v = 0; v < arr_b.length; ++v) {
            int v1 = arr_b[v];
            map0.put(l0.invoke(((byte)v1)), l1.invoke(((byte)v1)));
        }
        return map0;
    }

    public static final Map associateBy(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_c.length), 16));
        for(int v = 0; v < arr_c.length; ++v) {
            int v1 = arr_c[v];
            map0.put(l0.invoke(Character.valueOf(((char)v1))), Character.valueOf(((char)v1)));
        }
        return map0;
    }

    public static final Map associateBy(char[] arr_c, l l0, l l1) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_c.length), 16));
        for(int v = 0; v < arr_c.length; ++v) {
            int v1 = arr_c[v];
            map0.put(l0.invoke(Character.valueOf(((char)v1))), l1.invoke(Character.valueOf(((char)v1))));
        }
        return map0;
    }

    public static final Map associateBy(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_f.length), 16));
        for(int v = 0; v < arr_f.length; ++v) {
            double f = arr_f[v];
            map0.put(l0.invoke(f), f);
        }
        return map0;
    }

    public static final Map associateBy(double[] arr_f, l l0, l l1) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_f.length), 16));
        for(int v = 0; v < arr_f.length; ++v) {
            double f = arr_f[v];
            map0.put(l0.invoke(f), l1.invoke(f));
        }
        return map0;
    }

    public static final Map associateBy(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_f.length), 16));
        for(int v = 0; v < arr_f.length; ++v) {
            float f = arr_f[v];
            map0.put(l0.invoke(f), f);
        }
        return map0;
    }

    public static final Map associateBy(float[] arr_f, l l0, l l1) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_f.length), 16));
        for(int v = 0; v < arr_f.length; ++v) {
            float f = arr_f[v];
            map0.put(l0.invoke(f), l1.invoke(f));
        }
        return map0;
    }

    public static final Map associateBy(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_v.length), 16));
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            map0.put(l0.invoke(v1), v1);
        }
        return map0;
    }

    public static final Map associateBy(int[] arr_v, l l0, l l1) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_v.length), 16));
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            map0.put(l0.invoke(v1), l1.invoke(v1));
        }
        return map0;
    }

    public static final Map associateBy(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_v.length), 16));
        for(int v = 0; v < arr_v.length; ++v) {
            long v1 = arr_v[v];
            map0.put(l0.invoke(v1), v1);
        }
        return map0;
    }

    public static final Map associateBy(long[] arr_v, l l0, l l1) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_v.length), 16));
        for(int v = 0; v < arr_v.length; ++v) {
            long v1 = arr_v[v];
            map0.put(l0.invoke(v1), l1.invoke(v1));
        }
        return map0;
    }

    public static final Map associateBy(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_object.length), 16));
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            map0.put(l0.invoke(object0), object0);
        }
        return map0;
    }

    public static final Map associateBy(Object[] arr_object, l l0, l l1) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_object.length), 16));
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            map0.put(l0.invoke(object0), l1.invoke(object0));
        }
        return map0;
    }

    public static final Map associateBy(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_v.length), 16));
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            map0.put(l0.invoke(((short)v1)), ((short)v1));
        }
        return map0;
    }

    public static final Map associateBy(short[] arr_v, l l0, l l1) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_v.length), 16));
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            map0.put(l0.invoke(((short)v1)), l1.invoke(((short)v1)));
        }
        return map0;
    }

    public static final Map associateBy(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_z.length), 16));
        for(int v = 0; v < arr_z.length; ++v) {
            boolean z = arr_z[v];
            map0.put(l0.invoke(Boolean.valueOf(z)), Boolean.valueOf(z));
        }
        return map0;
    }

    public static final Map associateBy(boolean[] arr_z, l l0, l l1) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_z.length), 16));
        for(int v = 0; v < arr_z.length; ++v) {
            boolean z = arr_z[v];
            map0.put(l0.invoke(Boolean.valueOf(z)), l1.invoke(Boolean.valueOf(z)));
        }
        return map0;
    }

    public static final Map associateByTo(byte[] arr_b, Map map0, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        for(int v = 0; v < arr_b.length; ++v) {
            int v1 = arr_b[v];
            map0.put(l0.invoke(((byte)v1)), ((byte)v1));
        }
        return map0;
    }

    public static final Map associateByTo(byte[] arr_b, Map map0, l l0, l l1) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        for(int v = 0; v < arr_b.length; ++v) {
            int v1 = arr_b[v];
            map0.put(l0.invoke(((byte)v1)), l1.invoke(((byte)v1)));
        }
        return map0;
    }

    public static final Map associateByTo(char[] arr_c, Map map0, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        for(int v = 0; v < arr_c.length; ++v) {
            int v1 = arr_c[v];
            map0.put(l0.invoke(Character.valueOf(((char)v1))), Character.valueOf(((char)v1)));
        }
        return map0;
    }

    public static final Map associateByTo(char[] arr_c, Map map0, l l0, l l1) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        for(int v = 0; v < arr_c.length; ++v) {
            int v1 = arr_c[v];
            map0.put(l0.invoke(Character.valueOf(((char)v1))), l1.invoke(Character.valueOf(((char)v1))));
        }
        return map0;
    }

    public static final Map associateByTo(double[] arr_f, Map map0, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        for(int v = 0; v < arr_f.length; ++v) {
            double f = arr_f[v];
            map0.put(l0.invoke(f), f);
        }
        return map0;
    }

    public static final Map associateByTo(double[] arr_f, Map map0, l l0, l l1) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        for(int v = 0; v < arr_f.length; ++v) {
            double f = arr_f[v];
            map0.put(l0.invoke(f), l1.invoke(f));
        }
        return map0;
    }

    public static final Map associateByTo(float[] arr_f, Map map0, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        for(int v = 0; v < arr_f.length; ++v) {
            float f = arr_f[v];
            map0.put(l0.invoke(f), f);
        }
        return map0;
    }

    public static final Map associateByTo(float[] arr_f, Map map0, l l0, l l1) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        for(int v = 0; v < arr_f.length; ++v) {
            float f = arr_f[v];
            map0.put(l0.invoke(f), l1.invoke(f));
        }
        return map0;
    }

    public static final Map associateByTo(int[] arr_v, Map map0, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            map0.put(l0.invoke(v1), v1);
        }
        return map0;
    }

    public static final Map associateByTo(int[] arr_v, Map map0, l l0, l l1) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            map0.put(l0.invoke(v1), l1.invoke(v1));
        }
        return map0;
    }

    public static final Map associateByTo(long[] arr_v, Map map0, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        for(int v = 0; v < arr_v.length; ++v) {
            long v1 = arr_v[v];
            map0.put(l0.invoke(v1), v1);
        }
        return map0;
    }

    public static final Map associateByTo(long[] arr_v, Map map0, l l0, l l1) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        for(int v = 0; v < arr_v.length; ++v) {
            long v1 = arr_v[v];
            map0.put(l0.invoke(v1), l1.invoke(v1));
        }
        return map0;
    }

    public static final Map associateByTo(Object[] arr_object, Map map0, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            map0.put(l0.invoke(object0), object0);
        }
        return map0;
    }

    public static final Map associateByTo(Object[] arr_object, Map map0, l l0, l l1) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            map0.put(l0.invoke(object0), l1.invoke(object0));
        }
        return map0;
    }

    public static final Map associateByTo(short[] arr_v, Map map0, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            map0.put(l0.invoke(((short)v1)), ((short)v1));
        }
        return map0;
    }

    public static final Map associateByTo(short[] arr_v, Map map0, l l0, l l1) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            map0.put(l0.invoke(((short)v1)), l1.invoke(((short)v1)));
        }
        return map0;
    }

    public static final Map associateByTo(boolean[] arr_z, Map map0, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        for(int v = 0; v < arr_z.length; ++v) {
            boolean z = arr_z[v];
            map0.put(l0.invoke(Boolean.valueOf(z)), Boolean.valueOf(z));
        }
        return map0;
    }

    public static final Map associateByTo(boolean[] arr_z, Map map0, l l0, l l1) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        for(int v = 0; v < arr_z.length; ++v) {
            boolean z = arr_z[v];
            map0.put(l0.invoke(Boolean.valueOf(z)), l1.invoke(Boolean.valueOf(z)));
        }
        return map0;
    }

    public static final Map associateTo(byte[] arr_b, Map map0, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_b.length; ++v) {
            Pair pair0 = (Pair)l0.invoke(((byte)arr_b[v]));
            map0.put(pair0.getFirst(), pair0.getSecond());
        }
        return map0;
    }

    public static final Map associateTo(char[] arr_c, Map map0, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_c.length; ++v) {
            Pair pair0 = (Pair)l0.invoke(Character.valueOf(arr_c[v]));
            map0.put(pair0.getFirst(), pair0.getSecond());
        }
        return map0;
    }

    public static final Map associateTo(double[] arr_f, Map map0, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_f.length; ++v) {
            Pair pair0 = (Pair)l0.invoke(((double)arr_f[v]));
            map0.put(pair0.getFirst(), pair0.getSecond());
        }
        return map0;
    }

    public static final Map associateTo(float[] arr_f, Map map0, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_f.length; ++v) {
            Pair pair0 = (Pair)l0.invoke(((float)arr_f[v]));
            map0.put(pair0.getFirst(), pair0.getSecond());
        }
        return map0;
    }

    public static final Map associateTo(int[] arr_v, Map map0, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_v.length; ++v) {
            Pair pair0 = (Pair)l0.invoke(((int)arr_v[v]));
            map0.put(pair0.getFirst(), pair0.getSecond());
        }
        return map0;
    }

    public static final Map associateTo(long[] arr_v, Map map0, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_v.length; ++v) {
            Pair pair0 = (Pair)l0.invoke(((long)arr_v[v]));
            map0.put(pair0.getFirst(), pair0.getSecond());
        }
        return map0;
    }

    public static final Map associateTo(Object[] arr_object, Map map0, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_object.length; ++v) {
            Pair pair0 = (Pair)l0.invoke(arr_object[v]);
            map0.put(pair0.getFirst(), pair0.getSecond());
        }
        return map0;
    }

    public static final Map associateTo(short[] arr_v, Map map0, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_v.length; ++v) {
            Pair pair0 = (Pair)l0.invoke(((short)arr_v[v]));
            map0.put(pair0.getFirst(), pair0.getSecond());
        }
        return map0;
    }

    public static final Map associateTo(boolean[] arr_z, Map map0, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_z.length; ++v) {
            Pair pair0 = (Pair)l0.invoke(Boolean.valueOf(arr_z[v]));
            map0.put(pair0.getFirst(), pair0.getSecond());
        }
        return map0;
    }

    public static final Map associateWith(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "valueSelector");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_object.length), 16));
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            map0.put(object0, l0.invoke(object0));
        }
        return map0;
    }

    public static final Map associateWithTo(Object[] arr_object, Map map0, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "valueSelector");
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            map0.put(object0, l0.invoke(object0));
        }
        return map0;
    }

    public static final double average(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        double f = 0.0;
        int v1 = 0;
        for(int v = 0; v < arr_b.length; ++v) {
            f += (double)arr_b[v];
            ++v1;
        }
        return v1 == 0 ? NaN : f / ((double)v1);
    }

    public static final double average(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        double f = 0.0;
        int v1 = 0;
        for(int v = 0; v < arr_f.length; ++v) {
            f += arr_f[v];
            ++v1;
        }
        return v1 == 0 ? NaN : f / ((double)v1);
    }

    public static final double average(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        double f = 0.0;
        int v1 = 0;
        for(int v = 0; v < arr_f.length; ++v) {
            f += (double)arr_f[v];
            ++v1;
        }
        return v1 == 0 ? NaN : f / ((double)v1);
    }

    public static final double average(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        double f = 0.0;
        int v1 = 0;
        for(int v = 0; v < arr_v.length; ++v) {
            f += (double)arr_v[v];
            ++v1;
        }
        return v1 == 0 ? NaN : f / ((double)v1);
    }

    public static final double average(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        double f = 0.0;
        int v1 = 0;
        for(int v = 0; v < arr_v.length; ++v) {
            f += (double)arr_v[v];
            ++v1;
        }
        return v1 == 0 ? NaN : f / ((double)v1);
    }

    public static final double average(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        double f = 0.0;
        int v1 = 0;
        for(int v = 0; v < arr_v.length; ++v) {
            f += (double)arr_v[v];
            ++v1;
        }
        return v1 == 0 ? NaN : f / ((double)v1);
    }

    public static final double averageOfByte(Byte[] arr_byte) {
        A.checkNotNullParameter(arr_byte, "<this>");
        double f = 0.0;
        int v1 = 0;
        for(int v = 0; v < arr_byte.length; ++v) {
            f += (double)(((byte)arr_byte[v]));
            ++v1;
        }
        return v1 == 0 ? NaN : f / ((double)v1);
    }

    public static final double averageOfDouble(Double[] arr_double) {
        A.checkNotNullParameter(arr_double, "<this>");
        double f = 0.0;
        int v1 = 0;
        for(int v = 0; v < arr_double.length; ++v) {
            f += (double)arr_double[v];
            ++v1;
        }
        return v1 == 0 ? NaN : f / ((double)v1);
    }

    public static final double averageOfFloat(Float[] arr_float) {
        A.checkNotNullParameter(arr_float, "<this>");
        double f = 0.0;
        int v1 = 0;
        for(int v = 0; v < arr_float.length; ++v) {
            f += (double)(((float)arr_float[v]));
            ++v1;
        }
        return v1 == 0 ? NaN : f / ((double)v1);
    }

    public static final double averageOfInt(Integer[] arr_integer) {
        A.checkNotNullParameter(arr_integer, "<this>");
        double f = 0.0;
        int v1 = 0;
        for(int v = 0; v < arr_integer.length; ++v) {
            f += (double)(((int)arr_integer[v]));
            ++v1;
        }
        return v1 == 0 ? NaN : f / ((double)v1);
    }

    public static final double averageOfLong(Long[] arr_long) {
        A.checkNotNullParameter(arr_long, "<this>");
        double f = 0.0;
        int v1 = 0;
        for(int v = 0; v < arr_long.length; ++v) {
            f += (double)(((long)arr_long[v]));
            ++v1;
        }
        return v1 == 0 ? NaN : f / ((double)v1);
    }

    public static final double averageOfShort(Short[] arr_short) {
        A.checkNotNullParameter(arr_short, "<this>");
        double f = 0.0;
        int v1 = 0;
        for(int v = 0; v < arr_short.length; ++v) {
            f += (double)(((short)arr_short[v]));
            ++v1;
        }
        return v1 == 0 ? NaN : f / ((double)v1);
    }

    public static boolean contains(byte[] arr_b, byte b) {
        A.checkNotNullParameter(arr_b, "<this>");
        return b0.indexOf(arr_b, b) >= 0;
    }

    public static boolean contains(char[] arr_c, char c) {
        A.checkNotNullParameter(arr_c, "<this>");
        return b0.indexOf(arr_c, c) >= 0;
    }

    @f
    public static final boolean contains(double[] arr_f, double f) {
        A.checkNotNullParameter(arr_f, "<this>");
        for(int v = 0; v < arr_f.length; ++v) {
            if(arr_f[v] == f) {
                return true;
            }
        }
        return false;
    }

    @f
    public static final boolean contains(float[] arr_f, float f) {
        A.checkNotNullParameter(arr_f, "<this>");
        for(int v = 0; v < arr_f.length; ++v) {
            if(arr_f[v] == f) {
                return true;
            }
        }
        return false;
    }

    public static boolean contains(int[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return b0.indexOf(arr_v, v) >= 0;
    }

    public static boolean contains(long[] arr_v, long v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return b0.indexOf(arr_v, v) >= 0;
    }

    public static boolean contains(Object[] arr_object, Object object0) {
        A.checkNotNullParameter(arr_object, "<this>");
        return b0.indexOf(arr_object, object0) >= 0;
    }

    public static boolean contains(short[] arr_v, short v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return b0.indexOf(arr_v, v) >= 0;
    }

    public static final boolean contains(boolean[] arr_z, boolean z) {
        A.checkNotNullParameter(arr_z, "<this>");
        return b0.indexOf(arr_z, z) >= 0;
    }

    public static final int count(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v1 = 0;
        for(int v = 0; v < arr_b.length; ++v) {
            if(((Boolean)l0.invoke(((byte)arr_b[v]))).booleanValue()) {
                ++v1;
            }
        }
        return v1;
    }

    public static final int count(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v1 = 0;
        for(int v = 0; v < arr_c.length; ++v) {
            if(((Boolean)l0.invoke(Character.valueOf(arr_c[v]))).booleanValue()) {
                ++v1;
            }
        }
        return v1;
    }

    public static final int count(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v1 = 0;
        for(int v = 0; v < arr_f.length; ++v) {
            if(((Boolean)l0.invoke(((double)arr_f[v]))).booleanValue()) {
                ++v1;
            }
        }
        return v1;
    }

    public static final int count(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v1 = 0;
        for(int v = 0; v < arr_f.length; ++v) {
            if(((Boolean)l0.invoke(((float)arr_f[v]))).booleanValue()) {
                ++v1;
            }
        }
        return v1;
    }

    public static final int count(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v1 = 0;
        for(int v = 0; v < arr_v.length; ++v) {
            if(((Boolean)l0.invoke(((int)arr_v[v]))).booleanValue()) {
                ++v1;
            }
        }
        return v1;
    }

    public static final int count(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v1 = 0;
        for(int v = 0; v < arr_v.length; ++v) {
            if(((Boolean)l0.invoke(((long)arr_v[v]))).booleanValue()) {
                ++v1;
            }
        }
        return v1;
    }

    public static final int count(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v1 = 0;
        for(int v = 0; v < arr_object.length; ++v) {
            if(((Boolean)l0.invoke(arr_object[v])).booleanValue()) {
                ++v1;
            }
        }
        return v1;
    }

    public static final int count(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v1 = 0;
        for(int v = 0; v < arr_v.length; ++v) {
            if(((Boolean)l0.invoke(((short)arr_v[v]))).booleanValue()) {
                ++v1;
            }
        }
        return v1;
    }

    public static final int count(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v1 = 0;
        for(int v = 0; v < arr_z.length; ++v) {
            if(((Boolean)l0.invoke(Boolean.valueOf(arr_z[v]))).booleanValue()) {
                ++v1;
            }
        }
        return v1;
    }

    public static final List distinct(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        return s0.toList(b0.toMutableSet(arr_b));
    }

    public static final List distinct(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        return s0.toList(b0.toMutableSet(arr_c));
    }

    public static final List distinct(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return s0.toList(b0.toMutableSet(arr_f));
    }

    public static final List distinct(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return s0.toList(b0.toMutableSet(arr_f));
    }

    public static final List distinct(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return s0.toList(b0.toMutableSet(arr_v));
    }

    public static final List distinct(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return s0.toList(b0.toMutableSet(arr_v));
    }

    public static final List distinct(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "<this>");
        return s0.toList(b0.toMutableSet(arr_object));
    }

    public static final List distinct(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return s0.toList(b0.toMutableSet(arr_v));
    }

    public static final List distinct(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "<this>");
        return s0.toList(b0.toMutableSet(arr_z));
    }

    public static final List distinctBy(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "selector");
        HashSet hashSet0 = new HashSet();
        List list0 = new ArrayList();
        for(int v = 0; v < arr_b.length; ++v) {
            int v1 = arr_b[v];
            if(hashSet0.add(l0.invoke(((byte)v1)))) {
                ((ArrayList)list0).add(((byte)v1));
            }
        }
        return list0;
    }

    public static final List distinctBy(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "selector");
        HashSet hashSet0 = new HashSet();
        List list0 = new ArrayList();
        for(int v = 0; v < arr_c.length; ++v) {
            int v1 = arr_c[v];
            if(hashSet0.add(l0.invoke(Character.valueOf(((char)v1))))) {
                ((ArrayList)list0).add(Character.valueOf(((char)v1)));
            }
        }
        return list0;
    }

    public static final List distinctBy(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "selector");
        HashSet hashSet0 = new HashSet();
        List list0 = new ArrayList();
        for(int v = 0; v < arr_f.length; ++v) {
            double f = arr_f[v];
            if(hashSet0.add(l0.invoke(f))) {
                ((ArrayList)list0).add(f);
            }
        }
        return list0;
    }

    public static final List distinctBy(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "selector");
        HashSet hashSet0 = new HashSet();
        List list0 = new ArrayList();
        for(int v = 0; v < arr_f.length; ++v) {
            float f = arr_f[v];
            if(hashSet0.add(l0.invoke(f))) {
                ((ArrayList)list0).add(f);
            }
        }
        return list0;
    }

    public static final List distinctBy(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        HashSet hashSet0 = new HashSet();
        List list0 = new ArrayList();
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            if(hashSet0.add(l0.invoke(v1))) {
                ((ArrayList)list0).add(v1);
            }
        }
        return list0;
    }

    public static final List distinctBy(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        HashSet hashSet0 = new HashSet();
        List list0 = new ArrayList();
        for(int v = 0; v < arr_v.length; ++v) {
            long v1 = arr_v[v];
            if(hashSet0.add(l0.invoke(v1))) {
                ((ArrayList)list0).add(v1);
            }
        }
        return list0;
    }

    public static final List distinctBy(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "selector");
        HashSet hashSet0 = new HashSet();
        List list0 = new ArrayList();
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            if(hashSet0.add(l0.invoke(object0))) {
                ((ArrayList)list0).add(object0);
            }
        }
        return list0;
    }

    public static final List distinctBy(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        HashSet hashSet0 = new HashSet();
        List list0 = new ArrayList();
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            if(hashSet0.add(l0.invoke(((short)v1)))) {
                ((ArrayList)list0).add(((short)v1));
            }
        }
        return list0;
    }

    public static final List distinctBy(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "selector");
        HashSet hashSet0 = new HashSet();
        List list0 = new ArrayList();
        for(int v = 0; v < arr_z.length; ++v) {
            boolean z = arr_z[v];
            if(hashSet0.add(l0.invoke(Boolean.valueOf(z)))) {
                ((ArrayList)list0).add(Boolean.valueOf(z));
            }
        }
        return list0;
    }

    public static final List drop(byte[] arr_b, int v) {
        A.checkNotNullParameter(arr_b, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        return b0.takeLast(arr_b, B.coerceAtLeast(arr_b.length - v, 0));
    }

    public static final List drop(char[] arr_c, int v) {
        A.checkNotNullParameter(arr_c, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        return b0.takeLast(arr_c, B.coerceAtLeast(arr_c.length - v, 0));
    }

    public static final List drop(double[] arr_f, int v) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        return b0.takeLast(arr_f, B.coerceAtLeast(arr_f.length - v, 0));
    }

    public static final List drop(float[] arr_f, int v) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        return b0.takeLast(arr_f, B.coerceAtLeast(arr_f.length - v, 0));
    }

    public static final List drop(int[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        return b0.takeLast(arr_v, B.coerceAtLeast(arr_v.length - v, 0));
    }

    public static final List drop(long[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        return b0.takeLast(arr_v, B.coerceAtLeast(arr_v.length - v, 0));
    }

    public static List drop(Object[] arr_object, int v) {
        A.checkNotNullParameter(arr_object, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        return b0.takeLast(arr_object, B.coerceAtLeast(arr_object.length - v, 0));
    }

    public static final List drop(short[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        return b0.takeLast(arr_v, B.coerceAtLeast(arr_v.length - v, 0));
    }

    public static final List drop(boolean[] arr_z, int v) {
        A.checkNotNullParameter(arr_z, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        return b0.takeLast(arr_z, B.coerceAtLeast(arr_z.length - v, 0));
    }

    public static final List dropLast(byte[] arr_b, int v) {
        A.checkNotNullParameter(arr_b, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        return b0.take(arr_b, B.coerceAtLeast(arr_b.length - v, 0));
    }

    public static final List dropLast(char[] arr_c, int v) {
        A.checkNotNullParameter(arr_c, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        return b0.take(arr_c, B.coerceAtLeast(arr_c.length - v, 0));
    }

    public static final List dropLast(double[] arr_f, int v) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        return b0.take(arr_f, B.coerceAtLeast(arr_f.length - v, 0));
    }

    public static final List dropLast(float[] arr_f, int v) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        return b0.take(arr_f, B.coerceAtLeast(arr_f.length - v, 0));
    }

    public static final List dropLast(int[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        return b0.take(arr_v, B.coerceAtLeast(arr_v.length - v, 0));
    }

    public static final List dropLast(long[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        return b0.take(arr_v, B.coerceAtLeast(arr_v.length - v, 0));
    }

    public static final List dropLast(Object[] arr_object, int v) {
        A.checkNotNullParameter(arr_object, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        return b0.take(arr_object, B.coerceAtLeast(arr_object.length - v, 0));
    }

    public static final List dropLast(short[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        return b0.take(arr_v, B.coerceAtLeast(arr_v.length - v, 0));
    }

    public static final List dropLast(boolean[] arr_z, int v) {
        A.checkNotNullParameter(arr_z, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        return b0.take(arr_z, B.coerceAtLeast(arr_z.length - v, 0));
    }

    public static final List dropLastWhile(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = b0.getLastIndex(arr_b); -1 < v; --v) {
            if(!((Boolean)l0.invoke(((byte)arr_b[v]))).booleanValue()) {
                return b0.take(arr_b, v + 1);
            }
        }
        return h0.emptyList();
    }

    public static final List dropLastWhile(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = b0.getLastIndex(arr_c); -1 < v; --v) {
            if(!((Boolean)l0.invoke(Character.valueOf(arr_c[v]))).booleanValue()) {
                return b0.take(arr_c, v + 1);
            }
        }
        return h0.emptyList();
    }

    public static final List dropLastWhile(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = b0.getLastIndex(arr_f); -1 < v; --v) {
            if(!((Boolean)l0.invoke(((double)arr_f[v]))).booleanValue()) {
                return b0.take(arr_f, v + 1);
            }
        }
        return h0.emptyList();
    }

    public static final List dropLastWhile(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = b0.getLastIndex(arr_f); -1 < v; --v) {
            if(!((Boolean)l0.invoke(((float)arr_f[v]))).booleanValue()) {
                return b0.take(arr_f, v + 1);
            }
        }
        return h0.emptyList();
    }

    public static final List dropLastWhile(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = b0.getLastIndex(arr_v); -1 < v; --v) {
            if(!((Boolean)l0.invoke(((int)arr_v[v]))).booleanValue()) {
                return b0.take(arr_v, v + 1);
            }
        }
        return h0.emptyList();
    }

    public static final List dropLastWhile(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = b0.getLastIndex(arr_v); -1 < v; --v) {
            if(!((Boolean)l0.invoke(((long)arr_v[v]))).booleanValue()) {
                return b0.take(arr_v, v + 1);
            }
        }
        return h0.emptyList();
    }

    public static final List dropLastWhile(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = b0.getLastIndex(arr_object); -1 < v; --v) {
            if(!((Boolean)l0.invoke(arr_object[v])).booleanValue()) {
                return b0.take(arr_object, v + 1);
            }
        }
        return h0.emptyList();
    }

    public static final List dropLastWhile(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = b0.getLastIndex(arr_v); -1 < v; --v) {
            if(!((Boolean)l0.invoke(((short)arr_v[v]))).booleanValue()) {
                return b0.take(arr_v, v + 1);
            }
        }
        return h0.emptyList();
    }

    public static final List dropLastWhile(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = b0.getLastIndex(arr_z); -1 < v; --v) {
            if(!((Boolean)l0.invoke(Boolean.valueOf(arr_z[v]))).booleanValue()) {
                return b0.take(arr_z, v + 1);
            }
        }
        return h0.emptyList();
    }

    public static final List dropWhile(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        boolean z = false;
        for(int v = 0; v < arr_b.length; ++v) {
            int v1 = arr_b[v];
            if(z) {
                ((ArrayList)list0).add(((byte)v1));
            }
            else if(!((Boolean)l0.invoke(((byte)v1))).booleanValue()) {
                ((ArrayList)list0).add(((byte)v1));
                z = true;
            }
        }
        return list0;
    }

    public static final List dropWhile(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        boolean z = false;
        for(int v = 0; v < arr_c.length; ++v) {
            int v1 = arr_c[v];
            if(z) {
                ((ArrayList)list0).add(Character.valueOf(((char)v1)));
            }
            else if(!((Boolean)l0.invoke(Character.valueOf(((char)v1)))).booleanValue()) {
                ((ArrayList)list0).add(Character.valueOf(((char)v1)));
                z = true;
            }
        }
        return list0;
    }

    public static final List dropWhile(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        boolean z = false;
        for(int v = 0; v < arr_f.length; ++v) {
            double f = arr_f[v];
            if(z) {
                ((ArrayList)list0).add(f);
            }
            else if(!((Boolean)l0.invoke(f)).booleanValue()) {
                ((ArrayList)list0).add(f);
                z = true;
            }
        }
        return list0;
    }

    public static final List dropWhile(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        boolean z = false;
        for(int v = 0; v < arr_f.length; ++v) {
            float f = arr_f[v];
            if(z) {
                ((ArrayList)list0).add(f);
            }
            else if(!((Boolean)l0.invoke(f)).booleanValue()) {
                ((ArrayList)list0).add(f);
                z = true;
            }
        }
        return list0;
    }

    public static final List dropWhile(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        boolean z = false;
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            if(z) {
                ((ArrayList)list0).add(v1);
            }
            else if(!((Boolean)l0.invoke(v1)).booleanValue()) {
                ((ArrayList)list0).add(v1);
                z = true;
            }
        }
        return list0;
    }

    public static final List dropWhile(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        boolean z = false;
        for(int v = 0; v < arr_v.length; ++v) {
            long v1 = arr_v[v];
            if(z) {
                ((ArrayList)list0).add(v1);
            }
            else if(!((Boolean)l0.invoke(v1)).booleanValue()) {
                ((ArrayList)list0).add(v1);
                z = true;
            }
        }
        return list0;
    }

    public static final List dropWhile(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        boolean z = false;
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            if(z) {
                ((ArrayList)list0).add(object0);
            }
            else if(!((Boolean)l0.invoke(object0)).booleanValue()) {
                ((ArrayList)list0).add(object0);
                z = true;
            }
        }
        return list0;
    }

    public static final List dropWhile(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        boolean z = false;
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            if(z) {
                ((ArrayList)list0).add(((short)v1));
            }
            else if(!((Boolean)l0.invoke(((short)v1))).booleanValue()) {
                ((ArrayList)list0).add(((short)v1));
                z = true;
            }
        }
        return list0;
    }

    public static final List dropWhile(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        boolean z = false;
        for(int v = 0; v < arr_z.length; ++v) {
            boolean z1 = arr_z[v];
            if(z) {
                ((ArrayList)list0).add(Boolean.valueOf(z1));
            }
            else if(!((Boolean)l0.invoke(Boolean.valueOf(z1))).booleanValue()) {
                ((ArrayList)list0).add(Boolean.valueOf(z1));
                z = true;
            }
        }
        return list0;
    }

    public static final List filter(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_b.length; ++v) {
            int v1 = arr_b[v];
            if(((Boolean)l0.invoke(((byte)v1))).booleanValue()) {
                list0.add(((byte)v1));
            }
        }
        return list0;
    }

    public static final List filter(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_c.length; ++v) {
            int v1 = arr_c[v];
            if(((Boolean)l0.invoke(Character.valueOf(((char)v1)))).booleanValue()) {
                list0.add(Character.valueOf(((char)v1)));
            }
        }
        return list0;
    }

    public static final List filter(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_f.length; ++v) {
            double f = arr_f[v];
            if(((Boolean)l0.invoke(f)).booleanValue()) {
                list0.add(f);
            }
        }
        return list0;
    }

    public static final List filter(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_f.length; ++v) {
            float f = arr_f[v];
            if(((Boolean)l0.invoke(f)).booleanValue()) {
                list0.add(f);
            }
        }
        return list0;
    }

    public static final List filter(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            if(((Boolean)l0.invoke(v1)).booleanValue()) {
                list0.add(v1);
            }
        }
        return list0;
    }

    public static final List filter(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_v.length; ++v) {
            long v1 = arr_v[v];
            if(((Boolean)l0.invoke(v1)).booleanValue()) {
                list0.add(v1);
            }
        }
        return list0;
    }

    public static final List filter(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                list0.add(object0);
            }
        }
        return list0;
    }

    public static final List filter(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            if(((Boolean)l0.invoke(((short)v1))).booleanValue()) {
                list0.add(((short)v1));
            }
        }
        return list0;
    }

    public static final List filter(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_z.length; ++v) {
            boolean z = arr_z[v];
            if(((Boolean)l0.invoke(Boolean.valueOf(z))).booleanValue()) {
                list0.add(Boolean.valueOf(z));
            }
        }
        return list0;
    }

    public static final List filterIndexed(byte[] arr_b, p p0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(p0, "predicate");
        List list0 = new ArrayList();
        int v = 0;
        for(int v1 = 0; v < arr_b.length; ++v1) {
            int v2 = arr_b[v];
            if(((Boolean)p0.invoke(v1, ((byte)v2))).booleanValue()) {
                list0.add(((byte)v2));
            }
            ++v;
        }
        return list0;
    }

    public static final List filterIndexed(char[] arr_c, p p0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(p0, "predicate");
        List list0 = new ArrayList();
        int v = 0;
        for(int v1 = 0; v < arr_c.length; ++v1) {
            int v2 = arr_c[v];
            if(((Boolean)p0.invoke(v1, Character.valueOf(((char)v2)))).booleanValue()) {
                list0.add(Character.valueOf(((char)v2)));
            }
            ++v;
        }
        return list0;
    }

    public static final List filterIndexed(double[] arr_f, p p0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(p0, "predicate");
        List list0 = new ArrayList();
        int v = 0;
        for(int v1 = 0; v < arr_f.length; ++v1) {
            double f = arr_f[v];
            if(((Boolean)p0.invoke(v1, f)).booleanValue()) {
                list0.add(f);
            }
            ++v;
        }
        return list0;
    }

    public static final List filterIndexed(float[] arr_f, p p0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(p0, "predicate");
        List list0 = new ArrayList();
        int v = 0;
        for(int v1 = 0; v < arr_f.length; ++v1) {
            float f = arr_f[v];
            if(((Boolean)p0.invoke(v1, f)).booleanValue()) {
                list0.add(f);
            }
            ++v;
        }
        return list0;
    }

    public static final List filterIndexed(int[] arr_v, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(p0, "predicate");
        List list0 = new ArrayList();
        int v = 0;
        for(int v1 = 0; v < arr_v.length; ++v1) {
            int v2 = arr_v[v];
            if(((Boolean)p0.invoke(v1, v2)).booleanValue()) {
                list0.add(v2);
            }
            ++v;
        }
        return list0;
    }

    public static final List filterIndexed(long[] arr_v, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(p0, "predicate");
        List list0 = new ArrayList();
        int v = 0;
        for(int v1 = 0; v < arr_v.length; ++v1) {
            long v2 = arr_v[v];
            if(((Boolean)p0.invoke(v1, v2)).booleanValue()) {
                list0.add(v2);
            }
            ++v;
        }
        return list0;
    }

    public static final List filterIndexed(Object[] arr_object, p p0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(p0, "predicate");
        List list0 = new ArrayList();
        int v = 0;
        for(int v1 = 0; v < arr_object.length; ++v1) {
            Object object0 = arr_object[v];
            if(((Boolean)p0.invoke(v1, object0)).booleanValue()) {
                list0.add(object0);
            }
            ++v;
        }
        return list0;
    }

    public static final List filterIndexed(short[] arr_v, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(p0, "predicate");
        List list0 = new ArrayList();
        int v = 0;
        for(int v1 = 0; v < arr_v.length; ++v1) {
            int v2 = arr_v[v];
            if(((Boolean)p0.invoke(v1, ((short)v2))).booleanValue()) {
                list0.add(((short)v2));
            }
            ++v;
        }
        return list0;
    }

    public static final List filterIndexed(boolean[] arr_z, p p0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(p0, "predicate");
        List list0 = new ArrayList();
        int v = 0;
        for(int v1 = 0; v < arr_z.length; ++v1) {
            boolean z = arr_z[v];
            if(((Boolean)p0.invoke(v1, Boolean.valueOf(z))).booleanValue()) {
                list0.add(Boolean.valueOf(z));
            }
            ++v;
        }
        return list0;
    }

    public static final Collection filterIndexedTo(byte[] arr_b, Collection collection0, p p0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(p0, "predicate");
        int v = 0;
        for(int v1 = 0; v < arr_b.length; ++v1) {
            int v2 = arr_b[v];
            if(((Boolean)p0.invoke(v1, ((byte)v2))).booleanValue()) {
                collection0.add(((byte)v2));
            }
            ++v;
        }
        return collection0;
    }

    public static final Collection filterIndexedTo(char[] arr_c, Collection collection0, p p0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(p0, "predicate");
        int v = 0;
        for(int v1 = 0; v < arr_c.length; ++v1) {
            int v2 = arr_c[v];
            if(((Boolean)p0.invoke(v1, Character.valueOf(((char)v2)))).booleanValue()) {
                collection0.add(Character.valueOf(((char)v2)));
            }
            ++v;
        }
        return collection0;
    }

    public static final Collection filterIndexedTo(double[] arr_f, Collection collection0, p p0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(p0, "predicate");
        int v = 0;
        for(int v1 = 0; v < arr_f.length; ++v1) {
            double f = arr_f[v];
            if(((Boolean)p0.invoke(v1, f)).booleanValue()) {
                collection0.add(f);
            }
            ++v;
        }
        return collection0;
    }

    public static final Collection filterIndexedTo(float[] arr_f, Collection collection0, p p0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(p0, "predicate");
        int v = 0;
        for(int v1 = 0; v < arr_f.length; ++v1) {
            float f = arr_f[v];
            if(((Boolean)p0.invoke(v1, f)).booleanValue()) {
                collection0.add(f);
            }
            ++v;
        }
        return collection0;
    }

    public static final Collection filterIndexedTo(int[] arr_v, Collection collection0, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(p0, "predicate");
        int v = 0;
        for(int v1 = 0; v < arr_v.length; ++v1) {
            int v2 = arr_v[v];
            if(((Boolean)p0.invoke(v1, v2)).booleanValue()) {
                collection0.add(v2);
            }
            ++v;
        }
        return collection0;
    }

    public static final Collection filterIndexedTo(long[] arr_v, Collection collection0, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(p0, "predicate");
        int v = 0;
        for(int v1 = 0; v < arr_v.length; ++v1) {
            long v2 = arr_v[v];
            if(((Boolean)p0.invoke(v1, v2)).booleanValue()) {
                collection0.add(v2);
            }
            ++v;
        }
        return collection0;
    }

    public static final Collection filterIndexedTo(Object[] arr_object, Collection collection0, p p0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(p0, "predicate");
        int v = 0;
        for(int v1 = 0; v < arr_object.length; ++v1) {
            Object object0 = arr_object[v];
            if(((Boolean)p0.invoke(v1, object0)).booleanValue()) {
                collection0.add(object0);
            }
            ++v;
        }
        return collection0;
    }

    public static final Collection filterIndexedTo(short[] arr_v, Collection collection0, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(p0, "predicate");
        int v = 0;
        for(int v1 = 0; v < arr_v.length; ++v1) {
            int v2 = arr_v[v];
            if(((Boolean)p0.invoke(v1, ((short)v2))).booleanValue()) {
                collection0.add(((short)v2));
            }
            ++v;
        }
        return collection0;
    }

    public static final Collection filterIndexedTo(boolean[] arr_z, Collection collection0, p p0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(p0, "predicate");
        int v = 0;
        for(int v1 = 0; v < arr_z.length; ++v1) {
            boolean z = arr_z[v];
            if(((Boolean)p0.invoke(v1, Boolean.valueOf(z))).booleanValue()) {
                collection0.add(Boolean.valueOf(z));
            }
            ++v;
        }
        return collection0;
    }

    public static final List filterIsInstance(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "<this>");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            A.reifiedOperationMarker(3, "R");
            if(object0 != null) {
                list0.add(object0);
            }
        }
        return list0;
    }

    public static final Collection filterIsInstanceTo(Object[] arr_object, Collection collection0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            A.reifiedOperationMarker(3, "R");
            if(object0 != null) {
                collection0.add(object0);
            }
        }
        return collection0;
    }

    public static final List filterNot(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_b.length; ++v) {
            int v1 = arr_b[v];
            if(!((Boolean)l0.invoke(((byte)v1))).booleanValue()) {
                list0.add(((byte)v1));
            }
        }
        return list0;
    }

    public static final List filterNot(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_c.length; ++v) {
            int v1 = arr_c[v];
            if(!((Boolean)l0.invoke(Character.valueOf(((char)v1)))).booleanValue()) {
                list0.add(Character.valueOf(((char)v1)));
            }
        }
        return list0;
    }

    public static final List filterNot(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_f.length; ++v) {
            double f = arr_f[v];
            if(!((Boolean)l0.invoke(f)).booleanValue()) {
                list0.add(f);
            }
        }
        return list0;
    }

    public static final List filterNot(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_f.length; ++v) {
            float f = arr_f[v];
            if(!((Boolean)l0.invoke(f)).booleanValue()) {
                list0.add(f);
            }
        }
        return list0;
    }

    public static final List filterNot(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            if(!((Boolean)l0.invoke(v1)).booleanValue()) {
                list0.add(v1);
            }
        }
        return list0;
    }

    public static final List filterNot(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_v.length; ++v) {
            long v1 = arr_v[v];
            if(!((Boolean)l0.invoke(v1)).booleanValue()) {
                list0.add(v1);
            }
        }
        return list0;
    }

    public static final List filterNot(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            if(!((Boolean)l0.invoke(object0)).booleanValue()) {
                list0.add(object0);
            }
        }
        return list0;
    }

    public static final List filterNot(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            if(!((Boolean)l0.invoke(((short)v1))).booleanValue()) {
                list0.add(((short)v1));
            }
        }
        return list0;
    }

    public static final List filterNot(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_z.length; ++v) {
            boolean z = arr_z[v];
            if(!((Boolean)l0.invoke(Boolean.valueOf(z))).booleanValue()) {
                list0.add(Boolean.valueOf(z));
            }
        }
        return list0;
    }

    public static List filterNotNull(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "<this>");
        return (List)b0.filterNotNullTo(arr_object, new ArrayList());
    }

    public static final Collection filterNotNullTo(Object[] arr_object, Collection collection0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            if(object0 != null) {
                collection0.add(object0);
            }
        }
        return collection0;
    }

    public static final Collection filterNotTo(byte[] arr_b, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_b.length; ++v) {
            int v1 = arr_b[v];
            if(!((Boolean)l0.invoke(((byte)v1))).booleanValue()) {
                collection0.add(((byte)v1));
            }
        }
        return collection0;
    }

    public static final Collection filterNotTo(char[] arr_c, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_c.length; ++v) {
            int v1 = arr_c[v];
            if(!((Boolean)l0.invoke(Character.valueOf(((char)v1)))).booleanValue()) {
                collection0.add(Character.valueOf(((char)v1)));
            }
        }
        return collection0;
    }

    public static final Collection filterNotTo(double[] arr_f, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_f.length; ++v) {
            double f = arr_f[v];
            if(!((Boolean)l0.invoke(f)).booleanValue()) {
                collection0.add(f);
            }
        }
        return collection0;
    }

    public static final Collection filterNotTo(float[] arr_f, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_f.length; ++v) {
            float f = arr_f[v];
            if(!((Boolean)l0.invoke(f)).booleanValue()) {
                collection0.add(f);
            }
        }
        return collection0;
    }

    public static final Collection filterNotTo(int[] arr_v, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            if(!((Boolean)l0.invoke(v1)).booleanValue()) {
                collection0.add(v1);
            }
        }
        return collection0;
    }

    public static final Collection filterNotTo(long[] arr_v, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_v.length; ++v) {
            long v1 = arr_v[v];
            if(!((Boolean)l0.invoke(v1)).booleanValue()) {
                collection0.add(v1);
            }
        }
        return collection0;
    }

    public static final Collection filterNotTo(Object[] arr_object, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            if(!((Boolean)l0.invoke(object0)).booleanValue()) {
                collection0.add(object0);
            }
        }
        return collection0;
    }

    public static final Collection filterNotTo(short[] arr_v, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            if(!((Boolean)l0.invoke(((short)v1))).booleanValue()) {
                collection0.add(((short)v1));
            }
        }
        return collection0;
    }

    public static final Collection filterNotTo(boolean[] arr_z, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_z.length; ++v) {
            boolean z = arr_z[v];
            if(!((Boolean)l0.invoke(Boolean.valueOf(z))).booleanValue()) {
                collection0.add(Boolean.valueOf(z));
            }
        }
        return collection0;
    }

    public static final Collection filterTo(byte[] arr_b, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_b.length; ++v) {
            int v1 = arr_b[v];
            if(((Boolean)l0.invoke(((byte)v1))).booleanValue()) {
                collection0.add(((byte)v1));
            }
        }
        return collection0;
    }

    public static final Collection filterTo(char[] arr_c, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_c.length; ++v) {
            int v1 = arr_c[v];
            if(((Boolean)l0.invoke(Character.valueOf(((char)v1)))).booleanValue()) {
                collection0.add(Character.valueOf(((char)v1)));
            }
        }
        return collection0;
    }

    public static final Collection filterTo(double[] arr_f, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_f.length; ++v) {
            double f = arr_f[v];
            if(((Boolean)l0.invoke(f)).booleanValue()) {
                collection0.add(f);
            }
        }
        return collection0;
    }

    public static final Collection filterTo(float[] arr_f, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_f.length; ++v) {
            float f = arr_f[v];
            if(((Boolean)l0.invoke(f)).booleanValue()) {
                collection0.add(f);
            }
        }
        return collection0;
    }

    public static final Collection filterTo(int[] arr_v, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            if(((Boolean)l0.invoke(v1)).booleanValue()) {
                collection0.add(v1);
            }
        }
        return collection0;
    }

    public static final Collection filterTo(long[] arr_v, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_v.length; ++v) {
            long v1 = arr_v[v];
            if(((Boolean)l0.invoke(v1)).booleanValue()) {
                collection0.add(v1);
            }
        }
        return collection0;
    }

    public static final Collection filterTo(Object[] arr_object, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                collection0.add(object0);
            }
        }
        return collection0;
    }

    public static final Collection filterTo(short[] arr_v, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            if(((Boolean)l0.invoke(((short)v1))).booleanValue()) {
                collection0.add(((short)v1));
            }
        }
        return collection0;
    }

    public static final Collection filterTo(boolean[] arr_z, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_z.length; ++v) {
            boolean z = arr_z[v];
            if(((Boolean)l0.invoke(Boolean.valueOf(z))).booleanValue()) {
                collection0.add(Boolean.valueOf(z));
            }
        }
        return collection0;
    }

    public static final byte first(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        if(arr_b.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_b[0];
    }

    public static final byte first(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_b.length; ++v) {
            byte b = arr_b[v];
            if(((Boolean)l0.invoke(b)).booleanValue()) {
                return b;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final char first(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        if(arr_c.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_c[0];
    }

    public static final char first(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_c.length; ++v) {
            char c = arr_c[v];
            if(((Boolean)l0.invoke(Character.valueOf(c))).booleanValue()) {
                return c;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final double first(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(arr_f.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_f[0];
    }

    public static final double first(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_f.length; ++v) {
            double f = arr_f[v];
            if(((Boolean)l0.invoke(f)).booleanValue()) {
                return f;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final float first(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(arr_f.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_f[0];
    }

    public static final float first(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_f.length; ++v) {
            float f = arr_f[v];
            if(((Boolean)l0.invoke(f)).booleanValue()) {
                return f;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static int first(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_v[0];
    }

    public static final int first(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            if(((Boolean)l0.invoke(v1)).booleanValue()) {
                return v1;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final long first(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_v[0];
    }

    public static final long first(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_v.length; ++v) {
            long v1 = arr_v[v];
            if(((Boolean)l0.invoke(v1)).booleanValue()) {
                return v1;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static Object first(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "<this>");
        if(arr_object.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_object[0];
    }

    public static final Object first(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                return object0;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final short first(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_v[0];
    }

    public static final short first(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_v.length; ++v) {
            short v1 = arr_v[v];
            if(((Boolean)l0.invoke(v1)).booleanValue()) {
                return v1;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final boolean first(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "<this>");
        if(arr_z.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_z[0];
    }

    public static final boolean first(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_z.length; ++v) {
            boolean z = arr_z[v];
            if(((Boolean)l0.invoke(Boolean.valueOf(z))).booleanValue()) {
                return z;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final Boolean firstOrNull(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "<this>");
        return arr_z.length == 0 ? null : Boolean.valueOf(arr_z[0]);
    }

    public static final Boolean firstOrNull(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_z.length; ++v) {
            boolean z = arr_z[v];
            if(((Boolean)l0.invoke(Boolean.valueOf(z))).booleanValue()) {
                return Boolean.valueOf(z);
            }
        }
        return null;
    }

    public static final Byte firstOrNull(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        return arr_b.length == 0 ? null : ((byte)arr_b[0]);
    }

    public static final Byte firstOrNull(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_b.length; ++v) {
            int v1 = arr_b[v];
            if(((Boolean)l0.invoke(((byte)v1))).booleanValue()) {
                return (byte)v1;
            }
        }
        return null;
    }

    public static final Character firstOrNull(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        return arr_c.length == 0 ? null : Character.valueOf(arr_c[0]);
    }

    public static final Character firstOrNull(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_c.length; ++v) {
            int v1 = arr_c[v];
            if(((Boolean)l0.invoke(Character.valueOf(((char)v1)))).booleanValue()) {
                return Character.valueOf(((char)v1));
            }
        }
        return null;
    }

    public static final Double firstOrNull(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return arr_f.length == 0 ? null : ((double)arr_f[0]);
    }

    public static final Double firstOrNull(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_f.length; ++v) {
            double f = arr_f[v];
            if(((Boolean)l0.invoke(f)).booleanValue()) {
                return f;
            }
        }
        return null;
    }

    public static final Float firstOrNull(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return arr_f.length == 0 ? null : ((float)arr_f[0]);
    }

    public static final Float firstOrNull(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_f.length; ++v) {
            float f = arr_f[v];
            if(((Boolean)l0.invoke(f)).booleanValue()) {
                return f;
            }
        }
        return null;
    }

    public static final Integer firstOrNull(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return arr_v.length == 0 ? null : ((int)arr_v[0]);
    }

    public static final Integer firstOrNull(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            if(((Boolean)l0.invoke(v1)).booleanValue()) {
                return v1;
            }
        }
        return null;
    }

    public static final Long firstOrNull(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return arr_v.length == 0 ? null : ((long)arr_v[0]);
    }

    public static final Long firstOrNull(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_v.length; ++v) {
            long v1 = arr_v[v];
            if(((Boolean)l0.invoke(v1)).booleanValue()) {
                return v1;
            }
        }
        return null;
    }

    public static Object firstOrNull(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "<this>");
        return arr_object.length == 0 ? null : arr_object[0];
    }

    public static final Object firstOrNull(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                return object0;
            }
        }
        return null;
    }

    public static final Short firstOrNull(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return arr_v.length == 0 ? null : ((short)arr_v[0]);
    }

    public static final Short firstOrNull(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            if(((Boolean)l0.invoke(((short)v1))).booleanValue()) {
                return (short)v1;
            }
        }
        return null;
    }

    public static final List flatMap(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "transform");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_b.length; ++v) {
            n0.addAll(list0, ((Iterable)l0.invoke(((byte)arr_b[v]))));
        }
        return list0;
    }

    public static final List flatMap(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "transform");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_c.length; ++v) {
            n0.addAll(list0, ((Iterable)l0.invoke(Character.valueOf(arr_c[v]))));
        }
        return list0;
    }

    public static final List flatMap(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "transform");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_f.length; ++v) {
            n0.addAll(list0, ((Iterable)l0.invoke(((double)arr_f[v]))));
        }
        return list0;
    }

    public static final List flatMap(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "transform");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_f.length; ++v) {
            n0.addAll(list0, ((Iterable)l0.invoke(((float)arr_f[v]))));
        }
        return list0;
    }

    public static final List flatMap(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "transform");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_v.length; ++v) {
            n0.addAll(list0, ((Iterable)l0.invoke(((int)arr_v[v]))));
        }
        return list0;
    }

    public static final List flatMap(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "transform");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_v.length; ++v) {
            n0.addAll(list0, ((Iterable)l0.invoke(((long)arr_v[v]))));
        }
        return list0;
    }

    public static final List flatMap(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "transform");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_object.length; ++v) {
            n0.addAll(list0, ((Iterable)l0.invoke(arr_object[v])));
        }
        return list0;
    }

    public static final List flatMap(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "transform");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_v.length; ++v) {
            n0.addAll(list0, ((Iterable)l0.invoke(((short)arr_v[v]))));
        }
        return list0;
    }

    public static final List flatMap(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "transform");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_z.length; ++v) {
            n0.addAll(list0, ((Iterable)l0.invoke(Boolean.valueOf(arr_z[v]))));
        }
        return list0;
    }

    public static final List flatMapSequence(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "transform");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_object.length; ++v) {
            n0.addAll(list0, ((t)l0.invoke(arr_object[v])));
        }
        return list0;
    }

    public static final Collection flatMapSequenceTo(Object[] arr_object, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_object.length; ++v) {
            n0.addAll(collection0, ((t)l0.invoke(arr_object[v])));
        }
        return collection0;
    }

    public static final Collection flatMapTo(byte[] arr_b, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_b.length; ++v) {
            n0.addAll(collection0, ((Iterable)l0.invoke(((byte)arr_b[v]))));
        }
        return collection0;
    }

    public static final Collection flatMapTo(char[] arr_c, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_c.length; ++v) {
            n0.addAll(collection0, ((Iterable)l0.invoke(Character.valueOf(arr_c[v]))));
        }
        return collection0;
    }

    public static final Collection flatMapTo(double[] arr_f, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_f.length; ++v) {
            n0.addAll(collection0, ((Iterable)l0.invoke(((double)arr_f[v]))));
        }
        return collection0;
    }

    public static final Collection flatMapTo(float[] arr_f, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_f.length; ++v) {
            n0.addAll(collection0, ((Iterable)l0.invoke(((float)arr_f[v]))));
        }
        return collection0;
    }

    public static final Collection flatMapTo(int[] arr_v, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_v.length; ++v) {
            n0.addAll(collection0, ((Iterable)l0.invoke(((int)arr_v[v]))));
        }
        return collection0;
    }

    public static final Collection flatMapTo(long[] arr_v, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_v.length; ++v) {
            n0.addAll(collection0, ((Iterable)l0.invoke(((long)arr_v[v]))));
        }
        return collection0;
    }

    public static final Collection flatMapTo(Object[] arr_object, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_object.length; ++v) {
            n0.addAll(collection0, ((Iterable)l0.invoke(arr_object[v])));
        }
        return collection0;
    }

    public static final Collection flatMapTo(short[] arr_v, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_v.length; ++v) {
            n0.addAll(collection0, ((Iterable)l0.invoke(((short)arr_v[v]))));
        }
        return collection0;
    }

    public static final Collection flatMapTo(boolean[] arr_z, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_z.length; ++v) {
            n0.addAll(collection0, ((Iterable)l0.invoke(Boolean.valueOf(arr_z[v]))));
        }
        return collection0;
    }

    public static final Object fold(byte[] arr_b, Object object0, p p0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(p0, "operation");
        for(int v = 0; v < arr_b.length; ++v) {
            object0 = p0.invoke(object0, ((byte)arr_b[v]));
        }
        return object0;
    }

    public static final Object fold(char[] arr_c, Object object0, p p0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(p0, "operation");
        for(int v = 0; v < arr_c.length; ++v) {
            object0 = p0.invoke(object0, Character.valueOf(arr_c[v]));
        }
        return object0;
    }

    public static final Object fold(double[] arr_f, Object object0, p p0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(p0, "operation");
        for(int v = 0; v < arr_f.length; ++v) {
            object0 = p0.invoke(object0, ((double)arr_f[v]));
        }
        return object0;
    }

    public static final Object fold(float[] arr_f, Object object0, p p0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(p0, "operation");
        for(int v = 0; v < arr_f.length; ++v) {
            object0 = p0.invoke(object0, ((float)arr_f[v]));
        }
        return object0;
    }

    public static final Object fold(int[] arr_v, Object object0, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(p0, "operation");
        for(int v = 0; v < arr_v.length; ++v) {
            object0 = p0.invoke(object0, ((int)arr_v[v]));
        }
        return object0;
    }

    public static final Object fold(long[] arr_v, Object object0, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(p0, "operation");
        for(int v = 0; v < arr_v.length; ++v) {
            object0 = p0.invoke(object0, ((long)arr_v[v]));
        }
        return object0;
    }

    public static final Object fold(Object[] arr_object, Object object0, p p0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(p0, "operation");
        for(int v = 0; v < arr_object.length; ++v) {
            object0 = p0.invoke(object0, arr_object[v]);
        }
        return object0;
    }

    public static final Object fold(short[] arr_v, Object object0, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(p0, "operation");
        for(int v = 0; v < arr_v.length; ++v) {
            object0 = p0.invoke(object0, ((short)arr_v[v]));
        }
        return object0;
    }

    public static final Object fold(boolean[] arr_z, Object object0, p p0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(p0, "operation");
        for(int v = 0; v < arr_z.length; ++v) {
            object0 = p0.invoke(object0, Boolean.valueOf(arr_z[v]));
        }
        return object0;
    }

    public static final Object foldIndexed(byte[] arr_b, Object object0, q q0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = 0;
        for(int v1 = 0; v < arr_b.length; ++v1) {
            object0 = q0.invoke(v1, object0, ((byte)arr_b[v]));
            ++v;
        }
        return object0;
    }

    public static final Object foldIndexed(char[] arr_c, Object object0, q q0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = 0;
        for(int v1 = 0; v < arr_c.length; ++v1) {
            object0 = q0.invoke(v1, object0, Character.valueOf(arr_c[v]));
            ++v;
        }
        return object0;
    }

    public static final Object foldIndexed(double[] arr_f, Object object0, q q0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = 0;
        for(int v1 = 0; v < arr_f.length; ++v1) {
            object0 = q0.invoke(v1, object0, ((double)arr_f[v]));
            ++v;
        }
        return object0;
    }

    public static final Object foldIndexed(float[] arr_f, Object object0, q q0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = 0;
        for(int v1 = 0; v < arr_f.length; ++v1) {
            object0 = q0.invoke(v1, object0, ((float)arr_f[v]));
            ++v;
        }
        return object0;
    }

    public static final Object foldIndexed(int[] arr_v, Object object0, q q0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = 0;
        for(int v1 = 0; v < arr_v.length; ++v1) {
            object0 = q0.invoke(v1, object0, ((int)arr_v[v]));
            ++v;
        }
        return object0;
    }

    public static final Object foldIndexed(long[] arr_v, Object object0, q q0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = 0;
        for(int v1 = 0; v < arr_v.length; ++v1) {
            object0 = q0.invoke(v1, object0, ((long)arr_v[v]));
            ++v;
        }
        return object0;
    }

    public static final Object foldIndexed(Object[] arr_object, Object object0, q q0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = 0;
        for(int v1 = 0; v < arr_object.length; ++v1) {
            object0 = q0.invoke(v1, object0, arr_object[v]);
            ++v;
        }
        return object0;
    }

    public static final Object foldIndexed(short[] arr_v, Object object0, q q0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = 0;
        for(int v1 = 0; v < arr_v.length; ++v1) {
            object0 = q0.invoke(v1, object0, ((short)arr_v[v]));
            ++v;
        }
        return object0;
    }

    public static final Object foldIndexed(boolean[] arr_z, Object object0, q q0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = 0;
        for(int v1 = 0; v < arr_z.length; ++v1) {
            object0 = q0.invoke(v1, object0, Boolean.valueOf(arr_z[v]));
            ++v;
        }
        return object0;
    }

    public static final Object foldRight(byte[] arr_b, Object object0, p p0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(p0, "operation");
        for(int v = b0.getLastIndex(arr_b); v >= 0; --v) {
            object0 = p0.invoke(((byte)arr_b[v]), object0);
        }
        return object0;
    }

    public static final Object foldRight(char[] arr_c, Object object0, p p0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(p0, "operation");
        for(int v = b0.getLastIndex(arr_c); v >= 0; --v) {
            object0 = p0.invoke(Character.valueOf(arr_c[v]), object0);
        }
        return object0;
    }

    public static final Object foldRight(double[] arr_f, Object object0, p p0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(p0, "operation");
        for(int v = b0.getLastIndex(arr_f); v >= 0; --v) {
            object0 = p0.invoke(((double)arr_f[v]), object0);
        }
        return object0;
    }

    public static final Object foldRight(float[] arr_f, Object object0, p p0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(p0, "operation");
        for(int v = b0.getLastIndex(arr_f); v >= 0; --v) {
            object0 = p0.invoke(((float)arr_f[v]), object0);
        }
        return object0;
    }

    public static final Object foldRight(int[] arr_v, Object object0, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(p0, "operation");
        for(int v = b0.getLastIndex(arr_v); v >= 0; --v) {
            object0 = p0.invoke(((int)arr_v[v]), object0);
        }
        return object0;
    }

    public static final Object foldRight(long[] arr_v, Object object0, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(p0, "operation");
        for(int v = b0.getLastIndex(arr_v); v >= 0; --v) {
            object0 = p0.invoke(((long)arr_v[v]), object0);
        }
        return object0;
    }

    public static final Object foldRight(Object[] arr_object, Object object0, p p0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(p0, "operation");
        for(int v = b0.getLastIndex(arr_object); v >= 0; --v) {
            object0 = p0.invoke(arr_object[v], object0);
        }
        return object0;
    }

    public static final Object foldRight(short[] arr_v, Object object0, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(p0, "operation");
        for(int v = b0.getLastIndex(arr_v); v >= 0; --v) {
            object0 = p0.invoke(((short)arr_v[v]), object0);
        }
        return object0;
    }

    public static final Object foldRight(boolean[] arr_z, Object object0, p p0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(p0, "operation");
        for(int v = b0.getLastIndex(arr_z); v >= 0; --v) {
            object0 = p0.invoke(Boolean.valueOf(arr_z[v]), object0);
        }
        return object0;
    }

    public static final Object foldRightIndexed(byte[] arr_b, Object object0, q q0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(q0, "operation");
        for(int v = b0.getLastIndex(arr_b); v >= 0; --v) {
            object0 = q0.invoke(v, ((byte)arr_b[v]), object0);
        }
        return object0;
    }

    public static final Object foldRightIndexed(char[] arr_c, Object object0, q q0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(q0, "operation");
        for(int v = b0.getLastIndex(arr_c); v >= 0; --v) {
            object0 = q0.invoke(v, Character.valueOf(arr_c[v]), object0);
        }
        return object0;
    }

    public static final Object foldRightIndexed(double[] arr_f, Object object0, q q0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(q0, "operation");
        for(int v = b0.getLastIndex(arr_f); v >= 0; --v) {
            object0 = q0.invoke(v, ((double)arr_f[v]), object0);
        }
        return object0;
    }

    public static final Object foldRightIndexed(float[] arr_f, Object object0, q q0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(q0, "operation");
        for(int v = b0.getLastIndex(arr_f); v >= 0; --v) {
            object0 = q0.invoke(v, ((float)arr_f[v]), object0);
        }
        return object0;
    }

    public static final Object foldRightIndexed(int[] arr_v, Object object0, q q0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(q0, "operation");
        for(int v = b0.getLastIndex(arr_v); v >= 0; --v) {
            object0 = q0.invoke(v, ((int)arr_v[v]), object0);
        }
        return object0;
    }

    public static final Object foldRightIndexed(long[] arr_v, Object object0, q q0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(q0, "operation");
        for(int v = b0.getLastIndex(arr_v); v >= 0; --v) {
            object0 = q0.invoke(v, ((long)arr_v[v]), object0);
        }
        return object0;
    }

    public static final Object foldRightIndexed(Object[] arr_object, Object object0, q q0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(q0, "operation");
        for(int v = b0.getLastIndex(arr_object); v >= 0; --v) {
            object0 = q0.invoke(v, arr_object[v], object0);
        }
        return object0;
    }

    public static final Object foldRightIndexed(short[] arr_v, Object object0, q q0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(q0, "operation");
        for(int v = b0.getLastIndex(arr_v); v >= 0; --v) {
            object0 = q0.invoke(v, ((short)arr_v[v]), object0);
        }
        return object0;
    }

    public static final Object foldRightIndexed(boolean[] arr_z, Object object0, q q0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(q0, "operation");
        for(int v = b0.getLastIndex(arr_z); v >= 0; --v) {
            object0 = q0.invoke(v, Boolean.valueOf(arr_z[v]), object0);
        }
        return object0;
    }

    public static final void forEach(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "action");
        for(int v = 0; v < arr_b.length; ++v) {
            l0.invoke(((byte)arr_b[v]));
        }
    }

    public static final void forEach(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "action");
        for(int v = 0; v < arr_c.length; ++v) {
            l0.invoke(Character.valueOf(arr_c[v]));
        }
    }

    public static final void forEach(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "action");
        for(int v = 0; v < arr_f.length; ++v) {
            l0.invoke(((double)arr_f[v]));
        }
    }

    public static final void forEach(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "action");
        for(int v = 0; v < arr_f.length; ++v) {
            l0.invoke(((float)arr_f[v]));
        }
    }

    public static final void forEach(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "action");
        for(int v = 0; v < arr_v.length; ++v) {
            l0.invoke(((int)arr_v[v]));
        }
    }

    public static final void forEach(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "action");
        for(int v = 0; v < arr_v.length; ++v) {
            l0.invoke(((long)arr_v[v]));
        }
    }

    public static final void forEach(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "action");
        for(int v = 0; v < arr_object.length; ++v) {
            l0.invoke(arr_object[v]);
        }
    }

    public static final void forEach(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "action");
        for(int v = 0; v < arr_v.length; ++v) {
            l0.invoke(((short)arr_v[v]));
        }
    }

    public static final void forEach(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "action");
        for(int v = 0; v < arr_z.length; ++v) {
            l0.invoke(Boolean.valueOf(arr_z[v]));
        }
    }

    public static final void forEachIndexed(byte[] arr_b, p p0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(p0, "action");
        int v = 0;
        for(int v1 = 0; v < arr_b.length; ++v1) {
            p0.invoke(v1, ((byte)arr_b[v]));
            ++v;
        }
    }

    public static final void forEachIndexed(char[] arr_c, p p0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(p0, "action");
        int v = 0;
        for(int v1 = 0; v < arr_c.length; ++v1) {
            p0.invoke(v1, Character.valueOf(arr_c[v]));
            ++v;
        }
    }

    public static final void forEachIndexed(double[] arr_f, p p0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(p0, "action");
        int v = 0;
        for(int v1 = 0; v < arr_f.length; ++v1) {
            p0.invoke(v1, ((double)arr_f[v]));
            ++v;
        }
    }

    public static final void forEachIndexed(float[] arr_f, p p0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(p0, "action");
        int v = 0;
        for(int v1 = 0; v < arr_f.length; ++v1) {
            p0.invoke(v1, ((float)arr_f[v]));
            ++v;
        }
    }

    public static final void forEachIndexed(int[] arr_v, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(p0, "action");
        int v = 0;
        for(int v1 = 0; v < arr_v.length; ++v1) {
            p0.invoke(v1, ((int)arr_v[v]));
            ++v;
        }
    }

    public static final void forEachIndexed(long[] arr_v, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(p0, "action");
        int v = 0;
        for(int v1 = 0; v < arr_v.length; ++v1) {
            p0.invoke(v1, ((long)arr_v[v]));
            ++v;
        }
    }

    public static final void forEachIndexed(Object[] arr_object, p p0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(p0, "action");
        int v = 0;
        for(int v1 = 0; v < arr_object.length; ++v1) {
            p0.invoke(v1, arr_object[v]);
            ++v;
        }
    }

    public static final void forEachIndexed(short[] arr_v, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(p0, "action");
        int v = 0;
        for(int v1 = 0; v < arr_v.length; ++v1) {
            p0.invoke(v1, ((short)arr_v[v]));
            ++v;
        }
    }

    public static final void forEachIndexed(boolean[] arr_z, p p0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(p0, "action");
        int v = 0;
        for(int v1 = 0; v < arr_z.length; ++v1) {
            p0.invoke(v1, Boolean.valueOf(arr_z[v]));
            ++v;
        }
    }

    public static Z7.q getIndices(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        return new Z7.q(0, b0.getLastIndex(arr_b));
    }

    public static final Z7.q getIndices(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        return new Z7.q(0, b0.getLastIndex(arr_c));
    }

    public static final Z7.q getIndices(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return new Z7.q(0, b0.getLastIndex(arr_f));
    }

    public static final Z7.q getIndices(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return new Z7.q(0, b0.getLastIndex(arr_f));
    }

    public static Z7.q getIndices(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return new Z7.q(0, b0.getLastIndex(arr_v));
    }

    public static Z7.q getIndices(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return new Z7.q(0, b0.getLastIndex(arr_v));
    }

    public static Z7.q getIndices(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "<this>");
        return new Z7.q(0, b0.getLastIndex(arr_object));
    }

    public static Z7.q getIndices(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return new Z7.q(0, b0.getLastIndex(arr_v));
    }

    public static final Z7.q getIndices(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "<this>");
        return new Z7.q(0, b0.getLastIndex(arr_z));
    }

    public static int getLastIndex(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        return arr_b.length - 1;
    }

    public static final int getLastIndex(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        return arr_c.length - 1;
    }

    public static final int getLastIndex(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return arr_f.length - 1;
    }

    public static int getLastIndex(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return arr_f.length - 1;
    }

    public static int getLastIndex(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return arr_v.length - 1;
    }

    public static int getLastIndex(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return arr_v.length - 1;
    }

    public static int getLastIndex(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "<this>");
        return arr_object.length - 1;
    }

    public static int getLastIndex(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return arr_v.length - 1;
    }

    public static final int getLastIndex(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "<this>");
        return arr_z.length - 1;
    }

    public static final Boolean getOrNull(boolean[] arr_z, int v) {
        A.checkNotNullParameter(arr_z, "<this>");
        return v < 0 || v >= arr_z.length ? null : Boolean.valueOf(arr_z[v]);
    }

    public static final Byte getOrNull(byte[] arr_b, int v) {
        A.checkNotNullParameter(arr_b, "<this>");
        return v < 0 || v >= arr_b.length ? null : ((byte)arr_b[v]);
    }

    public static final Character getOrNull(char[] arr_c, int v) {
        A.checkNotNullParameter(arr_c, "<this>");
        return v < 0 || v >= arr_c.length ? null : Character.valueOf(arr_c[v]);
    }

    public static final Double getOrNull(double[] arr_f, int v) {
        A.checkNotNullParameter(arr_f, "<this>");
        return v < 0 || v >= arr_f.length ? null : ((double)arr_f[v]);
    }

    public static final Float getOrNull(float[] arr_f, int v) {
        A.checkNotNullParameter(arr_f, "<this>");
        return v < 0 || v >= arr_f.length ? null : ((float)arr_f[v]);
    }

    public static Integer getOrNull(int[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return v < 0 || v >= arr_v.length ? null : ((int)arr_v[v]);
    }

    public static final Long getOrNull(long[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return v < 0 || v >= arr_v.length ? null : ((long)arr_v[v]);
    }

    public static Object getOrNull(Object[] arr_object, int v) {
        A.checkNotNullParameter(arr_object, "<this>");
        return v < 0 || v >= arr_object.length ? null : arr_object[v];
    }

    public static final Short getOrNull(short[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return v < 0 || v >= arr_v.length ? null : ((short)arr_v[v]);
    }

    public static final Map groupBy(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        Map map0 = new LinkedHashMap();
        for(int v = 0; v < arr_b.length; ++v) {
            int v1 = arr_b[v];
            Object object0 = l0.invoke(((byte)v1));
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = z.p(((LinkedHashMap)map0), object0);
            }
            ((List)object1).add(((byte)v1));
        }
        return map0;
    }

    public static final Map groupBy(byte[] arr_b, l l0, l l1) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        Map map0 = new LinkedHashMap();
        for(int v = 0; v < arr_b.length; ++v) {
            int v1 = arr_b[v];
            Object object0 = l0.invoke(((byte)v1));
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = z.p(((LinkedHashMap)map0), object0);
            }
            ((List)object1).add(l1.invoke(((byte)v1)));
        }
        return map0;
    }

    public static final Map groupBy(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        Map map0 = new LinkedHashMap();
        for(int v = 0; v < arr_c.length; ++v) {
            int v1 = arr_c[v];
            Object object0 = l0.invoke(Character.valueOf(((char)v1)));
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = z.p(((LinkedHashMap)map0), object0);
            }
            ((List)object1).add(Character.valueOf(((char)v1)));
        }
        return map0;
    }

    public static final Map groupBy(char[] arr_c, l l0, l l1) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        Map map0 = new LinkedHashMap();
        for(int v = 0; v < arr_c.length; ++v) {
            int v1 = arr_c[v];
            Object object0 = l0.invoke(Character.valueOf(((char)v1)));
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = z.p(((LinkedHashMap)map0), object0);
            }
            ((List)object1).add(l1.invoke(Character.valueOf(((char)v1))));
        }
        return map0;
    }

    public static final Map groupBy(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        Map map0 = new LinkedHashMap();
        for(int v = 0; v < arr_f.length; ++v) {
            double f = arr_f[v];
            Object object0 = l0.invoke(f);
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = z.p(((LinkedHashMap)map0), object0);
            }
            ((List)object1).add(f);
        }
        return map0;
    }

    public static final Map groupBy(double[] arr_f, l l0, l l1) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        Map map0 = new LinkedHashMap();
        for(int v = 0; v < arr_f.length; ++v) {
            double f = arr_f[v];
            Object object0 = l0.invoke(f);
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = z.p(((LinkedHashMap)map0), object0);
            }
            ((List)object1).add(l1.invoke(f));
        }
        return map0;
    }

    public static final Map groupBy(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        Map map0 = new LinkedHashMap();
        for(int v = 0; v < arr_f.length; ++v) {
            float f = arr_f[v];
            Object object0 = l0.invoke(f);
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = z.p(((LinkedHashMap)map0), object0);
            }
            ((List)object1).add(f);
        }
        return map0;
    }

    public static final Map groupBy(float[] arr_f, l l0, l l1) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        Map map0 = new LinkedHashMap();
        for(int v = 0; v < arr_f.length; ++v) {
            float f = arr_f[v];
            Object object0 = l0.invoke(f);
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = z.p(((LinkedHashMap)map0), object0);
            }
            ((List)object1).add(l1.invoke(f));
        }
        return map0;
    }

    public static final Map groupBy(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        Map map0 = new LinkedHashMap();
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            Object object0 = l0.invoke(v1);
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = z.p(((LinkedHashMap)map0), object0);
            }
            ((List)object1).add(v1);
        }
        return map0;
    }

    public static final Map groupBy(int[] arr_v, l l0, l l1) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        Map map0 = new LinkedHashMap();
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            Object object0 = l0.invoke(v1);
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = z.p(((LinkedHashMap)map0), object0);
            }
            ((List)object1).add(l1.invoke(v1));
        }
        return map0;
    }

    public static final Map groupBy(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        Map map0 = new LinkedHashMap();
        for(int v = 0; v < arr_v.length; ++v) {
            long v1 = arr_v[v];
            Object object0 = l0.invoke(v1);
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = z.p(((LinkedHashMap)map0), object0);
            }
            ((List)object1).add(v1);
        }
        return map0;
    }

    public static final Map groupBy(long[] arr_v, l l0, l l1) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        Map map0 = new LinkedHashMap();
        for(int v = 0; v < arr_v.length; ++v) {
            long v1 = arr_v[v];
            Object object0 = l0.invoke(v1);
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = z.p(((LinkedHashMap)map0), object0);
            }
            ((List)object1).add(l1.invoke(v1));
        }
        return map0;
    }

    public static final Map groupBy(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        Map map0 = new LinkedHashMap();
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            Object object1 = l0.invoke(object0);
            Object object2 = map0.get(object1);
            if(object2 == null) {
                object2 = z.p(((LinkedHashMap)map0), object1);
            }
            ((List)object2).add(object0);
        }
        return map0;
    }

    public static final Map groupBy(Object[] arr_object, l l0, l l1) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        Map map0 = new LinkedHashMap();
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            Object object1 = l0.invoke(object0);
            Object object2 = map0.get(object1);
            if(object2 == null) {
                object2 = z.p(((LinkedHashMap)map0), object1);
            }
            ((List)object2).add(l1.invoke(object0));
        }
        return map0;
    }

    public static final Map groupBy(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        Map map0 = new LinkedHashMap();
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            Object object0 = l0.invoke(((short)v1));
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = z.p(((LinkedHashMap)map0), object0);
            }
            ((List)object1).add(((short)v1));
        }
        return map0;
    }

    public static final Map groupBy(short[] arr_v, l l0, l l1) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        Map map0 = new LinkedHashMap();
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            Object object0 = l0.invoke(((short)v1));
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = z.p(((LinkedHashMap)map0), object0);
            }
            ((List)object1).add(l1.invoke(((short)v1)));
        }
        return map0;
    }

    public static final Map groupBy(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        Map map0 = new LinkedHashMap();
        for(int v = 0; v < arr_z.length; ++v) {
            boolean z = arr_z[v];
            Object object0 = l0.invoke(Boolean.valueOf(z));
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = z.p(((LinkedHashMap)map0), object0);
            }
            ((List)object1).add(Boolean.valueOf(z));
        }
        return map0;
    }

    public static final Map groupBy(boolean[] arr_z, l l0, l l1) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        Map map0 = new LinkedHashMap();
        for(int v = 0; v < arr_z.length; ++v) {
            boolean z = arr_z[v];
            Object object0 = l0.invoke(Boolean.valueOf(z));
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = z.p(((LinkedHashMap)map0), object0);
            }
            ((List)object1).add(l1.invoke(Boolean.valueOf(z)));
        }
        return map0;
    }

    public static final Map groupByTo(byte[] arr_b, Map map0, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        for(int v = 0; v < arr_b.length; ++v) {
            int v1 = arr_b[v];
            Object object0 = l0.invoke(((byte)v1));
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = j0.u(map0, object0);
            }
            ((List)object1).add(((byte)v1));
        }
        return map0;
    }

    public static final Map groupByTo(byte[] arr_b, Map map0, l l0, l l1) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        for(int v = 0; v < arr_b.length; ++v) {
            int v1 = arr_b[v];
            Object object0 = l0.invoke(((byte)v1));
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = j0.u(map0, object0);
            }
            ((List)object1).add(l1.invoke(((byte)v1)));
        }
        return map0;
    }

    public static final Map groupByTo(char[] arr_c, Map map0, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        for(int v = 0; v < arr_c.length; ++v) {
            int v1 = arr_c[v];
            Object object0 = l0.invoke(Character.valueOf(((char)v1)));
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = j0.u(map0, object0);
            }
            ((List)object1).add(Character.valueOf(((char)v1)));
        }
        return map0;
    }

    public static final Map groupByTo(char[] arr_c, Map map0, l l0, l l1) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        for(int v = 0; v < arr_c.length; ++v) {
            int v1 = arr_c[v];
            Object object0 = l0.invoke(Character.valueOf(((char)v1)));
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = j0.u(map0, object0);
            }
            ((List)object1).add(l1.invoke(Character.valueOf(((char)v1))));
        }
        return map0;
    }

    public static final Map groupByTo(double[] arr_f, Map map0, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        for(int v = 0; v < arr_f.length; ++v) {
            double f = arr_f[v];
            Object object0 = l0.invoke(f);
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = j0.u(map0, object0);
            }
            ((List)object1).add(f);
        }
        return map0;
    }

    public static final Map groupByTo(double[] arr_f, Map map0, l l0, l l1) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        for(int v = 0; v < arr_f.length; ++v) {
            double f = arr_f[v];
            Object object0 = l0.invoke(f);
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = j0.u(map0, object0);
            }
            ((List)object1).add(l1.invoke(f));
        }
        return map0;
    }

    public static final Map groupByTo(float[] arr_f, Map map0, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        for(int v = 0; v < arr_f.length; ++v) {
            float f = arr_f[v];
            Object object0 = l0.invoke(f);
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = j0.u(map0, object0);
            }
            ((List)object1).add(f);
        }
        return map0;
    }

    public static final Map groupByTo(float[] arr_f, Map map0, l l0, l l1) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        for(int v = 0; v < arr_f.length; ++v) {
            float f = arr_f[v];
            Object object0 = l0.invoke(f);
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = j0.u(map0, object0);
            }
            ((List)object1).add(l1.invoke(f));
        }
        return map0;
    }

    public static final Map groupByTo(int[] arr_v, Map map0, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            Object object0 = l0.invoke(v1);
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = j0.u(map0, object0);
            }
            ((List)object1).add(v1);
        }
        return map0;
    }

    public static final Map groupByTo(int[] arr_v, Map map0, l l0, l l1) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            Object object0 = l0.invoke(v1);
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = j0.u(map0, object0);
            }
            ((List)object1).add(l1.invoke(v1));
        }
        return map0;
    }

    public static final Map groupByTo(long[] arr_v, Map map0, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        for(int v = 0; v < arr_v.length; ++v) {
            long v1 = arr_v[v];
            Object object0 = l0.invoke(v1);
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = j0.u(map0, object0);
            }
            ((List)object1).add(v1);
        }
        return map0;
    }

    public static final Map groupByTo(long[] arr_v, Map map0, l l0, l l1) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        for(int v = 0; v < arr_v.length; ++v) {
            long v1 = arr_v[v];
            Object object0 = l0.invoke(v1);
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = j0.u(map0, object0);
            }
            ((List)object1).add(l1.invoke(v1));
        }
        return map0;
    }

    public static final Map groupByTo(Object[] arr_object, Map map0, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            Object object1 = l0.invoke(object0);
            Object object2 = map0.get(object1);
            if(object2 == null) {
                object2 = j0.u(map0, object1);
            }
            ((List)object2).add(object0);
        }
        return map0;
    }

    public static final Map groupByTo(Object[] arr_object, Map map0, l l0, l l1) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            Object object1 = l0.invoke(object0);
            Object object2 = map0.get(object1);
            if(object2 == null) {
                object2 = j0.u(map0, object1);
            }
            ((List)object2).add(l1.invoke(object0));
        }
        return map0;
    }

    public static final Map groupByTo(short[] arr_v, Map map0, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            Object object0 = l0.invoke(((short)v1));
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = j0.u(map0, object0);
            }
            ((List)object1).add(((short)v1));
        }
        return map0;
    }

    public static final Map groupByTo(short[] arr_v, Map map0, l l0, l l1) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            Object object0 = l0.invoke(((short)v1));
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = j0.u(map0, object0);
            }
            ((List)object1).add(l1.invoke(((short)v1)));
        }
        return map0;
    }

    public static final Map groupByTo(boolean[] arr_z, Map map0, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        for(int v = 0; v < arr_z.length; ++v) {
            boolean z = arr_z[v];
            Object object0 = l0.invoke(Boolean.valueOf(z));
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = j0.u(map0, object0);
            }
            ((List)object1).add(Boolean.valueOf(z));
        }
        return map0;
    }

    public static final Map groupByTo(boolean[] arr_z, Map map0, l l0, l l1) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        for(int v = 0; v < arr_z.length; ++v) {
            boolean z = arr_z[v];
            Object object0 = l0.invoke(Boolean.valueOf(z));
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = j0.u(map0, object0);
            }
            ((List)object1).add(l1.invoke(Boolean.valueOf(z)));
        }
        return map0;
    }

    public static final w0 groupingBy(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        return new a0(arr_object, l0);
    }

    public static int indexOf(byte[] arr_b, byte b) {
        A.checkNotNullParameter(arr_b, "<this>");
        for(int v = 0; v < arr_b.length; ++v) {
            if(b == arr_b[v]) {
                return v;
            }
        }
        return -1;
    }

    public static final int indexOf(char[] arr_c, char c) {
        A.checkNotNullParameter(arr_c, "<this>");
        for(int v = 0; v < arr_c.length; ++v) {
            if(c == arr_c[v]) {
                return v;
            }
        }
        return -1;
    }

    @f
    public static final int indexOf(double[] arr_f, double f) {
        A.checkNotNullParameter(arr_f, "<this>");
        for(int v = 0; v < arr_f.length; ++v) {
            if(f == arr_f[v]) {
                return v;
            }
        }
        return -1;
    }

    @f
    public static final int indexOf(float[] arr_f, float f) {
        A.checkNotNullParameter(arr_f, "<this>");
        for(int v = 0; v < arr_f.length; ++v) {
            if(f == arr_f[v]) {
                return v;
            }
        }
        return -1;
    }

    public static int indexOf(int[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "<this>");
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            if(v == arr_v[v1]) {
                return v1;
            }
        }
        return -1;
    }

    public static int indexOf(long[] arr_v, long v) {
        A.checkNotNullParameter(arr_v, "<this>");
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            if(v == arr_v[v1]) {
                return v1;
            }
        }
        return -1;
    }

    public static int indexOf(Object[] arr_object, Object object0) {
        A.checkNotNullParameter(arr_object, "<this>");
        int v = 0;
        if(object0 == null) {
            while(v < arr_object.length) {
                if(arr_object[v] == null) {
                    return v;
                }
                ++v;
            }
            return -1;
        }
        while(v < arr_object.length) {
            if(A.areEqual(object0, arr_object[v])) {
                return v;
            }
            ++v;
        }
        return -1;
    }

    public static int indexOf(short[] arr_v, short v) {
        A.checkNotNullParameter(arr_v, "<this>");
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            if(v == arr_v[v1]) {
                return v1;
            }
        }
        return -1;
    }

    public static final int indexOf(boolean[] arr_z, boolean z) {
        A.checkNotNullParameter(arr_z, "<this>");
        for(int v = 0; v < arr_z.length; ++v) {
            if(z == arr_z[v]) {
                return v;
            }
        }
        return -1;
    }

    public static final int indexOfFirst(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_b.length; ++v) {
            if(((Boolean)l0.invoke(((byte)arr_b[v]))).booleanValue()) {
                return v;
            }
        }
        return -1;
    }

    public static final int indexOfFirst(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_c.length; ++v) {
            if(((Boolean)l0.invoke(Character.valueOf(arr_c[v]))).booleanValue()) {
                return v;
            }
        }
        return -1;
    }

    public static final int indexOfFirst(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_f.length; ++v) {
            if(((Boolean)l0.invoke(((double)arr_f[v]))).booleanValue()) {
                return v;
            }
        }
        return -1;
    }

    public static final int indexOfFirst(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_f.length; ++v) {
            if(((Boolean)l0.invoke(((float)arr_f[v]))).booleanValue()) {
                return v;
            }
        }
        return -1;
    }

    public static final int indexOfFirst(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_v.length; ++v) {
            if(((Boolean)l0.invoke(((int)arr_v[v]))).booleanValue()) {
                return v;
            }
        }
        return -1;
    }

    public static final int indexOfFirst(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_v.length; ++v) {
            if(((Boolean)l0.invoke(((long)arr_v[v]))).booleanValue()) {
                return v;
            }
        }
        return -1;
    }

    public static final int indexOfFirst(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_object.length; ++v) {
            if(((Boolean)l0.invoke(arr_object[v])).booleanValue()) {
                return v;
            }
        }
        return -1;
    }

    public static final int indexOfFirst(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_v.length; ++v) {
            if(((Boolean)l0.invoke(((short)arr_v[v]))).booleanValue()) {
                return v;
            }
        }
        return -1;
    }

    public static final int indexOfFirst(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_z.length; ++v) {
            if(((Boolean)l0.invoke(Boolean.valueOf(arr_z[v]))).booleanValue()) {
                return v;
            }
        }
        return -1;
    }

    public static final int indexOfLast(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = arr_b.length - 1;
        if(v >= 0) {
            while(true) {
                if(((Boolean)l0.invoke(((byte)arr_b[v]))).booleanValue()) {
                    return v;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        return -1;
    }

    public static final int indexOfLast(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = arr_c.length - 1;
        if(v >= 0) {
            while(true) {
                if(((Boolean)l0.invoke(Character.valueOf(arr_c[v]))).booleanValue()) {
                    return v;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        return -1;
    }

    public static final int indexOfLast(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = arr_f.length - 1;
        if(v >= 0) {
            while(true) {
                if(((Boolean)l0.invoke(((double)arr_f[v]))).booleanValue()) {
                    return v;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        return -1;
    }

    public static final int indexOfLast(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = arr_f.length - 1;
        if(v >= 0) {
            while(true) {
                if(((Boolean)l0.invoke(((float)arr_f[v]))).booleanValue()) {
                    return v;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        return -1;
    }

    public static final int indexOfLast(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = arr_v.length - 1;
        if(v >= 0) {
            while(true) {
                if(((Boolean)l0.invoke(((int)arr_v[v]))).booleanValue()) {
                    return v;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        return -1;
    }

    public static final int indexOfLast(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = arr_v.length - 1;
        if(v >= 0) {
            while(true) {
                if(((Boolean)l0.invoke(((long)arr_v[v]))).booleanValue()) {
                    return v;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        return -1;
    }

    public static final int indexOfLast(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = arr_object.length - 1;
        if(v >= 0) {
            while(true) {
                if(((Boolean)l0.invoke(arr_object[v])).booleanValue()) {
                    return v;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        return -1;
    }

    public static final int indexOfLast(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = arr_v.length - 1;
        if(v >= 0) {
            while(true) {
                if(((Boolean)l0.invoke(((short)arr_v[v]))).booleanValue()) {
                    return v;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        return -1;
    }

    public static final int indexOfLast(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = arr_z.length - 1;
        if(v >= 0) {
            while(true) {
                if(((Boolean)l0.invoke(Boolean.valueOf(arr_z[v]))).booleanValue()) {
                    return v;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        return -1;
    }

    public static final Set intersect(byte[] arr_b, Iterable iterable0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        Set set0 = b0.toMutableSet(arr_b);
        n0.retainAll(set0, iterable0);
        return set0;
    }

    public static final Set intersect(char[] arr_c, Iterable iterable0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        Set set0 = b0.toMutableSet(arr_c);
        n0.retainAll(set0, iterable0);
        return set0;
    }

    public static final Set intersect(double[] arr_f, Iterable iterable0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        Set set0 = b0.toMutableSet(arr_f);
        n0.retainAll(set0, iterable0);
        return set0;
    }

    public static final Set intersect(float[] arr_f, Iterable iterable0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        Set set0 = b0.toMutableSet(arr_f);
        n0.retainAll(set0, iterable0);
        return set0;
    }

    public static final Set intersect(int[] arr_v, Iterable iterable0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        Set set0 = b0.toMutableSet(arr_v);
        n0.retainAll(set0, iterable0);
        return set0;
    }

    public static final Set intersect(long[] arr_v, Iterable iterable0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        Set set0 = b0.toMutableSet(arr_v);
        n0.retainAll(set0, iterable0);
        return set0;
    }

    public static final Set intersect(Object[] arr_object, Iterable iterable0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        Set set0 = b0.toMutableSet(arr_object);
        n0.retainAll(set0, iterable0);
        return set0;
    }

    public static final Set intersect(short[] arr_v, Iterable iterable0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        Set set0 = b0.toMutableSet(arr_v);
        n0.retainAll(set0, iterable0);
        return set0;
    }

    public static final Set intersect(boolean[] arr_z, Iterable iterable0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        Set set0 = b0.toMutableSet(arr_z);
        n0.retainAll(set0, iterable0);
        return set0;
    }

    public static final Appendable joinTo(byte[] arr_b, Appendable appendable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(appendable0, "buffer");
        A.checkNotNullParameter(charSequence0, "separator");
        A.checkNotNullParameter(charSequence1, "prefix");
        A.checkNotNullParameter(charSequence2, "postfix");
        A.checkNotNullParameter(charSequence3, "truncated");
        appendable0.append(charSequence1);
        int v2 = 0;
        for(int v1 = 0; v1 < arr_b.length; ++v1) {
            int v3 = arr_b[v1];
            ++v2;
            if(v2 > 1) {
                appendable0.append(charSequence0);
            }
            if(v >= 0 && v2 > v) {
                break;
            }
            if(l0 == null) {
                appendable0.append(String.valueOf(v3));
            }
            else {
                appendable0.append(((CharSequence)l0.invoke(((byte)v3))));
            }
        }
        if(v >= 0 && v2 > v) {
            appendable0.append(charSequence3);
        }
        appendable0.append(charSequence2);
        return appendable0;
    }

    public static final Appendable joinTo(char[] arr_c, Appendable appendable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(appendable0, "buffer");
        A.checkNotNullParameter(charSequence0, "separator");
        A.checkNotNullParameter(charSequence1, "prefix");
        A.checkNotNullParameter(charSequence2, "postfix");
        A.checkNotNullParameter(charSequence3, "truncated");
        appendable0.append(charSequence1);
        int v2 = 0;
        for(int v1 = 0; v1 < arr_c.length; ++v1) {
            int v3 = arr_c[v1];
            ++v2;
            if(v2 > 1) {
                appendable0.append(charSequence0);
            }
            if(v >= 0 && v2 > v) {
                break;
            }
            if(l0 == null) {
                appendable0.append(((char)v3));
            }
            else {
                appendable0.append(((CharSequence)l0.invoke(Character.valueOf(((char)v3)))));
            }
        }
        if(v >= 0 && v2 > v) {
            appendable0.append(charSequence3);
        }
        appendable0.append(charSequence2);
        return appendable0;
    }

    public static final Appendable joinTo(double[] arr_f, Appendable appendable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(appendable0, "buffer");
        A.checkNotNullParameter(charSequence0, "separator");
        A.checkNotNullParameter(charSequence1, "prefix");
        A.checkNotNullParameter(charSequence2, "postfix");
        A.checkNotNullParameter(charSequence3, "truncated");
        appendable0.append(charSequence1);
        int v2 = 0;
        for(int v1 = 0; v1 < arr_f.length; ++v1) {
            double f = arr_f[v1];
            ++v2;
            if(v2 > 1) {
                appendable0.append(charSequence0);
            }
            if(v >= 0 && v2 > v) {
                break;
            }
            if(l0 == null) {
                appendable0.append(String.valueOf(f));
            }
            else {
                appendable0.append(((CharSequence)l0.invoke(f)));
            }
        }
        if(v >= 0 && v2 > v) {
            appendable0.append(charSequence3);
        }
        appendable0.append(charSequence2);
        return appendable0;
    }

    public static final Appendable joinTo(float[] arr_f, Appendable appendable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(appendable0, "buffer");
        A.checkNotNullParameter(charSequence0, "separator");
        A.checkNotNullParameter(charSequence1, "prefix");
        A.checkNotNullParameter(charSequence2, "postfix");
        A.checkNotNullParameter(charSequence3, "truncated");
        appendable0.append(charSequence1);
        int v2 = 0;
        for(int v1 = 0; v1 < arr_f.length; ++v1) {
            float f = arr_f[v1];
            ++v2;
            if(v2 > 1) {
                appendable0.append(charSequence0);
            }
            if(v >= 0 && v2 > v) {
                break;
            }
            if(l0 == null) {
                appendable0.append(String.valueOf(f));
            }
            else {
                appendable0.append(((CharSequence)l0.invoke(f)));
            }
        }
        if(v >= 0 && v2 > v) {
            appendable0.append(charSequence3);
        }
        appendable0.append(charSequence2);
        return appendable0;
    }

    public static final Appendable joinTo(int[] arr_v, Appendable appendable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(appendable0, "buffer");
        A.checkNotNullParameter(charSequence0, "separator");
        A.checkNotNullParameter(charSequence1, "prefix");
        A.checkNotNullParameter(charSequence2, "postfix");
        A.checkNotNullParameter(charSequence3, "truncated");
        appendable0.append(charSequence1);
        int v2 = 0;
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            int v3 = arr_v[v1];
            ++v2;
            if(v2 > 1) {
                appendable0.append(charSequence0);
            }
            if(v >= 0 && v2 > v) {
                break;
            }
            if(l0 == null) {
                appendable0.append(String.valueOf(v3));
            }
            else {
                appendable0.append(((CharSequence)l0.invoke(v3)));
            }
        }
        if(v >= 0 && v2 > v) {
            appendable0.append(charSequence3);
        }
        appendable0.append(charSequence2);
        return appendable0;
    }

    public static final Appendable joinTo(long[] arr_v, Appendable appendable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(appendable0, "buffer");
        A.checkNotNullParameter(charSequence0, "separator");
        A.checkNotNullParameter(charSequence1, "prefix");
        A.checkNotNullParameter(charSequence2, "postfix");
        A.checkNotNullParameter(charSequence3, "truncated");
        appendable0.append(charSequence1);
        int v2 = 0;
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            long v3 = arr_v[v1];
            ++v2;
            if(v2 > 1) {
                appendable0.append(charSequence0);
            }
            if(v >= 0 && v2 > v) {
                break;
            }
            if(l0 == null) {
                appendable0.append(String.valueOf(v3));
            }
            else {
                appendable0.append(((CharSequence)l0.invoke(v3)));
            }
        }
        if(v >= 0 && v2 > v) {
            appendable0.append(charSequence3);
        }
        appendable0.append(charSequence2);
        return appendable0;
    }

    public static final Appendable joinTo(Object[] arr_object, Appendable appendable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(appendable0, "buffer");
        A.checkNotNullParameter(charSequence0, "separator");
        A.checkNotNullParameter(charSequence1, "prefix");
        A.checkNotNullParameter(charSequence2, "postfix");
        A.checkNotNullParameter(charSequence3, "truncated");
        appendable0.append(charSequence1);
        int v2 = 0;
        for(int v1 = 0; v1 < arr_object.length; ++v1) {
            Object object0 = arr_object[v1];
            ++v2;
            if(v2 > 1) {
                appendable0.append(charSequence0);
            }
            if(v >= 0 && v2 > v) {
                break;
            }
            F.appendElement(appendable0, object0, l0);
        }
        if(v >= 0 && v2 > v) {
            appendable0.append(charSequence3);
        }
        appendable0.append(charSequence2);
        return appendable0;
    }

    public static final Appendable joinTo(short[] arr_v, Appendable appendable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(appendable0, "buffer");
        A.checkNotNullParameter(charSequence0, "separator");
        A.checkNotNullParameter(charSequence1, "prefix");
        A.checkNotNullParameter(charSequence2, "postfix");
        A.checkNotNullParameter(charSequence3, "truncated");
        appendable0.append(charSequence1);
        int v2 = 0;
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            int v3 = arr_v[v1];
            ++v2;
            if(v2 > 1) {
                appendable0.append(charSequence0);
            }
            if(v >= 0 && v2 > v) {
                break;
            }
            if(l0 == null) {
                appendable0.append(String.valueOf(v3));
            }
            else {
                appendable0.append(((CharSequence)l0.invoke(((short)v3))));
            }
        }
        if(v >= 0 && v2 > v) {
            appendable0.append(charSequence3);
        }
        appendable0.append(charSequence2);
        return appendable0;
    }

    public static final Appendable joinTo(boolean[] arr_z, Appendable appendable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(appendable0, "buffer");
        A.checkNotNullParameter(charSequence0, "separator");
        A.checkNotNullParameter(charSequence1, "prefix");
        A.checkNotNullParameter(charSequence2, "postfix");
        A.checkNotNullParameter(charSequence3, "truncated");
        appendable0.append(charSequence1);
        int v2 = 0;
        for(int v1 = 0; v1 < arr_z.length; ++v1) {
            boolean z = arr_z[v1];
            ++v2;
            if(v2 > 1) {
                appendable0.append(charSequence0);
            }
            if(v >= 0 && v2 > v) {
                break;
            }
            if(l0 == null) {
                appendable0.append(String.valueOf(z));
            }
            else {
                appendable0.append(((CharSequence)l0.invoke(Boolean.valueOf(z))));
            }
        }
        if(v >= 0 && v2 > v) {
            appendable0.append(charSequence3);
        }
        appendable0.append(charSequence2);
        return appendable0;
    }

    public static Appendable joinTo$default(byte[] arr_b, Appendable appendable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0, int v1, Object object0) {
        CharSequence charSequence4 = (v1 & 2) == 0 ? charSequence0 : ", ";
        CharSequence charSequence5 = "";
        CharSequence charSequence6 = (v1 & 4) == 0 ? charSequence1 : "";
        if((v1 & 8) == 0) {
            charSequence5 = charSequence2;
        }
        int v2 = (v1 & 16) == 0 ? v : -1;
        if((v1 & 0x20) != 0) {
            return (v1 & 0x40) == 0 ? b0.joinTo(arr_b, appendable0, charSequence4, charSequence6, charSequence5, v2, "...", l0) : b0.joinTo(arr_b, appendable0, charSequence4, charSequence6, charSequence5, v2, "...", null);
        }
        return (v1 & 0x40) == 0 ? b0.joinTo(arr_b, appendable0, charSequence4, charSequence6, charSequence5, v2, charSequence3, l0) : b0.joinTo(arr_b, appendable0, charSequence4, charSequence6, charSequence5, v2, charSequence3, null);
    }

    public static Appendable joinTo$default(char[] arr_c, Appendable appendable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0, int v1, Object object0) {
        CharSequence charSequence4 = (v1 & 2) == 0 ? charSequence0 : ", ";
        CharSequence charSequence5 = "";
        CharSequence charSequence6 = (v1 & 4) == 0 ? charSequence1 : "";
        if((v1 & 8) == 0) {
            charSequence5 = charSequence2;
        }
        int v2 = (v1 & 16) == 0 ? v : -1;
        if((v1 & 0x20) != 0) {
            return (v1 & 0x40) == 0 ? b0.joinTo(arr_c, appendable0, charSequence4, charSequence6, charSequence5, v2, "...", l0) : b0.joinTo(arr_c, appendable0, charSequence4, charSequence6, charSequence5, v2, "...", null);
        }
        return (v1 & 0x40) == 0 ? b0.joinTo(arr_c, appendable0, charSequence4, charSequence6, charSequence5, v2, charSequence3, l0) : b0.joinTo(arr_c, appendable0, charSequence4, charSequence6, charSequence5, v2, charSequence3, null);
    }

    public static Appendable joinTo$default(double[] arr_f, Appendable appendable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0, int v1, Object object0) {
        CharSequence charSequence4 = (v1 & 2) == 0 ? charSequence0 : ", ";
        CharSequence charSequence5 = "";
        CharSequence charSequence6 = (v1 & 4) == 0 ? charSequence1 : "";
        if((v1 & 8) == 0) {
            charSequence5 = charSequence2;
        }
        int v2 = (v1 & 16) == 0 ? v : -1;
        if((v1 & 0x20) != 0) {
            return (v1 & 0x40) == 0 ? b0.joinTo(arr_f, appendable0, charSequence4, charSequence6, charSequence5, v2, "...", l0) : b0.joinTo(arr_f, appendable0, charSequence4, charSequence6, charSequence5, v2, "...", null);
        }
        return (v1 & 0x40) == 0 ? b0.joinTo(arr_f, appendable0, charSequence4, charSequence6, charSequence5, v2, charSequence3, l0) : b0.joinTo(arr_f, appendable0, charSequence4, charSequence6, charSequence5, v2, charSequence3, null);
    }

    public static Appendable joinTo$default(float[] arr_f, Appendable appendable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0, int v1, Object object0) {
        CharSequence charSequence4 = (v1 & 2) == 0 ? charSequence0 : ", ";
        CharSequence charSequence5 = "";
        CharSequence charSequence6 = (v1 & 4) == 0 ? charSequence1 : "";
        if((v1 & 8) == 0) {
            charSequence5 = charSequence2;
        }
        int v2 = (v1 & 16) == 0 ? v : -1;
        if((v1 & 0x20) != 0) {
            return (v1 & 0x40) == 0 ? b0.joinTo(arr_f, appendable0, charSequence4, charSequence6, charSequence5, v2, "...", l0) : b0.joinTo(arr_f, appendable0, charSequence4, charSequence6, charSequence5, v2, "...", null);
        }
        return (v1 & 0x40) == 0 ? b0.joinTo(arr_f, appendable0, charSequence4, charSequence6, charSequence5, v2, charSequence3, l0) : b0.joinTo(arr_f, appendable0, charSequence4, charSequence6, charSequence5, v2, charSequence3, null);
    }

    public static Appendable joinTo$default(int[] arr_v, Appendable appendable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0, int v1, Object object0) {
        CharSequence charSequence4 = (v1 & 2) == 0 ? charSequence0 : ", ";
        CharSequence charSequence5 = "";
        CharSequence charSequence6 = (v1 & 4) == 0 ? charSequence1 : "";
        if((v1 & 8) == 0) {
            charSequence5 = charSequence2;
        }
        int v2 = (v1 & 16) == 0 ? v : -1;
        if((v1 & 0x20) != 0) {
            return (v1 & 0x40) == 0 ? b0.joinTo(arr_v, appendable0, charSequence4, charSequence6, charSequence5, v2, "...", l0) : b0.joinTo(arr_v, appendable0, charSequence4, charSequence6, charSequence5, v2, "...", null);
        }
        return (v1 & 0x40) == 0 ? b0.joinTo(arr_v, appendable0, charSequence4, charSequence6, charSequence5, v2, charSequence3, l0) : b0.joinTo(arr_v, appendable0, charSequence4, charSequence6, charSequence5, v2, charSequence3, null);
    }

    public static Appendable joinTo$default(long[] arr_v, Appendable appendable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0, int v1, Object object0) {
        CharSequence charSequence4 = (v1 & 2) == 0 ? charSequence0 : ", ";
        CharSequence charSequence5 = "";
        CharSequence charSequence6 = (v1 & 4) == 0 ? charSequence1 : "";
        if((v1 & 8) == 0) {
            charSequence5 = charSequence2;
        }
        int v2 = (v1 & 16) == 0 ? v : -1;
        if((v1 & 0x20) != 0) {
            return (v1 & 0x40) == 0 ? b0.joinTo(arr_v, appendable0, charSequence4, charSequence6, charSequence5, v2, "...", l0) : b0.joinTo(arr_v, appendable0, charSequence4, charSequence6, charSequence5, v2, "...", null);
        }
        return (v1 & 0x40) == 0 ? b0.joinTo(arr_v, appendable0, charSequence4, charSequence6, charSequence5, v2, charSequence3, l0) : b0.joinTo(arr_v, appendable0, charSequence4, charSequence6, charSequence5, v2, charSequence3, null);
    }

    public static Appendable joinTo$default(Object[] arr_object, Appendable appendable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0, int v1, Object object0) {
        CharSequence charSequence4 = (v1 & 2) == 0 ? charSequence0 : ", ";
        CharSequence charSequence5 = "";
        CharSequence charSequence6 = (v1 & 4) == 0 ? charSequence1 : "";
        if((v1 & 8) == 0) {
            charSequence5 = charSequence2;
        }
        int v2 = (v1 & 16) == 0 ? v : -1;
        if((v1 & 0x20) != 0) {
            return (v1 & 0x40) == 0 ? b0.joinTo(arr_object, appendable0, charSequence4, charSequence6, charSequence5, v2, "...", l0) : b0.joinTo(arr_object, appendable0, charSequence4, charSequence6, charSequence5, v2, "...", null);
        }
        return (v1 & 0x40) == 0 ? b0.joinTo(arr_object, appendable0, charSequence4, charSequence6, charSequence5, v2, charSequence3, l0) : b0.joinTo(arr_object, appendable0, charSequence4, charSequence6, charSequence5, v2, charSequence3, null);
    }

    public static Appendable joinTo$default(short[] arr_v, Appendable appendable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0, int v1, Object object0) {
        CharSequence charSequence4 = (v1 & 2) == 0 ? charSequence0 : ", ";
        CharSequence charSequence5 = "";
        CharSequence charSequence6 = (v1 & 4) == 0 ? charSequence1 : "";
        if((v1 & 8) == 0) {
            charSequence5 = charSequence2;
        }
        int v2 = (v1 & 16) == 0 ? v : -1;
        if((v1 & 0x20) != 0) {
            return (v1 & 0x40) == 0 ? b0.joinTo(arr_v, appendable0, charSequence4, charSequence6, charSequence5, v2, "...", l0) : b0.joinTo(arr_v, appendable0, charSequence4, charSequence6, charSequence5, v2, "...", null);
        }
        return (v1 & 0x40) == 0 ? b0.joinTo(arr_v, appendable0, charSequence4, charSequence6, charSequence5, v2, charSequence3, l0) : b0.joinTo(arr_v, appendable0, charSequence4, charSequence6, charSequence5, v2, charSequence3, null);
    }

    public static Appendable joinTo$default(boolean[] arr_z, Appendable appendable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0, int v1, Object object0) {
        CharSequence charSequence4 = (v1 & 2) == 0 ? charSequence0 : ", ";
        CharSequence charSequence5 = "";
        CharSequence charSequence6 = (v1 & 4) == 0 ? charSequence1 : "";
        if((v1 & 8) == 0) {
            charSequence5 = charSequence2;
        }
        int v2 = (v1 & 16) == 0 ? v : -1;
        if((v1 & 0x20) != 0) {
            return (v1 & 0x40) == 0 ? b0.joinTo(arr_z, appendable0, charSequence4, charSequence6, charSequence5, v2, "...", l0) : b0.joinTo(arr_z, appendable0, charSequence4, charSequence6, charSequence5, v2, "...", null);
        }
        return (v1 & 0x40) == 0 ? b0.joinTo(arr_z, appendable0, charSequence4, charSequence6, charSequence5, v2, charSequence3, l0) : b0.joinTo(arr_z, appendable0, charSequence4, charSequence6, charSequence5, v2, charSequence3, null);
    }

    public static final String joinToString(byte[] arr_b, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(charSequence0, "separator");
        A.checkNotNullParameter(charSequence1, "prefix");
        A.checkNotNullParameter(charSequence2, "postfix");
        A.checkNotNullParameter(charSequence3, "truncated");
        return ((StringBuilder)b0.joinTo(arr_b, new StringBuilder(), charSequence0, charSequence1, charSequence2, v, charSequence3, l0)).toString();
    }

    public static final String joinToString(char[] arr_c, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(charSequence0, "separator");
        A.checkNotNullParameter(charSequence1, "prefix");
        A.checkNotNullParameter(charSequence2, "postfix");
        A.checkNotNullParameter(charSequence3, "truncated");
        return ((StringBuilder)b0.joinTo(arr_c, new StringBuilder(), charSequence0, charSequence1, charSequence2, v, charSequence3, l0)).toString();
    }

    public static final String joinToString(double[] arr_f, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(charSequence0, "separator");
        A.checkNotNullParameter(charSequence1, "prefix");
        A.checkNotNullParameter(charSequence2, "postfix");
        A.checkNotNullParameter(charSequence3, "truncated");
        return ((StringBuilder)b0.joinTo(arr_f, new StringBuilder(), charSequence0, charSequence1, charSequence2, v, charSequence3, l0)).toString();
    }

    public static final String joinToString(float[] arr_f, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(charSequence0, "separator");
        A.checkNotNullParameter(charSequence1, "prefix");
        A.checkNotNullParameter(charSequence2, "postfix");
        A.checkNotNullParameter(charSequence3, "truncated");
        return ((StringBuilder)b0.joinTo(arr_f, new StringBuilder(), charSequence0, charSequence1, charSequence2, v, charSequence3, l0)).toString();
    }

    public static final String joinToString(int[] arr_v, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(charSequence0, "separator");
        A.checkNotNullParameter(charSequence1, "prefix");
        A.checkNotNullParameter(charSequence2, "postfix");
        A.checkNotNullParameter(charSequence3, "truncated");
        return ((StringBuilder)b0.joinTo(arr_v, new StringBuilder(), charSequence0, charSequence1, charSequence2, v, charSequence3, l0)).toString();
    }

    public static final String joinToString(long[] arr_v, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(charSequence0, "separator");
        A.checkNotNullParameter(charSequence1, "prefix");
        A.checkNotNullParameter(charSequence2, "postfix");
        A.checkNotNullParameter(charSequence3, "truncated");
        return ((StringBuilder)b0.joinTo(arr_v, new StringBuilder(), charSequence0, charSequence1, charSequence2, v, charSequence3, l0)).toString();
    }

    public static final String joinToString(Object[] arr_object, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(charSequence0, "separator");
        A.checkNotNullParameter(charSequence1, "prefix");
        A.checkNotNullParameter(charSequence2, "postfix");
        A.checkNotNullParameter(charSequence3, "truncated");
        return ((StringBuilder)b0.joinTo(arr_object, new StringBuilder(), charSequence0, charSequence1, charSequence2, v, charSequence3, l0)).toString();
    }

    public static final String joinToString(short[] arr_v, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(charSequence0, "separator");
        A.checkNotNullParameter(charSequence1, "prefix");
        A.checkNotNullParameter(charSequence2, "postfix");
        A.checkNotNullParameter(charSequence3, "truncated");
        return ((StringBuilder)b0.joinTo(arr_v, new StringBuilder(), charSequence0, charSequence1, charSequence2, v, charSequence3, l0)).toString();
    }

    public static final String joinToString(boolean[] arr_z, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(charSequence0, "separator");
        A.checkNotNullParameter(charSequence1, "prefix");
        A.checkNotNullParameter(charSequence2, "postfix");
        A.checkNotNullParameter(charSequence3, "truncated");
        return ((StringBuilder)b0.joinTo(arr_z, new StringBuilder(), charSequence0, charSequence1, charSequence2, v, charSequence3, l0)).toString();
    }

    public static String joinToString$default(byte[] arr_b, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            charSequence0 = ", ";
        }
        CharSequence charSequence4 = "";
        CharSequence charSequence5 = (v1 & 2) == 0 ? charSequence1 : "";
        if((v1 & 4) == 0) {
            charSequence4 = charSequence2;
        }
        if((v1 & 8) != 0) {
            v = -1;
        }
        if((v1 & 16) != 0) {
            charSequence3 = "...";
        }
        if((v1 & 0x20) != 0) {
            l0 = null;
        }
        return b0.joinToString(arr_b, charSequence0, charSequence5, charSequence4, v, charSequence3, l0);
    }

    public static String joinToString$default(char[] arr_c, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            charSequence0 = ", ";
        }
        CharSequence charSequence4 = "";
        CharSequence charSequence5 = (v1 & 2) == 0 ? charSequence1 : "";
        if((v1 & 4) == 0) {
            charSequence4 = charSequence2;
        }
        if((v1 & 8) != 0) {
            v = -1;
        }
        if((v1 & 16) != 0) {
            charSequence3 = "...";
        }
        if((v1 & 0x20) != 0) {
            l0 = null;
        }
        return b0.joinToString(arr_c, charSequence0, charSequence5, charSequence4, v, charSequence3, l0);
    }

    public static String joinToString$default(double[] arr_f, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            charSequence0 = ", ";
        }
        CharSequence charSequence4 = "";
        CharSequence charSequence5 = (v1 & 2) == 0 ? charSequence1 : "";
        if((v1 & 4) == 0) {
            charSequence4 = charSequence2;
        }
        if((v1 & 8) != 0) {
            v = -1;
        }
        if((v1 & 16) != 0) {
            charSequence3 = "...";
        }
        if((v1 & 0x20) != 0) {
            l0 = null;
        }
        return b0.joinToString(arr_f, charSequence0, charSequence5, charSequence4, v, charSequence3, l0);
    }

    public static String joinToString$default(float[] arr_f, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            charSequence0 = ", ";
        }
        CharSequence charSequence4 = "";
        CharSequence charSequence5 = (v1 & 2) == 0 ? charSequence1 : "";
        if((v1 & 4) == 0) {
            charSequence4 = charSequence2;
        }
        if((v1 & 8) != 0) {
            v = -1;
        }
        if((v1 & 16) != 0) {
            charSequence3 = "...";
        }
        if((v1 & 0x20) != 0) {
            l0 = null;
        }
        return b0.joinToString(arr_f, charSequence0, charSequence5, charSequence4, v, charSequence3, l0);
    }

    public static String joinToString$default(int[] arr_v, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            charSequence0 = ", ";
        }
        CharSequence charSequence4 = "";
        CharSequence charSequence5 = (v1 & 2) == 0 ? charSequence1 : "";
        if((v1 & 4) == 0) {
            charSequence4 = charSequence2;
        }
        if((v1 & 8) != 0) {
            v = -1;
        }
        if((v1 & 16) != 0) {
            charSequence3 = "...";
        }
        if((v1 & 0x20) != 0) {
            l0 = null;
        }
        return b0.joinToString(arr_v, charSequence0, charSequence5, charSequence4, v, charSequence3, l0);
    }

    public static String joinToString$default(long[] arr_v, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            charSequence0 = ", ";
        }
        CharSequence charSequence4 = "";
        CharSequence charSequence5 = (v1 & 2) == 0 ? charSequence1 : "";
        if((v1 & 4) == 0) {
            charSequence4 = charSequence2;
        }
        if((v1 & 8) != 0) {
            v = -1;
        }
        if((v1 & 16) != 0) {
            charSequence3 = "...";
        }
        if((v1 & 0x20) != 0) {
            l0 = null;
        }
        return b0.joinToString(arr_v, charSequence0, charSequence5, charSequence4, v, charSequence3, l0);
    }

    public static String joinToString$default(Object[] arr_object, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            charSequence0 = ", ";
        }
        CharSequence charSequence4 = "";
        CharSequence charSequence5 = (v1 & 2) == 0 ? charSequence1 : "";
        if((v1 & 4) == 0) {
            charSequence4 = charSequence2;
        }
        if((v1 & 8) != 0) {
            v = -1;
        }
        if((v1 & 16) != 0) {
            charSequence3 = "...";
        }
        if((v1 & 0x20) != 0) {
            l0 = null;
        }
        return b0.joinToString(arr_object, charSequence0, charSequence5, charSequence4, v, charSequence3, l0);
    }

    public static String joinToString$default(short[] arr_v, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            charSequence0 = ", ";
        }
        CharSequence charSequence4 = "";
        CharSequence charSequence5 = (v1 & 2) == 0 ? charSequence1 : "";
        if((v1 & 4) == 0) {
            charSequence4 = charSequence2;
        }
        if((v1 & 8) != 0) {
            v = -1;
        }
        if((v1 & 16) != 0) {
            charSequence3 = "...";
        }
        if((v1 & 0x20) != 0) {
            l0 = null;
        }
        return b0.joinToString(arr_v, charSequence0, charSequence5, charSequence4, v, charSequence3, l0);
    }

    public static String joinToString$default(boolean[] arr_z, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            charSequence0 = ", ";
        }
        CharSequence charSequence4 = "";
        CharSequence charSequence5 = (v1 & 2) == 0 ? charSequence1 : "";
        if((v1 & 4) == 0) {
            charSequence4 = charSequence2;
        }
        if((v1 & 8) != 0) {
            v = -1;
        }
        if((v1 & 16) != 0) {
            charSequence3 = "...";
        }
        if((v1 & 0x20) != 0) {
            l0 = null;
        }
        return b0.joinToString(arr_z, charSequence0, charSequence5, charSequence4, v, charSequence3, l0);
    }

    public static final byte last(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        if(arr_b.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_b[b0.getLastIndex(arr_b)];
    }

    public static final byte last(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = arr_b.length - 1;
        if(v >= 0) {
            while(true) {
                byte b = arr_b[v];
                if(((Boolean)l0.invoke(b)).booleanValue()) {
                    return b;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final char last(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        if(arr_c.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_c[b0.getLastIndex(arr_c)];
    }

    public static final char last(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = arr_c.length - 1;
        if(v >= 0) {
            while(true) {
                char c = arr_c[v];
                if(((Boolean)l0.invoke(Character.valueOf(c))).booleanValue()) {
                    return c;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final double last(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(arr_f.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_f[b0.getLastIndex(arr_f)];
    }

    public static final double last(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = arr_f.length - 1;
        if(v >= 0) {
            while(true) {
                double f = arr_f[v];
                if(((Boolean)l0.invoke(f)).booleanValue()) {
                    return f;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final float last(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(arr_f.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_f[b0.getLastIndex(arr_f)];
    }

    public static final float last(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = arr_f.length - 1;
        if(v >= 0) {
            while(true) {
                float f = arr_f[v];
                if(((Boolean)l0.invoke(f)).booleanValue()) {
                    return f;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final int last(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_v[b0.getLastIndex(arr_v)];
    }

    public static final int last(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = arr_v.length - 1;
        if(v >= 0) {
            while(true) {
                int v1 = arr_v[v];
                if(((Boolean)l0.invoke(v1)).booleanValue()) {
                    return v1;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final long last(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_v[b0.getLastIndex(arr_v)];
    }

    public static final long last(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = arr_v.length - 1;
        if(v >= 0) {
            while(true) {
                long v1 = arr_v[v];
                if(((Boolean)l0.invoke(v1)).booleanValue()) {
                    return v1;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static Object last(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "<this>");
        if(arr_object.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_object[b0.getLastIndex(arr_object)];
    }

    public static final Object last(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = arr_object.length - 1;
        if(v >= 0) {
            while(true) {
                Object object0 = arr_object[v];
                if(((Boolean)l0.invoke(object0)).booleanValue()) {
                    return object0;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final short last(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_v[b0.getLastIndex(arr_v)];
    }

    public static final short last(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = arr_v.length - 1;
        if(v >= 0) {
            while(true) {
                short v1 = arr_v[v];
                if(((Boolean)l0.invoke(v1)).booleanValue()) {
                    return v1;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final boolean last(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "<this>");
        if(arr_z.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_z[b0.getLastIndex(arr_z)];
    }

    public static final boolean last(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = arr_z.length - 1;
        if(v >= 0) {
            while(true) {
                boolean z = arr_z[v];
                if(((Boolean)l0.invoke(Boolean.valueOf(z))).booleanValue()) {
                    return z;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static int lastIndexOf(byte[] arr_b, byte b) {
        A.checkNotNullParameter(arr_b, "<this>");
        int v = arr_b.length - 1;
        if(v >= 0) {
            while(true) {
                if(b == arr_b[v]) {
                    return v;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        return -1;
    }

    public static final int lastIndexOf(char[] arr_c, char c) {
        A.checkNotNullParameter(arr_c, "<this>");
        int v = arr_c.length - 1;
        if(v >= 0) {
            while(true) {
                if(c == arr_c[v]) {
                    return v;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        return -1;
    }

    @f
    public static final int lastIndexOf(double[] arr_f, double f) {
        A.checkNotNullParameter(arr_f, "<this>");
        int v = arr_f.length - 1;
        if(v >= 0) {
            while(true) {
                if(f == arr_f[v]) {
                    return v;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        return -1;
    }

    @f
    public static final int lastIndexOf(float[] arr_f, float f) {
        A.checkNotNullParameter(arr_f, "<this>");
        int v = arr_f.length - 1;
        if(v >= 0) {
            while(true) {
                if(f == arr_f[v]) {
                    return v;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        return -1;
    }

    public static int lastIndexOf(int[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "<this>");
        int v1 = arr_v.length - 1;
        if(v1 >= 0) {
            while(true) {
                if(v == arr_v[v1]) {
                    return v1;
                }
                if(v1 - 1 < 0) {
                    break;
                }
                --v1;
            }
        }
        return -1;
    }

    public static int lastIndexOf(long[] arr_v, long v) {
        A.checkNotNullParameter(arr_v, "<this>");
        int v1 = arr_v.length - 1;
        if(v1 >= 0) {
            while(true) {
                if(v == arr_v[v1]) {
                    return v1;
                }
                if(v1 - 1 < 0) {
                    break;
                }
                --v1;
            }
        }
        return -1;
    }

    public static int lastIndexOf(Object[] arr_object, Object object0) {
        A.checkNotNullParameter(arr_object, "<this>");
        if(object0 == null) {
            int v = arr_object.length - 1;
            if(v >= 0) {
                while(true) {
                    if(arr_object[v] == null) {
                        return v;
                    }
                    if(v - 1 < 0) {
                        break;
                    }
                    --v;
                }
            }
        }
        else {
            int v1 = arr_object.length - 1;
            if(v1 >= 0) {
                while(true) {
                    if(A.areEqual(object0, arr_object[v1])) {
                        return v1;
                    }
                    if(v1 - 1 < 0) {
                        break;
                    }
                    --v1;
                }
            }
        }
        return -1;
    }

    public static int lastIndexOf(short[] arr_v, short v) {
        A.checkNotNullParameter(arr_v, "<this>");
        int v1 = arr_v.length - 1;
        if(v1 >= 0) {
            while(true) {
                if(v == arr_v[v1]) {
                    return v1;
                }
                if(v1 - 1 < 0) {
                    break;
                }
                --v1;
            }
        }
        return -1;
    }

    public static final int lastIndexOf(boolean[] arr_z, boolean z) {
        A.checkNotNullParameter(arr_z, "<this>");
        int v = arr_z.length - 1;
        if(v >= 0) {
            while(true) {
                if(z == arr_z[v]) {
                    return v;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        return -1;
    }

    public static final Boolean lastOrNull(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "<this>");
        return arr_z.length == 0 ? null : Boolean.valueOf(arr_z[arr_z.length - 1]);
    }

    public static final Boolean lastOrNull(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = arr_z.length - 1;
        if(v >= 0) {
            while(true) {
                boolean z = arr_z[v];
                if(((Boolean)l0.invoke(Boolean.valueOf(z))).booleanValue()) {
                    return Boolean.valueOf(z);
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        return null;
    }

    public static final Byte lastOrNull(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        return arr_b.length == 0 ? null : ((byte)arr_b[arr_b.length - 1]);
    }

    public static final Byte lastOrNull(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = arr_b.length - 1;
        if(v >= 0) {
            while(true) {
                int v1 = arr_b[v];
                if(((Boolean)l0.invoke(((byte)v1))).booleanValue()) {
                    return (byte)v1;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        return null;
    }

    public static final Character lastOrNull(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        return arr_c.length == 0 ? null : Character.valueOf(arr_c[arr_c.length - 1]);
    }

    public static final Character lastOrNull(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = arr_c.length - 1;
        if(v >= 0) {
            while(true) {
                int v1 = arr_c[v];
                if(((Boolean)l0.invoke(Character.valueOf(((char)v1)))).booleanValue()) {
                    return Character.valueOf(((char)v1));
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        return null;
    }

    public static final Double lastOrNull(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return arr_f.length == 0 ? null : ((double)arr_f[arr_f.length - 1]);
    }

    public static final Double lastOrNull(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = arr_f.length - 1;
        if(v >= 0) {
            while(true) {
                double f = arr_f[v];
                if(((Boolean)l0.invoke(f)).booleanValue()) {
                    return f;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        return null;
    }

    public static final Float lastOrNull(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return arr_f.length == 0 ? null : ((float)arr_f[arr_f.length - 1]);
    }

    public static final Float lastOrNull(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = arr_f.length - 1;
        if(v >= 0) {
            while(true) {
                float f = arr_f[v];
                if(((Boolean)l0.invoke(f)).booleanValue()) {
                    return f;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        return null;
    }

    public static final Integer lastOrNull(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return arr_v.length == 0 ? null : ((int)arr_v[arr_v.length - 1]);
    }

    public static final Integer lastOrNull(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = arr_v.length - 1;
        if(v >= 0) {
            while(true) {
                int v1 = arr_v[v];
                if(((Boolean)l0.invoke(v1)).booleanValue()) {
                    return v1;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        return null;
    }

    public static final Long lastOrNull(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return arr_v.length == 0 ? null : ((long)arr_v[arr_v.length - 1]);
    }

    public static final Long lastOrNull(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = arr_v.length - 1;
        if(v >= 0) {
            while(true) {
                long v1 = arr_v[v];
                if(((Boolean)l0.invoke(v1)).booleanValue()) {
                    return v1;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        return null;
    }

    public static Object lastOrNull(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "<this>");
        return arr_object.length == 0 ? null : arr_object[arr_object.length - 1];
    }

    public static final Object lastOrNull(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = arr_object.length - 1;
        if(v >= 0) {
            while(true) {
                Object object0 = arr_object[v];
                if(((Boolean)l0.invoke(object0)).booleanValue()) {
                    return object0;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        return null;
    }

    public static final Short lastOrNull(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return arr_v.length == 0 ? null : ((short)arr_v[arr_v.length - 1]);
    }

    public static final Short lastOrNull(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = arr_v.length - 1;
        if(v >= 0) {
            while(true) {
                int v1 = arr_v[v];
                if(((Boolean)l0.invoke(((short)v1))).booleanValue()) {
                    return (short)v1;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        return null;
    }

    public static final List map(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "transform");
        List list0 = new ArrayList(arr_b.length);
        for(int v = 0; v < arr_b.length; ++v) {
            list0.add(l0.invoke(((byte)arr_b[v])));
        }
        return list0;
    }

    public static final List map(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "transform");
        List list0 = new ArrayList(arr_c.length);
        for(int v = 0; v < arr_c.length; ++v) {
            list0.add(l0.invoke(Character.valueOf(arr_c[v])));
        }
        return list0;
    }

    public static final List map(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "transform");
        List list0 = new ArrayList(arr_f.length);
        for(int v = 0; v < arr_f.length; ++v) {
            list0.add(l0.invoke(((double)arr_f[v])));
        }
        return list0;
    }

    public static final List map(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "transform");
        List list0 = new ArrayList(arr_f.length);
        for(int v = 0; v < arr_f.length; ++v) {
            list0.add(l0.invoke(((float)arr_f[v])));
        }
        return list0;
    }

    public static final List map(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "transform");
        List list0 = new ArrayList(arr_v.length);
        for(int v = 0; v < arr_v.length; ++v) {
            list0.add(l0.invoke(((int)arr_v[v])));
        }
        return list0;
    }

    public static final List map(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "transform");
        List list0 = new ArrayList(arr_v.length);
        for(int v = 0; v < arr_v.length; ++v) {
            list0.add(l0.invoke(((long)arr_v[v])));
        }
        return list0;
    }

    public static List map(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "transform");
        List list0 = new ArrayList(arr_object.length);
        for(int v = 0; v < arr_object.length; ++v) {
            list0.add(l0.invoke(arr_object[v]));
        }
        return list0;
    }

    public static final List map(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "transform");
        List list0 = new ArrayList(arr_v.length);
        for(int v = 0; v < arr_v.length; ++v) {
            list0.add(l0.invoke(((short)arr_v[v])));
        }
        return list0;
    }

    public static final List map(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "transform");
        List list0 = new ArrayList(arr_z.length);
        for(int v = 0; v < arr_z.length; ++v) {
            list0.add(l0.invoke(Boolean.valueOf(arr_z[v])));
        }
        return list0;
    }

    public static final List mapIndexed(byte[] arr_b, p p0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(p0, "transform");
        List list0 = new ArrayList(arr_b.length);
        int v = 0;
        for(int v1 = 0; v < arr_b.length; ++v1) {
            list0.add(p0.invoke(v1, ((byte)arr_b[v])));
            ++v;
        }
        return list0;
    }

    public static final List mapIndexed(char[] arr_c, p p0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(p0, "transform");
        List list0 = new ArrayList(arr_c.length);
        int v = 0;
        for(int v1 = 0; v < arr_c.length; ++v1) {
            list0.add(p0.invoke(v1, Character.valueOf(arr_c[v])));
            ++v;
        }
        return list0;
    }

    public static final List mapIndexed(double[] arr_f, p p0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(p0, "transform");
        List list0 = new ArrayList(arr_f.length);
        int v = 0;
        for(int v1 = 0; v < arr_f.length; ++v1) {
            list0.add(p0.invoke(v1, ((double)arr_f[v])));
            ++v;
        }
        return list0;
    }

    public static final List mapIndexed(float[] arr_f, p p0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(p0, "transform");
        List list0 = new ArrayList(arr_f.length);
        int v = 0;
        for(int v1 = 0; v < arr_f.length; ++v1) {
            list0.add(p0.invoke(v1, ((float)arr_f[v])));
            ++v;
        }
        return list0;
    }

    public static final List mapIndexed(int[] arr_v, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(p0, "transform");
        List list0 = new ArrayList(arr_v.length);
        int v = 0;
        for(int v1 = 0; v < arr_v.length; ++v1) {
            list0.add(p0.invoke(v1, ((int)arr_v[v])));
            ++v;
        }
        return list0;
    }

    public static final List mapIndexed(long[] arr_v, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(p0, "transform");
        List list0 = new ArrayList(arr_v.length);
        int v = 0;
        for(int v1 = 0; v < arr_v.length; ++v1) {
            list0.add(p0.invoke(v1, ((long)arr_v[v])));
            ++v;
        }
        return list0;
    }

    public static final List mapIndexed(Object[] arr_object, p p0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(p0, "transform");
        List list0 = new ArrayList(arr_object.length);
        int v = 0;
        for(int v1 = 0; v < arr_object.length; ++v1) {
            list0.add(p0.invoke(v1, arr_object[v]));
            ++v;
        }
        return list0;
    }

    public static final List mapIndexed(short[] arr_v, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(p0, "transform");
        List list0 = new ArrayList(arr_v.length);
        int v = 0;
        for(int v1 = 0; v < arr_v.length; ++v1) {
            list0.add(p0.invoke(v1, ((short)arr_v[v])));
            ++v;
        }
        return list0;
    }

    public static final List mapIndexed(boolean[] arr_z, p p0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(p0, "transform");
        List list0 = new ArrayList(arr_z.length);
        int v = 0;
        for(int v1 = 0; v < arr_z.length; ++v1) {
            list0.add(p0.invoke(v1, Boolean.valueOf(arr_z[v])));
            ++v;
        }
        return list0;
    }

    public static final List mapIndexedNotNull(Object[] arr_object, p p0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(p0, "transform");
        List list0 = new ArrayList();
        int v = 0;
        for(int v1 = 0; v < arr_object.length; ++v1) {
            Object object0 = p0.invoke(v1, arr_object[v]);
            if(object0 != null) {
                list0.add(object0);
            }
            ++v;
        }
        return list0;
    }

    public static final Collection mapIndexedNotNullTo(Object[] arr_object, Collection collection0, p p0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(p0, "transform");
        int v = 0;
        for(int v1 = 0; v < arr_object.length; ++v1) {
            Object object0 = p0.invoke(v1, arr_object[v]);
            if(object0 != null) {
                collection0.add(object0);
            }
            ++v;
        }
        return collection0;
    }

    public static final Collection mapIndexedTo(byte[] arr_b, Collection collection0, p p0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(p0, "transform");
        int v = 0;
        for(int v1 = 0; v < arr_b.length; ++v1) {
            collection0.add(p0.invoke(v1, ((byte)arr_b[v])));
            ++v;
        }
        return collection0;
    }

    public static final Collection mapIndexedTo(char[] arr_c, Collection collection0, p p0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(p0, "transform");
        int v = 0;
        for(int v1 = 0; v < arr_c.length; ++v1) {
            collection0.add(p0.invoke(v1, Character.valueOf(arr_c[v])));
            ++v;
        }
        return collection0;
    }

    public static final Collection mapIndexedTo(double[] arr_f, Collection collection0, p p0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(p0, "transform");
        int v = 0;
        for(int v1 = 0; v < arr_f.length; ++v1) {
            collection0.add(p0.invoke(v1, ((double)arr_f[v])));
            ++v;
        }
        return collection0;
    }

    public static final Collection mapIndexedTo(float[] arr_f, Collection collection0, p p0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(p0, "transform");
        int v = 0;
        for(int v1 = 0; v < arr_f.length; ++v1) {
            collection0.add(p0.invoke(v1, ((float)arr_f[v])));
            ++v;
        }
        return collection0;
    }

    public static final Collection mapIndexedTo(int[] arr_v, Collection collection0, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(p0, "transform");
        int v = 0;
        for(int v1 = 0; v < arr_v.length; ++v1) {
            collection0.add(p0.invoke(v1, ((int)arr_v[v])));
            ++v;
        }
        return collection0;
    }

    public static final Collection mapIndexedTo(long[] arr_v, Collection collection0, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(p0, "transform");
        int v = 0;
        for(int v1 = 0; v < arr_v.length; ++v1) {
            collection0.add(p0.invoke(v1, ((long)arr_v[v])));
            ++v;
        }
        return collection0;
    }

    public static final Collection mapIndexedTo(Object[] arr_object, Collection collection0, p p0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(p0, "transform");
        int v = 0;
        for(int v1 = 0; v < arr_object.length; ++v1) {
            collection0.add(p0.invoke(v1, arr_object[v]));
            ++v;
        }
        return collection0;
    }

    public static final Collection mapIndexedTo(short[] arr_v, Collection collection0, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(p0, "transform");
        int v = 0;
        for(int v1 = 0; v < arr_v.length; ++v1) {
            collection0.add(p0.invoke(v1, ((short)arr_v[v])));
            ++v;
        }
        return collection0;
    }

    public static final Collection mapIndexedTo(boolean[] arr_z, Collection collection0, p p0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(p0, "transform");
        int v = 0;
        for(int v1 = 0; v < arr_z.length; ++v1) {
            collection0.add(p0.invoke(v1, Boolean.valueOf(arr_z[v])));
            ++v;
        }
        return collection0;
    }

    public static final List mapNotNull(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "transform");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = l0.invoke(arr_object[v]);
            if(object0 != null) {
                list0.add(object0);
            }
        }
        return list0;
    }

    public static final Collection mapNotNullTo(Object[] arr_object, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = l0.invoke(arr_object[v]);
            if(object0 != null) {
                collection0.add(object0);
            }
        }
        return collection0;
    }

    public static final Collection mapTo(byte[] arr_b, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_b.length; ++v) {
            collection0.add(l0.invoke(((byte)arr_b[v])));
        }
        return collection0;
    }

    public static final Collection mapTo(char[] arr_c, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_c.length; ++v) {
            collection0.add(l0.invoke(Character.valueOf(arr_c[v])));
        }
        return collection0;
    }

    public static final Collection mapTo(double[] arr_f, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_f.length; ++v) {
            collection0.add(l0.invoke(((double)arr_f[v])));
        }
        return collection0;
    }

    public static final Collection mapTo(float[] arr_f, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_f.length; ++v) {
            collection0.add(l0.invoke(((float)arr_f[v])));
        }
        return collection0;
    }

    public static final Collection mapTo(int[] arr_v, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_v.length; ++v) {
            collection0.add(l0.invoke(((int)arr_v[v])));
        }
        return collection0;
    }

    public static final Collection mapTo(long[] arr_v, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_v.length; ++v) {
            collection0.add(l0.invoke(((long)arr_v[v])));
        }
        return collection0;
    }

    public static final Collection mapTo(Object[] arr_object, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_object.length; ++v) {
            collection0.add(l0.invoke(arr_object[v]));
        }
        return collection0;
    }

    public static final Collection mapTo(short[] arr_v, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_v.length; ++v) {
            collection0.add(l0.invoke(((short)arr_v[v])));
        }
        return collection0;
    }

    public static final Collection mapTo(boolean[] arr_z, Collection collection0, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(int v = 0; v < arr_z.length; ++v) {
            collection0.add(l0.invoke(Boolean.valueOf(arr_z[v])));
        }
        return collection0;
    }

    public static final Boolean maxByOrNull(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_z.length == 0) {
            return null;
        }
        boolean z = arr_z[0];
        int v = b0.getLastIndex(arr_z);
        if(v == 0) {
            return Boolean.valueOf(z);
        }
        Comparable comparable0 = (Comparable)l0.invoke(Boolean.valueOf(z));
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                boolean z1 = arr_z[v1];
                Comparable comparable1 = (Comparable)l0.invoke(Boolean.valueOf(z1));
                if(comparable0.compareTo(comparable1) < 0) {
                    z = z1;
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    public static final Byte maxByOrNull(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_b.length == 0) {
            return null;
        }
        int v = arr_b[0];
        int v1 = b0.getLastIndex(arr_b);
        if(v1 == 0) {
            return (byte)v;
        }
        Comparable comparable0 = (Comparable)l0.invoke(((byte)v));
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_b[v2];
                Comparable comparable1 = (Comparable)l0.invoke(((byte)v3));
                if(comparable0.compareTo(comparable1) < 0) {
                    v = v3;
                    comparable0 = comparable1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return (byte)v;
    }

    public static final Character maxByOrNull(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_c.length == 0) {
            return null;
        }
        int v = arr_c[0];
        int v1 = b0.getLastIndex(arr_c);
        if(v1 == 0) {
            return Character.valueOf(((char)v));
        }
        Comparable comparable0 = (Comparable)l0.invoke(Character.valueOf(((char)v)));
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_c[v2];
                Comparable comparable1 = (Comparable)l0.invoke(Character.valueOf(((char)v3)));
                if(comparable0.compareTo(comparable1) < 0) {
                    v = v3;
                    comparable0 = comparable1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return Character.valueOf(((char)v));
    }

    public static final Double maxByOrNull(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_f.length == 0) {
            return null;
        }
        double f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(v == 0) {
            return f;
        }
        Comparable comparable0 = (Comparable)l0.invoke(f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                double f1 = arr_f[v1];
                Comparable comparable1 = (Comparable)l0.invoke(f1);
                if(comparable0.compareTo(comparable1) < 0) {
                    f = f1;
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final Float maxByOrNull(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_f.length == 0) {
            return null;
        }
        float f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(v == 0) {
            return f;
        }
        Comparable comparable0 = (Comparable)l0.invoke(f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                float f1 = arr_f[v1];
                Comparable comparable1 = (Comparable)l0.invoke(f1);
                if(comparable0.compareTo(comparable1) < 0) {
                    f = f1;
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final Integer maxByOrNull(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_v.length == 0) {
            return null;
        }
        int v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(v1 == 0) {
            return v;
        }
        Comparable comparable0 = (Comparable)l0.invoke(v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_v[v2];
                Comparable comparable1 = (Comparable)l0.invoke(v3);
                if(comparable0.compareTo(comparable1) < 0) {
                    v = v3;
                    comparable0 = comparable1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final Long maxByOrNull(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_v.length == 0) {
            return null;
        }
        long v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(v1 == 0) {
            return v;
        }
        Comparable comparable0 = (Comparable)l0.invoke(v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                long v3 = arr_v[v2];
                Comparable comparable1 = (Comparable)l0.invoke(v3);
                if(comparable0.compareTo(comparable1) < 0) {
                    v = v3;
                    comparable0 = comparable1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final Object maxByOrNull(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_object.length == 0) {
            return null;
        }
        Object object0 = arr_object[0];
        int v = b0.getLastIndex(arr_object);
        if(v == 0) {
            return object0;
        }
        Comparable comparable0 = (Comparable)l0.invoke(object0);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                Object object1 = arr_object[v1];
                Comparable comparable1 = (Comparable)l0.invoke(object1);
                if(comparable0.compareTo(comparable1) < 0) {
                    object0 = object1;
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return object0;
    }

    public static final Short maxByOrNull(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_v.length == 0) {
            return null;
        }
        int v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(v1 == 0) {
            return (short)v;
        }
        Comparable comparable0 = (Comparable)l0.invoke(((short)v));
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_v[v2];
                Comparable comparable1 = (Comparable)l0.invoke(((short)v3));
                if(comparable0.compareTo(comparable1) < 0) {
                    v = v3;
                    comparable0 = comparable1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return (short)v;
    }

    public static final byte maxByOrThrow(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_b.length == 0) {
            throw new NoSuchElementException();
        }
        byte b = arr_b[0];
        int v = b0.getLastIndex(arr_b);
        if(v == 0) {
            return b;
        }
        Comparable comparable0 = (Comparable)l0.invoke(b);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                byte b1 = arr_b[v1];
                Comparable comparable1 = (Comparable)l0.invoke(b1);
                if(comparable0.compareTo(comparable1) < 0) {
                    b = b1;
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return b;
    }

    public static final char maxByOrThrow(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_c.length == 0) {
            throw new NoSuchElementException();
        }
        char c = arr_c[0];
        int v = b0.getLastIndex(arr_c);
        if(v == 0) {
            return c;
        }
        Comparable comparable0 = (Comparable)l0.invoke(Character.valueOf(c));
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                char c1 = arr_c[v1];
                Comparable comparable1 = (Comparable)l0.invoke(Character.valueOf(c1));
                if(comparable0.compareTo(comparable1) < 0) {
                    c = c1;
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return c;
    }

    public static final double maxByOrThrow(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_f.length == 0) {
            throw new NoSuchElementException();
        }
        double f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(v == 0) {
            return f;
        }
        Comparable comparable0 = (Comparable)l0.invoke(f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                double f1 = arr_f[v1];
                Comparable comparable1 = (Comparable)l0.invoke(f1);
                if(comparable0.compareTo(comparable1) < 0) {
                    f = f1;
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final float maxByOrThrow(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_f.length == 0) {
            throw new NoSuchElementException();
        }
        float f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(v == 0) {
            return f;
        }
        Comparable comparable0 = (Comparable)l0.invoke(f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                float f1 = arr_f[v1];
                Comparable comparable1 = (Comparable)l0.invoke(f1);
                if(comparable0.compareTo(comparable1) < 0) {
                    f = f1;
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final int maxByOrThrow(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_v.length == 0) {
            throw new NoSuchElementException();
        }
        int v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(v1 == 0) {
            return v;
        }
        Comparable comparable0 = (Comparable)l0.invoke(v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_v[v2];
                Comparable comparable1 = (Comparable)l0.invoke(v3);
                if(comparable0.compareTo(comparable1) < 0) {
                    v = v3;
                    comparable0 = comparable1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final long maxByOrThrow(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_v.length == 0) {
            throw new NoSuchElementException();
        }
        long v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(v1 == 0) {
            return v;
        }
        Comparable comparable0 = (Comparable)l0.invoke(v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                long v3 = arr_v[v2];
                Comparable comparable1 = (Comparable)l0.invoke(v3);
                if(comparable0.compareTo(comparable1) < 0) {
                    v = v3;
                    comparable0 = comparable1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final Object maxByOrThrow(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_object.length == 0) {
            throw new NoSuchElementException();
        }
        Object object0 = arr_object[0];
        int v = b0.getLastIndex(arr_object);
        if(v == 0) {
            return object0;
        }
        Comparable comparable0 = (Comparable)l0.invoke(object0);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                Object object1 = arr_object[v1];
                Comparable comparable1 = (Comparable)l0.invoke(object1);
                if(comparable0.compareTo(comparable1) < 0) {
                    object0 = object1;
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return object0;
    }

    public static final short maxByOrThrow(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_v.length == 0) {
            throw new NoSuchElementException();
        }
        short v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(v1 == 0) {
            return v;
        }
        Comparable comparable0 = (Comparable)l0.invoke(v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                short v3 = arr_v[v2];
                Comparable comparable1 = (Comparable)l0.invoke(v3);
                if(comparable0.compareTo(comparable1) < 0) {
                    v = v3;
                    comparable0 = comparable1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final boolean maxByOrThrow(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_z.length == 0) {
            throw new NoSuchElementException();
        }
        boolean z = arr_z[0];
        int v = b0.getLastIndex(arr_z);
        if(v == 0) {
            return z;
        }
        Comparable comparable0 = (Comparable)l0.invoke(Boolean.valueOf(z));
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                boolean z1 = arr_z[v1];
                Comparable comparable1 = (Comparable)l0.invoke(Boolean.valueOf(z1));
                if(comparable0.compareTo(comparable1) < 0) {
                    z = z1;
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return z;
    }

    public static final Byte maxOrNull(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        if(arr_b.length == 0) {
            return null;
        }
        int v = arr_b[0];
        int v1 = b0.getLastIndex(arr_b);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_b[v2];
                if(v < v3) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return (byte)v;
    }

    public static final Character maxOrNull(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        if(arr_c.length == 0) {
            return null;
        }
        int v = arr_c[0];
        int v1 = b0.getLastIndex(arr_c);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_c[v2];
                if(A.compare(v, v3) < 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return Character.valueOf(((char)v));
    }

    public static final Comparable maxOrNull(Comparable[] arr_comparable) {
        A.checkNotNullParameter(arr_comparable, "<this>");
        if(arr_comparable.length == 0) {
            return null;
        }
        Comparable comparable0 = arr_comparable[0];
        int v = b0.getLastIndex(arr_comparable);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                Comparable comparable1 = arr_comparable[v1];
                if(comparable0.compareTo(comparable1) < 0) {
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return comparable0;
    }

    public static final Double maxOrNull(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(arr_f.length == 0) {
            return null;
        }
        double f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                f = Math.max(f, arr_f[v1]);
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final Double maxOrNull(Double[] arr_double) {
        A.checkNotNullParameter(arr_double, "<this>");
        if(arr_double.length == 0) {
            return null;
        }
        double f = (double)arr_double[0];
        int v = b0.getLastIndex(arr_double);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                f = Math.max(f, ((double)arr_double[v1]));
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final Float maxOrNull(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(arr_f.length == 0) {
            return null;
        }
        float f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                f = Math.max(f, arr_f[v1]);
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final Float maxOrNull(Float[] arr_float) {
        A.checkNotNullParameter(arr_float, "<this>");
        if(arr_float.length == 0) {
            return null;
        }
        float f = (float)arr_float[0];
        int v = b0.getLastIndex(arr_float);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                f = Math.max(f, ((float)arr_float[v1]));
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final Integer maxOrNull(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            return null;
        }
        int v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_v[v2];
                if(v < v3) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final Long maxOrNull(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            return null;
        }
        long v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                long v3 = arr_v[v2];
                if(v < v3) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final Short maxOrNull(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            return null;
        }
        int v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_v[v2];
                if(v < v3) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return (short)v;
    }

    public static final byte maxOrThrow(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        if(arr_b.length == 0) {
            throw new NoSuchElementException();
        }
        byte b = arr_b[0];
        int v = b0.getLastIndex(arr_b);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                byte b1 = arr_b[v1];
                if(b < b1) {
                    b = b1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return b;
    }

    public static final char maxOrThrow(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        if(arr_c.length == 0) {
            throw new NoSuchElementException();
        }
        char c = arr_c[0];
        int v = b0.getLastIndex(arr_c);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                char c1 = arr_c[v1];
                if(A.compare(c, c1) < 0) {
                    c = c1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return c;
    }

    public static final double maxOrThrow(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(arr_f.length == 0) {
            throw new NoSuchElementException();
        }
        double f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                f = Math.max(f, arr_f[v1]);
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final double maxOrThrow(Double[] arr_double) {
        A.checkNotNullParameter(arr_double, "<this>");
        if(arr_double.length == 0) {
            throw new NoSuchElementException();
        }
        double f = (double)arr_double[0];
        int v = b0.getLastIndex(arr_double);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                f = Math.max(f, ((double)arr_double[v1]));
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final float maxOrThrow(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(arr_f.length == 0) {
            throw new NoSuchElementException();
        }
        float f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                f = Math.max(f, arr_f[v1]);
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final float maxOrThrow(Float[] arr_float) {
        A.checkNotNullParameter(arr_float, "<this>");
        if(arr_float.length == 0) {
            throw new NoSuchElementException();
        }
        float f = (float)arr_float[0];
        int v = b0.getLastIndex(arr_float);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                f = Math.max(f, ((float)arr_float[v1]));
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static int maxOrThrow(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            throw new NoSuchElementException();
        }
        int v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_v[v2];
                if(v < v3) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final long maxOrThrow(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            throw new NoSuchElementException();
        }
        long v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                long v3 = arr_v[v2];
                if(v < v3) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final Comparable maxOrThrow(Comparable[] arr_comparable) {
        A.checkNotNullParameter(arr_comparable, "<this>");
        if(arr_comparable.length == 0) {
            throw new NoSuchElementException();
        }
        Comparable comparable0 = arr_comparable[0];
        int v = b0.getLastIndex(arr_comparable);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                Comparable comparable1 = arr_comparable[v1];
                if(comparable0.compareTo(comparable1) < 0) {
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return comparable0;
    }

    public static final short maxOrThrow(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            throw new NoSuchElementException();
        }
        short v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                short v3 = arr_v[v2];
                if(v < v3) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final Boolean maxWithOrNull(boolean[] arr_z, Comparator comparator0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_z.length == 0) {
            return null;
        }
        boolean z = arr_z[0];
        int v = b0.getLastIndex(arr_z);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                boolean z1 = arr_z[v1];
                if(comparator0.compare(Boolean.valueOf(z), Boolean.valueOf(z1)) < 0) {
                    z = z1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    public static final Byte maxWithOrNull(byte[] arr_b, Comparator comparator0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_b.length == 0) {
            return null;
        }
        int v = arr_b[0];
        int v1 = b0.getLastIndex(arr_b);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_b[v2];
                if(comparator0.compare(((byte)v), ((byte)v3)) < 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return (byte)v;
    }

    public static final Character maxWithOrNull(char[] arr_c, Comparator comparator0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_c.length == 0) {
            return null;
        }
        int v = arr_c[0];
        int v1 = b0.getLastIndex(arr_c);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_c[v2];
                if(comparator0.compare(Character.valueOf(((char)v)), Character.valueOf(((char)v3))) < 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return Character.valueOf(((char)v));
    }

    public static final Double maxWithOrNull(double[] arr_f, Comparator comparator0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_f.length == 0) {
            return null;
        }
        double f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                double f1 = arr_f[v1];
                if(comparator0.compare(f, f1) < 0) {
                    f = f1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final Float maxWithOrNull(float[] arr_f, Comparator comparator0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_f.length == 0) {
            return null;
        }
        float f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                float f1 = arr_f[v1];
                if(comparator0.compare(f, f1) < 0) {
                    f = f1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final Integer maxWithOrNull(int[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_v.length == 0) {
            return null;
        }
        int v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_v[v2];
                if(comparator0.compare(v, v3) < 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final Long maxWithOrNull(long[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_v.length == 0) {
            return null;
        }
        long v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                long v3 = arr_v[v2];
                if(comparator0.compare(v, v3) < 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final Object maxWithOrNull(Object[] arr_object, Comparator comparator0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_object.length == 0) {
            return null;
        }
        Object object0 = arr_object[0];
        int v = b0.getLastIndex(arr_object);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                Object object1 = arr_object[v1];
                if(comparator0.compare(object0, object1) < 0) {
                    object0 = object1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return object0;
    }

    public static final Short maxWithOrNull(short[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_v.length == 0) {
            return null;
        }
        int v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_v[v2];
                if(comparator0.compare(((short)v), ((short)v3)) < 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return (short)v;
    }

    public static final byte maxWithOrThrow(byte[] arr_b, Comparator comparator0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_b.length == 0) {
            throw new NoSuchElementException();
        }
        byte b = arr_b[0];
        int v = b0.getLastIndex(arr_b);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                byte b1 = arr_b[v1];
                if(comparator0.compare(b, b1) < 0) {
                    b = b1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return b;
    }

    public static final char maxWithOrThrow(char[] arr_c, Comparator comparator0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_c.length == 0) {
            throw new NoSuchElementException();
        }
        char c = arr_c[0];
        int v = b0.getLastIndex(arr_c);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                char c1 = arr_c[v1];
                if(comparator0.compare(Character.valueOf(c), Character.valueOf(c1)) < 0) {
                    c = c1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return c;
    }

    public static final double maxWithOrThrow(double[] arr_f, Comparator comparator0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_f.length == 0) {
            throw new NoSuchElementException();
        }
        double f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                double f1 = arr_f[v1];
                if(comparator0.compare(f, f1) < 0) {
                    f = f1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final float maxWithOrThrow(float[] arr_f, Comparator comparator0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_f.length == 0) {
            throw new NoSuchElementException();
        }
        float f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                float f1 = arr_f[v1];
                if(comparator0.compare(f, f1) < 0) {
                    f = f1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final int maxWithOrThrow(int[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_v.length == 0) {
            throw new NoSuchElementException();
        }
        int v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_v[v2];
                if(comparator0.compare(v, v3) < 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final long maxWithOrThrow(long[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_v.length == 0) {
            throw new NoSuchElementException();
        }
        long v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                long v3 = arr_v[v2];
                if(comparator0.compare(v, v3) < 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final Object maxWithOrThrow(Object[] arr_object, Comparator comparator0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_object.length == 0) {
            throw new NoSuchElementException();
        }
        Object object0 = arr_object[0];
        int v = b0.getLastIndex(arr_object);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                Object object1 = arr_object[v1];
                if(comparator0.compare(object0, object1) < 0) {
                    object0 = object1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return object0;
    }

    public static final short maxWithOrThrow(short[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_v.length == 0) {
            throw new NoSuchElementException();
        }
        short v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                short v3 = arr_v[v2];
                if(comparator0.compare(v, v3) < 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final boolean maxWithOrThrow(boolean[] arr_z, Comparator comparator0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_z.length == 0) {
            throw new NoSuchElementException();
        }
        boolean z = arr_z[0];
        int v = b0.getLastIndex(arr_z);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                boolean z1 = arr_z[v1];
                if(comparator0.compare(Boolean.valueOf(z), Boolean.valueOf(z1)) < 0) {
                    z = z1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return z;
    }

    public static final Boolean minByOrNull(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_z.length == 0) {
            return null;
        }
        boolean z = arr_z[0];
        int v = b0.getLastIndex(arr_z);
        if(v == 0) {
            return Boolean.valueOf(z);
        }
        Comparable comparable0 = (Comparable)l0.invoke(Boolean.valueOf(z));
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                boolean z1 = arr_z[v1];
                Comparable comparable1 = (Comparable)l0.invoke(Boolean.valueOf(z1));
                if(comparable0.compareTo(comparable1) > 0) {
                    z = z1;
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    public static final Byte minByOrNull(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_b.length == 0) {
            return null;
        }
        int v = arr_b[0];
        int v1 = b0.getLastIndex(arr_b);
        if(v1 == 0) {
            return (byte)v;
        }
        Comparable comparable0 = (Comparable)l0.invoke(((byte)v));
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_b[v2];
                Comparable comparable1 = (Comparable)l0.invoke(((byte)v3));
                if(comparable0.compareTo(comparable1) > 0) {
                    v = v3;
                    comparable0 = comparable1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return (byte)v;
    }

    public static final Character minByOrNull(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_c.length == 0) {
            return null;
        }
        int v = arr_c[0];
        int v1 = b0.getLastIndex(arr_c);
        if(v1 == 0) {
            return Character.valueOf(((char)v));
        }
        Comparable comparable0 = (Comparable)l0.invoke(Character.valueOf(((char)v)));
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_c[v2];
                Comparable comparable1 = (Comparable)l0.invoke(Character.valueOf(((char)v3)));
                if(comparable0.compareTo(comparable1) > 0) {
                    v = v3;
                    comparable0 = comparable1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return Character.valueOf(((char)v));
    }

    public static final Double minByOrNull(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_f.length == 0) {
            return null;
        }
        double f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(v == 0) {
            return f;
        }
        Comparable comparable0 = (Comparable)l0.invoke(f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                double f1 = arr_f[v1];
                Comparable comparable1 = (Comparable)l0.invoke(f1);
                if(comparable0.compareTo(comparable1) > 0) {
                    f = f1;
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final Float minByOrNull(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_f.length == 0) {
            return null;
        }
        float f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(v == 0) {
            return f;
        }
        Comparable comparable0 = (Comparable)l0.invoke(f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                float f1 = arr_f[v1];
                Comparable comparable1 = (Comparable)l0.invoke(f1);
                if(comparable0.compareTo(comparable1) > 0) {
                    f = f1;
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final Integer minByOrNull(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_v.length == 0) {
            return null;
        }
        int v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(v1 == 0) {
            return v;
        }
        Comparable comparable0 = (Comparable)l0.invoke(v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_v[v2];
                Comparable comparable1 = (Comparable)l0.invoke(v3);
                if(comparable0.compareTo(comparable1) > 0) {
                    v = v3;
                    comparable0 = comparable1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final Long minByOrNull(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_v.length == 0) {
            return null;
        }
        long v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(v1 == 0) {
            return v;
        }
        Comparable comparable0 = (Comparable)l0.invoke(v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                long v3 = arr_v[v2];
                Comparable comparable1 = (Comparable)l0.invoke(v3);
                if(comparable0.compareTo(comparable1) > 0) {
                    v = v3;
                    comparable0 = comparable1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final Object minByOrNull(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_object.length == 0) {
            return null;
        }
        Object object0 = arr_object[0];
        int v = b0.getLastIndex(arr_object);
        if(v == 0) {
            return object0;
        }
        Comparable comparable0 = (Comparable)l0.invoke(object0);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                Object object1 = arr_object[v1];
                Comparable comparable1 = (Comparable)l0.invoke(object1);
                if(comparable0.compareTo(comparable1) > 0) {
                    object0 = object1;
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return object0;
    }

    public static final Short minByOrNull(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_v.length == 0) {
            return null;
        }
        int v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(v1 == 0) {
            return (short)v;
        }
        Comparable comparable0 = (Comparable)l0.invoke(((short)v));
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_v[v2];
                Comparable comparable1 = (Comparable)l0.invoke(((short)v3));
                if(comparable0.compareTo(comparable1) > 0) {
                    v = v3;
                    comparable0 = comparable1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return (short)v;
    }

    public static final byte minByOrThrow(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_b.length == 0) {
            throw new NoSuchElementException();
        }
        byte b = arr_b[0];
        int v = b0.getLastIndex(arr_b);
        if(v == 0) {
            return b;
        }
        Comparable comparable0 = (Comparable)l0.invoke(b);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                byte b1 = arr_b[v1];
                Comparable comparable1 = (Comparable)l0.invoke(b1);
                if(comparable0.compareTo(comparable1) > 0) {
                    b = b1;
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return b;
    }

    public static final char minByOrThrow(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_c.length == 0) {
            throw new NoSuchElementException();
        }
        char c = arr_c[0];
        int v = b0.getLastIndex(arr_c);
        if(v == 0) {
            return c;
        }
        Comparable comparable0 = (Comparable)l0.invoke(Character.valueOf(c));
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                char c1 = arr_c[v1];
                Comparable comparable1 = (Comparable)l0.invoke(Character.valueOf(c1));
                if(comparable0.compareTo(comparable1) > 0) {
                    c = c1;
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return c;
    }

    public static final double minByOrThrow(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_f.length == 0) {
            throw new NoSuchElementException();
        }
        double f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(v == 0) {
            return f;
        }
        Comparable comparable0 = (Comparable)l0.invoke(f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                double f1 = arr_f[v1];
                Comparable comparable1 = (Comparable)l0.invoke(f1);
                if(comparable0.compareTo(comparable1) > 0) {
                    f = f1;
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final float minByOrThrow(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_f.length == 0) {
            throw new NoSuchElementException();
        }
        float f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(v == 0) {
            return f;
        }
        Comparable comparable0 = (Comparable)l0.invoke(f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                float f1 = arr_f[v1];
                Comparable comparable1 = (Comparable)l0.invoke(f1);
                if(comparable0.compareTo(comparable1) > 0) {
                    f = f1;
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final int minByOrThrow(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_v.length == 0) {
            throw new NoSuchElementException();
        }
        int v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(v1 == 0) {
            return v;
        }
        Comparable comparable0 = (Comparable)l0.invoke(v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_v[v2];
                Comparable comparable1 = (Comparable)l0.invoke(v3);
                if(comparable0.compareTo(comparable1) > 0) {
                    v = v3;
                    comparable0 = comparable1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final long minByOrThrow(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_v.length == 0) {
            throw new NoSuchElementException();
        }
        long v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(v1 == 0) {
            return v;
        }
        Comparable comparable0 = (Comparable)l0.invoke(v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                long v3 = arr_v[v2];
                Comparable comparable1 = (Comparable)l0.invoke(v3);
                if(comparable0.compareTo(comparable1) > 0) {
                    v = v3;
                    comparable0 = comparable1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final Object minByOrThrow(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_object.length == 0) {
            throw new NoSuchElementException();
        }
        Object object0 = arr_object[0];
        int v = b0.getLastIndex(arr_object);
        if(v == 0) {
            return object0;
        }
        Comparable comparable0 = (Comparable)l0.invoke(object0);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                Object object1 = arr_object[v1];
                Comparable comparable1 = (Comparable)l0.invoke(object1);
                if(comparable0.compareTo(comparable1) > 0) {
                    object0 = object1;
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return object0;
    }

    public static final short minByOrThrow(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_v.length == 0) {
            throw new NoSuchElementException();
        }
        short v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(v1 == 0) {
            return v;
        }
        Comparable comparable0 = (Comparable)l0.invoke(v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                short v3 = arr_v[v2];
                Comparable comparable1 = (Comparable)l0.invoke(v3);
                if(comparable0.compareTo(comparable1) > 0) {
                    v = v3;
                    comparable0 = comparable1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final boolean minByOrThrow(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_z.length == 0) {
            throw new NoSuchElementException();
        }
        boolean z = arr_z[0];
        int v = b0.getLastIndex(arr_z);
        if(v == 0) {
            return z;
        }
        Comparable comparable0 = (Comparable)l0.invoke(Boolean.valueOf(z));
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                boolean z1 = arr_z[v1];
                Comparable comparable1 = (Comparable)l0.invoke(Boolean.valueOf(z1));
                if(comparable0.compareTo(comparable1) > 0) {
                    z = z1;
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return z;
    }

    public static final Byte minOrNull(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        if(arr_b.length == 0) {
            return null;
        }
        int v = arr_b[0];
        int v1 = b0.getLastIndex(arr_b);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_b[v2];
                if(v > v3) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return (byte)v;
    }

    public static final Character minOrNull(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        if(arr_c.length == 0) {
            return null;
        }
        int v = arr_c[0];
        int v1 = b0.getLastIndex(arr_c);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_c[v2];
                if(A.compare(v, v3) > 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return Character.valueOf(((char)v));
    }

    public static final Comparable minOrNull(Comparable[] arr_comparable) {
        A.checkNotNullParameter(arr_comparable, "<this>");
        if(arr_comparable.length == 0) {
            return null;
        }
        Comparable comparable0 = arr_comparable[0];
        int v = b0.getLastIndex(arr_comparable);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                Comparable comparable1 = arr_comparable[v1];
                if(comparable0.compareTo(comparable1) > 0) {
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return comparable0;
    }

    public static final Double minOrNull(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(arr_f.length == 0) {
            return null;
        }
        double f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                f = Math.min(f, arr_f[v1]);
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final Double minOrNull(Double[] arr_double) {
        A.checkNotNullParameter(arr_double, "<this>");
        if(arr_double.length == 0) {
            return null;
        }
        double f = (double)arr_double[0];
        int v = b0.getLastIndex(arr_double);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                f = Math.min(f, ((double)arr_double[v1]));
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final Float minOrNull(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(arr_f.length == 0) {
            return null;
        }
        float f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                f = Math.min(f, arr_f[v1]);
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final Float minOrNull(Float[] arr_float) {
        A.checkNotNullParameter(arr_float, "<this>");
        if(arr_float.length == 0) {
            return null;
        }
        float f = (float)arr_float[0];
        int v = b0.getLastIndex(arr_float);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                f = Math.min(f, ((float)arr_float[v1]));
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static Integer minOrNull(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            return null;
        }
        int v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_v[v2];
                if(v > v3) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final Long minOrNull(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            return null;
        }
        long v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                long v3 = arr_v[v2];
                if(v > v3) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final Short minOrNull(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            return null;
        }
        int v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_v[v2];
                if(v > v3) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return (short)v;
    }

    public static final byte minOrThrow(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        if(arr_b.length == 0) {
            throw new NoSuchElementException();
        }
        byte b = arr_b[0];
        int v = b0.getLastIndex(arr_b);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                byte b1 = arr_b[v1];
                if(b > b1) {
                    b = b1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return b;
    }

    public static final char minOrThrow(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        if(arr_c.length == 0) {
            throw new NoSuchElementException();
        }
        char c = arr_c[0];
        int v = b0.getLastIndex(arr_c);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                char c1 = arr_c[v1];
                if(A.compare(c, c1) > 0) {
                    c = c1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return c;
    }

    public static final double minOrThrow(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(arr_f.length == 0) {
            throw new NoSuchElementException();
        }
        double f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                f = Math.min(f, arr_f[v1]);
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final double minOrThrow(Double[] arr_double) {
        A.checkNotNullParameter(arr_double, "<this>");
        if(arr_double.length == 0) {
            throw new NoSuchElementException();
        }
        double f = (double)arr_double[0];
        int v = b0.getLastIndex(arr_double);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                f = Math.min(f, ((double)arr_double[v1]));
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final float minOrThrow(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(arr_f.length == 0) {
            throw new NoSuchElementException();
        }
        float f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                f = Math.min(f, arr_f[v1]);
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final float minOrThrow(Float[] arr_float) {
        A.checkNotNullParameter(arr_float, "<this>");
        if(arr_float.length == 0) {
            throw new NoSuchElementException();
        }
        float f = (float)arr_float[0];
        int v = b0.getLastIndex(arr_float);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                f = Math.min(f, ((float)arr_float[v1]));
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static int minOrThrow(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            throw new NoSuchElementException();
        }
        int v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_v[v2];
                if(v > v3) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final long minOrThrow(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            throw new NoSuchElementException();
        }
        long v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                long v3 = arr_v[v2];
                if(v > v3) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final Comparable minOrThrow(Comparable[] arr_comparable) {
        A.checkNotNullParameter(arr_comparable, "<this>");
        if(arr_comparable.length == 0) {
            throw new NoSuchElementException();
        }
        Comparable comparable0 = arr_comparable[0];
        int v = b0.getLastIndex(arr_comparable);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                Comparable comparable1 = arr_comparable[v1];
                if(comparable0.compareTo(comparable1) > 0) {
                    comparable0 = comparable1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return comparable0;
    }

    public static final short minOrThrow(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            throw new NoSuchElementException();
        }
        short v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                short v3 = arr_v[v2];
                if(v > v3) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final Boolean minWithOrNull(boolean[] arr_z, Comparator comparator0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_z.length == 0) {
            return null;
        }
        boolean z = arr_z[0];
        int v = b0.getLastIndex(arr_z);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                boolean z1 = arr_z[v1];
                if(comparator0.compare(Boolean.valueOf(z), Boolean.valueOf(z1)) > 0) {
                    z = z1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    public static final Byte minWithOrNull(byte[] arr_b, Comparator comparator0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_b.length == 0) {
            return null;
        }
        int v = arr_b[0];
        int v1 = b0.getLastIndex(arr_b);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_b[v2];
                if(comparator0.compare(((byte)v), ((byte)v3)) > 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return (byte)v;
    }

    public static final Character minWithOrNull(char[] arr_c, Comparator comparator0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_c.length == 0) {
            return null;
        }
        int v = arr_c[0];
        int v1 = b0.getLastIndex(arr_c);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_c[v2];
                if(comparator0.compare(Character.valueOf(((char)v)), Character.valueOf(((char)v3))) > 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return Character.valueOf(((char)v));
    }

    public static final Double minWithOrNull(double[] arr_f, Comparator comparator0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_f.length == 0) {
            return null;
        }
        double f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                double f1 = arr_f[v1];
                if(comparator0.compare(f, f1) > 0) {
                    f = f1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final Float minWithOrNull(float[] arr_f, Comparator comparator0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_f.length == 0) {
            return null;
        }
        float f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                float f1 = arr_f[v1];
                if(comparator0.compare(f, f1) > 0) {
                    f = f1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final Integer minWithOrNull(int[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_v.length == 0) {
            return null;
        }
        int v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_v[v2];
                if(comparator0.compare(v, v3) > 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final Long minWithOrNull(long[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_v.length == 0) {
            return null;
        }
        long v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                long v3 = arr_v[v2];
                if(comparator0.compare(v, v3) > 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final Object minWithOrNull(Object[] arr_object, Comparator comparator0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_object.length == 0) {
            return null;
        }
        Object object0 = arr_object[0];
        int v = b0.getLastIndex(arr_object);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                Object object1 = arr_object[v1];
                if(comparator0.compare(object0, object1) > 0) {
                    object0 = object1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return object0;
    }

    public static final Short minWithOrNull(short[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_v.length == 0) {
            return null;
        }
        int v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_v[v2];
                if(comparator0.compare(((short)v), ((short)v3)) > 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return (short)v;
    }

    public static final byte minWithOrThrow(byte[] arr_b, Comparator comparator0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_b.length == 0) {
            throw new NoSuchElementException();
        }
        byte b = arr_b[0];
        int v = b0.getLastIndex(arr_b);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                byte b1 = arr_b[v1];
                if(comparator0.compare(b, b1) > 0) {
                    b = b1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return b;
    }

    public static final char minWithOrThrow(char[] arr_c, Comparator comparator0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_c.length == 0) {
            throw new NoSuchElementException();
        }
        char c = arr_c[0];
        int v = b0.getLastIndex(arr_c);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                char c1 = arr_c[v1];
                if(comparator0.compare(Character.valueOf(c), Character.valueOf(c1)) > 0) {
                    c = c1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return c;
    }

    public static final double minWithOrThrow(double[] arr_f, Comparator comparator0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_f.length == 0) {
            throw new NoSuchElementException();
        }
        double f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                double f1 = arr_f[v1];
                if(comparator0.compare(f, f1) > 0) {
                    f = f1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final float minWithOrThrow(float[] arr_f, Comparator comparator0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_f.length == 0) {
            throw new NoSuchElementException();
        }
        float f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                float f1 = arr_f[v1];
                if(comparator0.compare(f, f1) > 0) {
                    f = f1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final int minWithOrThrow(int[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_v.length == 0) {
            throw new NoSuchElementException();
        }
        int v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = arr_v[v2];
                if(comparator0.compare(v, v3) > 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final long minWithOrThrow(long[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_v.length == 0) {
            throw new NoSuchElementException();
        }
        long v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                long v3 = arr_v[v2];
                if(comparator0.compare(v, v3) > 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final Object minWithOrThrow(Object[] arr_object, Comparator comparator0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_object.length == 0) {
            throw new NoSuchElementException();
        }
        Object object0 = arr_object[0];
        int v = b0.getLastIndex(arr_object);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                Object object1 = arr_object[v1];
                if(comparator0.compare(object0, object1) > 0) {
                    object0 = object1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return object0;
    }

    public static final short minWithOrThrow(short[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_v.length == 0) {
            throw new NoSuchElementException();
        }
        short v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                short v3 = arr_v[v2];
                if(comparator0.compare(v, v3) > 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final boolean minWithOrThrow(boolean[] arr_z, Comparator comparator0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_z.length == 0) {
            throw new NoSuchElementException();
        }
        boolean z = arr_z[0];
        int v = b0.getLastIndex(arr_z);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                boolean z1 = arr_z[v1];
                if(comparator0.compare(Boolean.valueOf(z), Boolean.valueOf(z1)) > 0) {
                    z = z1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return z;
    }

    public static final boolean none(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        return arr_b.length == 0;
    }

    public static final boolean none(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_b.length; ++v) {
            if(((Boolean)l0.invoke(((byte)arr_b[v]))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean none(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        return arr_c.length == 0;
    }

    public static final boolean none(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_c.length; ++v) {
            if(((Boolean)l0.invoke(Character.valueOf(arr_c[v]))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean none(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return arr_f.length == 0;
    }

    public static final boolean none(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_f.length; ++v) {
            if(((Boolean)l0.invoke(((double)arr_f[v]))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean none(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return arr_f.length == 0;
    }

    public static final boolean none(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_f.length; ++v) {
            if(((Boolean)l0.invoke(((float)arr_f[v]))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean none(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return arr_v.length == 0;
    }

    public static final boolean none(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_v.length; ++v) {
            if(((Boolean)l0.invoke(((int)arr_v[v]))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean none(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return arr_v.length == 0;
    }

    public static final boolean none(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_v.length; ++v) {
            if(((Boolean)l0.invoke(((long)arr_v[v]))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean none(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "<this>");
        return arr_object.length == 0;
    }

    public static final boolean none(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_object.length; ++v) {
            if(((Boolean)l0.invoke(arr_object[v])).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean none(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return arr_v.length == 0;
    }

    public static final boolean none(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_v.length; ++v) {
            if(((Boolean)l0.invoke(((short)arr_v[v]))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean none(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "<this>");
        return arr_z.length == 0;
    }

    public static final boolean none(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = 0; v < arr_z.length; ++v) {
            if(((Boolean)l0.invoke(Boolean.valueOf(arr_z[v]))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final Pair partition(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        for(int v = 0; v < arr_b.length; ++v) {
            int v1 = arr_b[v];
            if(((Boolean)l0.invoke(((byte)v1))).booleanValue()) {
                arrayList0.add(((byte)v1));
            }
            else {
                arrayList1.add(((byte)v1));
            }
        }
        return new Pair(arrayList0, arrayList1);
    }

    public static final Pair partition(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        for(int v = 0; v < arr_c.length; ++v) {
            int v1 = arr_c[v];
            if(((Boolean)l0.invoke(Character.valueOf(((char)v1)))).booleanValue()) {
                arrayList0.add(Character.valueOf(((char)v1)));
            }
            else {
                arrayList1.add(Character.valueOf(((char)v1)));
            }
        }
        return new Pair(arrayList0, arrayList1);
    }

    public static final Pair partition(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        for(int v = 0; v < arr_f.length; ++v) {
            double f = arr_f[v];
            if(((Boolean)l0.invoke(f)).booleanValue()) {
                arrayList0.add(f);
            }
            else {
                arrayList1.add(f);
            }
        }
        return new Pair(arrayList0, arrayList1);
    }

    public static final Pair partition(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        for(int v = 0; v < arr_f.length; ++v) {
            float f = arr_f[v];
            if(((Boolean)l0.invoke(f)).booleanValue()) {
                arrayList0.add(f);
            }
            else {
                arrayList1.add(f);
            }
        }
        return new Pair(arrayList0, arrayList1);
    }

    public static final Pair partition(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            if(((Boolean)l0.invoke(v1)).booleanValue()) {
                arrayList0.add(v1);
            }
            else {
                arrayList1.add(v1);
            }
        }
        return new Pair(arrayList0, arrayList1);
    }

    public static final Pair partition(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        for(int v = 0; v < arr_v.length; ++v) {
            long v1 = arr_v[v];
            if(((Boolean)l0.invoke(v1)).booleanValue()) {
                arrayList0.add(v1);
            }
            else {
                arrayList1.add(v1);
            }
        }
        return new Pair(arrayList0, arrayList1);
    }

    public static final Pair partition(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                arrayList0.add(object0);
            }
            else {
                arrayList1.add(object0);
            }
        }
        return new Pair(arrayList0, arrayList1);
    }

    public static final Pair partition(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            if(((Boolean)l0.invoke(((short)v1))).booleanValue()) {
                arrayList0.add(((short)v1));
            }
            else {
                arrayList1.add(((short)v1));
            }
        }
        return new Pair(arrayList0, arrayList1);
    }

    public static final Pair partition(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        for(int v = 0; v < arr_z.length; ++v) {
            boolean z = arr_z[v];
            if(((Boolean)l0.invoke(Boolean.valueOf(z))).booleanValue()) {
                arrayList0.add(Boolean.valueOf(z));
            }
            else {
                arrayList1.add(Boolean.valueOf(z));
            }
        }
        return new Pair(arrayList0, arrayList1);
    }

    public static final byte random(byte[] arr_b, g g0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(g0, "random");
        if(arr_b.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_b[g0.nextInt(arr_b.length)];
    }

    public static final char random(char[] arr_c, g g0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(g0, "random");
        if(arr_c.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_c[g0.nextInt(arr_c.length)];
    }

    public static final double random(double[] arr_f, g g0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(g0, "random");
        if(arr_f.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_f[g0.nextInt(arr_f.length)];
    }

    public static final float random(float[] arr_f, g g0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(g0, "random");
        if(arr_f.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_f[g0.nextInt(arr_f.length)];
    }

    public static final int random(int[] arr_v, g g0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(g0, "random");
        if(arr_v.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_v[g0.nextInt(arr_v.length)];
    }

    public static final long random(long[] arr_v, g g0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(g0, "random");
        if(arr_v.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_v[g0.nextInt(arr_v.length)];
    }

    public static final Object random(Object[] arr_object, g g0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(g0, "random");
        if(arr_object.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_object[g0.nextInt(arr_object.length)];
    }

    public static final short random(short[] arr_v, g g0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(g0, "random");
        if(arr_v.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_v[g0.nextInt(arr_v.length)];
    }

    public static final boolean random(boolean[] arr_z, g g0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(g0, "random");
        if(arr_z.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_z[g0.nextInt(arr_z.length)];
    }

    public static final Boolean randomOrNull(boolean[] arr_z, g g0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(g0, "random");
        return arr_z.length == 0 ? null : Boolean.valueOf(arr_z[g0.nextInt(arr_z.length)]);
    }

    public static final Byte randomOrNull(byte[] arr_b, g g0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(g0, "random");
        return arr_b.length == 0 ? null : ((byte)arr_b[g0.nextInt(arr_b.length)]);
    }

    public static final Character randomOrNull(char[] arr_c, g g0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(g0, "random");
        return arr_c.length == 0 ? null : Character.valueOf(arr_c[g0.nextInt(arr_c.length)]);
    }

    public static final Double randomOrNull(double[] arr_f, g g0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(g0, "random");
        return arr_f.length == 0 ? null : ((double)arr_f[g0.nextInt(arr_f.length)]);
    }

    public static final Float randomOrNull(float[] arr_f, g g0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(g0, "random");
        return arr_f.length == 0 ? null : ((float)arr_f[g0.nextInt(arr_f.length)]);
    }

    public static final Integer randomOrNull(int[] arr_v, g g0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(g0, "random");
        return arr_v.length == 0 ? null : ((int)arr_v[g0.nextInt(arr_v.length)]);
    }

    public static final Long randomOrNull(long[] arr_v, g g0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(g0, "random");
        return arr_v.length == 0 ? null : ((long)arr_v[g0.nextInt(arr_v.length)]);
    }

    public static final Object randomOrNull(Object[] arr_object, g g0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(g0, "random");
        return arr_object.length == 0 ? null : arr_object[g0.nextInt(arr_object.length)];
    }

    public static final Short randomOrNull(short[] arr_v, g g0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(g0, "random");
        return arr_v.length == 0 ? null : ((short)arr_v[g0.nextInt(arr_v.length)]);
    }

    public static final byte reduce(byte[] arr_b, p p0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(p0, "operation");
        if(arr_b.length == 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        byte b = arr_b[0];
        int v = b0.getLastIndex(arr_b);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                b = ((Number)p0.invoke(b, ((byte)arr_b[v1]))).byteValue();
                if(v1 == v) {
                    break;
                }
            }
        }
        return b;
    }

    public static final char reduce(char[] arr_c, p p0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(p0, "operation");
        if(arr_c.length == 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        char c = arr_c[0];
        int v = b0.getLastIndex(arr_c);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                c = ((Character)p0.invoke(Character.valueOf(c), Character.valueOf(arr_c[v1]))).charValue();
                if(v1 == v) {
                    break;
                }
            }
        }
        return c;
    }

    public static final double reduce(double[] arr_f, p p0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(p0, "operation");
        if(arr_f.length == 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        double f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                f = ((Number)p0.invoke(f, ((double)arr_f[v1]))).doubleValue();
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final float reduce(float[] arr_f, p p0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(p0, "operation");
        if(arr_f.length == 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        float f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                f = ((Number)p0.invoke(f, ((float)arr_f[v1]))).floatValue();
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final int reduce(int[] arr_v, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(p0, "operation");
        if(arr_v.length == 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        int v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                v = ((Number)p0.invoke(v, ((int)arr_v[v2]))).intValue();
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final long reduce(long[] arr_v, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(p0, "operation");
        if(arr_v.length == 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        long v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                v = ((Number)p0.invoke(v, ((long)arr_v[v2]))).longValue();
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final Object reduce(Object[] arr_object, p p0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(p0, "operation");
        if(arr_object.length == 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        Object object0 = arr_object[0];
        int v = b0.getLastIndex(arr_object);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                object0 = p0.invoke(object0, arr_object[v1]);
                if(v1 == v) {
                    break;
                }
            }
        }
        return object0;
    }

    public static final short reduce(short[] arr_v, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(p0, "operation");
        if(arr_v.length == 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        short v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                v = ((Number)p0.invoke(v, ((short)arr_v[v2]))).shortValue();
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final boolean reduce(boolean[] arr_z, p p0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(p0, "operation");
        if(arr_z.length == 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        boolean z = arr_z[0];
        int v = b0.getLastIndex(arr_z);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                z = ((Boolean)p0.invoke(Boolean.valueOf(z), Boolean.valueOf(arr_z[v1]))).booleanValue();
                if(v1 == v) {
                    break;
                }
            }
        }
        return z;
    }

    public static final byte reduceIndexed(byte[] arr_b, q q0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(q0, "operation");
        if(arr_b.length == 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        byte b = arr_b[0];
        int v = b0.getLastIndex(arr_b);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                b = ((Number)q0.invoke(v1, b, ((byte)arr_b[v1]))).byteValue();
                if(v1 == v) {
                    break;
                }
            }
        }
        return b;
    }

    public static final char reduceIndexed(char[] arr_c, q q0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(q0, "operation");
        if(arr_c.length == 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        char c = arr_c[0];
        int v = b0.getLastIndex(arr_c);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                c = ((Character)q0.invoke(v1, Character.valueOf(c), Character.valueOf(arr_c[v1]))).charValue();
                if(v1 == v) {
                    break;
                }
            }
        }
        return c;
    }

    public static final double reduceIndexed(double[] arr_f, q q0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(q0, "operation");
        if(arr_f.length == 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        double f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                f = ((Number)q0.invoke(v1, f, ((double)arr_f[v1]))).doubleValue();
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final float reduceIndexed(float[] arr_f, q q0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(q0, "operation");
        if(arr_f.length == 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        float f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                f = ((Number)q0.invoke(v1, f, ((float)arr_f[v1]))).floatValue();
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final int reduceIndexed(int[] arr_v, q q0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(q0, "operation");
        if(arr_v.length == 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        int v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                v = ((Number)q0.invoke(v2, v, ((int)arr_v[v2]))).intValue();
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final long reduceIndexed(long[] arr_v, q q0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(q0, "operation");
        if(arr_v.length == 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        long v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                v = ((Number)q0.invoke(v2, v, ((long)arr_v[v2]))).longValue();
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final Object reduceIndexed(Object[] arr_object, q q0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(q0, "operation");
        if(arr_object.length == 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        Object object0 = arr_object[0];
        int v = b0.getLastIndex(arr_object);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                object0 = q0.invoke(v1, object0, arr_object[v1]);
                if(v1 == v) {
                    break;
                }
            }
        }
        return object0;
    }

    public static final short reduceIndexed(short[] arr_v, q q0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(q0, "operation");
        if(arr_v.length == 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        short v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                v = ((Number)q0.invoke(v2, v, ((short)arr_v[v2]))).shortValue();
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final boolean reduceIndexed(boolean[] arr_z, q q0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(q0, "operation");
        if(arr_z.length == 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        boolean z = arr_z[0];
        int v = b0.getLastIndex(arr_z);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                z = ((Boolean)q0.invoke(v1, Boolean.valueOf(z), Boolean.valueOf(arr_z[v1]))).booleanValue();
                if(v1 == v) {
                    break;
                }
            }
        }
        return z;
    }

    public static final Boolean reduceIndexedOrNull(boolean[] arr_z, q q0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(q0, "operation");
        if(arr_z.length == 0) {
            return null;
        }
        boolean z = arr_z[0];
        int v = b0.getLastIndex(arr_z);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                z = ((Boolean)q0.invoke(v1, Boolean.valueOf(z), Boolean.valueOf(arr_z[v1]))).booleanValue();
                if(v1 == v) {
                    break;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    public static final Byte reduceIndexedOrNull(byte[] arr_b, q q0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(q0, "operation");
        if(arr_b.length == 0) {
            return null;
        }
        int v = arr_b[0];
        int v1 = b0.getLastIndex(arr_b);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                v = ((Number)q0.invoke(v2, ((byte)v), ((byte)arr_b[v2]))).byteValue();
                if(v2 == v1) {
                    break;
                }
            }
        }
        return (byte)v;
    }

    public static final Character reduceIndexedOrNull(char[] arr_c, q q0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(q0, "operation");
        if(arr_c.length == 0) {
            return null;
        }
        int v = arr_c[0];
        int v1 = b0.getLastIndex(arr_c);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                v = ((Character)q0.invoke(v2, Character.valueOf(((char)v)), Character.valueOf(arr_c[v2]))).charValue();
                if(v2 == v1) {
                    break;
                }
            }
        }
        return Character.valueOf(((char)v));
    }

    public static final Double reduceIndexedOrNull(double[] arr_f, q q0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(q0, "operation");
        if(arr_f.length == 0) {
            return null;
        }
        double f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                f = ((Number)q0.invoke(v1, f, ((double)arr_f[v1]))).doubleValue();
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final Float reduceIndexedOrNull(float[] arr_f, q q0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(q0, "operation");
        if(arr_f.length == 0) {
            return null;
        }
        float f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                f = ((Number)q0.invoke(v1, f, ((float)arr_f[v1]))).floatValue();
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final Integer reduceIndexedOrNull(int[] arr_v, q q0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(q0, "operation");
        if(arr_v.length == 0) {
            return null;
        }
        int v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                v = ((Number)q0.invoke(v2, v, ((int)arr_v[v2]))).intValue();
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final Long reduceIndexedOrNull(long[] arr_v, q q0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(q0, "operation");
        if(arr_v.length == 0) {
            return null;
        }
        long v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                v = ((Number)q0.invoke(v2, v, ((long)arr_v[v2]))).longValue();
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final Object reduceIndexedOrNull(Object[] arr_object, q q0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(q0, "operation");
        if(arr_object.length == 0) {
            return null;
        }
        Object object0 = arr_object[0];
        int v = b0.getLastIndex(arr_object);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                object0 = q0.invoke(v1, object0, arr_object[v1]);
                if(v1 == v) {
                    break;
                }
            }
        }
        return object0;
    }

    public static final Short reduceIndexedOrNull(short[] arr_v, q q0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(q0, "operation");
        if(arr_v.length == 0) {
            return null;
        }
        int v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                v = ((Number)q0.invoke(v2, ((short)v), ((short)arr_v[v2]))).shortValue();
                if(v2 == v1) {
                    break;
                }
            }
        }
        return (short)v;
    }

    public static final Boolean reduceOrNull(boolean[] arr_z, p p0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(p0, "operation");
        if(arr_z.length == 0) {
            return null;
        }
        boolean z = arr_z[0];
        int v = b0.getLastIndex(arr_z);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                z = ((Boolean)p0.invoke(Boolean.valueOf(z), Boolean.valueOf(arr_z[v1]))).booleanValue();
                if(v1 == v) {
                    break;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    public static final Byte reduceOrNull(byte[] arr_b, p p0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(p0, "operation");
        if(arr_b.length == 0) {
            return null;
        }
        int v = arr_b[0];
        int v1 = b0.getLastIndex(arr_b);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                v = ((Number)p0.invoke(((byte)v), ((byte)arr_b[v2]))).byteValue();
                if(v2 == v1) {
                    break;
                }
            }
        }
        return (byte)v;
    }

    public static final Character reduceOrNull(char[] arr_c, p p0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(p0, "operation");
        if(arr_c.length == 0) {
            return null;
        }
        int v = arr_c[0];
        int v1 = b0.getLastIndex(arr_c);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                v = ((Character)p0.invoke(Character.valueOf(((char)v)), Character.valueOf(arr_c[v2]))).charValue();
                if(v2 == v1) {
                    break;
                }
            }
        }
        return Character.valueOf(((char)v));
    }

    public static final Double reduceOrNull(double[] arr_f, p p0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(p0, "operation");
        if(arr_f.length == 0) {
            return null;
        }
        double f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                f = ((Number)p0.invoke(f, ((double)arr_f[v1]))).doubleValue();
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final Float reduceOrNull(float[] arr_f, p p0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(p0, "operation");
        if(arr_f.length == 0) {
            return null;
        }
        float f = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                f = ((Number)p0.invoke(f, ((float)arr_f[v1]))).floatValue();
                if(v1 == v) {
                    break;
                }
            }
        }
        return f;
    }

    public static final Integer reduceOrNull(int[] arr_v, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(p0, "operation");
        if(arr_v.length == 0) {
            return null;
        }
        int v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                v = ((Number)p0.invoke(v, ((int)arr_v[v2]))).intValue();
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final Long reduceOrNull(long[] arr_v, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(p0, "operation");
        if(arr_v.length == 0) {
            return null;
        }
        long v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                v = ((Number)p0.invoke(v, ((long)arr_v[v2]))).longValue();
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final Object reduceOrNull(Object[] arr_object, p p0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(p0, "operation");
        if(arr_object.length == 0) {
            return null;
        }
        Object object0 = arr_object[0];
        int v = b0.getLastIndex(arr_object);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                object0 = p0.invoke(object0, arr_object[v1]);
                if(v1 == v) {
                    break;
                }
            }
        }
        return object0;
    }

    public static final Short reduceOrNull(short[] arr_v, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(p0, "operation");
        if(arr_v.length == 0) {
            return null;
        }
        int v = arr_v[0];
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                v = ((Number)p0.invoke(((short)v), ((short)arr_v[v2]))).shortValue();
                if(v2 == v1) {
                    break;
                }
            }
        }
        return (short)v;
    }

    public static final byte reduceRight(byte[] arr_b, p p0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(p0, "operation");
        int v = b0.getLastIndex(arr_b);
        if(v < 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        int v1 = v - 1;
        byte b = arr_b[v];
        while(v1 >= 0) {
            b = ((Number)p0.invoke(((byte)arr_b[v1]), b)).byteValue();
            --v1;
        }
        return b;
    }

    public static final char reduceRight(char[] arr_c, p p0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(p0, "operation");
        int v = b0.getLastIndex(arr_c);
        if(v < 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        int v1 = v - 1;
        char c = arr_c[v];
        while(v1 >= 0) {
            c = ((Character)p0.invoke(Character.valueOf(arr_c[v1]), Character.valueOf(c))).charValue();
            --v1;
        }
        return c;
    }

    public static final double reduceRight(double[] arr_f, p p0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(p0, "operation");
        int v = b0.getLastIndex(arr_f);
        if(v < 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        int v1 = v - 1;
        double f = arr_f[v];
        while(v1 >= 0) {
            f = ((Number)p0.invoke(((double)arr_f[v1]), f)).doubleValue();
            --v1;
        }
        return f;
    }

    public static final float reduceRight(float[] arr_f, p p0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(p0, "operation");
        int v = b0.getLastIndex(arr_f);
        if(v < 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        int v1 = v - 1;
        float f = arr_f[v];
        while(v1 >= 0) {
            f = ((Number)p0.invoke(((float)arr_f[v1]), f)).floatValue();
            --v1;
        }
        return f;
    }

    public static final int reduceRight(int[] arr_v, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(p0, "operation");
        int v = b0.getLastIndex(arr_v);
        if(v < 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        int v1 = v - 1;
        int v2 = arr_v[v];
        while(v1 >= 0) {
            v2 = ((Number)p0.invoke(((int)arr_v[v1]), v2)).intValue();
            --v1;
        }
        return v2;
    }

    public static final long reduceRight(long[] arr_v, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(p0, "operation");
        int v = b0.getLastIndex(arr_v);
        if(v < 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        int v1 = v - 1;
        long v2 = arr_v[v];
        while(v1 >= 0) {
            v2 = ((Number)p0.invoke(((long)arr_v[v1]), v2)).longValue();
            --v1;
        }
        return v2;
    }

    public static final Object reduceRight(Object[] arr_object, p p0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(p0, "operation");
        int v = b0.getLastIndex(arr_object);
        if(v < 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        int v1 = v - 1;
        Object object0 = arr_object[v];
        while(v1 >= 0) {
            object0 = p0.invoke(arr_object[v1], object0);
            --v1;
        }
        return object0;
    }

    public static final short reduceRight(short[] arr_v, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(p0, "operation");
        int v = b0.getLastIndex(arr_v);
        if(v < 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        int v1 = v - 1;
        short v2 = arr_v[v];
        while(v1 >= 0) {
            v2 = ((Number)p0.invoke(((short)arr_v[v1]), v2)).shortValue();
            --v1;
        }
        return v2;
    }

    public static final boolean reduceRight(boolean[] arr_z, p p0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(p0, "operation");
        int v = b0.getLastIndex(arr_z);
        if(v < 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        int v1 = v - 1;
        boolean z = arr_z[v];
        while(v1 >= 0) {
            z = ((Boolean)p0.invoke(Boolean.valueOf(arr_z[v1]), Boolean.valueOf(z))).booleanValue();
            --v1;
        }
        return z;
    }

    public static final byte reduceRightIndexed(byte[] arr_b, q q0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = b0.getLastIndex(arr_b);
        if(v < 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        int v1 = v - 1;
        byte b = arr_b[v];
        while(v1 >= 0) {
            b = ((Number)q0.invoke(v1, ((byte)arr_b[v1]), b)).byteValue();
            --v1;
        }
        return b;
    }

    public static final char reduceRightIndexed(char[] arr_c, q q0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = b0.getLastIndex(arr_c);
        if(v < 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        int v1 = v - 1;
        char c = arr_c[v];
        while(v1 >= 0) {
            c = ((Character)q0.invoke(v1, Character.valueOf(arr_c[v1]), Character.valueOf(c))).charValue();
            --v1;
        }
        return c;
    }

    public static final double reduceRightIndexed(double[] arr_f, q q0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = b0.getLastIndex(arr_f);
        if(v < 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        int v1 = v - 1;
        double f = arr_f[v];
        while(v1 >= 0) {
            f = ((Number)q0.invoke(v1, ((double)arr_f[v1]), f)).doubleValue();
            --v1;
        }
        return f;
    }

    public static final float reduceRightIndexed(float[] arr_f, q q0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = b0.getLastIndex(arr_f);
        if(v < 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        int v1 = v - 1;
        float f = arr_f[v];
        while(v1 >= 0) {
            f = ((Number)q0.invoke(v1, ((float)arr_f[v1]), f)).floatValue();
            --v1;
        }
        return f;
    }

    public static final int reduceRightIndexed(int[] arr_v, q q0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = b0.getLastIndex(arr_v);
        if(v < 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        int v1 = v - 1;
        int v2 = arr_v[v];
        while(v1 >= 0) {
            v2 = ((Number)q0.invoke(v1, ((int)arr_v[v1]), v2)).intValue();
            --v1;
        }
        return v2;
    }

    public static final long reduceRightIndexed(long[] arr_v, q q0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = b0.getLastIndex(arr_v);
        if(v < 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        int v1 = v - 1;
        long v2 = arr_v[v];
        while(v1 >= 0) {
            v2 = ((Number)q0.invoke(v1, ((long)arr_v[v1]), v2)).longValue();
            --v1;
        }
        return v2;
    }

    public static final Object reduceRightIndexed(Object[] arr_object, q q0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = b0.getLastIndex(arr_object);
        if(v < 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        int v1 = v - 1;
        Object object0 = arr_object[v];
        while(v1 >= 0) {
            object0 = q0.invoke(v1, arr_object[v1], object0);
            --v1;
        }
        return object0;
    }

    public static final short reduceRightIndexed(short[] arr_v, q q0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = b0.getLastIndex(arr_v);
        if(v < 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        int v1 = v - 1;
        short v2 = arr_v[v];
        while(v1 >= 0) {
            v2 = ((Number)q0.invoke(v1, ((short)arr_v[v1]), v2)).shortValue();
            --v1;
        }
        return v2;
    }

    public static final boolean reduceRightIndexed(boolean[] arr_z, q q0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = b0.getLastIndex(arr_z);
        if(v < 0) {
            throw new UnsupportedOperationException("Empty array can\'t be reduced.");
        }
        int v1 = v - 1;
        boolean z = arr_z[v];
        while(v1 >= 0) {
            z = ((Boolean)q0.invoke(v1, Boolean.valueOf(arr_z[v1]), Boolean.valueOf(z))).booleanValue();
            --v1;
        }
        return z;
    }

    public static final Boolean reduceRightIndexedOrNull(boolean[] arr_z, q q0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = b0.getLastIndex(arr_z);
        if(v < 0) {
            return null;
        }
        int v1 = v - 1;
        boolean z = arr_z[v];
        while(v1 >= 0) {
            z = ((Boolean)q0.invoke(v1, Boolean.valueOf(arr_z[v1]), Boolean.valueOf(z))).booleanValue();
            --v1;
        }
        return Boolean.valueOf(z);
    }

    public static final Byte reduceRightIndexedOrNull(byte[] arr_b, q q0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = b0.getLastIndex(arr_b);
        if(v < 0) {
            return null;
        }
        int v1 = v - 1;
        int v2 = arr_b[v];
        while(v1 >= 0) {
            v2 = ((Number)q0.invoke(v1, ((byte)arr_b[v1]), ((byte)v2))).byteValue();
            --v1;
        }
        return (byte)v2;
    }

    public static final Character reduceRightIndexedOrNull(char[] arr_c, q q0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = b0.getLastIndex(arr_c);
        if(v < 0) {
            return null;
        }
        int v1 = v - 1;
        int v2 = arr_c[v];
        while(v1 >= 0) {
            v2 = ((Character)q0.invoke(v1, Character.valueOf(arr_c[v1]), Character.valueOf(((char)v2)))).charValue();
            --v1;
        }
        return Character.valueOf(((char)v2));
    }

    public static final Double reduceRightIndexedOrNull(double[] arr_f, q q0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = b0.getLastIndex(arr_f);
        if(v < 0) {
            return null;
        }
        int v1 = v - 1;
        double f = arr_f[v];
        while(v1 >= 0) {
            f = ((Number)q0.invoke(v1, ((double)arr_f[v1]), f)).doubleValue();
            --v1;
        }
        return f;
    }

    public static final Float reduceRightIndexedOrNull(float[] arr_f, q q0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = b0.getLastIndex(arr_f);
        if(v < 0) {
            return null;
        }
        int v1 = v - 1;
        float f = arr_f[v];
        while(v1 >= 0) {
            f = ((Number)q0.invoke(v1, ((float)arr_f[v1]), f)).floatValue();
            --v1;
        }
        return f;
    }

    public static final Integer reduceRightIndexedOrNull(int[] arr_v, q q0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = b0.getLastIndex(arr_v);
        if(v < 0) {
            return null;
        }
        int v1 = v - 1;
        int v2 = arr_v[v];
        while(v1 >= 0) {
            v2 = ((Number)q0.invoke(v1, ((int)arr_v[v1]), v2)).intValue();
            --v1;
        }
        return v2;
    }

    public static final Long reduceRightIndexedOrNull(long[] arr_v, q q0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = b0.getLastIndex(arr_v);
        if(v < 0) {
            return null;
        }
        int v1 = v - 1;
        long v2 = arr_v[v];
        while(v1 >= 0) {
            v2 = ((Number)q0.invoke(v1, ((long)arr_v[v1]), v2)).longValue();
            --v1;
        }
        return v2;
    }

    public static final Object reduceRightIndexedOrNull(Object[] arr_object, q q0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = b0.getLastIndex(arr_object);
        if(v < 0) {
            return null;
        }
        int v1 = v - 1;
        Object object0 = arr_object[v];
        while(v1 >= 0) {
            object0 = q0.invoke(v1, arr_object[v1], object0);
            --v1;
        }
        return object0;
    }

    public static final Short reduceRightIndexedOrNull(short[] arr_v, q q0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = b0.getLastIndex(arr_v);
        if(v < 0) {
            return null;
        }
        int v1 = v - 1;
        int v2 = arr_v[v];
        while(v1 >= 0) {
            v2 = ((Number)q0.invoke(v1, ((short)arr_v[v1]), ((short)v2))).shortValue();
            --v1;
        }
        return (short)v2;
    }

    public static final Boolean reduceRightOrNull(boolean[] arr_z, p p0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(p0, "operation");
        int v = b0.getLastIndex(arr_z);
        if(v < 0) {
            return null;
        }
        int v1 = v - 1;
        boolean z = arr_z[v];
        while(v1 >= 0) {
            z = ((Boolean)p0.invoke(Boolean.valueOf(arr_z[v1]), Boolean.valueOf(z))).booleanValue();
            --v1;
        }
        return Boolean.valueOf(z);
    }

    public static final Byte reduceRightOrNull(byte[] arr_b, p p0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(p0, "operation");
        int v = b0.getLastIndex(arr_b);
        if(v < 0) {
            return null;
        }
        int v1 = v - 1;
        int v2 = arr_b[v];
        while(v1 >= 0) {
            v2 = ((Number)p0.invoke(((byte)arr_b[v1]), ((byte)v2))).byteValue();
            --v1;
        }
        return (byte)v2;
    }

    public static final Character reduceRightOrNull(char[] arr_c, p p0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(p0, "operation");
        int v = b0.getLastIndex(arr_c);
        if(v < 0) {
            return null;
        }
        int v1 = v - 1;
        int v2 = arr_c[v];
        while(v1 >= 0) {
            v2 = ((Character)p0.invoke(Character.valueOf(arr_c[v1]), Character.valueOf(((char)v2)))).charValue();
            --v1;
        }
        return Character.valueOf(((char)v2));
    }

    public static final Double reduceRightOrNull(double[] arr_f, p p0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(p0, "operation");
        int v = b0.getLastIndex(arr_f);
        if(v < 0) {
            return null;
        }
        int v1 = v - 1;
        double f = arr_f[v];
        while(v1 >= 0) {
            f = ((Number)p0.invoke(((double)arr_f[v1]), f)).doubleValue();
            --v1;
        }
        return f;
    }

    public static final Float reduceRightOrNull(float[] arr_f, p p0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(p0, "operation");
        int v = b0.getLastIndex(arr_f);
        if(v < 0) {
            return null;
        }
        int v1 = v - 1;
        float f = arr_f[v];
        while(v1 >= 0) {
            f = ((Number)p0.invoke(((float)arr_f[v1]), f)).floatValue();
            --v1;
        }
        return f;
    }

    public static final Integer reduceRightOrNull(int[] arr_v, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(p0, "operation");
        int v = b0.getLastIndex(arr_v);
        if(v < 0) {
            return null;
        }
        int v1 = v - 1;
        int v2 = arr_v[v];
        while(v1 >= 0) {
            v2 = ((Number)p0.invoke(((int)arr_v[v1]), v2)).intValue();
            --v1;
        }
        return v2;
    }

    public static final Long reduceRightOrNull(long[] arr_v, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(p0, "operation");
        int v = b0.getLastIndex(arr_v);
        if(v < 0) {
            return null;
        }
        int v1 = v - 1;
        long v2 = arr_v[v];
        while(v1 >= 0) {
            v2 = ((Number)p0.invoke(((long)arr_v[v1]), v2)).longValue();
            --v1;
        }
        return v2;
    }

    public static final Object reduceRightOrNull(Object[] arr_object, p p0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(p0, "operation");
        int v = b0.getLastIndex(arr_object);
        if(v < 0) {
            return null;
        }
        int v1 = v - 1;
        Object object0 = arr_object[v];
        while(v1 >= 0) {
            object0 = p0.invoke(arr_object[v1], object0);
            --v1;
        }
        return object0;
    }

    public static final Short reduceRightOrNull(short[] arr_v, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(p0, "operation");
        int v = b0.getLastIndex(arr_v);
        if(v < 0) {
            return null;
        }
        int v1 = v - 1;
        int v2 = arr_v[v];
        while(v1 >= 0) {
            v2 = ((Number)p0.invoke(((short)arr_v[v1]), ((short)v2))).shortValue();
            --v1;
        }
        return (short)v2;
    }

    public static Object[] requireNoNulls(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "<this>");
        for(int v = 0; v < arr_object.length; ++v) {
            if(arr_object[v] == null) {
                throw new IllegalArgumentException("null element found in " + arr_object + '.');
            }
        }
        return arr_object;
    }

    public static void reverse(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        int v = arr_b.length / 2 - 1;
        if(v < 0) {
            return;
        }
        int v1 = b0.getLastIndex(arr_b);
        for(int v2 = 0; true; ++v2) {
            byte b = arr_b[v2];
            arr_b[v2] = arr_b[v1];
            arr_b[v1] = b;
            --v1;
            if(v2 == v) {
                break;
            }
        }
    }

    public static void reverse(byte[] arr_b, int v, int v1) {
        A.checkNotNullParameter(arr_b, "<this>");
        kotlin.collections.g.Companion.checkRangeIndexes$kotlin_stdlib(v, v1, arr_b.length);
        int v2 = (v + v1) / 2;
        if(v == v2) {
            return;
        }
        int v3 = v1 - 1;
        while(v < v2) {
            byte b = arr_b[v];
            arr_b[v] = arr_b[v3];
            arr_b[v3] = b;
            --v3;
            ++v;
        }
    }

    public static final void reverse(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        int v = arr_c.length / 2 - 1;
        if(v < 0) {
            return;
        }
        int v1 = b0.getLastIndex(arr_c);
        for(int v2 = 0; true; ++v2) {
            char c = arr_c[v2];
            arr_c[v2] = arr_c[v1];
            arr_c[v1] = c;
            --v1;
            if(v2 == v) {
                break;
            }
        }
    }

    public static final void reverse(char[] arr_c, int v, int v1) {
        A.checkNotNullParameter(arr_c, "<this>");
        kotlin.collections.g.Companion.checkRangeIndexes$kotlin_stdlib(v, v1, arr_c.length);
        int v2 = (v + v1) / 2;
        if(v == v2) {
            return;
        }
        int v3 = v1 - 1;
        while(v < v2) {
            char c = arr_c[v];
            arr_c[v] = arr_c[v3];
            arr_c[v3] = c;
            --v3;
            ++v;
        }
    }

    public static final void reverse(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        int v = arr_f.length / 2 - 1;
        if(v < 0) {
            return;
        }
        int v1 = b0.getLastIndex(arr_f);
        for(int v2 = 0; true; ++v2) {
            double f = arr_f[v2];
            arr_f[v2] = arr_f[v1];
            arr_f[v1] = f;
            --v1;
            if(v2 == v) {
                break;
            }
        }
    }

    public static final void reverse(double[] arr_f, int v, int v1) {
        A.checkNotNullParameter(arr_f, "<this>");
        kotlin.collections.g.Companion.checkRangeIndexes$kotlin_stdlib(v, v1, arr_f.length);
        int v2 = (v + v1) / 2;
        if(v == v2) {
            return;
        }
        int v3 = v1 - 1;
        while(v < v2) {
            double f = arr_f[v];
            arr_f[v] = arr_f[v3];
            arr_f[v3] = f;
            --v3;
            ++v;
        }
    }

    public static final void reverse(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        int v = arr_f.length / 2 - 1;
        if(v < 0) {
            return;
        }
        int v1 = b0.getLastIndex(arr_f);
        for(int v2 = 0; true; ++v2) {
            float f = arr_f[v2];
            arr_f[v2] = arr_f[v1];
            arr_f[v1] = f;
            --v1;
            if(v2 == v) {
                break;
            }
        }
    }

    public static final void reverse(float[] arr_f, int v, int v1) {
        A.checkNotNullParameter(arr_f, "<this>");
        kotlin.collections.g.Companion.checkRangeIndexes$kotlin_stdlib(v, v1, arr_f.length);
        int v2 = (v + v1) / 2;
        if(v == v2) {
            return;
        }
        int v3 = v1 - 1;
        while(v < v2) {
            float f = arr_f[v];
            arr_f[v] = arr_f[v3];
            arr_f[v3] = f;
            --v3;
            ++v;
        }
    }

    public static void reverse(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        int v = arr_v.length / 2 - 1;
        if(v < 0) {
            return;
        }
        int v1 = b0.getLastIndex(arr_v);
        for(int v2 = 0; true; ++v2) {
            int v3 = arr_v[v2];
            arr_v[v2] = arr_v[v1];
            arr_v[v1] = v3;
            --v1;
            if(v2 == v) {
                break;
            }
        }
    }

    public static void reverse(int[] arr_v, int v, int v1) {
        A.checkNotNullParameter(arr_v, "<this>");
        kotlin.collections.g.Companion.checkRangeIndexes$kotlin_stdlib(v, v1, arr_v.length);
        int v2 = (v + v1) / 2;
        if(v == v2) {
            return;
        }
        int v3 = v1 - 1;
        while(v < v2) {
            int v4 = arr_v[v];
            arr_v[v] = arr_v[v3];
            arr_v[v3] = v4;
            --v3;
            ++v;
        }
    }

    public static void reverse(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        int v = arr_v.length / 2 - 1;
        if(v < 0) {
            return;
        }
        int v1 = b0.getLastIndex(arr_v);
        for(int v2 = 0; true; ++v2) {
            long v3 = arr_v[v2];
            arr_v[v2] = arr_v[v1];
            arr_v[v1] = v3;
            --v1;
            if(v2 == v) {
                break;
            }
        }
    }

    public static void reverse(long[] arr_v, int v, int v1) {
        A.checkNotNullParameter(arr_v, "<this>");
        kotlin.collections.g.Companion.checkRangeIndexes$kotlin_stdlib(v, v1, arr_v.length);
        int v2 = (v + v1) / 2;
        if(v == v2) {
            return;
        }
        int v3 = v1 - 1;
        while(v < v2) {
            long v4 = arr_v[v];
            arr_v[v] = arr_v[v3];
            arr_v[v3] = v4;
            --v3;
            ++v;
        }
    }

    public static final void reverse(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "<this>");
        int v = arr_object.length / 2 - 1;
        if(v < 0) {
            return;
        }
        int v1 = b0.getLastIndex(arr_object);
        for(int v2 = 0; true; ++v2) {
            Object object0 = arr_object[v2];
            arr_object[v2] = arr_object[v1];
            arr_object[v1] = object0;
            --v1;
            if(v2 == v) {
                break;
            }
        }
    }

    public static final void reverse(Object[] arr_object, int v, int v1) {
        A.checkNotNullParameter(arr_object, "<this>");
        kotlin.collections.g.Companion.checkRangeIndexes$kotlin_stdlib(v, v1, arr_object.length);
        int v2 = (v + v1) / 2;
        if(v == v2) {
            return;
        }
        int v3 = v1 - 1;
        while(v < v2) {
            Object object0 = arr_object[v];
            arr_object[v] = arr_object[v3];
            arr_object[v3] = object0;
            --v3;
            ++v;
        }
    }

    public static void reverse(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        int v = arr_v.length / 2 - 1;
        if(v < 0) {
            return;
        }
        int v1 = b0.getLastIndex(arr_v);
        for(int v2 = 0; true; ++v2) {
            short v3 = arr_v[v2];
            arr_v[v2] = arr_v[v1];
            arr_v[v1] = v3;
            --v1;
            if(v2 == v) {
                break;
            }
        }
    }

    public static void reverse(short[] arr_v, int v, int v1) {
        A.checkNotNullParameter(arr_v, "<this>");
        kotlin.collections.g.Companion.checkRangeIndexes$kotlin_stdlib(v, v1, arr_v.length);
        int v2 = (v + v1) / 2;
        if(v == v2) {
            return;
        }
        int v3 = v1 - 1;
        while(v < v2) {
            short v4 = arr_v[v];
            arr_v[v] = arr_v[v3];
            arr_v[v3] = v4;
            --v3;
            ++v;
        }
    }

    public static final void reverse(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "<this>");
        int v = arr_z.length / 2 - 1;
        if(v < 0) {
            return;
        }
        int v1 = b0.getLastIndex(arr_z);
        for(int v2 = 0; true; ++v2) {
            boolean z = arr_z[v2];
            arr_z[v2] = arr_z[v1];
            arr_z[v1] = z;
            --v1;
            if(v2 == v) {
                break;
            }
        }
    }

    public static final void reverse(boolean[] arr_z, int v, int v1) {
        A.checkNotNullParameter(arr_z, "<this>");
        kotlin.collections.g.Companion.checkRangeIndexes$kotlin_stdlib(v, v1, arr_z.length);
        int v2 = (v + v1) / 2;
        if(v == v2) {
            return;
        }
        int v3 = v1 - 1;
        while(v < v2) {
            boolean z = arr_z[v];
            arr_z[v] = arr_z[v3];
            arr_z[v3] = z;
            --v3;
            ++v;
        }
    }

    public static final List reversed(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        if(arr_b.length == 0) {
            return h0.emptyList();
        }
        List list0 = b0.toMutableList(arr_b);
        p0.reverse(list0);
        return list0;
    }

    public static final List reversed(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        if(arr_c.length == 0) {
            return h0.emptyList();
        }
        List list0 = b0.toMutableList(arr_c);
        p0.reverse(list0);
        return list0;
    }

    public static final List reversed(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(arr_f.length == 0) {
            return h0.emptyList();
        }
        List list0 = b0.toMutableList(arr_f);
        p0.reverse(list0);
        return list0;
    }

    public static final List reversed(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(arr_f.length == 0) {
            return h0.emptyList();
        }
        List list0 = b0.toMutableList(arr_f);
        p0.reverse(list0);
        return list0;
    }

    public static final List reversed(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            return h0.emptyList();
        }
        List list0 = b0.toMutableList(arr_v);
        p0.reverse(list0);
        return list0;
    }

    public static final List reversed(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            return h0.emptyList();
        }
        List list0 = b0.toMutableList(arr_v);
        p0.reverse(list0);
        return list0;
    }

    public static List reversed(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "<this>");
        if(arr_object.length == 0) {
            return h0.emptyList();
        }
        List list0 = b0.toMutableList(arr_object);
        p0.reverse(list0);
        return list0;
    }

    public static final List reversed(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            return h0.emptyList();
        }
        List list0 = b0.toMutableList(arr_v);
        p0.reverse(list0);
        return list0;
    }

    public static final List reversed(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "<this>");
        if(arr_z.length == 0) {
            return h0.emptyList();
        }
        List list0 = b0.toMutableList(arr_z);
        p0.reverse(list0);
        return list0;
    }

    public static final byte[] reversedArray(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        if(arr_b.length == 0) {
            return arr_b;
        }
        byte[] arr_b1 = new byte[arr_b.length];
        int v = b0.getLastIndex(arr_b);
        if(v >= 0) {
            for(int v1 = 0; true; ++v1) {
                arr_b1[v - v1] = arr_b[v1];
                if(v1 == v) {
                    break;
                }
            }
        }
        return arr_b1;
    }

    public static final char[] reversedArray(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        if(arr_c.length == 0) {
            return arr_c;
        }
        char[] arr_c1 = new char[arr_c.length];
        int v = b0.getLastIndex(arr_c);
        if(v >= 0) {
            for(int v1 = 0; true; ++v1) {
                arr_c1[v - v1] = arr_c[v1];
                if(v1 == v) {
                    break;
                }
            }
        }
        return arr_c1;
    }

    public static final double[] reversedArray(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(arr_f.length == 0) {
            return arr_f;
        }
        double[] arr_f1 = new double[arr_f.length];
        int v = b0.getLastIndex(arr_f);
        if(v >= 0) {
            for(int v1 = 0; true; ++v1) {
                arr_f1[v - v1] = arr_f[v1];
                if(v1 == v) {
                    break;
                }
            }
        }
        return arr_f1;
    }

    public static final float[] reversedArray(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(arr_f.length == 0) {
            return arr_f;
        }
        float[] arr_f1 = new float[arr_f.length];
        int v = b0.getLastIndex(arr_f);
        if(v >= 0) {
            for(int v1 = 0; true; ++v1) {
                arr_f1[v - v1] = arr_f[v1];
                if(v1 == v) {
                    break;
                }
            }
        }
        return arr_f1;
    }

    public static final int[] reversedArray(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            return arr_v;
        }
        int[] arr_v1 = new int[arr_v.length];
        int v = b0.getLastIndex(arr_v);
        if(v >= 0) {
            for(int v1 = 0; true; ++v1) {
                arr_v1[v - v1] = arr_v[v1];
                if(v1 == v) {
                    break;
                }
            }
        }
        return arr_v1;
    }

    public static final long[] reversedArray(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            return arr_v;
        }
        long[] arr_v1 = new long[arr_v.length];
        int v = b0.getLastIndex(arr_v);
        if(v >= 0) {
            for(int v1 = 0; true; ++v1) {
                arr_v1[v - v1] = arr_v[v1];
                if(v1 == v) {
                    break;
                }
            }
        }
        return arr_v1;
    }

    public static final Object[] reversedArray(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "<this>");
        if(arr_object.length == 0) {
            return arr_object;
        }
        Object[] arr_object1 = w.arrayOfNulls(arr_object, arr_object.length);
        int v = b0.getLastIndex(arr_object);
        if(v >= 0) {
            for(int v1 = 0; true; ++v1) {
                arr_object1[v - v1] = arr_object[v1];
                if(v1 == v) {
                    break;
                }
            }
        }
        return arr_object1;
    }

    public static final short[] reversedArray(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            return arr_v;
        }
        short[] arr_v1 = new short[arr_v.length];
        int v = b0.getLastIndex(arr_v);
        if(v >= 0) {
            for(int v1 = 0; true; ++v1) {
                arr_v1[v - v1] = arr_v[v1];
                if(v1 == v) {
                    break;
                }
            }
        }
        return arr_v1;
    }

    public static final boolean[] reversedArray(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "<this>");
        if(arr_z.length == 0) {
            return arr_z;
        }
        boolean[] arr_z1 = new boolean[arr_z.length];
        int v = b0.getLastIndex(arr_z);
        if(v >= 0) {
            for(int v1 = 0; true; ++v1) {
                arr_z1[v - v1] = arr_z[v1];
                if(v1 == v) {
                    break;
                }
            }
        }
        return arr_z1;
    }

    public static final List runningFold(Object[] arr_object, Object object0, p p0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(p0, "operation");
        if(arr_object.length == 0) {
            return f0.listOf(object0);
        }
        List list0 = new ArrayList(arr_object.length + 1);
        ((ArrayList)list0).add(object0);
        for(int v = 0; v < arr_object.length; ++v) {
            object0 = p0.invoke(object0, arr_object[v]);
            ((ArrayList)list0).add(object0);
        }
        return list0;
    }

    public static final List runningFoldIndexed(Object[] arr_object, Object object0, q q0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(q0, "operation");
        if(arr_object.length == 0) {
            return f0.listOf(object0);
        }
        List list0 = new ArrayList(arr_object.length + 1);
        ((ArrayList)list0).add(object0);
        for(int v = 0; v < arr_object.length; ++v) {
            object0 = q0.invoke(v, object0, arr_object[v]);
            ((ArrayList)list0).add(object0);
        }
        return list0;
    }

    public static final List runningReduce(Object[] arr_object, p p0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(p0, "operation");
        if(arr_object.length == 0) {
            return h0.emptyList();
        }
        Object object0 = arr_object[0];
        List list0 = new ArrayList(arr_object.length);
        ((ArrayList)list0).add(object0);
        for(int v = 1; v < arr_object.length; ++v) {
            object0 = p0.invoke(object0, arr_object[v]);
            ((ArrayList)list0).add(object0);
        }
        return list0;
    }

    public static final List runningReduceIndexed(Object[] arr_object, q q0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(q0, "operation");
        if(arr_object.length == 0) {
            return h0.emptyList();
        }
        Object object0 = arr_object[0];
        List list0 = new ArrayList(arr_object.length);
        ((ArrayList)list0).add(object0);
        for(int v = 1; v < arr_object.length; ++v) {
            object0 = q0.invoke(v, object0, arr_object[v]);
            ((ArrayList)list0).add(object0);
        }
        return list0;
    }

    public static final List scan(Object[] arr_object, Object object0, p p0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(p0, "operation");
        if(arr_object.length == 0) {
            return f0.listOf(object0);
        }
        ArrayList arrayList0 = new ArrayList(arr_object.length + 1);
        arrayList0.add(object0);
        for(int v = 0; v < arr_object.length; ++v) {
            object0 = p0.invoke(object0, arr_object[v]);
            arrayList0.add(object0);
        }
        return arrayList0;
    }

    public static final List scanIndexed(Object[] arr_object, Object object0, q q0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(q0, "operation");
        if(arr_object.length == 0) {
            return f0.listOf(object0);
        }
        ArrayList arrayList0 = new ArrayList(arr_object.length + 1);
        arrayList0.add(object0);
        for(int v = 0; v < arr_object.length; ++v) {
            object0 = q0.invoke(v, object0, arr_object[v]);
            arrayList0.add(object0);
        }
        return arrayList0;
    }

    public static final void shuffle(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        b0.shuffle(arr_b, g.Default);
    }

    public static final void shuffle(byte[] arr_b, g g0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(g0, "random");
        for(int v = b0.getLastIndex(arr_b); v > 0; --v) {
            int v1 = g0.nextInt(v + 1);
            byte b = arr_b[v];
            arr_b[v] = arr_b[v1];
            arr_b[v1] = b;
        }
    }

    public static final void shuffle(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        b0.shuffle(arr_c, g.Default);
    }

    public static final void shuffle(char[] arr_c, g g0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(g0, "random");
        for(int v = b0.getLastIndex(arr_c); v > 0; --v) {
            int v1 = g0.nextInt(v + 1);
            char c = arr_c[v];
            arr_c[v] = arr_c[v1];
            arr_c[v1] = c;
        }
    }

    public static final void shuffle(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        b0.shuffle(arr_f, g.Default);
    }

    public static final void shuffle(double[] arr_f, g g0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(g0, "random");
        for(int v = b0.getLastIndex(arr_f); v > 0; --v) {
            int v1 = g0.nextInt(v + 1);
            double f = arr_f[v];
            arr_f[v] = arr_f[v1];
            arr_f[v1] = f;
        }
    }

    public static final void shuffle(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        b0.shuffle(arr_f, g.Default);
    }

    public static final void shuffle(float[] arr_f, g g0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(g0, "random");
        for(int v = b0.getLastIndex(arr_f); v > 0; --v) {
            int v1 = g0.nextInt(v + 1);
            float f = arr_f[v];
            arr_f[v] = arr_f[v1];
            arr_f[v1] = f;
        }
    }

    public static final void shuffle(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        b0.shuffle(arr_v, g.Default);
    }

    public static final void shuffle(int[] arr_v, g g0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(g0, "random");
        for(int v = b0.getLastIndex(arr_v); v > 0; --v) {
            int v1 = g0.nextInt(v + 1);
            int v2 = arr_v[v];
            arr_v[v] = arr_v[v1];
            arr_v[v1] = v2;
        }
    }

    public static final void shuffle(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        b0.shuffle(arr_v, g.Default);
    }

    public static final void shuffle(long[] arr_v, g g0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(g0, "random");
        for(int v = b0.getLastIndex(arr_v); v > 0; --v) {
            int v1 = g0.nextInt(v + 1);
            long v2 = arr_v[v];
            arr_v[v] = arr_v[v1];
            arr_v[v1] = v2;
        }
    }

    public static final void shuffle(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "<this>");
        b0.shuffle(arr_object, g.Default);
    }

    public static final void shuffle(Object[] arr_object, g g0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(g0, "random");
        for(int v = b0.getLastIndex(arr_object); v > 0; --v) {
            int v1 = g0.nextInt(v + 1);
            Object object0 = arr_object[v];
            arr_object[v] = arr_object[v1];
            arr_object[v1] = object0;
        }
    }

    public static final void shuffle(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        b0.shuffle(arr_v, g.Default);
    }

    public static final void shuffle(short[] arr_v, g g0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(g0, "random");
        for(int v = b0.getLastIndex(arr_v); v > 0; --v) {
            int v1 = g0.nextInt(v + 1);
            short v2 = arr_v[v];
            arr_v[v] = arr_v[v1];
            arr_v[v1] = v2;
        }
    }

    public static final void shuffle(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "<this>");
        b0.shuffle(arr_z, g.Default);
    }

    public static final void shuffle(boolean[] arr_z, g g0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(g0, "random");
        for(int v = b0.getLastIndex(arr_z); v > 0; --v) {
            int v1 = g0.nextInt(v + 1);
            boolean z = arr_z[v];
            arr_z[v] = arr_z[v1];
            arr_z[v1] = z;
        }
    }

    public static final byte single(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        switch(arr_b.length) {
            case 0: {
                throw new NoSuchElementException("Array is empty.");
            }
            case 1: {
                return arr_b[0];
            }
            default: {
                throw new IllegalArgumentException("Array has more than one element.");
            }
        }
    }

    public static final byte single(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        Object object0 = null;
        boolean z = false;
        for(int v = 0; v < arr_b.length; ++v) {
            int v1 = arr_b[v];
            if(((Boolean)l0.invoke(((byte)v1))).booleanValue()) {
                if(z) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                object0 = (byte)v1;
                z = true;
                continue;
            }
        }
        if(!z) {
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Byte");
        return (byte)(((Byte)object0));
    }

    public static char single(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        switch(arr_c.length) {
            case 0: {
                throw new NoSuchElementException("Array is empty.");
            }
            case 1: {
                return arr_c[0];
            }
            default: {
                throw new IllegalArgumentException("Array has more than one element.");
            }
        }
    }

    public static final char single(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        Object object0 = null;
        boolean z = false;
        for(int v = 0; v < arr_c.length; ++v) {
            int v1 = arr_c[v];
            if(((Boolean)l0.invoke(Character.valueOf(((char)v1)))).booleanValue()) {
                if(z) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                object0 = Character.valueOf(((char)v1));
                z = true;
                continue;
            }
        }
        if(!z) {
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Char");
        return ((Character)object0).charValue();
    }

    public static final double single(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        switch(arr_f.length) {
            case 0: {
                throw new NoSuchElementException("Array is empty.");
            }
            case 1: {
                return arr_f[0];
            }
            default: {
                throw new IllegalArgumentException("Array has more than one element.");
            }
        }
    }

    public static final double single(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        Object object0 = null;
        boolean z = false;
        for(int v = 0; v < arr_f.length; ++v) {
            double f = arr_f[v];
            if(((Boolean)l0.invoke(f)).booleanValue()) {
                if(z) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                object0 = f;
                z = true;
                continue;
            }
        }
        if(!z) {
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Double");
        return (double)(((Double)object0));
    }

    public static final float single(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        switch(arr_f.length) {
            case 0: {
                throw new NoSuchElementException("Array is empty.");
            }
            case 1: {
                return arr_f[0];
            }
            default: {
                throw new IllegalArgumentException("Array has more than one element.");
            }
        }
    }

    public static final float single(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        Object object0 = null;
        boolean z = false;
        for(int v = 0; v < arr_f.length; ++v) {
            float f = arr_f[v];
            if(((Boolean)l0.invoke(f)).booleanValue()) {
                if(z) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                object0 = f;
                z = true;
                continue;
            }
        }
        if(!z) {
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Float");
        return (float)(((Float)object0));
    }

    public static final int single(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        switch(arr_v.length) {
            case 0: {
                throw new NoSuchElementException("Array is empty.");
            }
            case 1: {
                return arr_v[0];
            }
            default: {
                throw new IllegalArgumentException("Array has more than one element.");
            }
        }
    }

    public static final int single(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        Object object0 = null;
        boolean z = false;
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            if(((Boolean)l0.invoke(v1)).booleanValue()) {
                if(z) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                object0 = v1;
                z = true;
                continue;
            }
        }
        if(!z) {
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Int");
        return (int)(((Integer)object0));
    }

    public static final long single(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        switch(arr_v.length) {
            case 0: {
                throw new NoSuchElementException("Array is empty.");
            }
            case 1: {
                return arr_v[0];
            }
            default: {
                throw new IllegalArgumentException("Array has more than one element.");
            }
        }
    }

    public static final long single(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        Object object0 = null;
        boolean z = false;
        for(int v = 0; v < arr_v.length; ++v) {
            long v1 = arr_v[v];
            if(((Boolean)l0.invoke(v1)).booleanValue()) {
                if(z) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                object0 = v1;
                z = true;
                continue;
            }
        }
        if(!z) {
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Long");
        return (long)(((Long)object0));
    }

    public static Object single(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "<this>");
        switch(arr_object.length) {
            case 0: {
                throw new NoSuchElementException("Array is empty.");
            }
            case 1: {
                return arr_object[0];
            }
            default: {
                throw new IllegalArgumentException("Array has more than one element.");
            }
        }
    }

    public static final Object single(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        Object object0 = null;
        boolean z = false;
        for(int v = 0; v < arr_object.length; ++v) {
            Object object1 = arr_object[v];
            if(((Boolean)l0.invoke(object1)).booleanValue()) {
                if(z) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                z = true;
                object0 = object1;
                continue;
            }
        }
        if(!z) {
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        return object0;
    }

    public static final short single(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        switch(arr_v.length) {
            case 0: {
                throw new NoSuchElementException("Array is empty.");
            }
            case 1: {
                return arr_v[0];
            }
            default: {
                throw new IllegalArgumentException("Array has more than one element.");
            }
        }
    }

    public static final short single(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        Object object0 = null;
        boolean z = false;
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            if(((Boolean)l0.invoke(((short)v1))).booleanValue()) {
                if(z) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                object0 = (short)v1;
                z = true;
                continue;
            }
        }
        if(!z) {
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Short");
        return (short)(((Short)object0));
    }

    public static final boolean single(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "<this>");
        switch(arr_z.length) {
            case 0: {
                throw new NoSuchElementException("Array is empty.");
            }
            case 1: {
                return arr_z[0];
            }
            default: {
                throw new IllegalArgumentException("Array has more than one element.");
            }
        }
    }

    public static final boolean single(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        Object object0 = null;
        boolean z = false;
        for(int v = 0; v < arr_z.length; ++v) {
            boolean z1 = arr_z[v];
            if(((Boolean)l0.invoke(Boolean.valueOf(z1))).booleanValue()) {
                if(z) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                object0 = Boolean.valueOf(z1);
                z = true;
                continue;
            }
        }
        if(!z) {
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean)object0).booleanValue();
    }

    public static final Boolean singleOrNull(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "<this>");
        return arr_z.length == 1 ? Boolean.valueOf(arr_z[0]) : null;
    }

    public static final Boolean singleOrNull(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        Boolean boolean0 = null;
        boolean z = false;
        for(int v = 0; v < arr_z.length; ++v) {
            boolean z1 = arr_z[v];
            if(((Boolean)l0.invoke(Boolean.valueOf(z1))).booleanValue()) {
                if(z) {
                    return null;
                }
                boolean0 = Boolean.valueOf(z1);
                z = true;
            }
        }
        return z ? boolean0 : null;
    }

    public static final Byte singleOrNull(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        return arr_b.length == 1 ? ((byte)arr_b[0]) : null;
    }

    public static final Byte singleOrNull(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        Byte byte0 = null;
        boolean z = false;
        for(int v = 0; v < arr_b.length; ++v) {
            int v1 = arr_b[v];
            if(((Boolean)l0.invoke(((byte)v1))).booleanValue()) {
                if(z) {
                    return null;
                }
                byte0 = (byte)v1;
                z = true;
            }
        }
        return z ? byte0 : null;
    }

    public static final Character singleOrNull(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        return arr_c.length == 1 ? Character.valueOf(arr_c[0]) : null;
    }

    public static final Character singleOrNull(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        Character character0 = null;
        boolean z = false;
        for(int v = 0; v < arr_c.length; ++v) {
            int v1 = arr_c[v];
            if(((Boolean)l0.invoke(Character.valueOf(((char)v1)))).booleanValue()) {
                if(z) {
                    return null;
                }
                character0 = Character.valueOf(((char)v1));
                z = true;
            }
        }
        return z ? character0 : null;
    }

    public static final Double singleOrNull(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return arr_f.length == 1 ? ((double)arr_f[0]) : null;
    }

    public static final Double singleOrNull(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        Double double0 = null;
        boolean z = false;
        for(int v = 0; v < arr_f.length; ++v) {
            double f = arr_f[v];
            if(((Boolean)l0.invoke(f)).booleanValue()) {
                if(z) {
                    return null;
                }
                double0 = f;
                z = true;
            }
        }
        return z ? double0 : null;
    }

    public static final Float singleOrNull(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return arr_f.length == 1 ? ((float)arr_f[0]) : null;
    }

    public static final Float singleOrNull(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        Float float0 = null;
        boolean z = false;
        for(int v = 0; v < arr_f.length; ++v) {
            float f = arr_f[v];
            if(((Boolean)l0.invoke(f)).booleanValue()) {
                if(z) {
                    return null;
                }
                float0 = f;
                z = true;
            }
        }
        return z ? float0 : null;
    }

    public static final Integer singleOrNull(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return arr_v.length == 1 ? ((int)arr_v[0]) : null;
    }

    public static final Integer singleOrNull(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        Integer integer0 = null;
        boolean z = false;
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            if(((Boolean)l0.invoke(v1)).booleanValue()) {
                if(z) {
                    return null;
                }
                integer0 = v1;
                z = true;
            }
        }
        return z ? integer0 : null;
    }

    public static final Long singleOrNull(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return arr_v.length == 1 ? ((long)arr_v[0]) : null;
    }

    public static final Long singleOrNull(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        Long long0 = null;
        boolean z = false;
        for(int v = 0; v < arr_v.length; ++v) {
            long v1 = arr_v[v];
            if(((Boolean)l0.invoke(v1)).booleanValue()) {
                if(z) {
                    return null;
                }
                long0 = v1;
                z = true;
            }
        }
        return z ? long0 : null;
    }

    public static Object singleOrNull(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "<this>");
        return arr_object.length == 1 ? arr_object[0] : null;
    }

    public static final Object singleOrNull(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        Object object0 = null;
        boolean z = false;
        for(int v = 0; v < arr_object.length; ++v) {
            Object object1 = arr_object[v];
            if(((Boolean)l0.invoke(object1)).booleanValue()) {
                if(z) {
                    return null;
                }
                z = true;
                object0 = object1;
            }
        }
        return z ? object0 : null;
    }

    public static final Short singleOrNull(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return arr_v.length == 1 ? ((short)arr_v[0]) : null;
    }

    public static final Short singleOrNull(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        Short short0 = null;
        boolean z = false;
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            if(((Boolean)l0.invoke(((short)v1))).booleanValue()) {
                if(z) {
                    return null;
                }
                short0 = (short)v1;
                z = true;
            }
        }
        return z ? short0 : null;
    }

    public static final List slice(byte[] arr_b, Z7.q q0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(q0, "indices");
        return q0.isEmpty() ? h0.emptyList() : G.asList(G.copyOfRange(arr_b, ((int)q0.getStart()), ((int)q0.getEndInclusive()) + 1));
    }

    public static final List slice(byte[] arr_b, Iterable iterable0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(iterable0, "indices");
        int v = i0.collectionSizeOrDefault(iterable0, 10);
        if(v == 0) {
            return h0.emptyList();
        }
        List list0 = new ArrayList(v);
        for(Object object0: iterable0) {
            ((ArrayList)list0).add(((byte)arr_b[((Number)object0).intValue()]));
        }
        return list0;
    }

    public static final List slice(char[] arr_c, Z7.q q0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(q0, "indices");
        return q0.isEmpty() ? h0.emptyList() : G.asList(G.copyOfRange(arr_c, ((int)q0.getStart()), ((int)q0.getEndInclusive()) + 1));
    }

    public static final List slice(char[] arr_c, Iterable iterable0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(iterable0, "indices");
        int v = i0.collectionSizeOrDefault(iterable0, 10);
        if(v == 0) {
            return h0.emptyList();
        }
        List list0 = new ArrayList(v);
        for(Object object0: iterable0) {
            ((ArrayList)list0).add(Character.valueOf(arr_c[((Number)object0).intValue()]));
        }
        return list0;
    }

    public static final List slice(double[] arr_f, Z7.q q0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(q0, "indices");
        return q0.isEmpty() ? h0.emptyList() : G.asList(G.copyOfRange(arr_f, ((int)q0.getStart()), ((int)q0.getEndInclusive()) + 1));
    }

    public static final List slice(double[] arr_f, Iterable iterable0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(iterable0, "indices");
        int v = i0.collectionSizeOrDefault(iterable0, 10);
        if(v == 0) {
            return h0.emptyList();
        }
        List list0 = new ArrayList(v);
        for(Object object0: iterable0) {
            ((ArrayList)list0).add(((double)arr_f[((Number)object0).intValue()]));
        }
        return list0;
    }

    public static final List slice(float[] arr_f, Z7.q q0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(q0, "indices");
        return q0.isEmpty() ? h0.emptyList() : G.asList(G.copyOfRange(arr_f, ((int)q0.getStart()), ((int)q0.getEndInclusive()) + 1));
    }

    public static final List slice(float[] arr_f, Iterable iterable0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(iterable0, "indices");
        int v = i0.collectionSizeOrDefault(iterable0, 10);
        if(v == 0) {
            return h0.emptyList();
        }
        List list0 = new ArrayList(v);
        for(Object object0: iterable0) {
            ((ArrayList)list0).add(((float)arr_f[((Number)object0).intValue()]));
        }
        return list0;
    }

    public static final List slice(int[] arr_v, Z7.q q0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(q0, "indices");
        return q0.isEmpty() ? h0.emptyList() : G.asList(G.copyOfRange(arr_v, ((int)q0.getStart()), ((int)q0.getEndInclusive()) + 1));
    }

    public static final List slice(int[] arr_v, Iterable iterable0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(iterable0, "indices");
        int v = i0.collectionSizeOrDefault(iterable0, 10);
        if(v == 0) {
            return h0.emptyList();
        }
        List list0 = new ArrayList(v);
        for(Object object0: iterable0) {
            ((ArrayList)list0).add(((int)arr_v[((Number)object0).intValue()]));
        }
        return list0;
    }

    public static final List slice(long[] arr_v, Z7.q q0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(q0, "indices");
        return q0.isEmpty() ? h0.emptyList() : G.asList(G.copyOfRange(arr_v, ((int)q0.getStart()), ((int)q0.getEndInclusive()) + 1));
    }

    public static final List slice(long[] arr_v, Iterable iterable0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(iterable0, "indices");
        int v = i0.collectionSizeOrDefault(iterable0, 10);
        if(v == 0) {
            return h0.emptyList();
        }
        List list0 = new ArrayList(v);
        for(Object object0: iterable0) {
            ((ArrayList)list0).add(((long)arr_v[((Number)object0).intValue()]));
        }
        return list0;
    }

    public static List slice(Object[] arr_object, Z7.q q0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(q0, "indices");
        return q0.isEmpty() ? h0.emptyList() : G.asList(G.copyOfRange(arr_object, ((int)q0.getStart()), ((int)q0.getEndInclusive()) + 1));
    }

    public static final List slice(Object[] arr_object, Iterable iterable0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(iterable0, "indices");
        int v = i0.collectionSizeOrDefault(iterable0, 10);
        if(v == 0) {
            return h0.emptyList();
        }
        List list0 = new ArrayList(v);
        for(Object object0: iterable0) {
            ((ArrayList)list0).add(arr_object[((Number)object0).intValue()]);
        }
        return list0;
    }

    public static final List slice(short[] arr_v, Z7.q q0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(q0, "indices");
        return q0.isEmpty() ? h0.emptyList() : G.asList(G.copyOfRange(arr_v, ((int)q0.getStart()), ((int)q0.getEndInclusive()) + 1));
    }

    public static final List slice(short[] arr_v, Iterable iterable0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(iterable0, "indices");
        int v = i0.collectionSizeOrDefault(iterable0, 10);
        if(v == 0) {
            return h0.emptyList();
        }
        List list0 = new ArrayList(v);
        for(Object object0: iterable0) {
            ((ArrayList)list0).add(((short)arr_v[((Number)object0).intValue()]));
        }
        return list0;
    }

    public static final List slice(boolean[] arr_z, Z7.q q0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(q0, "indices");
        return q0.isEmpty() ? h0.emptyList() : G.asList(G.copyOfRange(arr_z, ((int)q0.getStart()), ((int)q0.getEndInclusive()) + 1));
    }

    public static final List slice(boolean[] arr_z, Iterable iterable0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(iterable0, "indices");
        int v = i0.collectionSizeOrDefault(iterable0, 10);
        if(v == 0) {
            return h0.emptyList();
        }
        List list0 = new ArrayList(v);
        for(Object object0: iterable0) {
            ((ArrayList)list0).add(Boolean.valueOf(arr_z[((Number)object0).intValue()]));
        }
        return list0;
    }

    public static byte[] sliceArray(byte[] arr_b, Z7.q q0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(q0, "indices");
        return q0.isEmpty() ? new byte[0] : G.copyOfRange(arr_b, ((int)q0.getStart()), ((int)q0.getEndInclusive()) + 1);
    }

    public static byte[] sliceArray(byte[] arr_b, Collection collection0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(collection0, "indices");
        byte[] arr_b1 = new byte[collection0.size()];
        int v = 0;
        for(Object object0: collection0) {
            arr_b1[v] = arr_b[((Number)object0).intValue()];
            ++v;
        }
        return arr_b1;
    }

    public static final char[] sliceArray(char[] arr_c, Z7.q q0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(q0, "indices");
        return q0.isEmpty() ? new char[0] : G.copyOfRange(arr_c, ((int)q0.getStart()), ((int)q0.getEndInclusive()) + 1);
    }

    public static final char[] sliceArray(char[] arr_c, Collection collection0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(collection0, "indices");
        char[] arr_c1 = new char[collection0.size()];
        int v = 0;
        for(Object object0: collection0) {
            arr_c1[v] = arr_c[((Number)object0).intValue()];
            ++v;
        }
        return arr_c1;
    }

    public static final double[] sliceArray(double[] arr_f, Z7.q q0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(q0, "indices");
        return q0.isEmpty() ? new double[0] : G.copyOfRange(arr_f, ((int)q0.getStart()), ((int)q0.getEndInclusive()) + 1);
    }

    public static final double[] sliceArray(double[] arr_f, Collection collection0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(collection0, "indices");
        double[] arr_f1 = new double[collection0.size()];
        int v = 0;
        for(Object object0: collection0) {
            arr_f1[v] = arr_f[((Number)object0).intValue()];
            ++v;
        }
        return arr_f1;
    }

    public static final float[] sliceArray(float[] arr_f, Z7.q q0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(q0, "indices");
        return q0.isEmpty() ? new float[0] : G.copyOfRange(arr_f, ((int)q0.getStart()), ((int)q0.getEndInclusive()) + 1);
    }

    public static final float[] sliceArray(float[] arr_f, Collection collection0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(collection0, "indices");
        float[] arr_f1 = new float[collection0.size()];
        int v = 0;
        for(Object object0: collection0) {
            arr_f1[v] = arr_f[((Number)object0).intValue()];
            ++v;
        }
        return arr_f1;
    }

    public static int[] sliceArray(int[] arr_v, Z7.q q0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(q0, "indices");
        return q0.isEmpty() ? new int[0] : G.copyOfRange(arr_v, ((int)q0.getStart()), ((int)q0.getEndInclusive()) + 1);
    }

    public static int[] sliceArray(int[] arr_v, Collection collection0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(collection0, "indices");
        int[] arr_v1 = new int[collection0.size()];
        int v = 0;
        for(Object object0: collection0) {
            arr_v1[v] = arr_v[((Number)object0).intValue()];
            ++v;
        }
        return arr_v1;
    }

    public static long[] sliceArray(long[] arr_v, Z7.q q0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(q0, "indices");
        return q0.isEmpty() ? new long[0] : G.copyOfRange(arr_v, ((int)q0.getStart()), ((int)q0.getEndInclusive()) + 1);
    }

    public static long[] sliceArray(long[] arr_v, Collection collection0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(collection0, "indices");
        long[] arr_v1 = new long[collection0.size()];
        int v = 0;
        for(Object object0: collection0) {
            arr_v1[v] = arr_v[((Number)object0).intValue()];
            ++v;
        }
        return arr_v1;
    }

    public static final Object[] sliceArray(Object[] arr_object, Z7.q q0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(q0, "indices");
        return q0.isEmpty() ? G.copyOfRange(arr_object, 0, 0) : G.copyOfRange(arr_object, ((int)q0.getStart()), ((int)q0.getEndInclusive()) + 1);
    }

    public static final Object[] sliceArray(Object[] arr_object, Collection collection0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(collection0, "indices");
        Object[] arr_object1 = w.arrayOfNulls(arr_object, collection0.size());
        int v = 0;
        for(Object object0: collection0) {
            arr_object1[v] = arr_object[((Number)object0).intValue()];
            ++v;
        }
        return arr_object1;
    }

    public static short[] sliceArray(short[] arr_v, Z7.q q0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(q0, "indices");
        return q0.isEmpty() ? new short[0] : G.copyOfRange(arr_v, ((int)q0.getStart()), ((int)q0.getEndInclusive()) + 1);
    }

    public static short[] sliceArray(short[] arr_v, Collection collection0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(collection0, "indices");
        short[] arr_v1 = new short[collection0.size()];
        int v = 0;
        for(Object object0: collection0) {
            arr_v1[v] = arr_v[((Number)object0).intValue()];
            ++v;
        }
        return arr_v1;
    }

    public static final boolean[] sliceArray(boolean[] arr_z, Z7.q q0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(q0, "indices");
        return q0.isEmpty() ? new boolean[0] : G.copyOfRange(arr_z, ((int)q0.getStart()), ((int)q0.getEndInclusive()) + 1);
    }

    public static final boolean[] sliceArray(boolean[] arr_z, Collection collection0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(collection0, "indices");
        boolean[] arr_z1 = new boolean[collection0.size()];
        int v = 0;
        for(Object object0: collection0) {
            arr_z1[v] = arr_z[((Number)object0).intValue()];
            ++v;
        }
        return arr_z1;
    }

    public static final void sortBy(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_object.length > 1) {
            G.sortWith(arr_object, new c(l0));
        }
    }

    public static final void sortByDescending(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(arr_object.length > 1) {
            G.sortWith(arr_object, new d(l0));
        }
    }

    public static final void sortDescending(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        if(arr_b.length > 1) {
            G.sort(arr_b);
            b0.reverse(arr_b);
        }
    }

    public static final void sortDescending(byte[] arr_b, int v, int v1) {
        A.checkNotNullParameter(arr_b, "<this>");
        G.sort(arr_b, v, v1);
        b0.reverse(arr_b, v, v1);
    }

    public static final void sortDescending(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        if(arr_c.length > 1) {
            G.sort(arr_c);
            b0.reverse(arr_c);
        }
    }

    public static final void sortDescending(char[] arr_c, int v, int v1) {
        A.checkNotNullParameter(arr_c, "<this>");
        G.sort(arr_c, v, v1);
        b0.reverse(arr_c, v, v1);
    }

    public static final void sortDescending(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(arr_f.length > 1) {
            G.sort(arr_f);
            b0.reverse(arr_f);
        }
    }

    public static final void sortDescending(double[] arr_f, int v, int v1) {
        A.checkNotNullParameter(arr_f, "<this>");
        G.sort(arr_f, v, v1);
        b0.reverse(arr_f, v, v1);
    }

    public static final void sortDescending(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(arr_f.length > 1) {
            G.sort(arr_f);
            b0.reverse(arr_f);
        }
    }

    public static void sortDescending(float[] arr_f, int v, int v1) {
        A.checkNotNullParameter(arr_f, "<this>");
        G.sort(arr_f, v, v1);
        b0.reverse(arr_f, v, v1);
    }

    public static final void sortDescending(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length > 1) {
            G.sort(arr_v);
            b0.reverse(arr_v);
        }
    }

    public static void sortDescending(int[] arr_v, int v, int v1) {
        A.checkNotNullParameter(arr_v, "<this>");
        G.sort(arr_v, v, v1);
        b0.reverse(arr_v, v, v1);
    }

    public static final void sortDescending(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length > 1) {
            G.sort(arr_v);
            b0.reverse(arr_v);
        }
    }

    public static final void sortDescending(long[] arr_v, int v, int v1) {
        A.checkNotNullParameter(arr_v, "<this>");
        G.sort(arr_v, v, v1);
        b0.reverse(arr_v, v, v1);
    }

    public static final void sortDescending(Comparable[] arr_comparable) {
        A.checkNotNullParameter(arr_comparable, "<this>");
        G.sortWith(arr_comparable, e.reverseOrder());
    }

    public static final void sortDescending(Comparable[] arr_comparable, int v, int v1) {
        A.checkNotNullParameter(arr_comparable, "<this>");
        G.sortWith(arr_comparable, e.reverseOrder(), v, v1);
    }

    public static final void sortDescending(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length > 1) {
            G.sort(arr_v);
            b0.reverse(arr_v);
        }
    }

    public static final void sortDescending(short[] arr_v, int v, int v1) {
        A.checkNotNullParameter(arr_v, "<this>");
        G.sort(arr_v, v, v1);
        b0.reverse(arr_v, v, v1);
    }

    public static final List sorted(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        Byte[] arr_byte = G.toTypedArray(arr_b);
        G.sort(arr_byte);
        return G.asList(arr_byte);
    }

    public static final List sorted(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        Character[] arr_character = G.toTypedArray(arr_c);
        G.sort(arr_character);
        return G.asList(arr_character);
    }

    public static final List sorted(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        Double[] arr_double = G.toTypedArray(arr_f);
        G.sort(arr_double);
        return G.asList(arr_double);
    }

    public static final List sorted(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        Float[] arr_float = G.toTypedArray(arr_f);
        G.sort(arr_float);
        return G.asList(arr_float);
    }

    public static final List sorted(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        Integer[] arr_integer = G.toTypedArray(arr_v);
        G.sort(arr_integer);
        return G.asList(arr_integer);
    }

    public static final List sorted(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        Long[] arr_long = G.toTypedArray(arr_v);
        G.sort(arr_long);
        return G.asList(arr_long);
    }

    public static final List sorted(Comparable[] arr_comparable) {
        A.checkNotNullParameter(arr_comparable, "<this>");
        return G.asList(b0.sortedArray(arr_comparable));
    }

    public static final List sorted(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        Short[] arr_short = G.toTypedArray(arr_v);
        G.sort(arr_short);
        return G.asList(arr_short);
    }

    public static final byte[] sortedArray(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        if(arr_b.length == 0) {
            return arr_b;
        }
        byte[] arr_b1 = Arrays.copyOf(arr_b, arr_b.length);
        A.checkNotNullExpressionValue(arr_b1, "copyOf(...)");
        G.sort(arr_b1);
        return arr_b1;
    }

    public static final char[] sortedArray(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        if(arr_c.length == 0) {
            return arr_c;
        }
        char[] arr_c1 = Arrays.copyOf(arr_c, arr_c.length);
        A.checkNotNullExpressionValue(arr_c1, "copyOf(...)");
        G.sort(arr_c1);
        return arr_c1;
    }

    public static final double[] sortedArray(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(arr_f.length == 0) {
            return arr_f;
        }
        double[] arr_f1 = Arrays.copyOf(arr_f, arr_f.length);
        A.checkNotNullExpressionValue(arr_f1, "copyOf(...)");
        G.sort(arr_f1);
        return arr_f1;
    }

    public static final float[] sortedArray(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(arr_f.length == 0) {
            return arr_f;
        }
        float[] arr_f1 = Arrays.copyOf(arr_f, arr_f.length);
        A.checkNotNullExpressionValue(arr_f1, "copyOf(...)");
        G.sort(arr_f1);
        return arr_f1;
    }

    public static final int[] sortedArray(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            return arr_v;
        }
        int[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
        A.checkNotNullExpressionValue(arr_v1, "copyOf(...)");
        G.sort(arr_v1);
        return arr_v1;
    }

    public static final long[] sortedArray(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            return arr_v;
        }
        long[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
        A.checkNotNullExpressionValue(arr_v1, "copyOf(...)");
        G.sort(arr_v1);
        return arr_v1;
    }

    public static final Comparable[] sortedArray(Comparable[] arr_comparable) {
        A.checkNotNullParameter(arr_comparable, "<this>");
        if(arr_comparable.length == 0) {
            return arr_comparable;
        }
        Object[] arr_object = Arrays.copyOf(arr_comparable, arr_comparable.length);
        A.checkNotNullExpressionValue(arr_object, "copyOf(...)");
        G.sort(((Comparable[])arr_object));
        return (Comparable[])arr_object;
    }

    public static final short[] sortedArray(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            return arr_v;
        }
        short[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
        A.checkNotNullExpressionValue(arr_v1, "copyOf(...)");
        G.sort(arr_v1);
        return arr_v1;
    }

    public static final byte[] sortedArrayDescending(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        if(arr_b.length == 0) {
            return arr_b;
        }
        byte[] arr_b1 = Arrays.copyOf(arr_b, arr_b.length);
        A.checkNotNullExpressionValue(arr_b1, "copyOf(...)");
        b0.sortDescending(arr_b1);
        return arr_b1;
    }

    public static final char[] sortedArrayDescending(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        if(arr_c.length == 0) {
            return arr_c;
        }
        char[] arr_c1 = Arrays.copyOf(arr_c, arr_c.length);
        A.checkNotNullExpressionValue(arr_c1, "copyOf(...)");
        b0.sortDescending(arr_c1);
        return arr_c1;
    }

    public static final double[] sortedArrayDescending(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(arr_f.length == 0) {
            return arr_f;
        }
        double[] arr_f1 = Arrays.copyOf(arr_f, arr_f.length);
        A.checkNotNullExpressionValue(arr_f1, "copyOf(...)");
        b0.sortDescending(arr_f1);
        return arr_f1;
    }

    public static final float[] sortedArrayDescending(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(arr_f.length == 0) {
            return arr_f;
        }
        float[] arr_f1 = Arrays.copyOf(arr_f, arr_f.length);
        A.checkNotNullExpressionValue(arr_f1, "copyOf(...)");
        b0.sortDescending(arr_f1);
        return arr_f1;
    }

    public static final int[] sortedArrayDescending(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            return arr_v;
        }
        int[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
        A.checkNotNullExpressionValue(arr_v1, "copyOf(...)");
        b0.sortDescending(arr_v1);
        return arr_v1;
    }

    public static final long[] sortedArrayDescending(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            return arr_v;
        }
        long[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
        A.checkNotNullExpressionValue(arr_v1, "copyOf(...)");
        b0.sortDescending(arr_v1);
        return arr_v1;
    }

    public static final Comparable[] sortedArrayDescending(Comparable[] arr_comparable) {
        A.checkNotNullParameter(arr_comparable, "<this>");
        if(arr_comparable.length == 0) {
            return arr_comparable;
        }
        Object[] arr_object = Arrays.copyOf(arr_comparable, arr_comparable.length);
        A.checkNotNullExpressionValue(arr_object, "copyOf(...)");
        G.sortWith(((Comparable[])arr_object), e.reverseOrder());
        return (Comparable[])arr_object;
    }

    public static final short[] sortedArrayDescending(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(arr_v.length == 0) {
            return arr_v;
        }
        short[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
        A.checkNotNullExpressionValue(arr_v1, "copyOf(...)");
        b0.sortDescending(arr_v1);
        return arr_v1;
    }

    public static final Object[] sortedArrayWith(Object[] arr_object, Comparator comparator0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(arr_object.length == 0) {
            return arr_object;
        }
        Object[] arr_object1 = Arrays.copyOf(arr_object, arr_object.length);
        A.checkNotNullExpressionValue(arr_object1, "copyOf(...)");
        G.sortWith(arr_object1, comparator0);
        return arr_object1;
    }

    public static final List sortedBy(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "selector");
        return b0.sortedWith(arr_b, new c(l0));
    }

    public static final List sortedBy(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "selector");
        return b0.sortedWith(arr_c, new c(l0));
    }

    public static final List sortedBy(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "selector");
        return b0.sortedWith(arr_f, new c(l0));
    }

    public static final List sortedBy(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "selector");
        return b0.sortedWith(arr_f, new c(l0));
    }

    public static final List sortedBy(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        return b0.sortedWith(arr_v, new c(l0));
    }

    public static final List sortedBy(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        return b0.sortedWith(arr_v, new c(l0));
    }

    public static final List sortedBy(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "selector");
        return b0.sortedWith(arr_object, new c(l0));
    }

    public static final List sortedBy(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        return b0.sortedWith(arr_v, new c(l0));
    }

    public static final List sortedBy(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "selector");
        return b0.sortedWith(arr_z, new c(l0));
    }

    public static final List sortedByDescending(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "selector");
        return b0.sortedWith(arr_b, new d(l0));
    }

    public static final List sortedByDescending(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "selector");
        return b0.sortedWith(arr_c, new d(l0));
    }

    public static final List sortedByDescending(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "selector");
        return b0.sortedWith(arr_f, new d(l0));
    }

    public static final List sortedByDescending(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "selector");
        return b0.sortedWith(arr_f, new d(l0));
    }

    public static final List sortedByDescending(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        return b0.sortedWith(arr_v, new d(l0));
    }

    public static final List sortedByDescending(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        return b0.sortedWith(arr_v, new d(l0));
    }

    public static final List sortedByDescending(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "selector");
        return b0.sortedWith(arr_object, new d(l0));
    }

    public static final List sortedByDescending(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        return b0.sortedWith(arr_v, new d(l0));
    }

    public static final List sortedByDescending(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "selector");
        return b0.sortedWith(arr_z, new d(l0));
    }

    public static final List sortedDescending(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        byte[] arr_b1 = Arrays.copyOf(arr_b, arr_b.length);
        A.checkNotNullExpressionValue(arr_b1, "copyOf(...)");
        G.sort(arr_b1);
        return b0.reversed(arr_b1);
    }

    public static final List sortedDescending(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        char[] arr_c1 = Arrays.copyOf(arr_c, arr_c.length);
        A.checkNotNullExpressionValue(arr_c1, "copyOf(...)");
        G.sort(arr_c1);
        return b0.reversed(arr_c1);
    }

    public static final List sortedDescending(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        double[] arr_f1 = Arrays.copyOf(arr_f, arr_f.length);
        A.checkNotNullExpressionValue(arr_f1, "copyOf(...)");
        G.sort(arr_f1);
        return b0.reversed(arr_f1);
    }

    public static final List sortedDescending(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        float[] arr_f1 = Arrays.copyOf(arr_f, arr_f.length);
        A.checkNotNullExpressionValue(arr_f1, "copyOf(...)");
        G.sort(arr_f1);
        return b0.reversed(arr_f1);
    }

    public static final List sortedDescending(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        int[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
        A.checkNotNullExpressionValue(arr_v1, "copyOf(...)");
        G.sort(arr_v1);
        return b0.reversed(arr_v1);
    }

    public static final List sortedDescending(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        long[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
        A.checkNotNullExpressionValue(arr_v1, "copyOf(...)");
        G.sort(arr_v1);
        return b0.reversed(arr_v1);
    }

    public static final List sortedDescending(Comparable[] arr_comparable) {
        A.checkNotNullParameter(arr_comparable, "<this>");
        return b0.sortedWith(arr_comparable, e.reverseOrder());
    }

    public static final List sortedDescending(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        short[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
        A.checkNotNullExpressionValue(arr_v1, "copyOf(...)");
        G.sort(arr_v1);
        return b0.reversed(arr_v1);
    }

    public static final List sortedWith(byte[] arr_b, Comparator comparator0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        Byte[] arr_byte = G.toTypedArray(arr_b);
        G.sortWith(arr_byte, comparator0);
        return G.asList(arr_byte);
    }

    public static final List sortedWith(char[] arr_c, Comparator comparator0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        Character[] arr_character = G.toTypedArray(arr_c);
        G.sortWith(arr_character, comparator0);
        return G.asList(arr_character);
    }

    public static final List sortedWith(double[] arr_f, Comparator comparator0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        Double[] arr_double = G.toTypedArray(arr_f);
        G.sortWith(arr_double, comparator0);
        return G.asList(arr_double);
    }

    public static final List sortedWith(float[] arr_f, Comparator comparator0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        Float[] arr_float = G.toTypedArray(arr_f);
        G.sortWith(arr_float, comparator0);
        return G.asList(arr_float);
    }

    public static final List sortedWith(int[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        Integer[] arr_integer = G.toTypedArray(arr_v);
        G.sortWith(arr_integer, comparator0);
        return G.asList(arr_integer);
    }

    public static final List sortedWith(long[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        Long[] arr_long = G.toTypedArray(arr_v);
        G.sortWith(arr_long, comparator0);
        return G.asList(arr_long);
    }

    public static List sortedWith(Object[] arr_object, Comparator comparator0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        return G.asList(b0.sortedArrayWith(arr_object, comparator0));
    }

    public static final List sortedWith(short[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        Short[] arr_short = G.toTypedArray(arr_v);
        G.sortWith(arr_short, comparator0);
        return G.asList(arr_short);
    }

    public static final List sortedWith(boolean[] arr_z, Comparator comparator0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        Boolean[] arr_boolean = G.toTypedArray(arr_z);
        G.sortWith(arr_boolean, comparator0);
        return G.asList(arr_boolean);
    }

    public static final Set subtract(byte[] arr_b, Iterable iterable0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        Set set0 = b0.toMutableSet(arr_b);
        n0.removeAll(set0, iterable0);
        return set0;
    }

    public static final Set subtract(char[] arr_c, Iterable iterable0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        Set set0 = b0.toMutableSet(arr_c);
        n0.removeAll(set0, iterable0);
        return set0;
    }

    public static final Set subtract(double[] arr_f, Iterable iterable0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        Set set0 = b0.toMutableSet(arr_f);
        n0.removeAll(set0, iterable0);
        return set0;
    }

    public static final Set subtract(float[] arr_f, Iterable iterable0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        Set set0 = b0.toMutableSet(arr_f);
        n0.removeAll(set0, iterable0);
        return set0;
    }

    public static final Set subtract(int[] arr_v, Iterable iterable0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        Set set0 = b0.toMutableSet(arr_v);
        n0.removeAll(set0, iterable0);
        return set0;
    }

    public static final Set subtract(long[] arr_v, Iterable iterable0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        Set set0 = b0.toMutableSet(arr_v);
        n0.removeAll(set0, iterable0);
        return set0;
    }

    public static final Set subtract(Object[] arr_object, Iterable iterable0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        Set set0 = b0.toMutableSet(arr_object);
        n0.removeAll(set0, iterable0);
        return set0;
    }

    public static final Set subtract(short[] arr_v, Iterable iterable0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        Set set0 = b0.toMutableSet(arr_v);
        n0.removeAll(set0, iterable0);
        return set0;
    }

    public static final Set subtract(boolean[] arr_z, Iterable iterable0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        Set set0 = b0.toMutableSet(arr_z);
        n0.removeAll(set0, iterable0);
        return set0;
    }

    public static final double sum(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        double f = 0.0;
        for(int v = 0; v < arr_f.length; ++v) {
            f += arr_f[v];
        }
        return f;
    }

    public static final float sum(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        float f = 0.0f;
        for(int v = 0; v < arr_f.length; ++v) {
            f += arr_f[v];
        }
        return f;
    }

    public static final int sum(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        int v1 = 0;
        for(int v = 0; v < arr_b.length; ++v) {
            v1 += arr_b[v];
        }
        return v1;
    }

    public static int sum(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        int v1 = 0;
        for(int v = 0; v < arr_v.length; ++v) {
            v1 += arr_v[v];
        }
        return v1;
    }

    public static final int sum(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        int v1 = 0;
        for(int v = 0; v < arr_v.length; ++v) {
            v1 += arr_v[v];
        }
        return v1;
    }

    public static final long sum(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        long v = 0L;
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            v += arr_v[v1];
        }
        return v;
    }

    @f
    public static final int sumBy(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "selector");
        int v1 = 0;
        for(int v = 0; v < arr_b.length; ++v) {
            v1 += ((Number)l0.invoke(((byte)arr_b[v]))).intValue();
        }
        return v1;
    }

    @f
    public static final int sumBy(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "selector");
        int v1 = 0;
        for(int v = 0; v < arr_c.length; ++v) {
            v1 += ((Number)l0.invoke(Character.valueOf(arr_c[v]))).intValue();
        }
        return v1;
    }

    @f
    public static final int sumBy(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "selector");
        int v1 = 0;
        for(int v = 0; v < arr_f.length; ++v) {
            v1 += ((Number)l0.invoke(((double)arr_f[v]))).intValue();
        }
        return v1;
    }

    @f
    public static final int sumBy(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "selector");
        int v1 = 0;
        for(int v = 0; v < arr_f.length; ++v) {
            v1 += ((Number)l0.invoke(((float)arr_f[v]))).intValue();
        }
        return v1;
    }

    @f
    public static final int sumBy(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        int v1 = 0;
        for(int v = 0; v < arr_v.length; ++v) {
            v1 += ((Number)l0.invoke(((int)arr_v[v]))).intValue();
        }
        return v1;
    }

    @f
    public static final int sumBy(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        int v1 = 0;
        for(int v = 0; v < arr_v.length; ++v) {
            v1 += ((Number)l0.invoke(((long)arr_v[v]))).intValue();
        }
        return v1;
    }

    @f
    public static final int sumBy(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "selector");
        int v1 = 0;
        for(int v = 0; v < arr_object.length; ++v) {
            v1 += ((Number)l0.invoke(arr_object[v])).intValue();
        }
        return v1;
    }

    @f
    public static final int sumBy(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        int v1 = 0;
        for(int v = 0; v < arr_v.length; ++v) {
            v1 += ((Number)l0.invoke(((short)arr_v[v]))).intValue();
        }
        return v1;
    }

    @f
    public static final int sumBy(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "selector");
        int v1 = 0;
        for(int v = 0; v < arr_z.length; ++v) {
            v1 += ((Number)l0.invoke(Boolean.valueOf(arr_z[v]))).intValue();
        }
        return v1;
    }

    @f
    public static final double sumByDouble(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "selector");
        double f = 0.0;
        for(int v = 0; v < arr_b.length; ++v) {
            f += ((Number)l0.invoke(((byte)arr_b[v]))).doubleValue();
        }
        return f;
    }

    @f
    public static final double sumByDouble(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "selector");
        double f = 0.0;
        for(int v = 0; v < arr_c.length; ++v) {
            f += ((Number)l0.invoke(Character.valueOf(arr_c[v]))).doubleValue();
        }
        return f;
    }

    @f
    public static final double sumByDouble(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "selector");
        double f = 0.0;
        for(int v = 0; v < arr_f.length; ++v) {
            f += ((Number)l0.invoke(((double)arr_f[v]))).doubleValue();
        }
        return f;
    }

    @f
    public static final double sumByDouble(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "selector");
        double f = 0.0;
        for(int v = 0; v < arr_f.length; ++v) {
            f += ((Number)l0.invoke(((float)arr_f[v]))).doubleValue();
        }
        return f;
    }

    @f
    public static final double sumByDouble(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        double f = 0.0;
        for(int v = 0; v < arr_v.length; ++v) {
            f += ((Number)l0.invoke(((int)arr_v[v]))).doubleValue();
        }
        return f;
    }

    @f
    public static final double sumByDouble(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        double f = 0.0;
        for(int v = 0; v < arr_v.length; ++v) {
            f += ((Number)l0.invoke(((long)arr_v[v]))).doubleValue();
        }
        return f;
    }

    @f
    public static final double sumByDouble(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "selector");
        double f = 0.0;
        for(int v = 0; v < arr_object.length; ++v) {
            f += ((Number)l0.invoke(arr_object[v])).doubleValue();
        }
        return f;
    }

    @f
    public static final double sumByDouble(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "selector");
        double f = 0.0;
        for(int v = 0; v < arr_v.length; ++v) {
            f += ((Number)l0.invoke(((short)arr_v[v]))).doubleValue();
        }
        return f;
    }

    @f
    public static final double sumByDouble(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "selector");
        double f = 0.0;
        for(int v = 0; v < arr_z.length; ++v) {
            f += ((Number)l0.invoke(Boolean.valueOf(arr_z[v]))).doubleValue();
        }
        return f;
    }

    public static final int sumOfByte(Byte[] arr_byte) {
        A.checkNotNullParameter(arr_byte, "<this>");
        int v1 = 0;
        for(int v = 0; v < arr_byte.length; ++v) {
            v1 += (byte)arr_byte[v];
        }
        return v1;
    }

    public static final double sumOfDouble(Double[] arr_double) {
        A.checkNotNullParameter(arr_double, "<this>");
        double f = 0.0;
        for(int v = 0; v < arr_double.length; ++v) {
            f += (double)arr_double[v];
        }
        return f;
    }

    public static final float sumOfFloat(Float[] arr_float) {
        A.checkNotNullParameter(arr_float, "<this>");
        float f = 0.0f;
        for(int v = 0; v < arr_float.length; ++v) {
            f += (float)arr_float[v];
        }
        return f;
    }

    public static final int sumOfInt(Integer[] arr_integer) {
        A.checkNotNullParameter(arr_integer, "<this>");
        int v1 = 0;
        for(int v = 0; v < arr_integer.length; ++v) {
            v1 += (int)arr_integer[v];
        }
        return v1;
    }

    public static final long sumOfLong(Long[] arr_long) {
        A.checkNotNullParameter(arr_long, "<this>");
        long v = 0L;
        for(int v1 = 0; v1 < arr_long.length; ++v1) {
            v += (long)arr_long[v1];
        }
        return v;
    }

    public static final int sumOfShort(Short[] arr_short) {
        A.checkNotNullParameter(arr_short, "<this>");
        int v1 = 0;
        for(int v = 0; v < arr_short.length; ++v) {
            v1 += (short)arr_short[v];
        }
        return v1;
    }

    public static final List take(byte[] arr_b, int v) {
        A.checkNotNullParameter(arr_b, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return h0.emptyList();
        }
        if(v >= arr_b.length) {
            return b0.toList(arr_b);
        }
        if(v == 1) {
            return f0.listOf(((byte)arr_b[0]));
        }
        List list0 = new ArrayList(v);
        int v2 = 0;
        for(int v1 = 0; v1 < arr_b.length; ++v1) {
            ((ArrayList)list0).add(((byte)arr_b[v1]));
            ++v2;
            if(v2 == v) {
                break;
            }
        }
        return list0;
    }

    public static final List take(char[] arr_c, int v) {
        A.checkNotNullParameter(arr_c, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return h0.emptyList();
        }
        if(v >= arr_c.length) {
            return b0.toList(arr_c);
        }
        if(v == 1) {
            return f0.listOf(Character.valueOf(arr_c[0]));
        }
        List list0 = new ArrayList(v);
        int v2 = 0;
        for(int v1 = 0; v1 < arr_c.length; ++v1) {
            ((ArrayList)list0).add(Character.valueOf(arr_c[v1]));
            ++v2;
            if(v2 == v) {
                break;
            }
        }
        return list0;
    }

    public static final List take(double[] arr_f, int v) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return h0.emptyList();
        }
        if(v >= arr_f.length) {
            return b0.toList(arr_f);
        }
        if(v == 1) {
            return f0.listOf(((double)arr_f[0]));
        }
        List list0 = new ArrayList(v);
        int v2 = 0;
        for(int v1 = 0; v1 < arr_f.length; ++v1) {
            ((ArrayList)list0).add(((double)arr_f[v1]));
            ++v2;
            if(v2 == v) {
                break;
            }
        }
        return list0;
    }

    public static final List take(float[] arr_f, int v) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return h0.emptyList();
        }
        if(v >= arr_f.length) {
            return b0.toList(arr_f);
        }
        if(v == 1) {
            return f0.listOf(((float)arr_f[0]));
        }
        List list0 = new ArrayList(v);
        int v2 = 0;
        for(int v1 = 0; v1 < arr_f.length; ++v1) {
            ((ArrayList)list0).add(((float)arr_f[v1]));
            ++v2;
            if(v2 == v) {
                break;
            }
        }
        return list0;
    }

    public static final List take(int[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return h0.emptyList();
        }
        if(v >= arr_v.length) {
            return b0.toList(arr_v);
        }
        if(v == 1) {
            return f0.listOf(((int)arr_v[0]));
        }
        List list0 = new ArrayList(v);
        int v2 = 0;
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            ((ArrayList)list0).add(((int)arr_v[v1]));
            ++v2;
            if(v2 == v) {
                break;
            }
        }
        return list0;
    }

    public static final List take(long[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return h0.emptyList();
        }
        if(v >= arr_v.length) {
            return b0.toList(arr_v);
        }
        if(v == 1) {
            return f0.listOf(((long)arr_v[0]));
        }
        List list0 = new ArrayList(v);
        int v2 = 0;
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            ((ArrayList)list0).add(((long)arr_v[v1]));
            ++v2;
            if(v2 == v) {
                break;
            }
        }
        return list0;
    }

    public static final List take(Object[] arr_object, int v) {
        A.checkNotNullParameter(arr_object, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return h0.emptyList();
        }
        if(v >= arr_object.length) {
            return b0.toList(arr_object);
        }
        if(v == 1) {
            return f0.listOf(arr_object[0]);
        }
        List list0 = new ArrayList(v);
        int v2 = 0;
        for(int v1 = 0; v1 < arr_object.length; ++v1) {
            ((ArrayList)list0).add(arr_object[v1]);
            ++v2;
            if(v2 == v) {
                break;
            }
        }
        return list0;
    }

    public static final List take(short[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return h0.emptyList();
        }
        if(v >= arr_v.length) {
            return b0.toList(arr_v);
        }
        if(v == 1) {
            return f0.listOf(((short)arr_v[0]));
        }
        List list0 = new ArrayList(v);
        int v2 = 0;
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            ((ArrayList)list0).add(((short)arr_v[v1]));
            ++v2;
            if(v2 == v) {
                break;
            }
        }
        return list0;
    }

    public static final List take(boolean[] arr_z, int v) {
        A.checkNotNullParameter(arr_z, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return h0.emptyList();
        }
        if(v >= arr_z.length) {
            return b0.toList(arr_z);
        }
        if(v == 1) {
            return f0.listOf(Boolean.valueOf(arr_z[0]));
        }
        List list0 = new ArrayList(v);
        int v2 = 0;
        for(int v1 = 0; v1 < arr_z.length; ++v1) {
            ((ArrayList)list0).add(Boolean.valueOf(arr_z[v1]));
            ++v2;
            if(v2 == v) {
                break;
            }
        }
        return list0;
    }

    public static final List takeLast(byte[] arr_b, int v) {
        A.checkNotNullParameter(arr_b, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return h0.emptyList();
        }
        if(v >= arr_b.length) {
            return b0.toList(arr_b);
        }
        if(v == 1) {
            return f0.listOf(((byte)arr_b[arr_b.length - 1]));
        }
        List list0 = new ArrayList(v);
        for(int v1 = arr_b.length - v; v1 < arr_b.length; ++v1) {
            ((ArrayList)list0).add(((byte)arr_b[v1]));
        }
        return list0;
    }

    public static final List takeLast(char[] arr_c, int v) {
        A.checkNotNullParameter(arr_c, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return h0.emptyList();
        }
        if(v >= arr_c.length) {
            return b0.toList(arr_c);
        }
        if(v == 1) {
            return f0.listOf(Character.valueOf(arr_c[arr_c.length - 1]));
        }
        List list0 = new ArrayList(v);
        for(int v1 = arr_c.length - v; v1 < arr_c.length; ++v1) {
            ((ArrayList)list0).add(Character.valueOf(arr_c[v1]));
        }
        return list0;
    }

    public static final List takeLast(double[] arr_f, int v) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return h0.emptyList();
        }
        if(v >= arr_f.length) {
            return b0.toList(arr_f);
        }
        if(v == 1) {
            return f0.listOf(((double)arr_f[arr_f.length - 1]));
        }
        List list0 = new ArrayList(v);
        for(int v1 = arr_f.length - v; v1 < arr_f.length; ++v1) {
            ((ArrayList)list0).add(((double)arr_f[v1]));
        }
        return list0;
    }

    public static final List takeLast(float[] arr_f, int v) {
        A.checkNotNullParameter(arr_f, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return h0.emptyList();
        }
        if(v >= arr_f.length) {
            return b0.toList(arr_f);
        }
        if(v == 1) {
            return f0.listOf(((float)arr_f[arr_f.length - 1]));
        }
        List list0 = new ArrayList(v);
        for(int v1 = arr_f.length - v; v1 < arr_f.length; ++v1) {
            ((ArrayList)list0).add(((float)arr_f[v1]));
        }
        return list0;
    }

    public static final List takeLast(int[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return h0.emptyList();
        }
        if(v >= arr_v.length) {
            return b0.toList(arr_v);
        }
        if(v == 1) {
            return f0.listOf(((int)arr_v[arr_v.length - 1]));
        }
        List list0 = new ArrayList(v);
        for(int v1 = arr_v.length - v; v1 < arr_v.length; ++v1) {
            ((ArrayList)list0).add(((int)arr_v[v1]));
        }
        return list0;
    }

    public static final List takeLast(long[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return h0.emptyList();
        }
        if(v >= arr_v.length) {
            return b0.toList(arr_v);
        }
        if(v == 1) {
            return f0.listOf(((long)arr_v[arr_v.length - 1]));
        }
        List list0 = new ArrayList(v);
        for(int v1 = arr_v.length - v; v1 < arr_v.length; ++v1) {
            ((ArrayList)list0).add(((long)arr_v[v1]));
        }
        return list0;
    }

    public static final List takeLast(Object[] arr_object, int v) {
        A.checkNotNullParameter(arr_object, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return h0.emptyList();
        }
        if(v >= arr_object.length) {
            return b0.toList(arr_object);
        }
        if(v == 1) {
            return f0.listOf(arr_object[arr_object.length - 1]);
        }
        List list0 = new ArrayList(v);
        for(int v1 = arr_object.length - v; v1 < arr_object.length; ++v1) {
            ((ArrayList)list0).add(arr_object[v1]);
        }
        return list0;
    }

    public static final List takeLast(short[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return h0.emptyList();
        }
        if(v >= arr_v.length) {
            return b0.toList(arr_v);
        }
        if(v == 1) {
            return f0.listOf(((short)arr_v[arr_v.length - 1]));
        }
        List list0 = new ArrayList(v);
        for(int v1 = arr_v.length - v; v1 < arr_v.length; ++v1) {
            ((ArrayList)list0).add(((short)arr_v[v1]));
        }
        return list0;
    }

    public static final List takeLast(boolean[] arr_z, int v) {
        A.checkNotNullParameter(arr_z, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return h0.emptyList();
        }
        if(v >= arr_z.length) {
            return b0.toList(arr_z);
        }
        if(v == 1) {
            return f0.listOf(Boolean.valueOf(arr_z[arr_z.length - 1]));
        }
        List list0 = new ArrayList(v);
        for(int v1 = arr_z.length - v; v1 < arr_z.length; ++v1) {
            ((ArrayList)list0).add(Boolean.valueOf(arr_z[v1]));
        }
        return list0;
    }

    public static final List takeLastWhile(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = b0.getLastIndex(arr_b); -1 < v; --v) {
            if(!((Boolean)l0.invoke(((byte)arr_b[v]))).booleanValue()) {
                return b0.drop(arr_b, v + 1);
            }
        }
        return b0.toList(arr_b);
    }

    public static final List takeLastWhile(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = b0.getLastIndex(arr_c); -1 < v; --v) {
            if(!((Boolean)l0.invoke(Character.valueOf(arr_c[v]))).booleanValue()) {
                return b0.drop(arr_c, v + 1);
            }
        }
        return b0.toList(arr_c);
    }

    public static final List takeLastWhile(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = b0.getLastIndex(arr_f); -1 < v; --v) {
            if(!((Boolean)l0.invoke(((double)arr_f[v]))).booleanValue()) {
                return b0.drop(arr_f, v + 1);
            }
        }
        return b0.toList(arr_f);
    }

    public static final List takeLastWhile(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = b0.getLastIndex(arr_f); -1 < v; --v) {
            if(!((Boolean)l0.invoke(((float)arr_f[v]))).booleanValue()) {
                return b0.drop(arr_f, v + 1);
            }
        }
        return b0.toList(arr_f);
    }

    public static final List takeLastWhile(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = b0.getLastIndex(arr_v); -1 < v; --v) {
            if(!((Boolean)l0.invoke(((int)arr_v[v]))).booleanValue()) {
                return b0.drop(arr_v, v + 1);
            }
        }
        return b0.toList(arr_v);
    }

    public static final List takeLastWhile(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = b0.getLastIndex(arr_v); -1 < v; --v) {
            if(!((Boolean)l0.invoke(((long)arr_v[v]))).booleanValue()) {
                return b0.drop(arr_v, v + 1);
            }
        }
        return b0.toList(arr_v);
    }

    public static final List takeLastWhile(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = b0.getLastIndex(arr_object); -1 < v; --v) {
            if(!((Boolean)l0.invoke(arr_object[v])).booleanValue()) {
                return b0.drop(arr_object, v + 1);
            }
        }
        return b0.toList(arr_object);
    }

    public static final List takeLastWhile(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = b0.getLastIndex(arr_v); -1 < v; --v) {
            if(!((Boolean)l0.invoke(((short)arr_v[v]))).booleanValue()) {
                return b0.drop(arr_v, v + 1);
            }
        }
        return b0.toList(arr_v);
    }

    public static final List takeLastWhile(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        for(int v = b0.getLastIndex(arr_z); -1 < v; --v) {
            if(!((Boolean)l0.invoke(Boolean.valueOf(arr_z[v]))).booleanValue()) {
                return b0.drop(arr_z, v + 1);
            }
        }
        return b0.toList(arr_z);
    }

    public static final List takeWhile(byte[] arr_b, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_b.length; ++v) {
            int v1 = arr_b[v];
            if(!((Boolean)l0.invoke(((byte)v1))).booleanValue()) {
                break;
            }
            ((ArrayList)list0).add(((byte)v1));
        }
        return list0;
    }

    public static final List takeWhile(char[] arr_c, l l0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_c.length; ++v) {
            int v1 = arr_c[v];
            if(!((Boolean)l0.invoke(Character.valueOf(((char)v1)))).booleanValue()) {
                break;
            }
            ((ArrayList)list0).add(Character.valueOf(((char)v1)));
        }
        return list0;
    }

    public static final List takeWhile(double[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_f.length; ++v) {
            double f = arr_f[v];
            if(!((Boolean)l0.invoke(f)).booleanValue()) {
                break;
            }
            ((ArrayList)list0).add(f);
        }
        return list0;
    }

    public static final List takeWhile(float[] arr_f, l l0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_f.length; ++v) {
            float f = arr_f[v];
            if(!((Boolean)l0.invoke(f)).booleanValue()) {
                break;
            }
            ((ArrayList)list0).add(f);
        }
        return list0;
    }

    public static final List takeWhile(int[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            if(!((Boolean)l0.invoke(v1)).booleanValue()) {
                break;
            }
            ((ArrayList)list0).add(v1);
        }
        return list0;
    }

    public static final List takeWhile(long[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_v.length; ++v) {
            long v1 = arr_v[v];
            if(!((Boolean)l0.invoke(v1)).booleanValue()) {
                break;
            }
            ((ArrayList)list0).add(v1);
        }
        return list0;
    }

    public static final List takeWhile(Object[] arr_object, l l0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            if(!((Boolean)l0.invoke(object0)).booleanValue()) {
                break;
            }
            ((ArrayList)list0).add(object0);
        }
        return list0;
    }

    public static final List takeWhile(short[] arr_v, l l0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            if(!((Boolean)l0.invoke(((short)v1))).booleanValue()) {
                break;
            }
            ((ArrayList)list0).add(((short)v1));
        }
        return list0;
    }

    public static final List takeWhile(boolean[] arr_z, l l0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(int v = 0; v < arr_z.length; ++v) {
            boolean z = arr_z[v];
            if(!((Boolean)l0.invoke(Boolean.valueOf(z))).booleanValue()) {
                break;
            }
            ((ArrayList)list0).add(Boolean.valueOf(z));
        }
        return list0;
    }

    public static final boolean[] toBooleanArray(Boolean[] arr_boolean) {
        A.checkNotNullParameter(arr_boolean, "<this>");
        boolean[] arr_z = new boolean[arr_boolean.length];
        for(int v = 0; v < arr_boolean.length; ++v) {
            arr_z[v] = arr_boolean[v].booleanValue();
        }
        return arr_z;
    }

    public static final byte[] toByteArray(Byte[] arr_byte) {
        A.checkNotNullParameter(arr_byte, "<this>");
        byte[] arr_b = new byte[arr_byte.length];
        for(int v = 0; v < arr_byte.length; ++v) {
            arr_b[v] = (byte)arr_byte[v];
        }
        return arr_b;
    }

    public static final char[] toCharArray(Character[] arr_character) {
        A.checkNotNullParameter(arr_character, "<this>");
        char[] arr_c = new char[arr_character.length];
        for(int v = 0; v < arr_character.length; ++v) {
            arr_c[v] = arr_character[v].charValue();
        }
        return arr_c;
    }

    public static final Collection toCollection(byte[] arr_b, Collection collection0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        for(int v = 0; v < arr_b.length; ++v) {
            collection0.add(((byte)arr_b[v]));
        }
        return collection0;
    }

    public static final Collection toCollection(char[] arr_c, Collection collection0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        for(int v = 0; v < arr_c.length; ++v) {
            collection0.add(Character.valueOf(arr_c[v]));
        }
        return collection0;
    }

    public static final Collection toCollection(double[] arr_f, Collection collection0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        for(int v = 0; v < arr_f.length; ++v) {
            collection0.add(((double)arr_f[v]));
        }
        return collection0;
    }

    public static final Collection toCollection(float[] arr_f, Collection collection0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        for(int v = 0; v < arr_f.length; ++v) {
            collection0.add(((float)arr_f[v]));
        }
        return collection0;
    }

    public static final Collection toCollection(int[] arr_v, Collection collection0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        for(int v = 0; v < arr_v.length; ++v) {
            collection0.add(((int)arr_v[v]));
        }
        return collection0;
    }

    public static final Collection toCollection(long[] arr_v, Collection collection0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        for(int v = 0; v < arr_v.length; ++v) {
            collection0.add(((long)arr_v[v]));
        }
        return collection0;
    }

    public static final Collection toCollection(Object[] arr_object, Collection collection0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        for(int v = 0; v < arr_object.length; ++v) {
            collection0.add(arr_object[v]);
        }
        return collection0;
    }

    public static final Collection toCollection(short[] arr_v, Collection collection0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        for(int v = 0; v < arr_v.length; ++v) {
            collection0.add(((short)arr_v[v]));
        }
        return collection0;
    }

    public static final Collection toCollection(boolean[] arr_z, Collection collection0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        for(int v = 0; v < arr_z.length; ++v) {
            collection0.add(Boolean.valueOf(arr_z[v]));
        }
        return collection0;
    }

    public static final double[] toDoubleArray(Double[] arr_double) {
        A.checkNotNullParameter(arr_double, "<this>");
        double[] arr_f = new double[arr_double.length];
        for(int v = 0; v < arr_double.length; ++v) {
            arr_f[v] = (double)arr_double[v];
        }
        return arr_f;
    }

    public static final float[] toFloatArray(Float[] arr_float) {
        A.checkNotNullParameter(arr_float, "<this>");
        float[] arr_f = new float[arr_float.length];
        for(int v = 0; v < arr_float.length; ++v) {
            arr_f[v] = (float)arr_float[v];
        }
        return arr_f;
    }

    public static final HashSet toHashSet(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        return (HashSet)b0.toCollection(arr_b, new HashSet(F0.mapCapacity(arr_b.length)));
    }

    public static final HashSet toHashSet(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        return (HashSet)b0.toCollection(arr_c, new HashSet(F0.mapCapacity(B.coerceAtMost(arr_c.length, 0x80))));
    }

    public static final HashSet toHashSet(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return (HashSet)b0.toCollection(arr_f, new HashSet(F0.mapCapacity(arr_f.length)));
    }

    public static final HashSet toHashSet(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return (HashSet)b0.toCollection(arr_f, new HashSet(F0.mapCapacity(arr_f.length)));
    }

    public static final HashSet toHashSet(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return (HashSet)b0.toCollection(arr_v, new HashSet(F0.mapCapacity(arr_v.length)));
    }

    public static final HashSet toHashSet(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return (HashSet)b0.toCollection(arr_v, new HashSet(F0.mapCapacity(arr_v.length)));
    }

    public static final HashSet toHashSet(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "<this>");
        return (HashSet)b0.toCollection(arr_object, new HashSet(F0.mapCapacity(arr_object.length)));
    }

    public static final HashSet toHashSet(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return (HashSet)b0.toCollection(arr_v, new HashSet(F0.mapCapacity(arr_v.length)));
    }

    public static final HashSet toHashSet(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "<this>");
        return (HashSet)b0.toCollection(arr_z, new HashSet(F0.mapCapacity(arr_z.length)));
    }

    public static final int[] toIntArray(Integer[] arr_integer) {
        A.checkNotNullParameter(arr_integer, "<this>");
        int[] arr_v = new int[arr_integer.length];
        for(int v = 0; v < arr_integer.length; ++v) {
            arr_v[v] = (int)arr_integer[v];
        }
        return arr_v;
    }

    public static List toList(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        switch(arr_b.length) {
            case 0: {
                return h0.emptyList();
            }
            case 1: {
                return f0.listOf(((byte)arr_b[0]));
            }
            default: {
                return b0.toMutableList(arr_b);
            }
        }
    }

    public static List toList(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        switch(arr_c.length) {
            case 0: {
                return h0.emptyList();
            }
            case 1: {
                return f0.listOf(Character.valueOf(arr_c[0]));
            }
            default: {
                return b0.toMutableList(arr_c);
            }
        }
    }

    public static List toList(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        switch(arr_f.length) {
            case 0: {
                return h0.emptyList();
            }
            case 1: {
                return f0.listOf(((double)arr_f[0]));
            }
            default: {
                return b0.toMutableList(arr_f);
            }
        }
    }

    public static List toList(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        switch(arr_f.length) {
            case 0: {
                return h0.emptyList();
            }
            case 1: {
                return f0.listOf(((float)arr_f[0]));
            }
            default: {
                return b0.toMutableList(arr_f);
            }
        }
    }

    public static List toList(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        switch(arr_v.length) {
            case 0: {
                return h0.emptyList();
            }
            case 1: {
                return f0.listOf(((int)arr_v[0]));
            }
            default: {
                return b0.toMutableList(arr_v);
            }
        }
    }

    public static List toList(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        switch(arr_v.length) {
            case 0: {
                return h0.emptyList();
            }
            case 1: {
                return f0.listOf(((long)arr_v[0]));
            }
            default: {
                return b0.toMutableList(arr_v);
            }
        }
    }

    public static List toList(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "<this>");
        switch(arr_object.length) {
            case 0: {
                return h0.emptyList();
            }
            case 1: {
                return f0.listOf(arr_object[0]);
            }
            default: {
                return b0.toMutableList(arr_object);
            }
        }
    }

    public static List toList(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        switch(arr_v.length) {
            case 0: {
                return h0.emptyList();
            }
            case 1: {
                return f0.listOf(((short)arr_v[0]));
            }
            default: {
                return b0.toMutableList(arr_v);
            }
        }
    }

    public static List toList(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "<this>");
        switch(arr_z.length) {
            case 0: {
                return h0.emptyList();
            }
            case 1: {
                return f0.listOf(Boolean.valueOf(arr_z[0]));
            }
            default: {
                return b0.toMutableList(arr_z);
            }
        }
    }

    public static final long[] toLongArray(Long[] arr_long) {
        A.checkNotNullParameter(arr_long, "<this>");
        long[] arr_v = new long[arr_long.length];
        for(int v = 0; v < arr_long.length; ++v) {
            arr_v[v] = (long)arr_long[v];
        }
        return arr_v;
    }

    public static final List toMutableList(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        List list0 = new ArrayList(arr_b.length);
        for(int v = 0; v < arr_b.length; ++v) {
            ((ArrayList)list0).add(((byte)arr_b[v]));
        }
        return list0;
    }

    public static final List toMutableList(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        List list0 = new ArrayList(arr_c.length);
        for(int v = 0; v < arr_c.length; ++v) {
            ((ArrayList)list0).add(Character.valueOf(arr_c[v]));
        }
        return list0;
    }

    public static final List toMutableList(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        List list0 = new ArrayList(arr_f.length);
        for(int v = 0; v < arr_f.length; ++v) {
            ((ArrayList)list0).add(((double)arr_f[v]));
        }
        return list0;
    }

    public static final List toMutableList(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        List list0 = new ArrayList(arr_f.length);
        for(int v = 0; v < arr_f.length; ++v) {
            ((ArrayList)list0).add(((float)arr_f[v]));
        }
        return list0;
    }

    public static List toMutableList(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        List list0 = new ArrayList(arr_v.length);
        for(int v = 0; v < arr_v.length; ++v) {
            ((ArrayList)list0).add(((int)arr_v[v]));
        }
        return list0;
    }

    public static final List toMutableList(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        List list0 = new ArrayList(arr_v.length);
        for(int v = 0; v < arr_v.length; ++v) {
            ((ArrayList)list0).add(((long)arr_v[v]));
        }
        return list0;
    }

    public static List toMutableList(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "<this>");
        return new ArrayList(h0.asCollection$default(arr_object, false, 1, null));
    }

    public static final List toMutableList(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        List list0 = new ArrayList(arr_v.length);
        for(int v = 0; v < arr_v.length; ++v) {
            ((ArrayList)list0).add(((short)arr_v[v]));
        }
        return list0;
    }

    public static final List toMutableList(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "<this>");
        List list0 = new ArrayList(arr_z.length);
        for(int v = 0; v < arr_z.length; ++v) {
            ((ArrayList)list0).add(Boolean.valueOf(arr_z[v]));
        }
        return list0;
    }

    public static final Set toMutableSet(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        return (Set)b0.toCollection(arr_b, new LinkedHashSet(F0.mapCapacity(arr_b.length)));
    }

    public static final Set toMutableSet(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        return (Set)b0.toCollection(arr_c, new LinkedHashSet(F0.mapCapacity(B.coerceAtMost(arr_c.length, 0x80))));
    }

    public static final Set toMutableSet(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return (Set)b0.toCollection(arr_f, new LinkedHashSet(F0.mapCapacity(arr_f.length)));
    }

    public static final Set toMutableSet(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return (Set)b0.toCollection(arr_f, new LinkedHashSet(F0.mapCapacity(arr_f.length)));
    }

    public static final Set toMutableSet(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return (Set)b0.toCollection(arr_v, new LinkedHashSet(F0.mapCapacity(arr_v.length)));
    }

    public static final Set toMutableSet(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return (Set)b0.toCollection(arr_v, new LinkedHashSet(F0.mapCapacity(arr_v.length)));
    }

    public static final Set toMutableSet(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "<this>");
        return (Set)b0.toCollection(arr_object, new LinkedHashSet(F0.mapCapacity(arr_object.length)));
    }

    public static final Set toMutableSet(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return (Set)b0.toCollection(arr_v, new LinkedHashSet(F0.mapCapacity(arr_v.length)));
    }

    public static final Set toMutableSet(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "<this>");
        return (Set)b0.toCollection(arr_z, new LinkedHashSet(F0.mapCapacity(arr_z.length)));
    }

    public static final Set toSet(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        switch(arr_b.length) {
            case 0: {
                return T0.emptySet();
            }
            case 1: {
                return S0.setOf(((byte)arr_b[0]));
            }
            default: {
                return (Set)b0.toCollection(arr_b, new LinkedHashSet(F0.mapCapacity(arr_b.length)));
            }
        }
    }

    public static final Set toSet(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        switch(arr_c.length) {
            case 0: {
                return T0.emptySet();
            }
            case 1: {
                return S0.setOf(Character.valueOf(arr_c[0]));
            }
            default: {
                return (Set)b0.toCollection(arr_c, new LinkedHashSet(F0.mapCapacity(B.coerceAtMost(arr_c.length, 0x80))));
            }
        }
    }

    public static final Set toSet(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        switch(arr_f.length) {
            case 0: {
                return T0.emptySet();
            }
            case 1: {
                return S0.setOf(((double)arr_f[0]));
            }
            default: {
                return (Set)b0.toCollection(arr_f, new LinkedHashSet(F0.mapCapacity(arr_f.length)));
            }
        }
    }

    public static final Set toSet(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        switch(arr_f.length) {
            case 0: {
                return T0.emptySet();
            }
            case 1: {
                return S0.setOf(((float)arr_f[0]));
            }
            default: {
                return (Set)b0.toCollection(arr_f, new LinkedHashSet(F0.mapCapacity(arr_f.length)));
            }
        }
    }

    public static final Set toSet(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        switch(arr_v.length) {
            case 0: {
                return T0.emptySet();
            }
            case 1: {
                return S0.setOf(((int)arr_v[0]));
            }
            default: {
                return (Set)b0.toCollection(arr_v, new LinkedHashSet(F0.mapCapacity(arr_v.length)));
            }
        }
    }

    public static final Set toSet(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        switch(arr_v.length) {
            case 0: {
                return T0.emptySet();
            }
            case 1: {
                return S0.setOf(((long)arr_v[0]));
            }
            default: {
                return (Set)b0.toCollection(arr_v, new LinkedHashSet(F0.mapCapacity(arr_v.length)));
            }
        }
    }

    public static Set toSet(Object[] arr_object) [...] // Inlined contents

    public static final Set toSet(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        switch(arr_v.length) {
            case 0: {
                return T0.emptySet();
            }
            case 1: {
                return S0.setOf(((short)arr_v[0]));
            }
            default: {
                return (Set)b0.toCollection(arr_v, new LinkedHashSet(F0.mapCapacity(arr_v.length)));
            }
        }
    }

    public static final Set toSet(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "<this>");
        switch(arr_z.length) {
            case 0: {
                return T0.emptySet();
            }
            case 1: {
                return S0.setOf(Boolean.valueOf(arr_z[0]));
            }
            default: {
                return (Set)b0.toCollection(arr_z, new LinkedHashSet(F0.mapCapacity(arr_z.length)));
            }
        }
    }

    public static final short[] toShortArray(Short[] arr_short) {
        A.checkNotNullParameter(arr_short, "<this>");
        short[] arr_v = new short[arr_short.length];
        for(int v = 0; v < arr_short.length; ++v) {
            arr_v[v] = (short)arr_short[v];
        }
        return arr_v;
    }

    public static final Set union(byte[] arr_b, Iterable iterable0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        Set set0 = b0.toMutableSet(arr_b);
        n0.addAll(set0, iterable0);
        return set0;
    }

    public static final Set union(char[] arr_c, Iterable iterable0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        Set set0 = b0.toMutableSet(arr_c);
        n0.addAll(set0, iterable0);
        return set0;
    }

    public static final Set union(double[] arr_f, Iterable iterable0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        Set set0 = b0.toMutableSet(arr_f);
        n0.addAll(set0, iterable0);
        return set0;
    }

    public static final Set union(float[] arr_f, Iterable iterable0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        Set set0 = b0.toMutableSet(arr_f);
        n0.addAll(set0, iterable0);
        return set0;
    }

    public static final Set union(int[] arr_v, Iterable iterable0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        Set set0 = b0.toMutableSet(arr_v);
        n0.addAll(set0, iterable0);
        return set0;
    }

    public static final Set union(long[] arr_v, Iterable iterable0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        Set set0 = b0.toMutableSet(arr_v);
        n0.addAll(set0, iterable0);
        return set0;
    }

    public static final Set union(Object[] arr_object, Iterable iterable0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        Set set0 = b0.toMutableSet(arr_object);
        n0.addAll(set0, iterable0);
        return set0;
    }

    public static final Set union(short[] arr_v, Iterable iterable0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        Set set0 = b0.toMutableSet(arr_v);
        n0.addAll(set0, iterable0);
        return set0;
    }

    public static final Set union(boolean[] arr_z, Iterable iterable0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        Set set0 = b0.toMutableSet(arr_z);
        n0.addAll(set0, iterable0);
        return set0;
    }

    public static final Iterable withIndex(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        return new y0(new h(arr_b, 1));
    }

    public static final Iterable withIndex(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "<this>");
        return new y0(new E9.f(arr_c, 18));
    }

    public static final Iterable withIndex(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return new y0(new E9.f(arr_f, 22));
    }

    public static final Iterable withIndex(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<this>");
        return new y0(new E9.f(arr_f, 19));
    }

    public static final Iterable withIndex(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return new y0(new L7.f(arr_v, 1));
    }

    public static final Iterable withIndex(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return new y0(new L7.g(arr_v, 1));
    }

    public static Iterable withIndex(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "<this>");
        return new y0(new E9.f(arr_object, 21));
    }

    public static final Iterable withIndex(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        return new y0(new i(arr_v, 1));
    }

    public static final Iterable withIndex(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "<this>");
        return new y0(new E9.f(arr_z, 20));
    }

    public static final List zip(byte[] arr_b, Iterable iterable0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        List list0 = new ArrayList(Math.min(i0.collectionSizeOrDefault(iterable0, 10), arr_b.length));
        int v = 0;
        for(Object object0: iterable0) {
            if(v >= arr_b.length) {
                break;
            }
            ((ArrayList)list0).add(kotlin.t.to(((byte)arr_b[v]), object0));
            ++v;
        }
        return list0;
    }

    public static final List zip(byte[] arr_b, Iterable iterable0, p p0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        A.checkNotNullParameter(p0, "transform");
        List list0 = new ArrayList(Math.min(i0.collectionSizeOrDefault(iterable0, 10), arr_b.length));
        int v = 0;
        for(Object object0: iterable0) {
            if(v >= arr_b.length) {
                break;
            }
            ((ArrayList)list0).add(p0.invoke(((byte)arr_b[v]), object0));
            ++v;
        }
        return list0;
    }

    public static final List zip(byte[] arr_b, byte[] arr_b1) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(arr_b1, "other");
        int v = Math.min(arr_b.length, arr_b1.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(kotlin.t.to(((byte)arr_b[v1]), ((byte)arr_b1[v1])));
        }
        return list0;
    }

    public static final List zip(byte[] arr_b, byte[] arr_b1, p p0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(arr_b1, "other");
        A.checkNotNullParameter(p0, "transform");
        int v = Math.min(arr_b.length, arr_b1.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(p0.invoke(((byte)arr_b[v1]), ((byte)arr_b1[v1])));
        }
        return list0;
    }

    public static final List zip(byte[] arr_b, Object[] arr_object) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(arr_object, "other");
        int v = Math.min(arr_b.length, arr_object.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(kotlin.t.to(((byte)arr_b[v1]), arr_object[v1]));
        }
        return list0;
    }

    public static final List zip(byte[] arr_b, Object[] arr_object, p p0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(arr_object, "other");
        A.checkNotNullParameter(p0, "transform");
        int v = Math.min(arr_b.length, arr_object.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(p0.invoke(((byte)arr_b[v1]), arr_object[v1]));
        }
        return list0;
    }

    public static final List zip(char[] arr_c, Iterable iterable0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        List list0 = new ArrayList(Math.min(i0.collectionSizeOrDefault(iterable0, 10), arr_c.length));
        int v = 0;
        for(Object object0: iterable0) {
            if(v >= arr_c.length) {
                break;
            }
            ((ArrayList)list0).add(kotlin.t.to(Character.valueOf(arr_c[v]), object0));
            ++v;
        }
        return list0;
    }

    public static final List zip(char[] arr_c, Iterable iterable0, p p0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        A.checkNotNullParameter(p0, "transform");
        List list0 = new ArrayList(Math.min(i0.collectionSizeOrDefault(iterable0, 10), arr_c.length));
        int v = 0;
        for(Object object0: iterable0) {
            if(v >= arr_c.length) {
                break;
            }
            ((ArrayList)list0).add(p0.invoke(Character.valueOf(arr_c[v]), object0));
            ++v;
        }
        return list0;
    }

    public static final List zip(char[] arr_c, char[] arr_c1) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(arr_c1, "other");
        int v = Math.min(arr_c.length, arr_c1.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(kotlin.t.to(Character.valueOf(arr_c[v1]), Character.valueOf(arr_c1[v1])));
        }
        return list0;
    }

    public static final List zip(char[] arr_c, char[] arr_c1, p p0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(arr_c1, "other");
        A.checkNotNullParameter(p0, "transform");
        int v = Math.min(arr_c.length, arr_c1.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(p0.invoke(Character.valueOf(arr_c[v1]), Character.valueOf(arr_c1[v1])));
        }
        return list0;
    }

    public static final List zip(char[] arr_c, Object[] arr_object) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(arr_object, "other");
        int v = Math.min(arr_c.length, arr_object.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(kotlin.t.to(Character.valueOf(arr_c[v1]), arr_object[v1]));
        }
        return list0;
    }

    public static final List zip(char[] arr_c, Object[] arr_object, p p0) {
        A.checkNotNullParameter(arr_c, "<this>");
        A.checkNotNullParameter(arr_object, "other");
        A.checkNotNullParameter(p0, "transform");
        int v = Math.min(arr_c.length, arr_object.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(p0.invoke(Character.valueOf(arr_c[v1]), arr_object[v1]));
        }
        return list0;
    }

    public static final List zip(double[] arr_f, Iterable iterable0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        List list0 = new ArrayList(Math.min(i0.collectionSizeOrDefault(iterable0, 10), arr_f.length));
        int v = 0;
        for(Object object0: iterable0) {
            if(v >= arr_f.length) {
                break;
            }
            ((ArrayList)list0).add(kotlin.t.to(((double)arr_f[v]), object0));
            ++v;
        }
        return list0;
    }

    public static final List zip(double[] arr_f, Iterable iterable0, p p0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        A.checkNotNullParameter(p0, "transform");
        List list0 = new ArrayList(Math.min(i0.collectionSizeOrDefault(iterable0, 10), arr_f.length));
        int v = 0;
        for(Object object0: iterable0) {
            if(v >= arr_f.length) {
                break;
            }
            ((ArrayList)list0).add(p0.invoke(((double)arr_f[v]), object0));
            ++v;
        }
        return list0;
    }

    public static final List zip(double[] arr_f, double[] arr_f1) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(arr_f1, "other");
        int v = Math.min(arr_f.length, arr_f1.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(kotlin.t.to(((double)arr_f[v1]), ((double)arr_f1[v1])));
        }
        return list0;
    }

    public static final List zip(double[] arr_f, double[] arr_f1, p p0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(arr_f1, "other");
        A.checkNotNullParameter(p0, "transform");
        int v = Math.min(arr_f.length, arr_f1.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(p0.invoke(((double)arr_f[v1]), ((double)arr_f1[v1])));
        }
        return list0;
    }

    public static final List zip(double[] arr_f, Object[] arr_object) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(arr_object, "other");
        int v = Math.min(arr_f.length, arr_object.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(kotlin.t.to(((double)arr_f[v1]), arr_object[v1]));
        }
        return list0;
    }

    public static final List zip(double[] arr_f, Object[] arr_object, p p0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(arr_object, "other");
        A.checkNotNullParameter(p0, "transform");
        int v = Math.min(arr_f.length, arr_object.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(p0.invoke(((double)arr_f[v1]), arr_object[v1]));
        }
        return list0;
    }

    public static final List zip(float[] arr_f, Iterable iterable0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        List list0 = new ArrayList(Math.min(i0.collectionSizeOrDefault(iterable0, 10), arr_f.length));
        int v = 0;
        for(Object object0: iterable0) {
            if(v >= arr_f.length) {
                break;
            }
            ((ArrayList)list0).add(kotlin.t.to(((float)arr_f[v]), object0));
            ++v;
        }
        return list0;
    }

    public static final List zip(float[] arr_f, Iterable iterable0, p p0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        A.checkNotNullParameter(p0, "transform");
        List list0 = new ArrayList(Math.min(i0.collectionSizeOrDefault(iterable0, 10), arr_f.length));
        int v = 0;
        for(Object object0: iterable0) {
            if(v >= arr_f.length) {
                break;
            }
            ((ArrayList)list0).add(p0.invoke(((float)arr_f[v]), object0));
            ++v;
        }
        return list0;
    }

    public static final List zip(float[] arr_f, float[] arr_f1) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(arr_f1, "other");
        int v = Math.min(arr_f.length, arr_f1.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(kotlin.t.to(((float)arr_f[v1]), ((float)arr_f1[v1])));
        }
        return list0;
    }

    public static final List zip(float[] arr_f, float[] arr_f1, p p0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(arr_f1, "other");
        A.checkNotNullParameter(p0, "transform");
        int v = Math.min(arr_f.length, arr_f1.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(p0.invoke(((float)arr_f[v1]), ((float)arr_f1[v1])));
        }
        return list0;
    }

    public static final List zip(float[] arr_f, Object[] arr_object) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(arr_object, "other");
        int v = Math.min(arr_f.length, arr_object.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(kotlin.t.to(((float)arr_f[v1]), arr_object[v1]));
        }
        return list0;
    }

    public static final List zip(float[] arr_f, Object[] arr_object, p p0) {
        A.checkNotNullParameter(arr_f, "<this>");
        A.checkNotNullParameter(arr_object, "other");
        A.checkNotNullParameter(p0, "transform");
        int v = Math.min(arr_f.length, arr_object.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(p0.invoke(((float)arr_f[v1]), arr_object[v1]));
        }
        return list0;
    }

    public static final List zip(int[] arr_v, Iterable iterable0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        List list0 = new ArrayList(Math.min(i0.collectionSizeOrDefault(iterable0, 10), arr_v.length));
        int v = 0;
        for(Object object0: iterable0) {
            if(v >= arr_v.length) {
                break;
            }
            ((ArrayList)list0).add(kotlin.t.to(((int)arr_v[v]), object0));
            ++v;
        }
        return list0;
    }

    public static final List zip(int[] arr_v, Iterable iterable0, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        A.checkNotNullParameter(p0, "transform");
        List list0 = new ArrayList(Math.min(i0.collectionSizeOrDefault(iterable0, 10), arr_v.length));
        int v = 0;
        for(Object object0: iterable0) {
            if(v >= arr_v.length) {
                break;
            }
            ((ArrayList)list0).add(p0.invoke(((int)arr_v[v]), object0));
            ++v;
        }
        return list0;
    }

    public static final List zip(int[] arr_v, int[] arr_v1) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(arr_v1, "other");
        int v = Math.min(arr_v.length, arr_v1.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(kotlin.t.to(((int)arr_v[v1]), ((int)arr_v1[v1])));
        }
        return list0;
    }

    public static final List zip(int[] arr_v, int[] arr_v1, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(arr_v1, "other");
        A.checkNotNullParameter(p0, "transform");
        int v = Math.min(arr_v.length, arr_v1.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(p0.invoke(((int)arr_v[v1]), ((int)arr_v1[v1])));
        }
        return list0;
    }

    public static final List zip(int[] arr_v, Object[] arr_object) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(arr_object, "other");
        int v = Math.min(arr_v.length, arr_object.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(kotlin.t.to(((int)arr_v[v1]), arr_object[v1]));
        }
        return list0;
    }

    public static final List zip(int[] arr_v, Object[] arr_object, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(arr_object, "other");
        A.checkNotNullParameter(p0, "transform");
        int v = Math.min(arr_v.length, arr_object.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(p0.invoke(((int)arr_v[v1]), arr_object[v1]));
        }
        return list0;
    }

    public static final List zip(long[] arr_v, Iterable iterable0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        List list0 = new ArrayList(Math.min(i0.collectionSizeOrDefault(iterable0, 10), arr_v.length));
        int v = 0;
        for(Object object0: iterable0) {
            if(v >= arr_v.length) {
                break;
            }
            ((ArrayList)list0).add(kotlin.t.to(((long)arr_v[v]), object0));
            ++v;
        }
        return list0;
    }

    public static final List zip(long[] arr_v, Iterable iterable0, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        A.checkNotNullParameter(p0, "transform");
        List list0 = new ArrayList(Math.min(i0.collectionSizeOrDefault(iterable0, 10), arr_v.length));
        int v = 0;
        for(Object object0: iterable0) {
            if(v >= arr_v.length) {
                break;
            }
            ((ArrayList)list0).add(p0.invoke(((long)arr_v[v]), object0));
            ++v;
        }
        return list0;
    }

    public static final List zip(long[] arr_v, long[] arr_v1) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(arr_v1, "other");
        int v = Math.min(arr_v.length, arr_v1.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(kotlin.t.to(((long)arr_v[v1]), ((long)arr_v1[v1])));
        }
        return list0;
    }

    public static final List zip(long[] arr_v, long[] arr_v1, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(arr_v1, "other");
        A.checkNotNullParameter(p0, "transform");
        int v = Math.min(arr_v.length, arr_v1.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(p0.invoke(((long)arr_v[v1]), ((long)arr_v1[v1])));
        }
        return list0;
    }

    public static final List zip(long[] arr_v, Object[] arr_object) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(arr_object, "other");
        int v = Math.min(arr_v.length, arr_object.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(kotlin.t.to(((long)arr_v[v1]), arr_object[v1]));
        }
        return list0;
    }

    public static final List zip(long[] arr_v, Object[] arr_object, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(arr_object, "other");
        A.checkNotNullParameter(p0, "transform");
        int v = Math.min(arr_v.length, arr_object.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(p0.invoke(((long)arr_v[v1]), arr_object[v1]));
        }
        return list0;
    }

    public static final List zip(Object[] arr_object, Iterable iterable0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        List list0 = new ArrayList(Math.min(i0.collectionSizeOrDefault(iterable0, 10), arr_object.length));
        int v = 0;
        for(Object object0: iterable0) {
            if(v >= arr_object.length) {
                break;
            }
            ((ArrayList)list0).add(kotlin.t.to(arr_object[v], object0));
            ++v;
        }
        return list0;
    }

    public static final List zip(Object[] arr_object, Iterable iterable0, p p0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        A.checkNotNullParameter(p0, "transform");
        List list0 = new ArrayList(Math.min(i0.collectionSizeOrDefault(iterable0, 10), arr_object.length));
        int v = 0;
        for(Object object0: iterable0) {
            if(v >= arr_object.length) {
                break;
            }
            ((ArrayList)list0).add(p0.invoke(arr_object[v], object0));
            ++v;
        }
        return list0;
    }

    public static List zip(Object[] arr_object, Object[] arr_object1) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(arr_object1, "other");
        int v = Math.min(arr_object.length, arr_object1.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(kotlin.t.to(arr_object[v1], arr_object1[v1]));
        }
        return list0;
    }

    public static final List zip(Object[] arr_object, Object[] arr_object1, p p0) {
        A.checkNotNullParameter(arr_object, "<this>");
        A.checkNotNullParameter(arr_object1, "other");
        A.checkNotNullParameter(p0, "transform");
        int v = Math.min(arr_object.length, arr_object1.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(p0.invoke(arr_object[v1], arr_object1[v1]));
        }
        return list0;
    }

    public static final List zip(short[] arr_v, Iterable iterable0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        List list0 = new ArrayList(Math.min(i0.collectionSizeOrDefault(iterable0, 10), arr_v.length));
        int v = 0;
        for(Object object0: iterable0) {
            if(v >= arr_v.length) {
                break;
            }
            ((ArrayList)list0).add(kotlin.t.to(((short)arr_v[v]), object0));
            ++v;
        }
        return list0;
    }

    public static final List zip(short[] arr_v, Iterable iterable0, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        A.checkNotNullParameter(p0, "transform");
        List list0 = new ArrayList(Math.min(i0.collectionSizeOrDefault(iterable0, 10), arr_v.length));
        int v = 0;
        for(Object object0: iterable0) {
            if(v >= arr_v.length) {
                break;
            }
            ((ArrayList)list0).add(p0.invoke(((short)arr_v[v]), object0));
            ++v;
        }
        return list0;
    }

    public static final List zip(short[] arr_v, Object[] arr_object) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(arr_object, "other");
        int v = Math.min(arr_v.length, arr_object.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(kotlin.t.to(((short)arr_v[v1]), arr_object[v1]));
        }
        return list0;
    }

    public static final List zip(short[] arr_v, Object[] arr_object, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(arr_object, "other");
        A.checkNotNullParameter(p0, "transform");
        int v = Math.min(arr_v.length, arr_object.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(p0.invoke(((short)arr_v[v1]), arr_object[v1]));
        }
        return list0;
    }

    public static final List zip(short[] arr_v, short[] arr_v1) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(arr_v1, "other");
        int v = Math.min(arr_v.length, arr_v1.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(kotlin.t.to(((short)arr_v[v1]), ((short)arr_v1[v1])));
        }
        return list0;
    }

    public static final List zip(short[] arr_v, short[] arr_v1, p p0) {
        A.checkNotNullParameter(arr_v, "<this>");
        A.checkNotNullParameter(arr_v1, "other");
        A.checkNotNullParameter(p0, "transform");
        int v = Math.min(arr_v.length, arr_v1.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(p0.invoke(((short)arr_v[v1]), ((short)arr_v1[v1])));
        }
        return list0;
    }

    public static final List zip(boolean[] arr_z, Iterable iterable0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        List list0 = new ArrayList(Math.min(i0.collectionSizeOrDefault(iterable0, 10), arr_z.length));
        int v = 0;
        for(Object object0: iterable0) {
            if(v >= arr_z.length) {
                break;
            }
            ((ArrayList)list0).add(kotlin.t.to(Boolean.valueOf(arr_z[v]), object0));
            ++v;
        }
        return list0;
    }

    public static final List zip(boolean[] arr_z, Iterable iterable0, p p0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(iterable0, "other");
        A.checkNotNullParameter(p0, "transform");
        List list0 = new ArrayList(Math.min(i0.collectionSizeOrDefault(iterable0, 10), arr_z.length));
        int v = 0;
        for(Object object0: iterable0) {
            if(v >= arr_z.length) {
                break;
            }
            ((ArrayList)list0).add(p0.invoke(Boolean.valueOf(arr_z[v]), object0));
            ++v;
        }
        return list0;
    }

    public static final List zip(boolean[] arr_z, Object[] arr_object) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(arr_object, "other");
        int v = Math.min(arr_z.length, arr_object.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(kotlin.t.to(Boolean.valueOf(arr_z[v1]), arr_object[v1]));
        }
        return list0;
    }

    public static final List zip(boolean[] arr_z, Object[] arr_object, p p0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(arr_object, "other");
        A.checkNotNullParameter(p0, "transform");
        int v = Math.min(arr_z.length, arr_object.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(p0.invoke(Boolean.valueOf(arr_z[v1]), arr_object[v1]));
        }
        return list0;
    }

    public static final List zip(boolean[] arr_z, boolean[] arr_z1) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(arr_z1, "other");
        int v = Math.min(arr_z.length, arr_z1.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(kotlin.t.to(Boolean.valueOf(arr_z[v1]), Boolean.valueOf(arr_z1[v1])));
        }
        return list0;
    }

    public static final List zip(boolean[] arr_z, boolean[] arr_z1, p p0) {
        A.checkNotNullParameter(arr_z, "<this>");
        A.checkNotNullParameter(arr_z1, "other");
        A.checkNotNullParameter(p0, "transform");
        int v = Math.min(arr_z.length, arr_z1.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(p0.invoke(Boolean.valueOf(arr_z[v1]), Boolean.valueOf(arr_z1[v1])));
        }
        return list0;
    }
}

