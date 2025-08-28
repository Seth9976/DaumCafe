package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\r¨\u0006\u000E"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtableGrammarErrorTypeModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "", "etype", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getEtype", "()Ljava/lang/String;", "NoError", "Spell", "Space", "SpaceSpell", "Doubt", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableGrammarErrorTypeModel extends Enum implements a {
    private static final kotlin.enums.a $ENTRIES;
    private static final OtableGrammarErrorTypeModel[] $VALUES;
    public static final enum OtableGrammarErrorTypeModel Doubt;
    public static final enum OtableGrammarErrorTypeModel NoError;
    public static final enum OtableGrammarErrorTypeModel Space;
    public static final enum OtableGrammarErrorTypeModel SpaceSpell;
    public static final enum OtableGrammarErrorTypeModel Spell;
    private final String etype;

    private static final OtableGrammarErrorTypeModel[] $values() [...] // Inlined contents

    static {
        OtableGrammarErrorTypeModel.NoError = new OtableGrammarErrorTypeModel("NoError", 0, "no_error");
        OtableGrammarErrorTypeModel.Spell = new OtableGrammarErrorTypeModel("Spell", 1, "spell");
        OtableGrammarErrorTypeModel.Space = new OtableGrammarErrorTypeModel("Space", 2, "space");
        OtableGrammarErrorTypeModel.SpaceSpell = new OtableGrammarErrorTypeModel("SpaceSpell", 3, "space_spell");
        OtableGrammarErrorTypeModel.Doubt = new OtableGrammarErrorTypeModel("Doubt", 4, "doubt");
        OtableGrammarErrorTypeModel[] arr_otableGrammarErrorTypeModel = {OtableGrammarErrorTypeModel.NoError, OtableGrammarErrorTypeModel.Spell, OtableGrammarErrorTypeModel.Space, OtableGrammarErrorTypeModel.SpaceSpell, OtableGrammarErrorTypeModel.Doubt};
        OtableGrammarErrorTypeModel.$VALUES = arr_otableGrammarErrorTypeModel;
        A.checkNotNullParameter(arr_otableGrammarErrorTypeModel, "entries");
        OtableGrammarErrorTypeModel.$ENTRIES = new EnumEntriesList(arr_otableGrammarErrorTypeModel);
    }

    private OtableGrammarErrorTypeModel(String s, int v, String s1) {
        super(s, v);
        this.etype = s1;
    }

    public static kotlin.enums.a getEntries() {
        return OtableGrammarErrorTypeModel.$ENTRIES;
    }

    public final String getEtype() {
        return this.etype;
    }

    public static OtableGrammarErrorTypeModel valueOf(String s) {
        return (OtableGrammarErrorTypeModel)Enum.valueOf(OtableGrammarErrorTypeModel.class, s);
    }

    public static OtableGrammarErrorTypeModel[] values() {
        return (OtableGrammarErrorTypeModel[])OtableGrammarErrorTypeModel.$VALUES.clone();
    }
}

