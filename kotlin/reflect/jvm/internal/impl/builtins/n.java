package kotlin.reflect.jvm.internal.impl.builtins;

import c8.a;
import c8.e;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.Z;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.i0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.LazyPackageViewDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.Q;
import kotlin.reflect.jvm.internal.impl.descriptors.j0;
import kotlin.reflect.jvm.internal.impl.descriptors.s;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.BuiltInsLoaderImpl;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.storage.t;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.w;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.G0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.R0;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.n0;
import kotlin.reflect.jvm.internal.impl.types.x0;

public abstract class n {
    public static final i BUILTINS_MODULE_NAME;
    public ModuleDescriptorImpl a;
    public final y b;
    public final w c;
    public final E d;

    static {
        n.BUILTINS_MODULE_NAME = i.special("<built-ins module>");
    }

    public n(E e0) {
        if(e0 != null) {
            super();
            this.d = e0;
            ((v)e0).createLazyValue(new kotlin.reflect.jvm.internal.impl.builtins.i(this));
            this.b = ((v)e0).createLazyValue(new j(this));
            this.c = ((v)e0).createMemoizedFunction(new k(this));
            return;
        }
        n.a(0);
        throw null;
    }

    public static void a(int v) {
        IllegalArgumentException illegalArgumentException0;
        int v1;
        String s;
        switch(v) {
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 11: 
            case 13: 
            case 15: 
            case 18: 
            case 19: 
            case 20: 
            case 21: 
            case 22: 
            case 23: 
            case 24: 
            case 25: 
            case 26: 
            case 27: 
            case 28: 
            case 29: 
            case 30: 
            case 0x1F: 
            case 0x20: 
            case 33: 
            case 34: 
            case 35: 
            case 36: 
            case 37: 
            case 38: 
            case 39: 
            case 40: 
            case 41: 
            case 42: 
            case 43: 
            case 44: 
            case 45: 
            case 0x2F: 
            case 0x30: 
            case 49: 
            case 50: 
            case 51: 
            case 52: 
            case 54: 
            case 55: 
            case 56: 
            case 57: 
            case 58: 
            case 59: 
            case 60: 
            case 61: 
            case 62: 
            case 0x3F: 
            case 0x40: 
            case 65: 
            case 66: 
            case 68: 
            case 69: 
            case 70: 
            case 74: 
            case 81: 
            case 84: 
            case 86: 
            case 87: {
                s = "@NotNull method %s.%s must not return null";
                break;
            }
            default: {
                s = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
            }
        }
        switch(v) {
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 11: 
            case 13: 
            case 15: 
            case 18: 
            case 19: 
            case 20: 
            case 21: 
            case 22: 
            case 23: 
            case 24: 
            case 25: 
            case 26: 
            case 27: 
            case 28: 
            case 29: 
            case 30: 
            case 0x1F: 
            case 0x20: 
            case 33: 
            case 34: 
            case 35: 
            case 36: 
            case 37: 
            case 38: 
            case 39: 
            case 40: 
            case 41: 
            case 42: 
            case 43: 
            case 44: 
            case 45: 
            case 0x2F: 
            case 0x30: 
            case 49: 
            case 50: 
            case 51: 
            case 52: 
            case 54: 
            case 55: 
            case 56: 
            case 57: 
            case 58: 
            case 59: 
            case 60: 
            case 61: 
            case 62: 
            case 0x3F: 
            case 0x40: 
            case 65: 
            case 66: 
            case 68: 
            case 69: 
            case 70: 
            case 74: 
            case 81: 
            case 84: 
            case 86: 
            case 87: {
                v1 = 2;
                break;
            }
            default: {
                v1 = 3;
            }
        }
        Object[] arr_object = new Object[v1];
        switch(v) {
            case 2: {
                arr_object[0] = "computation";
                break;
            }
            case 14: {
                arr_object[0] = "simpleName";
                break;
            }
            case 46: {
                arr_object[0] = "classSimpleName";
                break;
            }
            case 67: {
                arr_object[0] = "arrayType";
                break;
            }
            case 71: {
                arr_object[0] = "notNullArrayType";
                break;
            }
            case 1: 
            case 72: {
                arr_object[0] = "module";
                break;
            }
            case 73: {
                arr_object[0] = "primitiveType";
                break;
            }
            case 75: {
                arr_object[0] = "kotlinType";
                break;
            }
            case 80: {
                arr_object[0] = "annotations";
                break;
            }
            case 78: 
            case 82: {
                arr_object[0] = "projectionType";
                break;
            }
            case 0x4F: 
            case 83: 
            case 85: {
                arr_object[0] = "argument";
                break;
            }
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 11: 
            case 13: 
            case 15: 
            case 18: 
            case 19: 
            case 20: 
            case 21: 
            case 22: 
            case 23: 
            case 24: 
            case 25: 
            case 26: 
            case 27: 
            case 28: 
            case 29: 
            case 30: 
            case 0x1F: 
            case 0x20: 
            case 33: 
            case 34: 
            case 35: 
            case 36: 
            case 37: 
            case 38: 
            case 39: 
            case 40: 
            case 41: 
            case 42: 
            case 43: 
            case 44: 
            case 45: 
            case 0x2F: 
            case 0x30: 
            case 49: 
            case 50: 
            case 51: 
            case 52: 
            case 54: 
            case 55: 
            case 56: 
            case 57: 
            case 58: 
            case 59: 
            case 60: 
            case 61: 
            case 62: 
            case 0x3F: 
            case 0x40: 
            case 65: 
            case 66: 
            case 68: 
            case 69: 
            case 70: 
            case 74: 
            case 81: 
            case 84: 
            case 86: 
            case 87: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            }
            case 101: {
                arr_object[0] = "typeConstructor";
                break;
            }
            case 0x70: {
                arr_object[0] = "classDescriptor";
                break;
            }
            case 12: 
            case 98: 
            case 100: 
            case 102: 
            case 104: 
            case 106: 
            case 0x87: {
                arr_object[0] = "fqName";
                break;
            }
            case 9: 
            case 10: 
            case 76: 
            case 77: 
            case 89: 
            case 0x60: 
            case 103: 
            case 107: 
            case 108: 
            case 0x8F: 
            case 0x92: 
            case 0x93: 
            case 0x95: 
            case 0x9D: 
            case 0x9E: 
            case 0x9F: 
            case 0xA0: {
                arr_object[0] = "descriptor";
                break;
            }
            case 0xA1: {
                arr_object[0] = "declarationDescriptor";
                break;
            }
            case 16: 
            case 17: 
            case 53: 
            case 88: 
            case 90: 
            case 91: 
            case 92: 
            case 93: 
            case 94: 
            case 0x5F: 
            case 97: 
            case 99: 
            case 105: 
            case 109: 
            case 110: 
            case 0x6F: 
            case 0x71: 
            case 0x72: 
            case 0x73: 
            case 0x74: 
            case 0x75: 
            case 0x76: 
            case 0x77: 
            case 120: 
            case 0x79: 
            case 0x7A: 
            case 0x7B: 
            case 0x7C: 
            case 0x7D: 
            case 0x7E: 
            case 0x7F: 
            case 0x80: 
            case 0x81: 
            case 130: 
            case 0x83: 
            case 0x84: 
            case 0x85: 
            case 0x86: 
            case 0x88: 
            case 0x89: 
            case 0x8A: 
            case 0x8B: 
            case 140: 
            case 0x8D: 
            case 0x8E: 
            case 0x90: 
            case 0x91: 
            case 0x94: 
            case 150: 
            case 0x97: 
            case 0x98: 
            case 0x99: 
            case 0x9A: 
            case 0x9B: 
            case 0x9C: 
            case 0xA2: {
                arr_object[0] = "type";
                break;
            }
            default: {
                arr_object[0] = "storageManager";
            }
        }
        switch(v) {
            case 3: {
                arr_object[1] = "getAdditionalClassPartsProvider";
                break;
            }
            case 4: {
                arr_object[1] = "getPlatformDependentDeclarationFilter";
                break;
            }
            case 5: {
                arr_object[1] = "getClassDescriptorFactories";
                break;
            }
            case 6: {
                arr_object[1] = "getStorageManager";
                break;
            }
            case 7: {
                arr_object[1] = "getBuiltInsModule";
                break;
            }
            case 8: {
                arr_object[1] = "getBuiltInPackagesImportedByDefault";
                break;
            }
            case 11: {
                arr_object[1] = "getBuiltInsPackageScope";
                break;
            }
            case 13: {
                arr_object[1] = "getBuiltInClassByFqName";
                break;
            }
            case 15: {
                arr_object[1] = "getBuiltInClassByName";
                break;
            }
            case 18: {
                arr_object[1] = "getSuspendFunction";
                break;
            }
            case 19: {
                arr_object[1] = "getKFunction";
                break;
            }
            case 20: {
                arr_object[1] = "getKSuspendFunction";
                break;
            }
            case 21: {
                arr_object[1] = "getKClass";
                break;
            }
            case 22: {
                arr_object[1] = "getKCallable";
                break;
            }
            case 23: {
                arr_object[1] = "getKProperty";
                break;
            }
            case 24: {
                arr_object[1] = "getKProperty0";
                break;
            }
            case 25: {
                arr_object[1] = "getKProperty1";
                break;
            }
            case 26: {
                arr_object[1] = "getKProperty2";
                break;
            }
            case 27: {
                arr_object[1] = "getKMutableProperty0";
                break;
            }
            case 28: {
                arr_object[1] = "getKMutableProperty1";
                break;
            }
            case 29: {
                arr_object[1] = "getKMutableProperty2";
                break;
            }
            case 30: {
                arr_object[1] = "getIterator";
                break;
            }
            case 0x1F: {
                arr_object[1] = "getIterable";
                break;
            }
            case 0x20: {
                arr_object[1] = "getMutableIterable";
                break;
            }
            case 33: {
                arr_object[1] = "getMutableIterator";
                break;
            }
            case 34: {
                arr_object[1] = "getCollection";
                break;
            }
            case 35: {
                arr_object[1] = "getMutableCollection";
                break;
            }
            case 36: {
                arr_object[1] = "getList";
                break;
            }
            case 37: {
                arr_object[1] = "getMutableList";
                break;
            }
            case 38: {
                arr_object[1] = "getSet";
                break;
            }
            case 39: {
                arr_object[1] = "getMutableSet";
                break;
            }
            case 40: {
                arr_object[1] = "getMap";
                break;
            }
            case 41: {
                arr_object[1] = "getMutableMap";
                break;
            }
            case 42: {
                arr_object[1] = "getMapEntry";
                break;
            }
            case 43: {
                arr_object[1] = "getMutableMapEntry";
                break;
            }
            case 44: {
                arr_object[1] = "getListIterator";
                break;
            }
            case 45: {
                arr_object[1] = "getMutableListIterator";
                break;
            }
            case 0x2F: {
                arr_object[1] = "getBuiltInTypeByClassName";
                break;
            }
            case 0x30: {
                arr_object[1] = "getNothingType";
                break;
            }
            case 49: {
                arr_object[1] = "getNullableNothingType";
                break;
            }
            case 50: {
                arr_object[1] = "getAnyType";
                break;
            }
            case 51: {
                arr_object[1] = "getNullableAnyType";
                break;
            }
            case 52: {
                arr_object[1] = "getDefaultBound";
                break;
            }
            case 54: {
                arr_object[1] = "getPrimitiveKotlinType";
                break;
            }
            case 55: {
                arr_object[1] = "getNumberType";
                break;
            }
            case 56: {
                arr_object[1] = "getByteType";
                break;
            }
            case 57: {
                arr_object[1] = "getShortType";
                break;
            }
            case 58: {
                arr_object[1] = "getIntType";
                break;
            }
            case 59: {
                arr_object[1] = "getLongType";
                break;
            }
            case 60: {
                arr_object[1] = "getFloatType";
                break;
            }
            case 61: {
                arr_object[1] = "getDoubleType";
                break;
            }
            case 62: {
                arr_object[1] = "getCharType";
                break;
            }
            case 0x3F: {
                arr_object[1] = "getBooleanType";
                break;
            }
            case 0x40: {
                arr_object[1] = "getUnitType";
                break;
            }
            case 65: {
                arr_object[1] = "getStringType";
                break;
            }
            case 66: {
                arr_object[1] = "getIterableType";
                break;
            }
            case 68: 
            case 69: 
            case 70: {
                arr_object[1] = "getArrayElementType";
                break;
            }
            case 74: {
                arr_object[1] = "getPrimitiveArrayKotlinType";
                break;
            }
            case 81: 
            case 84: {
                arr_object[1] = "getArrayType";
                break;
            }
            case 86: {
                arr_object[1] = "getEnumType";
                break;
            }
            case 87: {
                arr_object[1] = "getAnnotationType";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
            }
        }
        switch(v) {
            case 1: {
                arr_object[2] = "setBuiltInsModule";
                break;
            }
            case 2: {
                arr_object[2] = "setPostponedBuiltinsModuleComputation";
                break;
            }
            case 9: {
                arr_object[2] = "isBuiltIn";
                break;
            }
            case 10: {
                arr_object[2] = "isUnderKotlinPackage";
                break;
            }
            case 12: {
                arr_object[2] = "getBuiltInClassByFqName";
                break;
            }
            case 14: {
                arr_object[2] = "getBuiltInClassByName";
                break;
            }
            case 16: {
                arr_object[2] = "getPrimitiveClassDescriptor";
                break;
            }
            case 17: {
                arr_object[2] = "getPrimitiveArrayClassDescriptor";
                break;
            }
            case 46: {
                arr_object[2] = "getBuiltInTypeByClassName";
                break;
            }
            case 53: {
                arr_object[2] = "getPrimitiveKotlinType";
                break;
            }
            case 67: {
                arr_object[2] = "getArrayElementType";
                break;
            }
            case 71: 
            case 72: {
                arr_object[2] = "getElementTypeForUnsignedArray";
                break;
            }
            case 73: {
                arr_object[2] = "getPrimitiveArrayKotlinType";
                break;
            }
            case 75: {
                arr_object[2] = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType";
                break;
            }
            case 77: {
                arr_object[2] = "getPrimitiveArrayType";
                break;
            }
            case 78: 
            case 0x4F: 
            case 80: 
            case 82: 
            case 83: {
                arr_object[2] = "getArrayType";
                break;
            }
            case 85: {
                arr_object[2] = "getEnumType";
                break;
            }
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 11: 
            case 13: 
            case 15: 
            case 18: 
            case 19: 
            case 20: 
            case 21: 
            case 22: 
            case 23: 
            case 24: 
            case 25: 
            case 26: 
            case 27: 
            case 28: 
            case 29: 
            case 30: 
            case 0x1F: 
            case 0x20: 
            case 33: 
            case 34: 
            case 35: 
            case 36: 
            case 37: 
            case 38: 
            case 39: 
            case 40: 
            case 41: 
            case 42: 
            case 43: 
            case 44: 
            case 45: 
            case 0x2F: 
            case 0x30: 
            case 49: 
            case 50: 
            case 51: 
            case 52: 
            case 54: 
            case 55: 
            case 56: 
            case 57: 
            case 58: 
            case 59: 
            case 60: 
            case 61: 
            case 62: 
            case 0x3F: 
            case 0x40: 
            case 65: 
            case 66: 
            case 68: 
            case 69: 
            case 70: 
            case 74: 
            case 81: 
            case 84: 
            case 86: 
            case 87: {
                break;
            }
            case 88: {
                arr_object[2] = "isArray";
                break;
            }
            case 89: 
            case 90: {
                arr_object[2] = "isArrayOrPrimitiveArray";
                break;
            }
            case 91: {
                arr_object[2] = "isPrimitiveArray";
                break;
            }
            case 92: {
                arr_object[2] = "getPrimitiveArrayElementType";
                break;
            }
            case 76: 
            case 93: {
                arr_object[2] = "getPrimitiveType";
                break;
            }
            case 94: {
                arr_object[2] = "isPrimitiveType";
                break;
            }
            case 0x5F: {
                arr_object[2] = "isPrimitiveTypeOrNullablePrimitiveType";
                break;
            }
            case 0x60: {
                arr_object[2] = "isPrimitiveClass";
                break;
            }
            case 97: 
            case 98: 
            case 99: 
            case 100: {
                arr_object[2] = "isConstructedFromGivenClass";
                break;
            }
            case 101: 
            case 102: {
                arr_object[2] = "isTypeConstructorForGivenClass";
                break;
            }
            case 103: 
            case 104: {
                arr_object[2] = "classFqNameEquals";
                break;
            }
            case 105: 
            case 106: {
                arr_object[2] = "isNotNullConstructedFromGivenClass";
                break;
            }
            case 107: {
                arr_object[2] = "isSpecialClassWithNoSupertypes";
                break;
            }
            case 108: 
            case 109: {
                arr_object[2] = "isAny";
                break;
            }
            case 0x6F: {
                arr_object[2] = "isBooleanOrNullableBoolean";
                break;
            }
            case 110: 
            case 0x70: {
                arr_object[2] = "isBoolean";
                break;
            }
            case 0x71: {
                arr_object[2] = "isNumber";
                break;
            }
            case 0x72: {
                arr_object[2] = "isChar";
                break;
            }
            case 0x73: {
                arr_object[2] = "isCharOrNullableChar";
                break;
            }
            case 0x74: {
                arr_object[2] = "isInt";
                break;
            }
            case 0x75: {
                arr_object[2] = "isByte";
                break;
            }
            case 0x76: {
                arr_object[2] = "isLong";
                break;
            }
            case 0x77: {
                arr_object[2] = "isLongOrNullableLong";
                break;
            }
            case 120: {
                arr_object[2] = "isShort";
                break;
            }
            case 0x79: {
                arr_object[2] = "isFloat";
                break;
            }
            case 0x7A: {
                arr_object[2] = "isFloatOrNullableFloat";
                break;
            }
            case 0x7B: {
                arr_object[2] = "isDouble";
                break;
            }
            case 0x7C: {
                arr_object[2] = "isUByte";
                break;
            }
            case 0x7D: {
                arr_object[2] = "isUShort";
                break;
            }
            case 0x7E: {
                arr_object[2] = "isUInt";
                break;
            }
            case 0x7F: {
                arr_object[2] = "isULong";
                break;
            }
            case 0x80: {
                arr_object[2] = "isUByteArray";
                break;
            }
            case 0x81: {
                arr_object[2] = "isUShortArray";
                break;
            }
            case 130: {
                arr_object[2] = "isUIntArray";
                break;
            }
            case 0x83: {
                arr_object[2] = "isULongArray";
                break;
            }
            case 0x84: {
                arr_object[2] = "isUnsignedArrayType";
                break;
            }
            case 0x85: {
                arr_object[2] = "isDoubleOrNullableDouble";
                break;
            }
            case 0x86: 
            case 0x87: {
                arr_object[2] = "isConstructedFromGivenClassAndNotNullable";
                break;
            }
            case 0x88: {
                arr_object[2] = "isNothing";
                break;
            }
            case 0x89: {
                arr_object[2] = "isNullableNothing";
                break;
            }
            case 0x8A: {
                arr_object[2] = "isNothingOrNullableNothing";
                break;
            }
            case 0x8B: {
                arr_object[2] = "isAnyOrNullableAny";
                break;
            }
            case 140: {
                arr_object[2] = "isNullableAny";
                break;
            }
            case 0x8D: {
                arr_object[2] = "isDefaultBound";
                break;
            }
            case 0x8E: {
                arr_object[2] = "isUnit";
                break;
            }
            case 0x8F: {
                arr_object[2] = "mayReturnNonUnitValue";
                break;
            }
            case 0x90: {
                arr_object[2] = "isUnitOrNullableUnit";
                break;
            }
            case 0x91: {
                arr_object[2] = "isBooleanOrSubtype";
                break;
            }
            case 0x92: {
                arr_object[2] = "isMemberOfAny";
                break;
            }
            case 0x93: 
            case 0x94: {
                arr_object[2] = "isEnum";
                break;
            }
            case 0x95: 
            case 150: {
                arr_object[2] = "isComparable";
                break;
            }
            case 0x97: {
                arr_object[2] = "isCollectionOrNullableCollection";
                break;
            }
            case 0x98: {
                arr_object[2] = "isListOrNullableList";
                break;
            }
            case 0x99: {
                arr_object[2] = "isSetOrNullableSet";
                break;
            }
            case 0x9A: {
                arr_object[2] = "isMapOrNullableMap";
                break;
            }
            case 0x9B: {
                arr_object[2] = "isIterableOrNullableIterable";
                break;
            }
            case 0x9C: {
                arr_object[2] = "isThrowableOrNullableThrowable";
                break;
            }
            case 0x9D: {
                arr_object[2] = "isThrowable";
                break;
            }
            case 0x9E: {
                arr_object[2] = "isKClass";
                break;
            }
            case 0x9F: {
                arr_object[2] = "isNonPrimitiveArray";
                break;
            }
            case 0xA0: {
                arr_object[2] = "isCloneable";
                break;
            }
            case 0xA1: {
                arr_object[2] = "isDeprecated";
                break;
            }
            case 0xA2: {
                arr_object[2] = "isNotNullOrNullableFunctionSupertype";
                break;
            }
            default: {
                arr_object[2] = "<init>";
            }
        }
        String s1 = String.format(s, arr_object);
        switch(v) {
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 11: 
            case 13: 
            case 15: 
            case 18: 
            case 19: 
            case 20: 
            case 21: 
            case 22: 
            case 23: 
            case 24: 
            case 25: 
            case 26: 
            case 27: 
            case 28: 
            case 29: 
            case 30: 
            case 0x1F: 
            case 0x20: 
            case 33: 
            case 34: 
            case 35: 
            case 36: 
            case 37: 
            case 38: 
            case 39: 
            case 40: 
            case 41: 
            case 42: 
            case 43: 
            case 44: 
            case 45: 
            case 0x2F: 
            case 0x30: 
            case 49: 
            case 50: 
            case 51: 
            case 52: 
            case 54: 
            case 55: 
            case 56: 
            case 57: 
            case 58: 
            case 59: 
            case 60: 
            case 61: 
            case 62: 
            case 0x3F: 
            case 0x40: 
            case 65: 
            case 66: 
            case 68: 
            case 69: 
            case 70: 
            case 74: 
            case 81: 
            case 84: 
            case 86: 
            case 87: {
                illegalArgumentException0 = new IllegalStateException(s1);
                break;
            }
            default: {
                illegalArgumentException0 = new IllegalArgumentException(s1);
            }
        }
        throw illegalArgumentException0;
    }

    public static boolean b(f f0, kotlin.reflect.jvm.internal.impl.name.f f1) {
        if(f0 != null) {
            if(f1 != null) {
                return f0.getName().equals(f1.shortName()) && f1.equals(kotlin.reflect.jvm.internal.impl.resolve.f.getFqName(f0));
            }
            n.a(104);
            throw null;
        }
        n.a(103);
        throw null;
    }

    public final void c(boolean z) {
        ModuleDescriptorImpl moduleDescriptorImpl0 = new ModuleDescriptorImpl(n.BUILTINS_MODULE_NAME, this.d, this, null);
        this.a = moduleDescriptorImpl0;
        b b0 = b.Companion.getInstance();
        ModuleDescriptorImpl moduleDescriptorImpl1 = this.a;
        Iterable iterable0 = this.getClassDescriptorFactories();
        c8.f f0 = this.getPlatformDependentDeclarationFilter();
        c8.b b1 = this.d();
        moduleDescriptorImpl0.initialize(((BuiltInsLoaderImpl)b0).createPackageFragmentProvider(this.d, moduleDescriptorImpl1, iterable0, f0, b1, z));
        this.a.setDependencies(new ModuleDescriptorImpl[]{this.a});
    }

    public c8.b d() {
        c8.b b0 = a.INSTANCE;
        if(b0 != null) {
            return b0;
        }
        n.a(3);
        throw null;
    }

    public final f e(String s) {
        if(s != null) {
            i i0 = i.identifier(s);
            f f0 = (f)((t)this.c).invoke(i0);
            if(f0 != null) {
                return f0;
            }
            n.a(15);
            throw null;
        }
        n.a(14);
        throw null;
    }

    public static boolean f(L l0, kotlin.reflect.jvm.internal.impl.name.f f0) {
        if(l0 != null) {
            if(f0 != null) {
                return n.isTypeConstructorForGivenClass(l0.getConstructor(), f0);
            }
            n.a(98);
            throw null;
        }
        n.a(97);
        throw null;
    }

    public static boolean g(L l0, kotlin.reflect.jvm.internal.impl.name.f f0) {
        if(l0 != null) {
            if(f0 != null) {
                return n.f(l0, f0) && !l0.isMarkedNullable();
            }
            n.a(0x87);
            throw null;
        }
        n.a(0x86);
        throw null;
    }

    public f getAny() {
        return this.e("Any");
    }

    public T getAnyType() {
        T t0 = this.getAny().getDefaultType();
        if(t0 != null) {
            return t0;
        }
        n.a(50);
        throw null;
    }

    public f getArray() {
        return this.e("Array");
    }

    public L getArrayElementType(L l0) {
        L l1 = null;
        if(l0 != null) {
            if(n.isArray(l0)) {
                if(l0.getArguments().size() != 1) {
                    throw new IllegalStateException();
                }
                L l2 = ((E0)l0.getArguments().get(0)).getType();
                if(l2 != null) {
                    return l2;
                }
                n.a(68);
                throw null;
            }
            L l3 = R0.makeNotNullable(l0);
            L l4 = (L)((m)this.b.invoke()).kotlinArrayTypeToPrimitiveKotlinType.get(l3);
            if(l4 != null) {
                return l4;
            }
            U u0 = kotlin.reflect.jvm.internal.impl.resolve.f.getContainingModuleOrNull(l3);
            if(u0 != null) {
                if(l3 == null) {
                    n.a(71);
                    throw null;
                }
                h h0 = l3.getConstructor().getDeclarationDescriptor();
                if(h0 != null) {
                    u u1 = u.INSTANCE;
                    if(u1.isShortNameOfUnsignedArray(h0.getName())) {
                        c c0 = DescriptorUtilsKt.getClassId(h0);
                        if(c0 != null) {
                            c c1 = u1.getUnsignedClassIdByArrayClassId(c0);
                            if(c1 != null) {
                                f f0 = FindClassInModuleKt.findClassAcrossModuleDependencies(u0, c1);
                                if(f0 != null) {
                                    l1 = f0.getDefaultType();
                                }
                            }
                        }
                    }
                }
                if(l1 != null) {
                    return l1;
                }
            }
            throw new IllegalStateException("not array: " + l0);
        }
        n.a(67);
        throw null;
    }

    public T getArrayType(Variance variance0, L l0) {
        if(variance0 != null) {
            if(l0 != null) {
                T t0 = this.getArrayType(variance0, l0, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.getEMPTY());
                if(t0 != null) {
                    return t0;
                }
                n.a(84);
                throw null;
            }
            n.a(83);
            throw null;
        }
        n.a(82);
        throw null;
    }

    public T getArrayType(Variance variance0, L l0, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i i0) {
        if(variance0 != null) {
            if(l0 != null) {
                if(i0 != null) {
                    List list0 = Collections.singletonList(new G0(variance0, l0));
                    T t0 = KotlinTypeFactory.simpleNotNullType(n0.toDefaultAttributes(i0), this.getArray(), list0);
                    if(t0 != null) {
                        return t0;
                    }
                    n.a(81);
                    throw null;
                }
                n.a(80);
                throw null;
            }
            n.a(0x4F);
            throw null;
        }
        n.a(78);
        throw null;
    }

    public T getBooleanType() {
        T t0 = this.getPrimitiveKotlinType(PrimitiveType.BOOLEAN);
        if(t0 != null) {
            return t0;
        }
        n.a(0x3F);
        throw null;
    }

    public f getBuiltInClassByFqName(d d0) {
        if(d0 != null) {
            f f0 = s.resolveClassByFqName(this.getBuiltInsModule(), d0, NoLookupLocation.FROM_BUILTINS);
            if(f0 != null) {
                return f0;
            }
            n.a(13);
            throw null;
        }
        n.a(12);
        throw null;
    }

    public ModuleDescriptorImpl getBuiltInsModule() {
        this.a.getClass();
        ModuleDescriptorImpl moduleDescriptorImpl0 = this.a;
        if(moduleDescriptorImpl0 != null) {
            return moduleDescriptorImpl0;
        }
        n.a(7);
        throw null;
    }

    public o getBuiltInsPackageScope() {
        o o0 = ((LazyPackageViewDescriptorImpl)this.getBuiltInsModule().getPackage(kotlin.reflect.jvm.internal.impl.builtins.s.BUILT_INS_PACKAGE_FQ_NAME)).getMemberScope();
        if(o0 != null) {
            return o0;
        }
        n.a(11);
        throw null;
    }

    public T getByteType() {
        T t0 = this.getPrimitiveKotlinType(PrimitiveType.BYTE);
        if(t0 != null) {
            return t0;
        }
        n.a(56);
        throw null;
    }

    public T getCharType() {
        T t0 = this.getPrimitiveKotlinType(PrimitiveType.CHAR);
        if(t0 != null) {
            return t0;
        }
        n.a(62);
        throw null;
    }

    public Iterable getClassDescriptorFactories() {
        ModuleDescriptorImpl moduleDescriptorImpl0 = this.getBuiltInsModule();
        Iterable iterable0 = Collections.singletonList(new b8.a(this.d, moduleDescriptorImpl0));
        if(iterable0 != null) {
            return iterable0;
        }
        n.a(5);
        throw null;
    }

    public f getCollection() {
        f f0 = this.getBuiltInClassByFqName(r.collection);
        if(f0 != null) {
            return f0;
        }
        n.a(34);
        throw null;
    }

    public f getComparable() {
        return this.e("Comparable");
    }

    public T getDefaultBound() {
        T t0 = this.getNullableAnyType();
        if(t0 != null) {
            return t0;
        }
        n.a(52);
        throw null;
    }

    public T getDoubleType() {
        T t0 = this.getPrimitiveKotlinType(PrimitiveType.DOUBLE);
        if(t0 != null) {
            return t0;
        }
        n.a(61);
        throw null;
    }

    public T getFloatType() {
        T t0 = this.getPrimitiveKotlinType(PrimitiveType.FLOAT);
        if(t0 != null) {
            return t0;
        }
        n.a(60);
        throw null;
    }

    public f getFunction(int v) {
        return this.e(kotlin.reflect.jvm.internal.impl.builtins.s.getFunctionName(v));
    }

    public T getIntType() {
        T t0 = this.getPrimitiveKotlinType(PrimitiveType.INT);
        if(t0 != null) {
            return t0;
        }
        n.a(58);
        throw null;
    }

    public f getKClass() {
        f f0 = this.getBuiltInClassByFqName(r.kClass.toSafe());
        if(f0 != null) {
            return f0;
        }
        n.a(21);
        throw null;
    }

    public T getLongType() {
        T t0 = this.getPrimitiveKotlinType(PrimitiveType.LONG);
        if(t0 != null) {
            return t0;
        }
        n.a(59);
        throw null;
    }

    public f getNothing() {
        return this.e("Nothing");
    }

    public T getNothingType() {
        T t0 = this.getNothing().getDefaultType();
        if(t0 != null) {
            return t0;
        }
        n.a(0x30);
        throw null;
    }

    public T getNullableAnyType() {
        T t0 = this.getAnyType().makeNullableAsSpecified(true);
        if(t0 != null) {
            return t0;
        }
        n.a(51);
        throw null;
    }

    public T getNullableNothingType() {
        T t0 = this.getNothingType().makeNullableAsSpecified(true);
        if(t0 != null) {
            return t0;
        }
        n.a(49);
        throw null;
    }

    public f getNumber() {
        return this.e("Number");
    }

    public T getNumberType() {
        T t0 = this.getNumber().getDefaultType();
        if(t0 != null) {
            return t0;
        }
        n.a(55);
        throw null;
    }

    public c8.f getPlatformDependentDeclarationFilter() {
        c8.f f0 = e.INSTANCE;
        if(f0 != null) {
            return f0;
        }
        n.a(4);
        throw null;
    }

    public static PrimitiveType getPrimitiveArrayElementType(L l0) {
        if(l0 != null) {
            h h0 = l0.getConstructor().getDeclarationDescriptor();
            return h0 == null ? null : n.getPrimitiveArrayType(h0);
        }
        n.a(92);
        throw null;
    }

    public T getPrimitiveArrayKotlinType(PrimitiveType primitiveType0) {
        if(primitiveType0 != null) {
            T t0 = (T)((m)this.b.invoke()).primitiveTypeToArrayKotlinType.get(primitiveType0);
            if(t0 != null) {
                return t0;
            }
            n.a(74);
            throw null;
        }
        n.a(73);
        throw null;
    }

    public static PrimitiveType getPrimitiveArrayType(kotlin.reflect.jvm.internal.impl.descriptors.m m0) {
        if(m0 != null) {
            i i0 = m0.getName();
            if(r.primitiveArrayTypeShortNames.contains(i0)) {
                kotlin.reflect.jvm.internal.impl.name.f f0 = kotlin.reflect.jvm.internal.impl.resolve.f.getFqName(m0);
                return (PrimitiveType)r.arrayClassFqNameToPrimitiveType.get(f0);
            }
            return null;
        }
        n.a(77);
        throw null;
    }

    public T getPrimitiveKotlinType(PrimitiveType primitiveType0) {
        if(primitiveType0 != null) {
            T t0 = this.e(primitiveType0.getTypeName().asString()).getDefaultType();
            if(t0 != null) {
                return t0;
            }
            n.a(54);
            throw null;
        }
        n.a(53);
        throw null;
    }

    public static PrimitiveType getPrimitiveType(kotlin.reflect.jvm.internal.impl.descriptors.m m0) {
        if(m0 != null) {
            i i0 = m0.getName();
            if(r.primitiveTypeShortNames.contains(i0)) {
                kotlin.reflect.jvm.internal.impl.name.f f0 = kotlin.reflect.jvm.internal.impl.resolve.f.getFqName(m0);
                return (PrimitiveType)r.fqNameToPrimitiveType.get(f0);
            }
            return null;
        }
        n.a(76);
        throw null;
    }

    public T getShortType() {
        T t0 = this.getPrimitiveKotlinType(PrimitiveType.SHORT);
        if(t0 != null) {
            return t0;
        }
        n.a(57);
        throw null;
    }

    public f getString() {
        return this.e("String");
    }

    public T getStringType() {
        T t0 = this.getString().getDefaultType();
        if(t0 != null) {
            return t0;
        }
        n.a(65);
        throw null;
    }

    public f getSuspendFunction(int v) {
        i i0 = i.identifier(kotlin.reflect.jvm.internal.impl.builtins.s.getSuspendFunctionName(v));
        f f0 = this.getBuiltInClassByFqName(kotlin.reflect.jvm.internal.impl.builtins.s.COROUTINES_PACKAGE_FQ_NAME.child(i0));
        if(f0 != null) {
            return f0;
        }
        n.a(18);
        throw null;
    }

    public f getUnit() {
        return this.e("Unit");
    }

    public T getUnitType() {
        T t0 = this.getUnit().getDefaultType();
        if(t0 != null) {
            return t0;
        }
        n.a(0x40);
        throw null;
    }

    public static boolean h(L l0, kotlin.reflect.jvm.internal.impl.name.f f0) {
        if(l0 != null) {
            if(f0 != null) {
                return !l0.isMarkedNullable() && n.f(l0, f0);
            }
            n.a(106);
            throw null;
        }
        n.a(105);
        throw null;
    }

    public static boolean isAny(f f0) {
        if(f0 != null) {
            return n.b(f0, r.any);
        }
        n.a(108);
        throw null;
    }

    public static boolean isAnyOrNullableAny(L l0) {
        if(l0 != null) {
            return n.f(l0, r.any);
        }
        n.a(0x8B);
        throw null;
    }

    public static boolean isArray(L l0) {
        if(l0 != null) {
            return n.f(l0, r.array);
        }
        n.a(88);
        throw null;
    }

    public static boolean isArrayOrPrimitiveArray(f f0) {
        if(f0 != null) {
            return n.b(f0, r.array) || n.getPrimitiveArrayType(f0) != null;
        }
        n.a(89);
        throw null;
    }

    public static boolean isArrayOrPrimitiveArray(L l0) {
        if(l0 != null) {
            return n.isArray(l0) || n.isPrimitiveArray(l0);
        }
        n.a(90);
        throw null;
    }

    public static boolean isBoolean(L l0) {
        if(l0 != null) {
            return n.g(l0, r._boolean);
        }
        n.a(110);
        throw null;
    }

    public static boolean isBuiltIn(kotlin.reflect.jvm.internal.impl.descriptors.m m0) {
        if(m0 != null) {
            return kotlin.reflect.jvm.internal.impl.resolve.f.getParentOfType(m0, kotlin.reflect.jvm.internal.impl.builtins.c.class, false) != null;
        }
        n.a(9);
        throw null;
    }

    public static boolean isDefaultBound(L l0) {
        if(l0 != null) {
            return n.isNullableAny(l0);
        }
        n.a(0x8D);
        throw null;
    }

    public static boolean isDeprecated(kotlin.reflect.jvm.internal.impl.descriptors.m m0) {
        if(m0 != null) {
            if(m0.getOriginal().getAnnotations().hasAnnotation(r.deprecated)) {
                return true;
            }
            if(m0 instanceof h0) {
                boolean z = ((h0)m0).isVar();
                i0 i00 = ((h0)m0).getGetter();
                j0 j00 = ((h0)m0).getSetter();
                return i00 != null && n.isDeprecated(i00) && (!z || j00 != null && n.isDeprecated(j00));
            }
            return false;
        }
        n.a(0xA1);
        throw null;
    }

    public static boolean isKClass(f f0) {
        if(f0 != null) {
            return n.b(f0, r.kClass);
        }
        n.a(0x9E);
        throw null;
    }

    public static boolean isNothing(L l0) {
        if(l0 != null) {
            return n.isNothingOrNullableNothing(l0) && !R0.isNullableType(l0);
        }
        n.a(0x88);
        throw null;
    }

    public static boolean isNothingOrNullableNothing(L l0) {
        if(l0 != null) {
            return n.f(l0, r.nothing);
        }
        n.a(0x8A);
        throw null;
    }

    public static boolean isNullableAny(L l0) {
        if(l0 != null) {
            return n.isAnyOrNullableAny(l0) && l0.isMarkedNullable();
        }
        n.a(140);
        throw null;
    }

    public static boolean isPrimitiveArray(L l0) {
        if(l0 != null) {
            h h0 = l0.getConstructor().getDeclarationDescriptor();
            return h0 != null && n.getPrimitiveArrayType(h0) != null;
        }
        n.a(91);
        throw null;
    }

    public static boolean isPrimitiveClass(f f0) {
        if(f0 != null) {
            return n.getPrimitiveType(f0) != null;
        }
        n.a(0x60);
        throw null;
    }

    public static boolean isPrimitiveType(L l0) {
        if(l0 != null) {
            return !l0.isMarkedNullable() && n.isPrimitiveTypeOrNullablePrimitiveType(l0);
        }
        n.a(94);
        throw null;
    }

    public static boolean isPrimitiveTypeOrNullablePrimitiveType(L l0) {
        if(l0 != null) {
            h h0 = l0.getConstructor().getDeclarationDescriptor();
            return h0 instanceof f && n.isPrimitiveClass(((f)h0));
        }
        n.a(0x5F);
        throw null;
    }

    public static boolean isSpecialClassWithNoSupertypes(f f0) {
        if(f0 != null) {
            return n.b(f0, r.any) || n.b(f0, r.nothing);
        }
        n.a(107);
        throw null;
    }

    public static boolean isString(L l0) {
        return l0 != null && n.h(l0, r.string);
    }

    public static boolean isTypeConstructorForGivenClass(x0 x00, kotlin.reflect.jvm.internal.impl.name.f f0) {
        if(x00 != null) {
            if(f0 != null) {
                h h0 = x00.getDeclarationDescriptor();
                return h0 instanceof f && n.b(((f)h0), f0);
            }
            n.a(102);
            throw null;
        }
        n.a(101);
        throw null;
    }

    public static boolean isUByteArray(L l0) {
        if(l0 != null) {
            return n.g(l0, r.uByteArrayFqName.toUnsafe());
        }
        n.a(0x80);
        throw null;
    }

    public static boolean isUIntArray(L l0) {
        if(l0 != null) {
            return n.g(l0, r.uIntArrayFqName.toUnsafe());
        }
        n.a(130);
        throw null;
    }

    public static boolean isULongArray(L l0) {
        if(l0 != null) {
            return n.g(l0, r.uLongArrayFqName.toUnsafe());
        }
        n.a(0x83);
        throw null;
    }

    public static boolean isUShortArray(L l0) {
        if(l0 != null) {
            return n.g(l0, r.uShortArrayFqName.toUnsafe());
        }
        n.a(0x81);
        throw null;
    }

    public static boolean isUnderKotlinPackage(kotlin.reflect.jvm.internal.impl.descriptors.m m0) {
        if(m0 != null) {
            while(m0 != null) {
                if(m0 instanceof Z) {
                    return ((Q)(((Z)m0))).getFqName().startsWith(kotlin.reflect.jvm.internal.impl.builtins.s.BUILT_INS_PACKAGE_NAME);
                }
                m0 = m0.getContainingDeclaration();
            }
            return false;
        }
        n.a(10);
        throw null;
    }

    public static boolean isUnit(L l0) {
        if(l0 != null) {
            return n.h(l0, r.unit);
        }
        n.a(0x8E);
        throw null;
    }

    public static boolean isUnsignedArrayType(L l0) {
        if(l0 != null) {
            return n.isUByteArray(l0) || n.isUShortArray(l0) || n.isUIntArray(l0) || n.isULongArray(l0);
        }
        n.a(0x84);
        throw null;
    }

    public void setBuiltInsModule(ModuleDescriptorImpl moduleDescriptorImpl0) {
        if(moduleDescriptorImpl0 != null) {
            l l0 = new l(this, moduleDescriptorImpl0);
            ((v)this.d).compute(l0);
            return;
        }
        n.a(1);
        throw null;
    }
}

