package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import U7.a;
import U7.l;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Package;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.PackageFragment;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.StringTable;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.f;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j;
import kotlin.reflect.jvm.internal.impl.storage.E;
import m8.b;
import m8.i;

public abstract class DeserializedPackageFragmentImpl extends s {
    public final b h;
    public final f i;
    public final i j;
    public final C k;
    public ProtoBuf.PackageFragment l;
    public j m;

    public DeserializedPackageFragmentImpl(d d0, E e0, U u0, ProtoBuf.PackageFragment protoBuf$PackageFragment0, b b0, f f0) {
        A.checkNotNullParameter(d0, "fqName");
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(u0, "module");
        A.checkNotNullParameter(protoBuf$PackageFragment0, "proto");
        A.checkNotNullParameter(b0, "metadataVersion");
        super(d0, e0, u0);
        this.h = b0;
        this.i = f0;
        ProtoBuf.StringTable protoBuf$StringTable0 = protoBuf$PackageFragment0.getStrings();
        A.checkNotNullExpressionValue(protoBuf$StringTable0, "proto.strings");
        ProtoBuf.QualifiedNameTable protoBuf$QualifiedNameTable0 = protoBuf$PackageFragment0.getQualifiedNames();
        A.checkNotNullExpressionValue(protoBuf$QualifiedNameTable0, "proto.qualifiedNames");
        i i0 = new i(protoBuf$StringTable0, protoBuf$QualifiedNameTable0);
        this.j = i0;
        this.k = new C(protoBuf$PackageFragment0, i0, b0, new l() {
            {
                DeserializedPackageFragmentImpl.this = deserializedPackageFragmentImpl0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((c)object0));
            }

            public final o0 invoke(c c0) {
                A.checkNotNullParameter(c0, "it");
                o0 o00 = DeserializedPackageFragmentImpl.access$getContainerSource$p(DeserializedPackageFragmentImpl.this);
                if(o00 == null) {
                    o00 = o0.NO_SOURCE;
                    A.checkNotNullExpressionValue(o00, "NO_SOURCE");
                }
                return o00;
            }
        });
        this.l = protoBuf$PackageFragment0;
    }

    public static final f access$getContainerSource$p(DeserializedPackageFragmentImpl deserializedPackageFragmentImpl0) {
        return deserializedPackageFragmentImpl0.i;
    }

    public C getClassDataFinder() {
        return this.k;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.s
    public h getClassDataFinder() {
        return this.getClassDataFinder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.s
    public o getMemberScope() {
        o o0 = this.m;
        if(o0 == null) {
            A.throwUninitializedPropertyAccessException("_memberScope");
            return null;
        }
        return o0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.s
    public void initialize(n n0) {
        A.checkNotNullParameter(n0, "components");
        ProtoBuf.PackageFragment protoBuf$PackageFragment0 = this.l;
        if(protoBuf$PackageFragment0 == null) {
            throw new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize");
        }
        this.l = null;
        ProtoBuf.Package protoBuf$Package0 = protoBuf$PackageFragment0.getPackage();
        A.checkNotNullExpressionValue(protoBuf$Package0, "proto.`package`");
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializedPackageFragmentImpl.initialize.1 deserializedPackageFragmentImpl$initialize$10 = new a() {
            {
                DeserializedPackageFragmentImpl.this = deserializedPackageFragmentImpl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Collection invoke() {
                Iterable iterable0 = DeserializedPackageFragmentImpl.this.getClassDataFinder().getAllClassIds();
                ArrayList arrayList0 = new ArrayList();
                for(Object object0: iterable0) {
                    if(!((c)object0).isNestedClass() && !ClassDeserializer.Companion.getBLACK_LIST().contains(((c)object0))) {
                        arrayList0.add(object0);
                    }
                }
                Collection collection0 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
                for(Object object1: arrayList0) {
                    collection0.add(((c)object1).getShortClassName());
                }
                return collection0;
            }
        };
        this.m = new j(this, protoBuf$Package0, this.j, this.h, this.i, n0, "scope of " + this, deserializedPackageFragmentImpl$initialize$10);
    }
}

