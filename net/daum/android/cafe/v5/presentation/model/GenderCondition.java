package net.daum.android.cafe.v5.presentation.model;

import android.content.Context;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.domain.model.GenderConditionModel;
import net.daum.android.cafe.v5.domain.model.request.GenderConditionRequestModel;
import net.daum.android.cafe.v5.presentation.base.a;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\n\u001A\u00020\u000BJ\u000E\u0010\f\u001A\u00020\u00032\u0006\u0010\r\u001A\u00020\u000EJ\u0006\u0010\u000F\u001A\u00020\u0010R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/GenderCondition;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "Female", "Male", "isFemale", "", "toGenderString", "context", "Landroid/content/Context;", "toRequestModel", "Lnet/daum/android/cafe/v5/domain/model/request/GenderConditionRequestModel;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class GenderCondition extends Enum {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/GenderCondition$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/GenderConditionModel;", "Lnet/daum/android/cafe/v5/presentation/model/GenderCondition;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        public static final class WhenMappings {
            public static final int[] $EnumSwitchMapping$0;

            static {
                int[] arr_v = new int[GenderConditionModel.values().length];
                try {
                    arr_v[GenderConditionModel.Female.ordinal()] = 1;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                try {
                    arr_v[GenderConditionModel.Male.ordinal()] = 2;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                WhenMappings.$EnumSwitchMapping$0 = arr_v;
            }
        }

        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((GenderConditionModel)a0));
        }

        public GenderCondition from(GenderConditionModel genderConditionModel0) {
            A.checkNotNullParameter(genderConditionModel0, "model");
            switch(WhenMappings.$EnumSwitchMapping$0[genderConditionModel0.ordinal()]) {
                case 1: {
                    return GenderCondition.Female;
                }
                case 2: {
                    return GenderCondition.Male;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class net.daum.android.cafe.v5.presentation.model.GenderCondition.WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[GenderCondition.values().length];
            try {
                arr_v[GenderCondition.Female.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[GenderCondition.Male.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            net.daum.android.cafe.v5.presentation.model.GenderCondition.WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    private static final kotlin.enums.a $ENTRIES;
    private static final GenderCondition[] $VALUES;
    public static final Companion Companion;
    public static final enum GenderCondition Female;
    public static final enum GenderCondition Male;
    private final String value;

    private static final GenderCondition[] $values() [...] // Inlined contents

    static {
        GenderCondition.Female = new GenderCondition("Female", 0, "F");
        GenderCondition.Male = new GenderCondition("Male", 1, "M");
        GenderCondition[] arr_genderCondition = {GenderCondition.Female, GenderCondition.Male};
        GenderCondition.$VALUES = arr_genderCondition;
        A.checkNotNullParameter(arr_genderCondition, "entries");
        GenderCondition.$ENTRIES = new EnumEntriesList(arr_genderCondition);
        GenderCondition.Companion = new Companion(null);
    }

    private GenderCondition(String s, int v, String s1) {
        super(s, v);
        this.value = s1;
    }

    public static kotlin.enums.a getEntries() {
        return GenderCondition.$ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public final boolean isFemale() {
        return this == GenderCondition.Female;
    }

    public final String toGenderString(Context context0) {
        String s;
        A.checkNotNullParameter(context0, "context");
        switch(net.daum.android.cafe.v5.presentation.model.GenderCondition.WhenMappings.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                s = context0.getString(Z0.OtableDetailsFragment_female);
                break;
            }
            case 2: {
                s = context0.getString(Z0.OtableDetailsFragment_male);
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        A.checkNotNull(s);
        return s;
    }

    public final GenderConditionRequestModel toRequestModel() {
        switch(net.daum.android.cafe.v5.presentation.model.GenderCondition.WhenMappings.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                return GenderConditionRequestModel.Female;
            }
            case 2: {
                return GenderConditionRequestModel.Male;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static GenderCondition valueOf(String s) {
        return (GenderCondition)Enum.valueOf(GenderCondition.class, s);
    }

    public static GenderCondition[] values() {
        return (GenderCondition[])GenderCondition.$VALUES.clone();
    }
}

