package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import com.kakao.keditor.plugin.itemspec.grammarcheck.SingleGrammarCheck;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u000E\u001A\u00020\u000FJ\t\u0010\u0010\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0006HÆ\u0003J\'\u0010\u0013\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0006HÆ\u0001J\u0013\u0010\u0014\u001A\u00020\u00152\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001A\u00020\u0019HÖ\u0001J\t\u0010\u001A\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\nR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r¨\u0006\u001B"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtableGrammarErrorModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "input", "", "output", "etype", "Lnet/daum/android/cafe/v5/domain/model/OtableGrammarErrorTypeModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/OtableGrammarErrorTypeModel;)V", "getInput", "()Ljava/lang/String;", "getOutput", "getEtype", "()Lnet/daum/android/cafe/v5/domain/model/OtableGrammarErrorTypeModel;", "toKeGrammarError", "Lcom/kakao/keditor/plugin/itemspec/grammarcheck/SingleGrammarCheck;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableGrammarErrorModel implements a {
    public static final int $stable;
    private final OtableGrammarErrorTypeModel etype;
    private final String input;
    private final String output;

    public OtableGrammarErrorModel(String s, String s1, OtableGrammarErrorTypeModel otableGrammarErrorTypeModel0) {
        A.checkNotNullParameter(s, "input");
        A.checkNotNullParameter(s1, "output");
        A.checkNotNullParameter(otableGrammarErrorTypeModel0, "etype");
        super();
        this.input = s;
        this.output = s1;
        this.etype = otableGrammarErrorTypeModel0;
    }

    public final String component1() {
        return this.input;
    }

    public final String component2() {
        return this.output;
    }

    public final OtableGrammarErrorTypeModel component3() {
        return this.etype;
    }

    public final OtableGrammarErrorModel copy(String s, String s1, OtableGrammarErrorTypeModel otableGrammarErrorTypeModel0) {
        A.checkNotNullParameter(s, "input");
        A.checkNotNullParameter(s1, "output");
        A.checkNotNullParameter(otableGrammarErrorTypeModel0, "etype");
        return new OtableGrammarErrorModel(s, s1, otableGrammarErrorTypeModel0);
    }

    public static OtableGrammarErrorModel copy$default(OtableGrammarErrorModel otableGrammarErrorModel0, String s, String s1, OtableGrammarErrorTypeModel otableGrammarErrorTypeModel0, int v, Object object0) {
        if((v & 1) != 0) {
            s = otableGrammarErrorModel0.input;
        }
        if((v & 2) != 0) {
            s1 = otableGrammarErrorModel0.output;
        }
        if((v & 4) != 0) {
            otableGrammarErrorTypeModel0 = otableGrammarErrorModel0.etype;
        }
        return otableGrammarErrorModel0.copy(s, s1, otableGrammarErrorTypeModel0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableGrammarErrorModel)) {
            return false;
        }
        if(!A.areEqual(this.input, ((OtableGrammarErrorModel)object0).input)) {
            return false;
        }
        return A.areEqual(this.output, ((OtableGrammarErrorModel)object0).output) ? this.etype == ((OtableGrammarErrorModel)object0).etype : false;
    }

    public final OtableGrammarErrorTypeModel getEtype() {
        return this.etype;
    }

    public final String getInput() {
        return this.input;
    }

    public final String getOutput() {
        return this.output;
    }

    @Override
    public int hashCode() {
        return this.etype.hashCode() + j0.e(this.input.hashCode() * 0x1F, 0x1F, this.output);
    }

    public final SingleGrammarCheck toKeGrammarError() {
        String s = this.etype.getEtype();
        return new SingleGrammarCheck(this.input, this.output, s);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("OtableGrammarErrorModel(input=", this.input, ", output=", this.output, ", etype=");
        stringBuilder0.append(this.etype);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

