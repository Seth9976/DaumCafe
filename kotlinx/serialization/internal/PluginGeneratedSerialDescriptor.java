package kotlinx.serialization.internal;

import U7.a;
import Z7.B;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.G0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.descriptors.z;

public class PluginGeneratedSerialDescriptor implements r, n {
    public final String a;
    public final H b;
    public final int c;
    public int d;
    public final String[] e;
    public final List[] f;
    public ArrayList g;
    public final boolean[] h;
    public Map i;
    public final l j;
    public final l k;
    public final l l;

    public PluginGeneratedSerialDescriptor(String s, H h0, int v) {
        A.checkNotNullParameter(s, "serialName");
        super();
        this.a = s;
        this.b = h0;
        this.c = v;
        this.d = -1;
        String[] arr_s = new String[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_s[v1] = "[UNINITIALIZED]";
        }
        this.e = arr_s;
        this.f = new List[this.c];
        this.h = new boolean[this.c];
        this.i = G0.emptyMap();
        kotlinx.serialization.internal.PluginGeneratedSerialDescriptor.childSerializers.2 pluginGeneratedSerialDescriptor$childSerializers$20 = new a() {
            {
                PluginGeneratedSerialDescriptor.this = pluginGeneratedSerialDescriptor0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final b[] invoke() {
                H h0 = PluginGeneratedSerialDescriptor.access$getGeneratedSerializer$p(PluginGeneratedSerialDescriptor.this);
                if(h0 != null) {
                    b[] arr_b = h0.childSerializers();
                    return arr_b == null ? v0.EMPTY_SERIALIZER_ARRAY : arr_b;
                }
                return v0.EMPTY_SERIALIZER_ARRAY;
            }
        };
        this.j = kotlin.n.lazy(LazyThreadSafetyMode.PUBLICATION, pluginGeneratedSerialDescriptor$childSerializers$20);
        kotlinx.serialization.internal.PluginGeneratedSerialDescriptor.typeParameterDescriptors.2 pluginGeneratedSerialDescriptor$typeParameterDescriptors$20 = new a() {
            {
                PluginGeneratedSerialDescriptor.this = pluginGeneratedSerialDescriptor0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final r[] invoke() {
                H h0 = PluginGeneratedSerialDescriptor.access$getGeneratedSerializer$p(PluginGeneratedSerialDescriptor.this);
                if(h0 != null) {
                    b[] arr_b = h0.typeParametersSerializers();
                    if(arr_b != null) {
                        ArrayList arrayList0 = new ArrayList(arr_b.length);
                        for(int v = 0; v < arr_b.length; ++v) {
                            arrayList0.add(arr_b[v].getDescriptor());
                        }
                        return s0.compactArray(arrayList0);
                    }
                    return s0.compactArray(null);
                }
                return s0.compactArray(null);
            }
        };
        this.k = kotlin.n.lazy(LazyThreadSafetyMode.PUBLICATION, pluginGeneratedSerialDescriptor$typeParameterDescriptors$20);
        kotlinx.serialization.internal.PluginGeneratedSerialDescriptor._hashCode.2 pluginGeneratedSerialDescriptor$_hashCode$20 = new a() {
            {
                PluginGeneratedSerialDescriptor.this = pluginGeneratedSerialDescriptor0;
                super(0);
            }

            public final Integer invoke() {
                r[] arr_r = PluginGeneratedSerialDescriptor.this.getTypeParameterDescriptors$kotlinx_serialization_core();
                return u0.hashCodeImpl(PluginGeneratedSerialDescriptor.this, arr_r);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        this.l = kotlin.n.lazy(LazyThreadSafetyMode.PUBLICATION, pluginGeneratedSerialDescriptor$_hashCode$20);
    }

    public PluginGeneratedSerialDescriptor(String s, H h0, int v, int v1, s s1) {
        if((v1 & 2) != 0) {
            h0 = null;
        }
        this(s, h0, v);
    }

    public static final H access$getGeneratedSerializer$p(PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0) {
        return pluginGeneratedSerialDescriptor0.b;
    }

    public final void addElement(String s, boolean z) {
        A.checkNotNullParameter(s, "name");
        int v = this.d + 1;
        this.d = v;
        String[] arr_s = this.e;
        arr_s[v] = s;
        this.h[v] = z;
        this.f[v] = null;
        if(v == this.c - 1) {
            HashMap hashMap0 = new HashMap();
            for(int v1 = 0; v1 < arr_s.length; ++v1) {
                hashMap0.put(arr_s[v1], v1);
            }
            this.i = hashMap0;
        }
    }

    public static void addElement$default(PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0, String s, boolean z, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addElement");
        }
        if((v & 2) != 0) {
            z = false;
        }
        pluginGeneratedSerialDescriptor0.addElement(s, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this != object0) {
            if(object0 instanceof PluginGeneratedSerialDescriptor && (A.areEqual(this.getSerialName(), ((r)object0).getSerialName()) && Arrays.equals(this.getTypeParameterDescriptors$kotlinx_serialization_core(), ((PluginGeneratedSerialDescriptor)object0).getTypeParameterDescriptors$kotlinx_serialization_core()) && this.getElementsCount() == ((r)object0).getElementsCount())) {
                int v = this.getElementsCount();
                for(int v1 = 0; v1 < v; ++v1) {
                    if(!A.areEqual(this.getElementDescriptor(v1).getSerialName(), ((r)object0).getElementDescriptor(v1).getSerialName()) || !A.areEqual(this.getElementDescriptor(v1).getKind(), ((r)object0).getElementDescriptor(v1).getKind())) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override  // kotlinx.serialization.descriptors.r
    public List getAnnotations() {
        return this.g == null ? h0.emptyList() : this.g;
    }

    @Override  // kotlinx.serialization.descriptors.r
    public List getElementAnnotations(int v) {
        List list0 = this.f[v];
        return list0 == null ? h0.emptyList() : list0;
    }

    @Override  // kotlinx.serialization.descriptors.r
    public r getElementDescriptor(int v) {
        return ((b[])this.j.getValue())[v].getDescriptor();
    }

    @Override  // kotlinx.serialization.descriptors.r
    public int getElementIndex(String s) {
        A.checkNotNullParameter(s, "name");
        Integer integer0 = (Integer)this.i.get(s);
        return integer0 == null ? -3 : ((int)integer0);
    }

    @Override  // kotlinx.serialization.descriptors.r
    public String getElementName(int v) {
        return this.e[v];
    }

    @Override  // kotlinx.serialization.descriptors.r
    public final int getElementsCount() {
        return this.c;
    }

    @Override  // kotlinx.serialization.descriptors.r
    public z getKind() {
        return kotlinx.serialization.descriptors.A.INSTANCE;
    }

    @Override  // kotlinx.serialization.descriptors.r
    public String getSerialName() {
        return this.a;
    }

    @Override  // kotlinx.serialization.internal.n
    public Set getSerialNames() {
        return this.i.keySet();
    }

    public final r[] getTypeParameterDescriptors$kotlinx_serialization_core() {
        return (r[])this.k.getValue();
    }

    @Override
    public int hashCode() {
        return ((Number)this.l.getValue()).intValue();
    }

    @Override  // kotlinx.serialization.descriptors.r
    public boolean isElementOptional(int v) {
        return this.h[v];
    }

    @Override  // kotlinx.serialization.descriptors.r
    public boolean isInline() {
        return false;
    }

    @Override  // kotlinx.serialization.descriptors.r
    public boolean isNullable() {
        return false;
    }

    public final void pushAnnotation(Annotation annotation0) {
        A.checkNotNullParameter(annotation0, "annotation");
        List[] arr_list = this.f;
        List list0 = arr_list[this.d];
        if(list0 == null) {
            list0 = new ArrayList(1);
            arr_list[this.d] = list0;
        }
        list0.add(annotation0);
    }

    public final void pushClassAnnotation(Annotation annotation0) {
        A.checkNotNullParameter(annotation0, "a");
        if(this.g == null) {
            this.g = new ArrayList(1);
        }
        ArrayList arrayList0 = this.g;
        A.checkNotNull(arrayList0);
        arrayList0.add(annotation0);
    }

    @Override
    public String toString() {
        return kotlin.collections.s0.joinToString$default(B.until(0, this.c), ", ", this.getSerialName() + '(', ")", 0, null, new U7.l() {
            {
                PluginGeneratedSerialDescriptor.this = pluginGeneratedSerialDescriptor0;
                super(1);
            }

            public final CharSequence invoke(int v) {
                return PluginGeneratedSerialDescriptor.this.getElementName(v) + ": " + PluginGeneratedSerialDescriptor.this.getElementDescriptor(v).getSerialName();
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }, 24, null);
    }
}

