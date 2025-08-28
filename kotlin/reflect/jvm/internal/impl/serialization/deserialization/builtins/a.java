package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.text.N;
import l8.c;

public final class a extends u8.a {
    public static final a INSTANCE;

    static {
        k k0 = k.newInstance();
        c.registerAllExtensions(k0);
        A.checkNotNullExpressionValue(k0, "newInstance().apply(Buil…f::registerAllExtensions)");
        A.checkNotNullExpressionValue(c.packageFqName, "packageFqName");
        A.checkNotNullExpressionValue(c.constructorAnnotation, "constructorAnnotation");
        A.checkNotNullExpressionValue(c.classAnnotation, "classAnnotation");
        A.checkNotNullExpressionValue(c.functionAnnotation, "functionAnnotation");
        A.checkNotNullExpressionValue(c.propertyAnnotation, "propertyAnnotation");
        A.checkNotNullExpressionValue(c.propertyGetterAnnotation, "propertyGetterAnnotation");
        A.checkNotNullExpressionValue(c.propertySetterAnnotation, "propertySetterAnnotation");
        A.checkNotNullExpressionValue(c.enumEntryAnnotation, "enumEntryAnnotation");
        A.checkNotNullExpressionValue(c.compileTimeValue, "compileTimeValue");
        A.checkNotNullExpressionValue(c.parameterAnnotation, "parameterAnnotation");
        A.checkNotNullExpressionValue(c.typeAnnotation, "typeAnnotation");
        A.checkNotNullExpressionValue(c.typeParameterAnnotation, "typeParameterAnnotation");
        a.INSTANCE = new a(k0, c.packageFqName, c.constructorAnnotation, c.classAnnotation, c.functionAnnotation, null, c.propertyAnnotation, c.propertyGetterAnnotation, c.propertySetterAnnotation, null, null, null, c.enumEntryAnnotation, c.compileTimeValue, c.parameterAnnotation, c.typeAnnotation, c.typeParameterAnnotation);  // 初始化器: Lu8/a;-><init>(Lkotlin/reflect/jvm/internal/impl/protobuf/k;Lkotlin/reflect/jvm/internal/impl/protobuf/u;Lkotlin/reflect/jvm/internal/impl/protobuf/u;Lkotlin/reflect/jvm/internal/impl/protobuf/u;Lkotlin/reflect/jvm/internal/impl/protobuf/u;Lkotlin/reflect/jvm/internal/impl/protobuf/u;Lkotlin/reflect/jvm/internal/impl/protobuf/u;Lkotlin/reflect/jvm/internal/impl/protobuf/u;Lkotlin/reflect/jvm/internal/impl/protobuf/u;Lkotlin/reflect/jvm/internal/impl/protobuf/u;Lkotlin/reflect/jvm/internal/impl/protobuf/u;Lkotlin/reflect/jvm/internal/impl/protobuf/u;Lkotlin/reflect/jvm/internal/impl/protobuf/u;Lkotlin/reflect/jvm/internal/impl/protobuf/u;Lkotlin/reflect/jvm/internal/impl/protobuf/u;Lkotlin/reflect/jvm/internal/impl/protobuf/u;Lkotlin/reflect/jvm/internal/impl/protobuf/u;)V
    }

    public final String getBuiltInsFileName(d d0) {
        A.checkNotNullParameter(d0, "fqName");
        StringBuilder stringBuilder0 = new StringBuilder();
        if(d0.isRoot()) {
            return j0.r(stringBuilder0, "default-package", ".kotlin_builtins");
        }
        String s = d0.shortName().asString();
        A.checkNotNullExpressionValue(s, "fqName.shortName().asString()");
        return j0.r(stringBuilder0, s, ".kotlin_builtins");
    }

    public final String getBuiltInsFilePath(d d0) {
        A.checkNotNullParameter(d0, "fqName");
        String s = d0.asString();
        A.checkNotNullExpressionValue(s, "fqName.asString()");
        return N.replace$default(s, '.', '/', false, 4, null) + '/' + this.getBuiltInsFileName(d0);
    }
}

