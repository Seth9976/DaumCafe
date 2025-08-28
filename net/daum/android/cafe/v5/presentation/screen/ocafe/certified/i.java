package net.daum.android.cafe.v5.presentation.screen.ocafe.certified;

import androidx.lifecycle.r0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.model.TableJoinBirthConditionOfUser;
import net.daum.android.cafe.v5.presentation.model.TableJoinConditionOfUser;
import net.daum.android.cafe.v5.presentation.model.TableJoinGenderConditionOfUser;
import net.daum.android.cafe.v5.presentation.model.TableJoinUniversityConditionOfUser;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0003\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\r\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\fR\u000E\u0010\u000F\u001A\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0011\u001A\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0015\u001A\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0019\u001A\u0004\u0018\u00010\u001A¢\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001CR\u0011\u0010\u001D\u001A\u00020\u001E¢\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010 ¨\u0006!"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/certified/CertifiedTableEnterViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "tableName", "", "getTableName", "()Ljava/lang/String;", "tableDescription", "getTableDescription", "tableJoinConditionOfUser", "Lnet/daum/android/cafe/v5/presentation/model/TableJoinConditionOfUser;", "genderCondition", "Lnet/daum/android/cafe/v5/presentation/model/TableJoinGenderConditionOfUser;", "getGenderCondition", "()Lnet/daum/android/cafe/v5/presentation/model/TableJoinGenderConditionOfUser;", "birthYearCondition", "Lnet/daum/android/cafe/v5/presentation/model/TableJoinBirthConditionOfUser;", "getBirthYearCondition", "()Lnet/daum/android/cafe/v5/presentation/model/TableJoinBirthConditionOfUser;", "universityCondition", "Lnet/daum/android/cafe/v5/presentation/model/TableJoinUniversityConditionOfUser;", "getUniversityCondition", "()Lnet/daum/android/cafe/v5/presentation/model/TableJoinUniversityConditionOfUser;", "canEnter", "", "getCanEnter", "()Z", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class i extends CafeStateViewModel {
    public static final int $stable = 8;
    public final String r;
    public final String s;
    public final TableJoinGenderConditionOfUser t;
    public final TableJoinBirthConditionOfUser u;
    public final TableJoinUniversityConditionOfUser v;
    public final boolean w;

    public i(r0 r00) {
        A.checkNotNullParameter(r00, "handle");
        super(null, 1, null);
        this.r = (String)this.requireGet(r00, "TABLE_NAME");
        this.s = (String)this.requireGet(r00, "TABLE_DESCRIPTION");
        TableJoinConditionOfUser tableJoinConditionOfUser0 = (TableJoinConditionOfUser)this.requireGet(r00, "TABLE_JOIN_CONDITION_OF_USER");
        this.t = tableJoinConditionOfUser0.getGenderCondition();
        this.u = tableJoinConditionOfUser0.getBirthYearCondition();
        this.v = tableJoinConditionOfUser0.getUniversityCondition();
        this.w = ((Boolean)this.requireGet(r00, "CAN_ENTER")).booleanValue();
    }

    public final TableJoinBirthConditionOfUser getBirthYearCondition() {
        return this.u;
    }

    public final boolean getCanEnter() {
        return this.w;
    }

    public final TableJoinGenderConditionOfUser getGenderCondition() {
        return this.t;
    }

    public final String getTableDescription() {
        return this.s;
    }

    public final String getTableName() {
        return this.r;
    }

    public final TableJoinUniversityConditionOfUser getUniversityCondition() {
        return this.v;
    }
}

