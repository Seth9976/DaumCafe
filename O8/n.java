package o8;

import androidx.compose.animation.j0;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Constructor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Package;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.ValueParameter;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmFieldSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmMethodSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmPropertySignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.StringTableTypes;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import m8.c;
import m8.g;
import m8.j;
import m8.l;

public final class n {
    public static final n INSTANCE;
    public static final k a;

    static {
        n.INSTANCE = new n();  // 初始化器: Ljava/lang/Object;-><init>()V
        k k0 = k.newInstance();
        n8.n.registerAllExtensions(k0);
        A.checkNotNullExpressionValue(k0, "newInstance().apply(JvmP…f::registerAllExtensions)");
        n.a = k0;
    }

    // 去混淆评级： 低(20)
    public static String a(ProtoBuf.Type protoBuf$Type0, g g0) {
        return protoBuf$Type0.hasClassName() ? b.mapClass(g0.getQualifiedClassName(protoBuf$Type0.getClassName())) : null;
    }

    public final k getEXTENSION_REGISTRY() {
        return n.a;
    }

    public final e getJvmConstructorSignature(ProtoBuf.Constructor protoBuf$Constructor0, g g0, l l0) {
        A.checkNotNullParameter(protoBuf$Constructor0, "proto");
        A.checkNotNullParameter(g0, "nameResolver");
        A.checkNotNullParameter(l0, "typeTable");
        A.checkNotNullExpressionValue(n8.n.constructorSignature, "constructorSignature");
        JvmProtoBuf.JvmMethodSignature jvmProtoBuf$JvmMethodSignature0 = (JvmProtoBuf.JvmMethodSignature)j.getExtensionOrNull(protoBuf$Constructor0, n8.n.constructorSignature);
        String s = jvmProtoBuf$JvmMethodSignature0 == null || !jvmProtoBuf$JvmMethodSignature0.hasName() ? "<init>" : g0.getString(jvmProtoBuf$JvmMethodSignature0.getName());
        if(jvmProtoBuf$JvmMethodSignature0 != null && jvmProtoBuf$JvmMethodSignature0.hasDesc()) {
            return new e(s, g0.getString(jvmProtoBuf$JvmMethodSignature0.getDesc()));
        }
        List list0 = protoBuf$Constructor0.getValueParameterList();
        A.checkNotNullExpressionValue(list0, "proto.valueParameterList");
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            A.checkNotNullExpressionValue(((ProtoBuf.ValueParameter)object0), "it");
            ProtoBuf.Type protoBuf$Type0 = m8.k.type(((ProtoBuf.ValueParameter)object0), l0);
            n.INSTANCE.getClass();
            String s1 = n.a(protoBuf$Type0, g0);
            if(s1 == null) {
                return null;
            }
            arrayList0.add(s1);
        }
        return new e(s, s0.joinToString$default(arrayList0, "", "(", ")V", 0, null, null, 56, null));
    }

    public final d getJvmFieldSignature(ProtoBuf.Property protoBuf$Property0, g g0, l l0, boolean z) {
        String s;
        A.checkNotNullParameter(protoBuf$Property0, "proto");
        A.checkNotNullParameter(g0, "nameResolver");
        A.checkNotNullParameter(l0, "typeTable");
        A.checkNotNullExpressionValue(n8.n.propertySignature, "propertySignature");
        JvmProtoBuf.JvmPropertySignature jvmProtoBuf$JvmPropertySignature0 = (JvmProtoBuf.JvmPropertySignature)j.getExtensionOrNull(protoBuf$Property0, n8.n.propertySignature);
        if(jvmProtoBuf$JvmPropertySignature0 == null) {
            return null;
        }
        JvmProtoBuf.JvmFieldSignature jvmProtoBuf$JvmFieldSignature0 = jvmProtoBuf$JvmPropertySignature0.hasField() ? jvmProtoBuf$JvmPropertySignature0.getField() : null;
        if(jvmProtoBuf$JvmFieldSignature0 == null && z) {
            return null;
        }
        int v = jvmProtoBuf$JvmFieldSignature0 == null || !jvmProtoBuf$JvmFieldSignature0.hasName() ? protoBuf$Property0.getName() : jvmProtoBuf$JvmFieldSignature0.getName();
        if(jvmProtoBuf$JvmFieldSignature0 != null && jvmProtoBuf$JvmFieldSignature0.hasDesc()) {
            s = g0.getString(jvmProtoBuf$JvmFieldSignature0.getDesc());
            return new d(g0.getString(v), s);
        }
        s = n.a(m8.k.returnType(protoBuf$Property0, l0), g0);
        return s == null ? null : new d(g0.getString(v), s);
    }

    public static d getJvmFieldSignature$default(n n0, ProtoBuf.Property protoBuf$Property0, g g0, l l0, boolean z, int v, Object object0) {
        if((v & 8) != 0) {
            z = true;
        }
        return n0.getJvmFieldSignature(protoBuf$Property0, g0, l0, z);
    }

    public final e getJvmMethodSignature(ProtoBuf.Function protoBuf$Function0, g g0, l l0) {
        String s;
        A.checkNotNullParameter(protoBuf$Function0, "proto");
        A.checkNotNullParameter(g0, "nameResolver");
        A.checkNotNullParameter(l0, "typeTable");
        A.checkNotNullExpressionValue(n8.n.methodSignature, "methodSignature");
        JvmProtoBuf.JvmMethodSignature jvmProtoBuf$JvmMethodSignature0 = (JvmProtoBuf.JvmMethodSignature)j.getExtensionOrNull(protoBuf$Function0, n8.n.methodSignature);
        int v = jvmProtoBuf$JvmMethodSignature0 == null || !jvmProtoBuf$JvmMethodSignature0.hasName() ? protoBuf$Function0.getName() : jvmProtoBuf$JvmMethodSignature0.getName();
        if(jvmProtoBuf$JvmMethodSignature0 != null && jvmProtoBuf$JvmMethodSignature0.hasDesc()) {
            s = g0.getString(jvmProtoBuf$JvmMethodSignature0.getDesc());
            return new e(g0.getString(v), s);
        }
        Collection collection0 = h0.listOfNotNull(m8.k.receiverType(protoBuf$Function0, l0));
        List list0 = protoBuf$Function0.getValueParameterList();
        A.checkNotNullExpressionValue(list0, "proto.valueParameterList");
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            A.checkNotNullExpressionValue(((ProtoBuf.ValueParameter)object0), "it");
            arrayList0.add(m8.k.type(((ProtoBuf.ValueParameter)object0), l0));
        }
        Iterable iterable0 = s0.plus(collection0, arrayList0);
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object1: iterable0) {
            n.INSTANCE.getClass();
            String s1 = n.a(((ProtoBuf.Type)object1), g0);
            if(s1 == null) {
                return null;
            }
            arrayList1.add(s1);
        }
        String s2 = n.a(m8.k.returnType(protoBuf$Function0, l0), g0);
        if(s2 == null) {
            return null;
        }
        s = j0.r(new StringBuilder(), s0.joinToString$default(arrayList1, "", "(", ")", 0, null, null, 56, null), s2);
        return new e(g0.getString(v), s);
    }

    public static final boolean isMovedFromInterfaceCompanion(ProtoBuf.Property protoBuf$Property0) {
        A.checkNotNullParameter(protoBuf$Property0, "proto");
        c c0 = o8.c.INSTANCE.getIS_MOVED_FROM_INTERFACE_COMPANION();
        Object object0 = protoBuf$Property0.getExtension(n8.n.flags);
        A.checkNotNullExpressionValue(object0, "proto.getExtension(JvmProtoBuf.flags)");
        Boolean boolean0 = c0.get(((Number)object0).intValue());
        A.checkNotNullExpressionValue(boolean0, "JvmFlags.IS_MOVED_FROM_I…nsion(JvmProtoBuf.flags))");
        return boolean0.booleanValue();
    }

    public static final Pair readClassDataFrom(byte[] arr_b, String[] arr_s) {
        A.checkNotNullParameter(arr_b, "bytes");
        A.checkNotNullParameter(arr_s, "strings");
        ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(arr_b);
        n.INSTANCE.getClass();
        JvmProtoBuf.StringTableTypes jvmProtoBuf$StringTableTypes0 = JvmProtoBuf.StringTableTypes.parseDelimitedFrom(byteArrayInputStream0, n.a);
        A.checkNotNullExpressionValue(jvmProtoBuf$StringTableTypes0, "parseDelimitedFrom(this, EXTENSION_REGISTRY)");
        return new Pair(new i(jvmProtoBuf$StringTableTypes0, arr_s), ProtoBuf.Class.parseFrom(byteArrayInputStream0, n.a));
    }

    public static final Pair readClassDataFrom(String[] arr_s, String[] arr_s1) {
        A.checkNotNullParameter(arr_s, "data");
        A.checkNotNullParameter(arr_s1, "strings");
        byte[] arr_b = a.decodeBytes(arr_s);
        A.checkNotNullExpressionValue(arr_b, "decodeBytes(data)");
        return n.readClassDataFrom(arr_b, arr_s1);
    }

    public static final Pair readFunctionDataFrom(String[] arr_s, String[] arr_s1) {
        A.checkNotNullParameter(arr_s, "data");
        A.checkNotNullParameter(arr_s1, "strings");
        ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(a.decodeBytes(arr_s));
        n.INSTANCE.getClass();
        JvmProtoBuf.StringTableTypes jvmProtoBuf$StringTableTypes0 = JvmProtoBuf.StringTableTypes.parseDelimitedFrom(byteArrayInputStream0, n.a);
        A.checkNotNullExpressionValue(jvmProtoBuf$StringTableTypes0, "parseDelimitedFrom(this, EXTENSION_REGISTRY)");
        return new Pair(new i(jvmProtoBuf$StringTableTypes0, arr_s1), ProtoBuf.Function.parseFrom(byteArrayInputStream0, n.a));
    }

    public static final Pair readPackageDataFrom(byte[] arr_b, String[] arr_s) {
        A.checkNotNullParameter(arr_b, "bytes");
        A.checkNotNullParameter(arr_s, "strings");
        ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(arr_b);
        n.INSTANCE.getClass();
        JvmProtoBuf.StringTableTypes jvmProtoBuf$StringTableTypes0 = JvmProtoBuf.StringTableTypes.parseDelimitedFrom(byteArrayInputStream0, n.a);
        A.checkNotNullExpressionValue(jvmProtoBuf$StringTableTypes0, "parseDelimitedFrom(this, EXTENSION_REGISTRY)");
        return new Pair(new i(jvmProtoBuf$StringTableTypes0, arr_s), ProtoBuf.Package.parseFrom(byteArrayInputStream0, n.a));
    }

    public static final Pair readPackageDataFrom(String[] arr_s, String[] arr_s1) {
        A.checkNotNullParameter(arr_s, "data");
        A.checkNotNullParameter(arr_s1, "strings");
        byte[] arr_b = a.decodeBytes(arr_s);
        A.checkNotNullExpressionValue(arr_b, "decodeBytes(data)");
        return n.readPackageDataFrom(arr_b, arr_s1);
    }
}

