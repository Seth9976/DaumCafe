package net.daum.android.cafe.v5.presentation.screen.ocafe.certified;

import androidx.lifecycle.r0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.model.TableJoinBirthConditionOfUser;
import net.daum.android.cafe.v5.presentation.model.TableJoinConditionOfUser;
import net.daum.android.cafe.v5.presentation.model.TableJoinGenderConditionOfUser;
import net.daum.android.cafe.v5.presentation.model.TableJoinUniversityConditionOfUser;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u000B\u001A\u00020\f¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u000F\u001A\u00020\f¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u000ER\u000E\u0010\u0011\u001A\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0013\u001A\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0017\u001A\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u0013\u0010\u001B\u001A\u0004\u0018\u00010\u001C¢\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001E¨\u0006\u001F"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/certified/CertifiedTableCertifyViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "getHandle", "()Landroidx/lifecycle/SavedStateHandle;", "tableName", "", "getTableName", "()Ljava/lang/String;", "tableDescription", "getTableDescription", "tableJoinConditionOfUser", "Lnet/daum/android/cafe/v5/presentation/model/TableJoinConditionOfUser;", "genderCondition", "Lnet/daum/android/cafe/v5/presentation/model/TableJoinGenderConditionOfUser;", "getGenderCondition", "()Lnet/daum/android/cafe/v5/presentation/model/TableJoinGenderConditionOfUser;", "birthYearCondition", "Lnet/daum/android/cafe/v5/presentation/model/TableJoinBirthConditionOfUser;", "getBirthYearCondition", "()Lnet/daum/android/cafe/v5/presentation/model/TableJoinBirthConditionOfUser;", "universityCondition", "Lnet/daum/android/cafe/v5/presentation/model/TableJoinUniversityConditionOfUser;", "getUniversityCondition", "()Lnet/daum/android/cafe/v5/presentation/model/TableJoinUniversityConditionOfUser;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class c extends CafeStateViewModel {
    public static final int $stable = 8;
    public final r0 r;
    public final String s;
    public final String t;
    public final TableJoinGenderConditionOfUser u;
    public final TableJoinBirthConditionOfUser v;
    public final TableJoinUniversityConditionOfUser w;

    public c(r0 r00) {
        A.checkNotNullParameter(r00, "handle");
        super(null, 1, null);
        this.r = r00;
        this.s = (String)this.requireGet(r00, "TABLE_NAME");
        this.t = (String)this.requireGet(r00, "TABLE_DESCRIPTION");
        TableJoinConditionOfUser tableJoinConditionOfUser0 = (TableJoinConditionOfUser)this.requireGet(r00, "TABLE_JOIN_CONDITION_OF_USER");
        this.u = tableJoinConditionOfUser0.getGenderCondition();
        this.v = tableJoinConditionOfUser0.getBirthYearCondition();
        this.w = tableJoinConditionOfUser0.getUniversityCondition();
    }

    public final TableJoinBirthConditionOfUser getBirthYearCondition() {
        return this.v;
    }

    public final TableJoinGenderConditionOfUser getGenderCondition() {
        return this.u;
    }

    public final r0 getHandle() {
        return this.r;
    }

    public final String getTableDescription() {
        return this.t;
    }

    public final String getTableName() {
        return this.s;
    }

    public final TableJoinUniversityConditionOfUser getUniversityCondition() {
        return this.w;
    }
}

