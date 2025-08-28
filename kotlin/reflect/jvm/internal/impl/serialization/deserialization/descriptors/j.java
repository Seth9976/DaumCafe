package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import U7.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.T0;
import kotlin.collections.n0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.Z;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.Q;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Package;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.n;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.q;
import m8.b;
import m8.g;
import m8.l;

public final class j extends i {
    public final Z f;
    public final String g;
    public final d h;

    public j(Z z0, ProtoBuf.Package protoBuf$Package0, g g0, b b0, f f0, n n0, String s, a a0) {
        A.checkNotNullParameter(z0, "packageDescriptor");
        A.checkNotNullParameter(protoBuf$Package0, "proto");
        A.checkNotNullParameter(g0, "nameResolver");
        A.checkNotNullParameter(b0, "metadataVersion");
        A.checkNotNullParameter(n0, "components");
        A.checkNotNullParameter(s, "debugName");
        A.checkNotNullParameter(a0, "classNames");
        ProtoBuf.TypeTable protoBuf$TypeTable0 = protoBuf$Package0.getTypeTable();
        A.checkNotNullExpressionValue(protoBuf$TypeTable0, "proto.typeTable");
        l l0 = new l(protoBuf$TypeTable0);
        ProtoBuf.VersionRequirementTable protoBuf$VersionRequirementTable0 = protoBuf$Package0.getVersionRequirementTable();
        A.checkNotNullExpressionValue(protoBuf$VersionRequirementTable0, "proto.versionRequirementTable");
        q q0 = n0.createContext(z0, g0, l0, m8.n.Companion.create(protoBuf$VersionRequirementTable0), b0, f0);
        List list0 = protoBuf$Package0.getFunctionList();
        A.checkNotNullExpressionValue(list0, "proto.functionList");
        List list1 = protoBuf$Package0.getPropertyList();
        A.checkNotNullExpressionValue(list1, "proto.propertyList");
        List list2 = protoBuf$Package0.getTypeAliasList();
        A.checkNotNullExpressionValue(list2, "proto.typeAliasList");
        super(q0, list0, list1, list2, a0);
        this.f = z0;
        this.g = s;
        this.h = ((Q)z0).getFqName();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i
    public final void a(ArrayList arrayList0, U7.l l0) {
        A.checkNotNullParameter(arrayList0, "result");
        A.checkNotNullParameter(l0, "nameFilter");
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i
    public final c e(kotlin.reflect.jvm.internal.impl.name.i i0) {
        A.checkNotNullParameter(i0, "name");
        return new c(this.h, i0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i
    public final Set f() {
        return T0.emptySet();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i
    public final Set g() {
        return T0.emptySet();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i
    public h getContributedClassifier(kotlin.reflect.jvm.internal.impl.name.i i0, g8.b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        this.recordLookup(i0, b0);
        return super.getContributedClassifier(i0, b0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Collection getContributedDescriptors(kotlin.reflect.jvm.internal.impl.resolve.scopes.i i0, U7.l l0) {
        return this.getContributedDescriptors(i0, l0);
    }

    public List getContributedDescriptors(kotlin.reflect.jvm.internal.impl.resolve.scopes.i i0, U7.l l0) {
        A.checkNotNullParameter(i0, "kindFilter");
        A.checkNotNullParameter(l0, "nameFilter");
        Collection collection0 = this.b(i0, l0, NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: this.a.getComponents().getFictitiousClassDescriptorFactories()) {
            n0.addAll(arrayList0, ((c8.c)object0).getAllContributedClassesIfPossible(this.h));
        }
        return s0.plus(collection0, arrayList0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i
    public final Set h() {
        return T0.emptySet();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i
    public final boolean i(kotlin.reflect.jvm.internal.impl.name.i i0) {
        A.checkNotNullParameter(i0, "name");
        if(!super.i(i0)) {
            Iterable iterable0 = this.a.getComponents().getFictitiousClassDescriptorFactories();
            if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
                for(Object object0: iterable0) {
                    if(((c8.c)object0).shouldCreateClass(this.h, i0)) {
                        return true;
                    }
                    if(false) {
                        break;
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public void recordLookup(kotlin.reflect.jvm.internal.impl.name.i i0, g8.b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        f8.a.record(this.a.getComponents().getLookupTracker(), b0, this.f, i0);
    }

    @Override
    public String toString() {
        return this.g;
    }
}

