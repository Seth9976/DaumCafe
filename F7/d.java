package f7;

import T7.a;
import androidx.compose.animation.j0;
import com.squareup.moshi.B;
import com.squareup.moshi.C;
import com.squareup.moshi.G;
import com.squareup.moshi.h0;
import com.squareup.moshi.z0;
import e7.f;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;
import kotlin.collections.i0;
import kotlin.collections.n0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.M;
import kotlin.reflect.full.KClasses;
import kotlin.reflect.h;
import kotlin.reflect.jvm.internal.KParameterImpl;
import kotlin.reflect.m;
import kotlin.reflect.q;
import kotlin.reflect.w;

public final class d implements B {
    public d() {
        super();
    }

    @Override  // com.squareup.moshi.B
    public C create(Type type0, Set set0, h0 h00) {
        String s4;
        String s1;
        C c0;
        A.checkNotNullParameter(type0, "type");
        A.checkNotNullParameter(set0, "annotations");
        A.checkNotNullParameter(h00, "moshi");
        if(!set0.isEmpty()) {
            return null;
        }
        Class class0 = z0.getRawType(type0);
        if(class0.isInterface()) {
            return null;
        }
        if(class0.isEnum()) {
            return null;
        }
        if(!class0.isAnnotationPresent(e.access$getKOTLIN_METADATA$p())) {
            return null;
        }
        if(f.isPlatformType(class0)) {
            return null;
        }
        try {
            c0 = f.generatedAdapter(h00, type0, class0);
        }
        catch(RuntimeException runtimeException0) {
            if(!(runtimeException0.getCause() instanceof ClassNotFoundException)) {
                throw runtimeException0;
            }
            goto label_21;
        }
        if(c0 != null) {
            return c0;
        }
    label_21:
        if(class0.isLocalClass()) {
            throw new IllegalArgumentException(("Cannot serialize local class or object expression " + class0.getName()).toString());
        }
        kotlin.reflect.d d0 = a.getKotlinClass(class0);
        if(d0.isAbstract()) {
            throw new IllegalArgumentException(("Cannot serialize abstract class " + class0.getName()).toString());
        }
        if(d0.isInner()) {
            throw new IllegalArgumentException(("Cannot serialize inner class " + class0.getName()).toString());
        }
        if(d0.getObjectInstance() != null) {
            throw new IllegalArgumentException(("Cannot serialize object declaration " + class0.getName()).toString());
        }
        if(d0.isSealed()) {
            throw new IllegalArgumentException(("Cannot reflectively serialize sealed class " + class0.getName() + ". Please register an adapter.").toString());
        }
        h h0 = KClasses.getPrimaryConstructor(d0);
        if(h0 != null) {
            Iterable iterable0 = h0.getParameters();
            LinkedHashMap linkedHashMap0 = new LinkedHashMap(j0.h(iterable0, 10, 16));
            for(Object object0: iterable0) {
                linkedHashMap0.put(((KParameterImpl)(((q)object0))).getName(), object0);
            }
            kotlin.reflect.jvm.a.setAccessible(h0, true);
            LinkedHashMap linkedHashMap1 = new LinkedHashMap();
            for(Object object1: KClasses.getMemberProperties(d0)) {
                w w0 = (w)object1;
                q q0 = (q)linkedHashMap0.get(w0.getName());
                Field field0 = kotlin.reflect.jvm.d.getJavaField(w0);
                if(Modifier.isTransient((field0 == null ? 0 : field0.getModifiers()))) {
                    if(q0 != null && !((KParameterImpl)q0).isOptional()) {
                        throw new IllegalArgumentException(("No default value for transient constructor " + q0).toString());
                    }
                    continue;
                }
                if(q0 == null || A.areEqual(((KParameterImpl)q0).getType(), w0.getReturnType())) {
                    if(!(w0 instanceof m) && q0 == null) {
                        continue;
                    }
                    Object object2 = null;
                    kotlin.reflect.jvm.a.setAccessible(w0, true);
                    List list0 = s0.toMutableList(w0.getAnnotations());
                    for(Object object3: w0.getAnnotations()) {
                        if(((Annotation)object3) instanceof com.squareup.moshi.w) {
                            object2 = object3;
                            break;
                        }
                    }
                    com.squareup.moshi.w w1 = (com.squareup.moshi.w)object2;
                    if(q0 != null) {
                        n0.addAll(list0, ((KParameterImpl)q0).getAnnotations());
                        if(w1 == null) {
                            Object object4 = null;
                            for(Object object5: q0.getAnnotations()) {
                                if(((Annotation)object5) instanceof com.squareup.moshi.w) {
                                    object4 = object5;
                                    break;
                                }
                            }
                            w1 = (com.squareup.moshi.w)object4;
                        }
                    }
                    if(w1 == null) {
                        s1 = w0.getName();
                    }
                    else {
                        String s = w1.name();
                        if(s != null) {
                            s1 = s;
                        }
                    }
                    Type type1 = f.resolve(type0, class0, kotlin.reflect.jvm.d.getJavaType(w0.getReturnType()));
                    Object[] arr_object = list0.toArray(new Annotation[0]);
                    if(arr_object == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    C c1 = h00.adapter(type1, f.jsonAnnotations(((Annotation[])arr_object)), w0.getName());
                    String s2 = w0.getName();
                    if(w1 == null) {
                        s4 = s1;
                    }
                    else {
                        String s3 = w1.name();
                        if(s3 != null) {
                            s4 = s3;
                        }
                    }
                    A.checkNotNullExpressionValue(c1, "adapter");
                    linkedHashMap1.put(s2, new f7.a(s1, s4, c1, w0, q0, (q0 == null ? -1 : ((KParameterImpl)q0).getIndex())));
                    continue;
                }
                A.checkNotNull(q0);
                throw new IllegalArgumentException(("\'" + w0.getName() + "\' has a constructor parameter of type " + ((KParameterImpl)q0).getType() + " but a property of type " + w0.getReturnType() + '.').toString());
            }
            ArrayList arrayList0 = new ArrayList();
            for(Object object6: h0.getParameters()) {
                KParameterImpl kParameterImpl0 = (KParameterImpl)(((q)object6));
                String s5 = kParameterImpl0.getName();
                f7.a a0 = (f7.a)M.asMutableMap(linkedHashMap1).remove(s5);
                if(a0 == null && !kParameterImpl0.isOptional()) {
                    throw new IllegalArgumentException(("No property for required constructor " + kParameterImpl0).toString());
                }
                arrayList0.add(a0);
            }
            int v = arrayList0.size();
            Iterator iterator5 = linkedHashMap1.entrySet().iterator();
            while(true) {
                int v1 = v;
                if(!iterator5.hasNext()) {
                    break;
                }
                Object object7 = iterator5.next();
                v = v1 + 1;
                arrayList0.add(f7.a.copy$default(((f7.a)((Map.Entry)object7).getValue()), null, null, null, null, null, v1, 0x1F, null));
            }
            List list1 = s0.filterNotNull(arrayList0);
            ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(list1, 10));
            for(Object object8: list1) {
                arrayList1.add(((f7.a)object8).getName());
            }
            Object[] arr_object1 = arrayList1.toArray(new String[0]);
            if(arr_object1 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            G g0 = G.of(((String[])Arrays.copyOf(((String[])arr_object1), ((String[])arr_object1).length)));
            A.checkNotNullExpressionValue(g0, "options");
            return new c(h0, arrayList0, list1, g0).nullSafe();
        }
        return null;
    }
}

