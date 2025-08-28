package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.internal.A;

public final class k {
    public static final i ANONYMOUS;
    public static final i ARRAY;
    public static final i DEFAULT_NAME_FOR_COMPANION_OBJECT;
    public static final i DESTRUCT;
    public static final i ENUM_GET_ENTRIES;
    public static final i IMPLICIT_SET_PARAMETER;
    public static final i INIT;
    public static final k INSTANCE;
    public static final i ITERATOR;
    public static final i LOCAL;
    public static final i NO_NAME_PROVIDED;
    public static final i RECEIVER;
    public static final i ROOT_PACKAGE;
    public static final i SAFE_IDENTIFIER_FOR_NO_NAME;
    public static final i THIS;
    public static final i UNARY;
    public static final i UNARY_RESULT;
    public static final i UNDERSCORE_FOR_UNUSED_VAR;

    static {
        k.INSTANCE = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
        i i0 = i.special("<no name provided>");
        A.checkNotNullExpressionValue(i0, "special(\"<no name provided>\")");
        k.NO_NAME_PROVIDED = i0;
        i i1 = i.special("<root package>");
        A.checkNotNullExpressionValue(i1, "special(\"<root package>\")");
        k.ROOT_PACKAGE = i1;
        i i2 = i.identifier("Companion");
        A.checkNotNullExpressionValue(i2, "identifier(\"Companion\")");
        k.DEFAULT_NAME_FOR_COMPANION_OBJECT = i2;
        i i3 = i.identifier("no_name_in_PSI_3d19d79d_1ba9_4cd0_b7f5_b46aa3cd5d40");
        A.checkNotNullExpressionValue(i3, "identifier(\"no_name_in_P…_4cd0_b7f5_b46aa3cd5d40\")");
        k.SAFE_IDENTIFIER_FOR_NO_NAME = i3;
        i i4 = i.special("<anonymous>");
        A.checkNotNullExpressionValue(i4, "special(ANONYMOUS_STRING)");
        k.ANONYMOUS = i4;
        i i5 = i.special("<unary>");
        A.checkNotNullExpressionValue(i5, "special(\"<unary>\")");
        k.UNARY = i5;
        i i6 = i.special("<unary-result>");
        A.checkNotNullExpressionValue(i6, "special(\"<unary-result>\")");
        k.UNARY_RESULT = i6;
        i i7 = i.special("<this>");
        A.checkNotNullExpressionValue(i7, "special(\"<this>\")");
        k.THIS = i7;
        i i8 = i.special("<init>");
        A.checkNotNullExpressionValue(i8, "special(\"<init>\")");
        k.INIT = i8;
        i i9 = i.special("<iterator>");
        A.checkNotNullExpressionValue(i9, "special(\"<iterator>\")");
        k.ITERATOR = i9;
        i i10 = i.special("<destruct>");
        A.checkNotNullExpressionValue(i10, "special(\"<destruct>\")");
        k.DESTRUCT = i10;
        i i11 = i.special("<local>");
        A.checkNotNullExpressionValue(i11, "special(\"<local>\")");
        k.LOCAL = i11;
        i i12 = i.special("<unused var>");
        A.checkNotNullExpressionValue(i12, "special(\"<unused var>\")");
        k.UNDERSCORE_FOR_UNUSED_VAR = i12;
        i i13 = i.special("<set-?>");
        A.checkNotNullExpressionValue(i13, "special(\"<set-?>\")");
        k.IMPLICIT_SET_PARAMETER = i13;
        i i14 = i.special("<array>");
        A.checkNotNullExpressionValue(i14, "special(\"<array>\")");
        k.ARRAY = i14;
        i i15 = i.special("<receiver>");
        A.checkNotNullExpressionValue(i15, "special(\"<receiver>\")");
        k.RECEIVER = i15;
        i i16 = i.special("<get-entries>");
        A.checkNotNullExpressionValue(i16, "special(\"<get-entries>\")");
        k.ENUM_GET_ENTRIES = i16;
    }

    public final boolean isSafeIdentifier(i i0) {
        A.checkNotNullParameter(i0, "name");
        String s = i0.asString();
        A.checkNotNullExpressionValue(s, "name.asString()");
        return s.length() > 0 && !i0.isSpecial();
    }

    // 去混淆评级： 低(20)
    public static final i safeIdentifier(i i0) {
        return i0 != null && !i0.isSpecial() ? i0 : k.SAFE_IDENTIFIER_FOR_NO_NAME;
    }
}

