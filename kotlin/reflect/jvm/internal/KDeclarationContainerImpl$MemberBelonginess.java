package kotlin.reflect.jvm.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.c;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u001C\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0005\b\u0084\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\b\u001A\u00020\u00072\u0006\u0010\u0006\u001A\u00020\u0005¢\u0006\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000B¨\u0006\f"}, d2 = {"kotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess", "", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess;", "<init>", "(Ljava/lang/String;I)V", "Lkotlin/reflect/jvm/internal/impl/descriptors/c;", "member", "", "accept", "(Lkotlin/reflect/jvm/internal/impl/descriptors/c;)Z", "DECLARED", "INHERITED", "kotlin-reflection"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class KDeclarationContainerImpl.MemberBelonginess extends Enum {
    private static final KDeclarationContainerImpl.MemberBelonginess[] $VALUES;
    public static final enum KDeclarationContainerImpl.MemberBelonginess DECLARED;
    public static final enum KDeclarationContainerImpl.MemberBelonginess INHERITED;

    private static final KDeclarationContainerImpl.MemberBelonginess[] $values() [...] // Inlined contents

    static {
        KDeclarationContainerImpl.MemberBelonginess.DECLARED = new KDeclarationContainerImpl.MemberBelonginess("DECLARED", 0);
        KDeclarationContainerImpl.MemberBelonginess.INHERITED = new KDeclarationContainerImpl.MemberBelonginess("INHERITED", 1);
        KDeclarationContainerImpl.MemberBelonginess.$VALUES = new KDeclarationContainerImpl.MemberBelonginess[]{KDeclarationContainerImpl.MemberBelonginess.DECLARED, KDeclarationContainerImpl.MemberBelonginess.INHERITED};
    }

    private KDeclarationContainerImpl.MemberBelonginess(String s, int v) {
        super(s, v);
    }

    public final boolean accept(c c0) {
        A.checkNotNullParameter(c0, "member");
        return c0.getKind().isReal() == (this == KDeclarationContainerImpl.MemberBelonginess.DECLARED);
    }

    public static KDeclarationContainerImpl.MemberBelonginess valueOf(String s) {
        return (KDeclarationContainerImpl.MemberBelonginess)Enum.valueOf(KDeclarationContainerImpl.MemberBelonginess.class, s);
    }

    public static KDeclarationContainerImpl.MemberBelonginess[] values() {
        return (KDeclarationContainerImpl.MemberBelonginess[])KDeclarationContainerImpl.MemberBelonginess.$VALUES.clone();
    }
}

