package androidx.navigation;

import android.os.Bundle;
import kotlin.jvm.internal.A;

public abstract class t0 {
    public static final t0 BoolArrayType;
    public static final t0 BoolListType;
    public static final t0 BoolType;
    public static final n0 Companion;
    public static final t0 FloatArrayType;
    public static final t0 FloatListType;
    public static final t0 FloatType;
    public static final t0 IntArrayType;
    public static final t0 IntListType;
    public static final t0 IntType;
    public static final t0 LongArrayType;
    public static final t0 LongListType;
    public static final t0 LongType;
    public static final t0 ReferenceType;
    public static final t0 StringArrayType;
    public static final t0 StringListType;
    public static final t0 StringType;
    public final boolean a;

    static {
        t0.Companion = new n0(null);
        t0.IntType = new f0(false);  // 初始化器: Landroidx/navigation/t0;-><init>(Z)V
        t0.ReferenceType = new j0(false);  // 初始化器: Landroidx/navigation/t0;-><init>(Z)V
        t0.IntArrayType = new d0(true);  // 初始化器: Landroidx/navigation/f;-><init>(Z)V
        t0.IntListType = new e0(true);  // 初始化器: Landroidx/navigation/f;-><init>(Z)V
        t0.LongType = new i0(false);  // 初始化器: Landroidx/navigation/t0;-><init>(Z)V
        t0.LongArrayType = new g0(true);  // 初始化器: Landroidx/navigation/f;-><init>(Z)V
        t0.LongListType = new h0(true);  // 初始化器: Landroidx/navigation/f;-><init>(Z)V
        t0.FloatType = new c0(false);  // 初始化器: Landroidx/navigation/t0;-><init>(Z)V
        t0.FloatArrayType = new a0(true);  // 初始化器: Landroidx/navigation/f;-><init>(Z)V
        t0.FloatListType = new b0(true);  // 初始化器: Landroidx/navigation/f;-><init>(Z)V
        t0.BoolType = new Z(false);  // 初始化器: Landroidx/navigation/t0;-><init>(Z)V
        t0.BoolArrayType = new X(true);  // 初始化器: Landroidx/navigation/f;-><init>(Z)V
        t0.BoolListType = new Y(true);  // 初始化器: Landroidx/navigation/f;-><init>(Z)V
        t0.StringType = new m0(true);  // 初始化器: Landroidx/navigation/t0;-><init>(Z)V
        t0.StringArrayType = new k0(true);  // 初始化器: Landroidx/navigation/f;-><init>(Z)V
        t0.StringListType = new l0(true);  // 初始化器: Landroidx/navigation/f;-><init>(Z)V
    }

    public t0(boolean z) {
        super();
        this.a = z;
    }

    public static t0 fromArgType(String s, String s1) {
        return t0.Companion.fromArgType(s, s1);
    }

    public abstract Object get(Bundle arg1, String arg2);

    public String getName() {
        return "nav_type";
    }

    public static final t0 inferFromValue(String s) {
        return t0.Companion.inferFromValue(s);
    }

    public static final t0 inferFromValueType(Object object0) {
        return t0.Companion.inferFromValueType(object0);
    }

    public boolean isNullableAllowed() {
        return this.a;
    }

    public final Object parseAndPut(Bundle bundle0, String s, String s1) {
        A.checkNotNullParameter(bundle0, "bundle");
        A.checkNotNullParameter(s, "key");
        A.checkNotNullParameter(s1, "value");
        Object object0 = this.parseValue(s1);
        this.put(bundle0, s, object0);
        return object0;
    }

    public final Object parseAndPut(Bundle bundle0, String s, String s1, Object object0) {
        A.checkNotNullParameter(bundle0, "bundle");
        A.checkNotNullParameter(s, "key");
        if(!bundle0.containsKey(s)) {
            throw new IllegalArgumentException("There is no previous value in this bundle.");
        }
        if(s1 != null) {
            Object object1 = this.parseValue(s1, object0);
            this.put(bundle0, s, object1);
            return object1;
        }
        return object0;
    }

    public abstract Object parseValue(String arg1);

    public Object parseValue(String s, Object object0) {
        A.checkNotNullParameter(s, "value");
        return this.parseValue(s);
    }

    public abstract void put(Bundle arg1, String arg2, Object arg3);

    public String serializeAsValue(Object object0) {
        return String.valueOf(object0);
    }

    @Override
    public String toString() {
        return this.getName();
    }

    public boolean valueEquals(Object object0, Object object1) {
        return A.areEqual(object0, object1);
    }
}

