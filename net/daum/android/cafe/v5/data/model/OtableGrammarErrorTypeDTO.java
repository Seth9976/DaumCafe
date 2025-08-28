package net.daum.android.cafe.v5.data.model;

import java.lang.annotation.Annotation;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.SafePublicationLazyImpl;
import kotlin.SynchronizedLazyImpl;
import kotlin.UnsafeLazyImpl;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.m;
import kotlinx.serialization.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.C;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.OtableGrammarErrorTypeModel;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u0000 \u000B2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\u000BB\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableGrammarErrorTypeDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OtableGrammarErrorTypeModel;", "", "<init>", "(Ljava/lang/String;I)V", "NoError", "Spell", "Space", "SpaceSpell", "Doubt", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public abstract class OtableGrammarErrorTypeDTO extends Enum implements a {
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableGrammarErrorTypeDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableGrammarErrorTypeDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        private final b get$cachedSerializer() {
            return (b)OtableGrammarErrorTypeDTO.$cachedSerializer$delegate.getValue();
        }

        public final b serializer() {
            return this.get$cachedSerializer();
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/OtableGrammarErrorTypeDTO.Doubt", "Lnet/daum/android/cafe/v5/data/model/OtableGrammarErrorTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/OtableGrammarErrorTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class Doubt extends OtableGrammarErrorTypeDTO {
        public Doubt(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.OtableGrammarErrorTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public OtableGrammarErrorTypeModel toModel() {
            return OtableGrammarErrorTypeModel.Doubt;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/OtableGrammarErrorTypeDTO.NoError", "Lnet/daum/android/cafe/v5/data/model/OtableGrammarErrorTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/OtableGrammarErrorTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class NoError extends OtableGrammarErrorTypeDTO {
        public NoError(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.OtableGrammarErrorTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public OtableGrammarErrorTypeModel toModel() {
            return OtableGrammarErrorTypeModel.NoError;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/OtableGrammarErrorTypeDTO.Space", "Lnet/daum/android/cafe/v5/data/model/OtableGrammarErrorTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/OtableGrammarErrorTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class Space extends OtableGrammarErrorTypeDTO {
        public Space(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.OtableGrammarErrorTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public OtableGrammarErrorTypeModel toModel() {
            return OtableGrammarErrorTypeModel.Space;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/OtableGrammarErrorTypeDTO.SpaceSpell", "Lnet/daum/android/cafe/v5/data/model/OtableGrammarErrorTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/OtableGrammarErrorTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class SpaceSpell extends OtableGrammarErrorTypeDTO {
        public SpaceSpell(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.OtableGrammarErrorTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public OtableGrammarErrorTypeModel toModel() {
            return OtableGrammarErrorTypeModel.SpaceSpell;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/OtableGrammarErrorTypeDTO.Spell", "Lnet/daum/android/cafe/v5/data/model/OtableGrammarErrorTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/OtableGrammarErrorTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class Spell extends OtableGrammarErrorTypeDTO {
        public Spell(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.OtableGrammarErrorTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public OtableGrammarErrorTypeModel toModel() {
            return OtableGrammarErrorTypeModel.Spell;
        }
    }

    private static final kotlin.enums.a $ENTRIES;
    private static final OtableGrammarErrorTypeDTO[] $VALUES;
    private static final l $cachedSerializer$delegate;
    public static final Companion Companion;
    public static final enum OtableGrammarErrorTypeDTO Doubt;
    public static final enum OtableGrammarErrorTypeDTO NoError;
    public static final enum OtableGrammarErrorTypeDTO Space;
    public static final enum OtableGrammarErrorTypeDTO SpaceSpell;
    public static final enum OtableGrammarErrorTypeDTO Spell;

    private static final OtableGrammarErrorTypeDTO[] $values() [...] // Inlined contents

    static {
        l l0;
        OtableGrammarErrorTypeDTO.NoError = new NoError("NoError", 0);
        OtableGrammarErrorTypeDTO.Spell = new Spell("Spell", 1);
        OtableGrammarErrorTypeDTO.Space = new Space("Space", 2);
        OtableGrammarErrorTypeDTO.SpaceSpell = new SpaceSpell("SpaceSpell", 3);
        OtableGrammarErrorTypeDTO.Doubt = new Doubt("Doubt", 4);
        OtableGrammarErrorTypeDTO[] arr_otableGrammarErrorTypeDTO = {OtableGrammarErrorTypeDTO.NoError, OtableGrammarErrorTypeDTO.Spell, OtableGrammarErrorTypeDTO.Space, OtableGrammarErrorTypeDTO.SpaceSpell, OtableGrammarErrorTypeDTO.Doubt};
        OtableGrammarErrorTypeDTO.$VALUES = arr_otableGrammarErrorTypeDTO;
        OtableGrammarErrorTypeDTO.$ENTRIES = new EnumEntriesList(arr_otableGrammarErrorTypeDTO);
        OtableGrammarErrorTypeDTO.Companion = new Companion(null);
        net.daum.android.cafe.v5.data.model.b b0 = new net.daum.android.cafe.v5.data.model.b(13);
        if(LazyThreadSafetyMode.PUBLICATION == null) {
            NullPointerException nullPointerException0 = new NullPointerException(A.a("mode"));
            A.b(A.class.getName(), nullPointerException0);
            throw nullPointerException0;
        }
        int v = m.$EnumSwitchMapping$0[LazyThreadSafetyMode.PUBLICATION.ordinal()];
        switch(v) {
            case 1: {
                l0 = new SynchronizedLazyImpl(b0, null, 2, null);
                break;
            }
            case 2: {
                l0 = new SafePublicationLazyImpl(b0);
                break;
            }
            default: {
                if(v != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                l0 = new UnsafeLazyImpl(b0);
                break;
            }
        }
        OtableGrammarErrorTypeDTO.$cachedSerializer$delegate = l0;
    }

    private OtableGrammarErrorTypeDTO(String s, int v) {
        super(s, v);
    }

    public OtableGrammarErrorTypeDTO(String s, int v, s s1) {
        this(s, v);
    }

    private static final b _init_$_anonymous_() {
        return C.createAnnotatedEnumSerializer("net.daum.android.cafe.v5.data.model.OtableGrammarErrorTypeDTO", OtableGrammarErrorTypeDTO.values(), new String[]{"no_error", "spell", "space", "space_spell", "doubt"}, new Annotation[][]{0, 0, 0, 0, 0}, null);
    }

    public static kotlin.enums.a getEntries() {
        return OtableGrammarErrorTypeDTO.$ENTRIES;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public abstract net.daum.android.cafe.v5.domain.base.a toModel();

    public static OtableGrammarErrorTypeDTO valueOf(String s) {
        return (OtableGrammarErrorTypeDTO)Enum.valueOf(OtableGrammarErrorTypeDTO.class, s);
    }

    public static OtableGrammarErrorTypeDTO[] values() {
        return (OtableGrammarErrorTypeDTO[])OtableGrammarErrorTypeDTO.$VALUES.clone();
    }
}

