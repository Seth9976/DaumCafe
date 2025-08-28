package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.F;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.b0;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.util.A;

public final class f extends b0 implements a {
    public JavaMethodDescriptor.ParameterNamesStatus F;
    public final boolean G;
    public static final kotlin.reflect.jvm.internal.impl.descriptors.a HAS_ERASED_VALUE_PARAMETERS;
    public static final kotlin.reflect.jvm.internal.impl.descriptors.a ORIGINAL_VALUE_PARAMETER_FOR_EXTENSION_RECEIVER;

    static {
        f.ORIGINAL_VALUE_PARAMETER_FOR_EXTENSION_RECEIVER = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
        f.HAS_ERASED_VALUE_PARAMETERS = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public f(m m0, m0 m00, i i0, kotlin.reflect.jvm.internal.impl.name.i i1, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, o0 o00, boolean z) {
        if(m0 != null) {
            if(i0 != null) {
                if(i1 != null) {
                    if(callableMemberDescriptor$Kind0 != null) {
                        if(o00 != null) {
                            super(m0, m00, i0, i1, callableMemberDescriptor$Kind0, o00);
                            this.F = null;
                            this.G = z;
                            return;
                        }
                        f.a(4);
                        throw null;
                    }
                    f.a(3);
                    throw null;
                }
                f.a(2);
                throw null;
            }
            f.a(1);
            throw null;
        }
        f.a(0);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.b0
    public static void a(int v) {
        Object[] arr_object = new Object[(v == 13 || v == 18 || v == 21 ? 2 : 3)];
        switch(v) {
            case 2: 
            case 7: {
                arr_object[0] = "name";
                break;
            }
            case 9: {
                arr_object[0] = "contextReceiverParameters";
                break;
            }
            case 10: {
                arr_object[0] = "typeParameters";
                break;
            }
            case 11: {
                arr_object[0] = "unsubstitutedValueParameters";
                break;
            }
            case 12: {
                arr_object[0] = "visibility";
                break;
            }
            case 14: {
                arr_object[0] = "newOwner";
                break;
            }
            case 3: 
            case 15: {
                arr_object[0] = "kind";
                break;
            }
            case 1: 
            case 6: 
            case 16: {
                arr_object[0] = "annotations";
                break;
            }
            case 4: 
            case 8: 
            case 17: {
                arr_object[0] = "source";
                break;
            }
            case 19: {
                arr_object[0] = "enhancedValueParameterTypes";
                break;
            }
            case 20: {
                arr_object[0] = "enhancedReturnType";
                break;
            }
            case 13: 
            case 18: 
            case 21: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            }
            default: {
                arr_object[0] = "containingDeclaration";
            }
        }
        switch(v) {
            case 13: {
                arr_object[1] = "initialize";
                break;
            }
            case 18: {
                arr_object[1] = "createSubstitutedCopy";
                break;
            }
            case 21: {
                arr_object[1] = "enhance";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
            }
        }
        switch(v) {
            case 5: 
            case 6: 
            case 7: 
            case 8: {
                arr_object[2] = "createJavaMethod";
                break;
            }
            case 9: 
            case 10: 
            case 11: 
            case 12: {
                arr_object[2] = "initialize";
                break;
            }
            case 14: 
            case 15: 
            case 16: 
            case 17: {
                arr_object[2] = "createSubstitutedCopy";
                break;
            }
            case 19: 
            case 20: {
                arr_object[2] = "enhance";
                break;
            }
            case 13: 
            case 18: 
            case 21: {
                break;
            }
            default: {
                arr_object[2] = "<init>";
            }
        }
        String s = String.format((v == 13 || v == 18 || v == 21 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 13 || v == 18 || v == 21 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    public static f createJavaMethod(m m0, i i0, kotlin.reflect.jvm.internal.impl.name.i i1, o0 o00, boolean z) {
        if(m0 != null) {
            if(i0 != null) {
                if(i1 != null) {
                    if(o00 != null) {
                        return new f(m0, null, i0, i1, CallableMemberDescriptor.Kind.DECLARATION, o00, z);
                    }
                    f.a(8);
                    throw null;
                }
                f.a(7);
                throw null;
            }
            f.a(6);
            throw null;
        }
        f.a(5);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.b0
    public final F createSubstitutedCopy(m m0, L l0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, kotlin.reflect.jvm.internal.impl.name.i i0, i i1, o0 o00) {
        if(m0 != null) {
            if(callableMemberDescriptor$Kind0 != null) {
                if(i1 != null) {
                    if(i0 == null) {
                        i0 = this.getName();
                    }
                    F f0 = new f(m0, ((m0)l0), i1, i0, callableMemberDescriptor$Kind0, o00, this.G);
                    ((f)f0).setParameterNamesStatus(this.hasStableParameterNames(), this.hasSynthesizedParameterNames());
                    return f0;
                }
                f.a(16);
                throw null;
            }
            f.a(15);
            throw null;
        }
        f.a(14);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.descriptors.a
    public a enhance(kotlin.reflect.jvm.internal.impl.types.L l0, List list0, kotlin.reflect.jvm.internal.impl.types.L l1, Pair pair0) {
        return this.enhance(l0, list0, l1, pair0);
    }

    public f enhance(kotlin.reflect.jvm.internal.impl.types.L l0, List list0, kotlin.reflect.jvm.internal.impl.types.L l1, Pair pair0) {
        if(list0 != null) {
            if(l1 != null) {
                List list1 = kotlin.reflect.jvm.internal.impl.load.java.descriptors.i.copyValueParameters(list0, this.getValueParameters(), this);
                k0 k00 = l0 == null ? null : kotlin.reflect.jvm.internal.impl.resolve.e.createExtensionReceiverParameterForCallable(this, l0, i.Companion.getEMPTY());
                f f0 = (f)this.newCopyBuilder().setValueParameters(list1).setReturnType(l1).setExtensionReceiverParameter(k00).setDropOriginalInContainingParts().setPreserveSourceElement().build();
                if(pair0 != null) {
                    f0.putInUserDataMap(((kotlin.reflect.jvm.internal.impl.descriptors.a)pair0.getFirst()), pair0.getSecond());
                }
                if(f0 != null) {
                    return f0;
                }
                f.a(21);
                throw null;
            }
            f.a(20);
            throw null;
        }
        f.a(19);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F
    public boolean hasStableParameterNames() {
        return this.F.isStable;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.descriptors.a, kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.m0
    public boolean hasSynthesizedParameterNames() {
        return this.F.isSynthesized;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.b0
    public b0 initialize(k0 k00, k0 k01, List list0, List list1, List list2, kotlin.reflect.jvm.internal.impl.types.L l0, Modality modality0, G g0, Map map0) {
        if(list0 != null) {
            if(list1 != null) {
                if(list2 != null) {
                    if(g0 != null) {
                        b0 b00 = super.initialize(k00, k01, list0, list1, list2, l0, modality0, g0, map0);
                        this.setOperator(A.INSTANCE.check(b00).isSuccess());
                        if(b00 != null) {
                            return b00;
                        }
                        f.a(13);
                        throw null;
                    }
                    f.a(12);
                    throw null;
                }
                f.a(11);
                throw null;
            }
            f.a(10);
            throw null;
        }
        f.a(9);
        throw null;
    }

    public void setParameterNamesStatus(boolean z, boolean z1) {
        this.F = JavaMethodDescriptor.ParameterNamesStatus.get(z, z1);
    }
}

