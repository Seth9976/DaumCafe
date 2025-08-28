package net.daum.mf.login.ui;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.lifecycle.r0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u0000 \f2\u00020\u0001:\u0005\r\u000E\u000F\u0010\u0011J\u0017\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000F\u0010\u0007\u001A\u00020\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001A\u00020\t8&X¦\u0004¢\u0006\u0006\u001A\u0004\b\n\u0010\u000B\u0082\u0001\u0004\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lnet/daum/mf/login/ui/DaumLoginBridgeUiMode;", "Landroid/os/Parcelable;", "Landroidx/lifecycle/r0;", "savedStateHandle", "Lkotlin/L;", "put", "(Landroidx/lifecycle/r0;)V", "asRestored", "()Lnet/daum/mf/login/ui/DaumLoginBridgeUiMode;", "", "isRestored", "()Z", "Companion", "net/daum/mf/login/ui/k", "CreateMail", "IntegrateAccount", "ShowLoginInfo", "TryLogin", "Lnet/daum/mf/login/ui/DaumLoginBridgeUiMode$CreateMail;", "Lnet/daum/mf/login/ui/DaumLoginBridgeUiMode$IntegrateAccount;", "Lnet/daum/mf/login/ui/DaumLoginBridgeUiMode$ShowLoginInfo;", "Lnet/daum/mf/login/ui/DaumLoginBridgeUiMode$TryLogin;", "daum-login-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface DaumLoginBridgeUiMode extends Parcelable {
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001A\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000B\u001A\u00020\nHÖ\u0001¢\u0006\u0004\b\u000B\u0010\fJ\u0010\u0010\u000E\u001A\u00020\rHÖ\u0001¢\u0006\u0004\b\u000E\u0010\u000FJ\u001A\u0010\u0012\u001A\u00020\u00022\b\u0010\u0011\u001A\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001A\u00020\rHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000FJ \u0010\u0019\u001A\u00020\u00182\u0006\u0010\u0016\u001A\u00020\u00152\u0006\u0010\u0017\u001A\u00020\rHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001AR\u001A\u0010\u0003\u001A\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001B\u0010\u001C\u001A\u0004\b\u0003\u0010\u0007¨\u0006\u001D"}, d2 = {"Lnet/daum/mf/login/ui/DaumLoginBridgeUiMode$CreateMail;", "Lnet/daum/mf/login/ui/DaumLoginBridgeUiMode;", "", "isRestored", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lnet/daum/mf/login/ui/DaumLoginBridgeUiMode$CreateMail;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "b", "Z", "daum-login-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class CreateMail implements DaumLoginBridgeUiMode {
        public static final Parcelable.Creator CREATOR;
        public final boolean b;

        static {
            CreateMail.CREATOR = new l();
        }

        public CreateMail() {
            this(false, 1, null);
        }

        public CreateMail(boolean z) {
            super();
            this.b = z;
        }

        public CreateMail(boolean z, int v, s s0) {
            if((v & 1) != 0) {
                z = false;
            }
            this(z);
        }

        @Override  // net.daum.mf.login.ui.DaumLoginBridgeUiMode
        public DaumLoginBridgeUiMode asRestored() {
            return m.asRestored(this);
        }

        public final boolean component1() {
            return this.b;
        }

        public final CreateMail copy(boolean z) {
            return new CreateMail(z);
        }

        public static CreateMail copy$default(CreateMail daumLoginBridgeUiMode$CreateMail0, boolean z, int v, Object object0) {
            if((v & 1) != 0) {
                z = daumLoginBridgeUiMode$CreateMail0.b;
            }
            return daumLoginBridgeUiMode$CreateMail0.copy(z);
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof CreateMail ? this.b == ((CreateMail)object0).b : false;
        }

        @Override
        public int hashCode() {
            return Boolean.hashCode(this.b);
        }

        @Override  // net.daum.mf.login.ui.DaumLoginBridgeUiMode
        public boolean isRestored() {
            return this.b;
        }

        @Override  // net.daum.mf.login.ui.DaumLoginBridgeUiMode
        public void put(r0 r00) {
            m.put(this, r00);
        }

        @Override
        public String toString() {
            return z.l(new StringBuilder("CreateMail(isRestored="), this.b, ")");
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
            A.checkNotNullParameter(parcel0, "out");
            parcel0.writeInt(((int)this.b));
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001A\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000B\u001A\u00020\nHÖ\u0001¢\u0006\u0004\b\u000B\u0010\fJ\u0010\u0010\u000E\u001A\u00020\rHÖ\u0001¢\u0006\u0004\b\u000E\u0010\u000FJ\u001A\u0010\u0012\u001A\u00020\u00022\b\u0010\u0011\u001A\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001A\u00020\rHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000FJ \u0010\u0019\u001A\u00020\u00182\u0006\u0010\u0016\u001A\u00020\u00152\u0006\u0010\u0017\u001A\u00020\rHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001AR\u001A\u0010\u0003\u001A\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001B\u0010\u001C\u001A\u0004\b\u0003\u0010\u0007¨\u0006\u001D"}, d2 = {"Lnet/daum/mf/login/ui/DaumLoginBridgeUiMode$IntegrateAccount;", "Lnet/daum/mf/login/ui/DaumLoginBridgeUiMode;", "", "isRestored", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lnet/daum/mf/login/ui/DaumLoginBridgeUiMode$IntegrateAccount;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "b", "Z", "daum-login-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class IntegrateAccount implements DaumLoginBridgeUiMode {
        public static final Parcelable.Creator CREATOR;
        public final boolean b;

        static {
            IntegrateAccount.CREATOR = new n();
        }

        public IntegrateAccount() {
            this(false, 1, null);
        }

        public IntegrateAccount(boolean z) {
            super();
            this.b = z;
        }

        public IntegrateAccount(boolean z, int v, s s0) {
            if((v & 1) != 0) {
                z = false;
            }
            this(z);
        }

        @Override  // net.daum.mf.login.ui.DaumLoginBridgeUiMode
        public DaumLoginBridgeUiMode asRestored() {
            return m.asRestored(this);
        }

        public final boolean component1() {
            return this.b;
        }

        public final IntegrateAccount copy(boolean z) {
            return new IntegrateAccount(z);
        }

        public static IntegrateAccount copy$default(IntegrateAccount daumLoginBridgeUiMode$IntegrateAccount0, boolean z, int v, Object object0) {
            if((v & 1) != 0) {
                z = daumLoginBridgeUiMode$IntegrateAccount0.b;
            }
            return daumLoginBridgeUiMode$IntegrateAccount0.copy(z);
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof IntegrateAccount ? this.b == ((IntegrateAccount)object0).b : false;
        }

        @Override
        public int hashCode() {
            return Boolean.hashCode(this.b);
        }

        @Override  // net.daum.mf.login.ui.DaumLoginBridgeUiMode
        public boolean isRestored() {
            return this.b;
        }

        @Override  // net.daum.mf.login.ui.DaumLoginBridgeUiMode
        public void put(r0 r00) {
            m.put(this, r00);
        }

        @Override
        public String toString() {
            return z.l(new StringBuilder("IntegrateAccount(isRestored="), this.b, ")");
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
            A.checkNotNullParameter(parcel0, "out");
            parcel0.writeInt(((int)this.b));
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001A\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000B\u001A\u00020\nHÖ\u0001¢\u0006\u0004\b\u000B\u0010\fJ\u0010\u0010\u000E\u001A\u00020\rHÖ\u0001¢\u0006\u0004\b\u000E\u0010\u000FJ\u001A\u0010\u0012\u001A\u00020\u00022\b\u0010\u0011\u001A\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001A\u00020\rHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000FJ \u0010\u0019\u001A\u00020\u00182\u0006\u0010\u0016\u001A\u00020\u00152\u0006\u0010\u0017\u001A\u00020\rHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001AR\u001A\u0010\u0003\u001A\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001B\u0010\u001C\u001A\u0004\b\u0003\u0010\u0007¨\u0006\u001D"}, d2 = {"Lnet/daum/mf/login/ui/DaumLoginBridgeUiMode$ShowLoginInfo;", "Lnet/daum/mf/login/ui/DaumLoginBridgeUiMode;", "", "isRestored", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lnet/daum/mf/login/ui/DaumLoginBridgeUiMode$ShowLoginInfo;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "b", "Z", "daum-login-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ShowLoginInfo implements DaumLoginBridgeUiMode {
        public static final Parcelable.Creator CREATOR;
        public final boolean b;

        static {
            ShowLoginInfo.CREATOR = new o();
        }

        public ShowLoginInfo() {
            this(false, 1, null);
        }

        public ShowLoginInfo(boolean z) {
            super();
            this.b = z;
        }

        public ShowLoginInfo(boolean z, int v, s s0) {
            if((v & 1) != 0) {
                z = false;
            }
            this(z);
        }

        @Override  // net.daum.mf.login.ui.DaumLoginBridgeUiMode
        public DaumLoginBridgeUiMode asRestored() {
            return m.asRestored(this);
        }

        public final boolean component1() {
            return this.b;
        }

        public final ShowLoginInfo copy(boolean z) {
            return new ShowLoginInfo(z);
        }

        public static ShowLoginInfo copy$default(ShowLoginInfo daumLoginBridgeUiMode$ShowLoginInfo0, boolean z, int v, Object object0) {
            if((v & 1) != 0) {
                z = daumLoginBridgeUiMode$ShowLoginInfo0.b;
            }
            return daumLoginBridgeUiMode$ShowLoginInfo0.copy(z);
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof ShowLoginInfo ? this.b == ((ShowLoginInfo)object0).b : false;
        }

        @Override
        public int hashCode() {
            return Boolean.hashCode(this.b);
        }

        @Override  // net.daum.mf.login.ui.DaumLoginBridgeUiMode
        public boolean isRestored() {
            return this.b;
        }

        @Override  // net.daum.mf.login.ui.DaumLoginBridgeUiMode
        public void put(r0 r00) {
            m.put(this, r00);
        }

        @Override
        public String toString() {
            return z.l(new StringBuilder("ShowLoginInfo(isRestored="), this.b, ")");
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
            A.checkNotNullParameter(parcel0, "out");
            parcel0.writeInt(((int)this.b));
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001A\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000B\u001A\u00020\nHÖ\u0001¢\u0006\u0004\b\u000B\u0010\fJ\u0010\u0010\u000E\u001A\u00020\rHÖ\u0001¢\u0006\u0004\b\u000E\u0010\u000FJ\u001A\u0010\u0012\u001A\u00020\u00022\b\u0010\u0011\u001A\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001A\u00020\rHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000FJ \u0010\u0019\u001A\u00020\u00182\u0006\u0010\u0016\u001A\u00020\u00152\u0006\u0010\u0017\u001A\u00020\rHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001AR\u001A\u0010\u0003\u001A\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001B\u0010\u001C\u001A\u0004\b\u0003\u0010\u0007¨\u0006\u001D"}, d2 = {"Lnet/daum/mf/login/ui/DaumLoginBridgeUiMode$TryLogin;", "Lnet/daum/mf/login/ui/DaumLoginBridgeUiMode;", "", "isRestored", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lnet/daum/mf/login/ui/DaumLoginBridgeUiMode$TryLogin;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "b", "Z", "daum-login-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class TryLogin implements DaumLoginBridgeUiMode {
        public static final Parcelable.Creator CREATOR;
        public final boolean b;

        static {
            TryLogin.CREATOR = new p();
        }

        public TryLogin() {
            this(false, 1, null);
        }

        public TryLogin(boolean z) {
            super();
            this.b = z;
        }

        public TryLogin(boolean z, int v, s s0) {
            if((v & 1) != 0) {
                z = false;
            }
            this(z);
        }

        @Override  // net.daum.mf.login.ui.DaumLoginBridgeUiMode
        public DaumLoginBridgeUiMode asRestored() {
            return m.asRestored(this);
        }

        public final boolean component1() {
            return this.b;
        }

        public final TryLogin copy(boolean z) {
            return new TryLogin(z);
        }

        public static TryLogin copy$default(TryLogin daumLoginBridgeUiMode$TryLogin0, boolean z, int v, Object object0) {
            if((v & 1) != 0) {
                z = daumLoginBridgeUiMode$TryLogin0.b;
            }
            return daumLoginBridgeUiMode$TryLogin0.copy(z);
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof TryLogin ? this.b == ((TryLogin)object0).b : false;
        }

        @Override
        public int hashCode() {
            return Boolean.hashCode(this.b);
        }

        @Override  // net.daum.mf.login.ui.DaumLoginBridgeUiMode
        public boolean isRestored() {
            return this.b;
        }

        @Override  // net.daum.mf.login.ui.DaumLoginBridgeUiMode
        public void put(r0 r00) {
            m.put(this, r00);
        }

        @Override
        public String toString() {
            return z.l(new StringBuilder("TryLogin(isRestored="), this.b, ")");
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
            A.checkNotNullParameter(parcel0, "out");
            parcel0.writeInt(((int)this.b));
        }
    }

    public static final k Companion;

    static {
        DaumLoginBridgeUiMode.Companion = k.a;
    }

    DaumLoginBridgeUiMode asRestored();

    boolean isRestored();

    void put(r0 arg1);
}

