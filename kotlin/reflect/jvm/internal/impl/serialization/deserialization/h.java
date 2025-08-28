package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Class.Kind;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Modality;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type.Argument.Projection;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public final class H {
    public static final H INSTANCE;

    static {
        H.INSTANCE = new H();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final ClassKind classKind(Kind protoBuf$Class$Kind0) {
        switch((protoBuf$Class$Kind0 == null ? -1 : G.$EnumSwitchMapping$3[protoBuf$Class$Kind0.ordinal()])) {
            case 1: {
                return ClassKind.CLASS;
            }
            case 2: {
                return ClassKind.INTERFACE;
            }
            case 3: {
                return ClassKind.ENUM_CLASS;
            }
            case 4: {
                return ClassKind.ENUM_ENTRY;
            }
            case 5: {
                return ClassKind.ANNOTATION_CLASS;
            }
            case 6: 
            case 7: {
                return ClassKind.OBJECT;
            }
            default: {
                return ClassKind.CLASS;
            }
        }
    }

    public final Modality modality(ProtoBuf.Modality protoBuf$Modality0) {
        switch((protoBuf$Modality0 == null ? -1 : G.$EnumSwitchMapping$0[protoBuf$Modality0.ordinal()])) {
            case 1: {
                return Modality.FINAL;
            }
            case 2: {
                return Modality.OPEN;
            }
            case 3: {
                return Modality.ABSTRACT;
            }
            case 4: {
                return Modality.SEALED;
            }
            default: {
                return Modality.FINAL;
            }
        }
    }

    public final Variance variance(Projection protoBuf$Type$Argument$Projection0) {
        A.checkNotNullParameter(protoBuf$Type$Argument$Projection0, "projection");
        switch(G.$EnumSwitchMapping$6[protoBuf$Type$Argument$Projection0.ordinal()]) {
            case 1: {
                return Variance.IN_VARIANCE;
            }
            case 2: {
                return Variance.OUT_VARIANCE;
            }
            case 3: {
                return Variance.INVARIANT;
            }
            case 4: {
                throw new IllegalArgumentException("Only IN, OUT and INV are supported. Actual argument: " + protoBuf$Type$Argument$Projection0);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final Variance variance(kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeParameter.Variance protoBuf$TypeParameter$Variance0) {
        A.checkNotNullParameter(protoBuf$TypeParameter$Variance0, "variance");
        switch(G.$EnumSwitchMapping$5[protoBuf$TypeParameter$Variance0.ordinal()]) {
            case 1: {
                return Variance.IN_VARIANCE;
            }
            case 2: {
                return Variance.OUT_VARIANCE;
            }
            case 3: {
                return Variance.INVARIANT;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

