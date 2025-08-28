package e8;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.f0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.u;
import kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializedDescriptorResolver;
import kotlin.reflect.jvm.internal.impl.load.kotlin.M;
import kotlin.reflect.jvm.internal.impl.load.kotlin.T;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader.Kind;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.utils.j;

public final class a {
    public final DeserializedDescriptorResolver a;
    public final h b;
    public final ConcurrentHashMap c;

    public a(DeserializedDescriptorResolver deserializedDescriptorResolver0, h h0) {
        A.checkNotNullParameter(deserializedDescriptorResolver0, "resolver");
        A.checkNotNullParameter(h0, "kotlinClassFinder");
        super();
        this.a = deserializedDescriptorResolver0;
        this.b = h0;
        this.c = new ConcurrentHashMap();
    }

    public final o getPackagePartScope(g g0) {
        List list0;
        A.checkNotNullParameter(g0, "fileClass");
        ConcurrentHashMap concurrentHashMap0 = this.c;
        c c0 = g0.getClassId();
        Object object0 = concurrentHashMap0.get(c0);
        if(object0 == null) {
            d d0 = g0.getClassId().getPackageFqName();
            A.checkNotNullExpressionValue(d0, "fileClass.classId.packageFqName");
            DeserializedDescriptorResolver deserializedDescriptorResolver0 = this.a;
            if(g0.getClassHeader().getKind() == KotlinClassHeader.Kind.MULTIFILE_CLASS) {
                Iterable iterable0 = g0.getClassHeader().getMultifilePartNames();
                list0 = new ArrayList();
                for(Object object1: iterable0) {
                    c c1 = c.topLevel(r8.d.byInternalName(((String)object1)).getFqNameForTopLevelClassMaybeWithDollars());
                    A.checkNotNullExpressionValue(c1, "topLevel(JvmClassName.by…velClassMaybeWithDollars)");
                    o8.h h0 = j.jvmMetadataVersionOrDefault(deserializedDescriptorResolver0.getComponents().getConfiguration());
                    T t0 = M.findKotlinClass(this.b, c1, h0);
                    if(t0 != null) {
                        list0.add(t0);
                    }
                }
            }
            else {
                list0 = f0.listOf(g0);
            }
            u u0 = new u(deserializedDescriptorResolver0.getComponents().getModuleDescriptor(), d0);
            ArrayList arrayList0 = new ArrayList();
            for(Object object2: list0) {
                o o0 = deserializedDescriptorResolver0.createKotlinPackagePartScope(u0, ((T)object2));
                if(o0 != null) {
                    arrayList0.add(o0);
                }
            }
            List list1 = s0.toList(arrayList0);
            o o1 = kotlin.reflect.jvm.internal.impl.resolve.scopes.c.Companion.create("package " + d0 + " (" + g0 + ')', list1);
            Object object3 = concurrentHashMap0.putIfAbsent(c0, o1);
            object0 = object3 == null ? o1 : object3;
        }
        A.checkNotNullExpressionValue(object0, "cache.getOrPut(fileClass…ileClass)\", scopes)\n    }");
        return (o)object0;
    }
}

