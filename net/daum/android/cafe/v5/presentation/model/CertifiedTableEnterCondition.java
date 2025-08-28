package net.daum.android.cafe.v5.presentation.model;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.write.article.o;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001A\u00020\rJ<\u0010\u000E\u001A\u00020\u00002\u0019\b\u0002\u0010\u0002\u001A\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000F¢\u0006\u0002\b\u00102\u0019\b\u0002\u0010\u0004\u001A\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000F¢\u0006\u0002\b\u0010J\t\u0010\u0011\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0005HÆ\u0003J\u001D\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001A\u00020\r2\b\u0010\u0014\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001A\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\u001A"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableEnterCondition;", "", "gender", "Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableGender;", "yearOfBirth", "Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableYearOfBirth;", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableGender;Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableYearOfBirth;)V", "getGender", "()Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableGender;", "getYearOfBirth", "()Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableYearOfBirth;", "isEmpty", "", "copy", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "component1", "component2", "equals", "other", "hashCode", "", "toString", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CertifiedTableEnterCondition {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000E\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableEnterCondition$Companion;", "", "<init>", "()V", "create", "Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableEnterCondition;", "userCertifiedInfo", "Lnet/daum/android/cafe/v5/presentation/model/UserInfo$Certified;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final CertifiedTableEnterCondition create(Certified userInfo$Certified0) {
            A.checkNotNullParameter(userInfo$Certified0, "userCertifiedInfo");
            return new CertifiedTableEnterCondition(CertifiedTableGender.Companion.create(userInfo$Certified0.getGender()), CertifiedTableYearOfBirth.Companion.create(userInfo$Certified0.getBirthday()));
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final CertifiedTableGender gender;
    private final CertifiedTableYearOfBirth yearOfBirth;

    static {
        CertifiedTableEnterCondition.Companion = new Companion(null);
    }

    public CertifiedTableEnterCondition(CertifiedTableGender certifiedTableGender0, CertifiedTableYearOfBirth certifiedTableYearOfBirth0) {
        A.checkNotNullParameter(certifiedTableGender0, "gender");
        A.checkNotNullParameter(certifiedTableYearOfBirth0, "yearOfBirth");
        super();
        this.gender = certifiedTableGender0;
        this.yearOfBirth = certifiedTableYearOfBirth0;
    }

    public static CertifiedTableGender a(CertifiedTableGender certifiedTableGender0) {
        return CertifiedTableEnterCondition.copy$lambda$0(certifiedTableGender0);
    }

    public static CertifiedTableYearOfBirth b(CertifiedTableYearOfBirth certifiedTableYearOfBirth0) {
        return CertifiedTableEnterCondition.copy$lambda$1(certifiedTableYearOfBirth0);
    }

    public final CertifiedTableGender component1() {
        return this.gender;
    }

    public final CertifiedTableYearOfBirth component2() {
        return this.yearOfBirth;
    }

    public final CertifiedTableEnterCondition copy(l l0, l l1) {
        A.checkNotNullParameter(l0, "gender");
        A.checkNotNullParameter(l1, "yearOfBirth");
        return this.copy(((CertifiedTableGender)l0.invoke(this.gender)), ((CertifiedTableYearOfBirth)l1.invoke(this.yearOfBirth)));
    }

    public final CertifiedTableEnterCondition copy(CertifiedTableGender certifiedTableGender0, CertifiedTableYearOfBirth certifiedTableYearOfBirth0) {
        A.checkNotNullParameter(certifiedTableGender0, "gender");
        A.checkNotNullParameter(certifiedTableYearOfBirth0, "yearOfBirth");
        return new CertifiedTableEnterCondition(certifiedTableGender0, certifiedTableYearOfBirth0);
    }

    public static CertifiedTableEnterCondition copy$default(CertifiedTableEnterCondition certifiedTableEnterCondition0, l l0, l l1, int v, Object object0) {
        if((v & 1) != 0) {
            l0 = new o(24);
        }
        if((v & 2) != 0) {
            l1 = new o(25);
        }
        return certifiedTableEnterCondition0.copy(l0, l1);
    }

    public static CertifiedTableEnterCondition copy$default(CertifiedTableEnterCondition certifiedTableEnterCondition0, CertifiedTableGender certifiedTableGender0, CertifiedTableYearOfBirth certifiedTableYearOfBirth0, int v, Object object0) {
        if((v & 1) != 0) {
            certifiedTableGender0 = certifiedTableEnterCondition0.gender;
        }
        if((v & 2) != 0) {
            certifiedTableYearOfBirth0 = certifiedTableEnterCondition0.yearOfBirth;
        }
        return certifiedTableEnterCondition0.copy(certifiedTableGender0, certifiedTableYearOfBirth0);
    }

    private static final CertifiedTableGender copy$lambda$0(CertifiedTableGender certifiedTableGender0) {
        A.checkNotNullParameter(certifiedTableGender0, "<this>");
        return certifiedTableGender0;
    }

    private static final CertifiedTableYearOfBirth copy$lambda$1(CertifiedTableYearOfBirth certifiedTableYearOfBirth0) {
        A.checkNotNullParameter(certifiedTableYearOfBirth0, "<this>");
        return certifiedTableYearOfBirth0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof CertifiedTableEnterCondition)) {
            return false;
        }
        return A.areEqual(this.gender, ((CertifiedTableEnterCondition)object0).gender) ? A.areEqual(this.yearOfBirth, ((CertifiedTableEnterCondition)object0).yearOfBirth) : false;
    }

    public final CertifiedTableGender getGender() {
        return this.gender;
    }

    public final CertifiedTableYearOfBirth getYearOfBirth() {
        return this.yearOfBirth;
    }

    @Override
    public int hashCode() {
        return this.yearOfBirth.hashCode() + this.gender.hashCode() * 0x1F;
    }

    // 去混淆评级： 低(20)
    public final boolean isEmpty() {
        return !this.gender.isChecked() && !this.yearOfBirth.isChecked();
    }

    @Override
    public String toString() {
        return "CertifiedTableEnterCondition(gender=" + this.gender + ", yearOfBirth=" + this.yearOfBirth + ")";
    }
}

