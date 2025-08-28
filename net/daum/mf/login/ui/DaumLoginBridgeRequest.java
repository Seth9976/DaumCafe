package net.daum.mf.login.ui;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u0000 \u00062\u00020\u0001:\u0004\u0007\b\t\nJ\u0017\u0010\u0004\u001A\u00020\u00022\u0006\u0010\u0003\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\u000B\f\r¨\u0006\u000E"}, d2 = {"Lnet/daum/mf/login/ui/DaumLoginBridgeRequest;", "Landroid/os/Parcelable;", "Landroid/content/Intent;", "intent", "put", "(Landroid/content/Intent;)Landroid/content/Intent;", "Companion", "net/daum/mf/login/ui/f", "Integration", "Login", "MailCreation", "Lnet/daum/mf/login/ui/DaumLoginBridgeRequest$Integration;", "Lnet/daum/mf/login/ui/DaumLoginBridgeRequest$Login;", "Lnet/daum/mf/login/ui/DaumLoginBridgeRequest$MailCreation;", "daum-login-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface DaumLoginBridgeRequest extends Parcelable {
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001A\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001A\u0010\u000B\u001A\u00020\n2\b\u0010\t\u001A\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000B\u0010\fJ\u0010\u0010\r\u001A\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u0007J \u0010\u0012\u001A\u00020\u00112\u0006\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\u0010\u001A\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lnet/daum/mf/login/ui/DaumLoginBridgeRequest$Integration;", "Lnet/daum/mf/login/ui/DaumLoginBridgeRequest;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "daum-login-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Integration implements DaumLoginBridgeRequest {
        public static final Parcelable.Creator CREATOR;
        public static final Integration INSTANCE;

        static {
            Integration.INSTANCE = new Integration();  // 初始化器: Ljava/lang/Object;-><init>()V
            Integration.CREATOR = new h();
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof Integration;
        }

        @Override
        public int hashCode() {
            return 0xD986DBE0;
        }

        @Override  // net.daum.mf.login.ui.DaumLoginBridgeRequest
        public Intent put(Intent intent0) {
            return g.put(this, intent0);
        }

        @Override
        public String toString() {
            return "Integration";
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
            A.checkNotNullParameter(parcel0, "out");
            parcel0.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001A\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001A\u0010\u000B\u001A\u00020\n2\b\u0010\t\u001A\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000B\u0010\fJ\u0010\u0010\r\u001A\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u0007J \u0010\u0012\u001A\u00020\u00112\u0006\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\u0010\u001A\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lnet/daum/mf/login/ui/DaumLoginBridgeRequest$Login;", "Lnet/daum/mf/login/ui/DaumLoginBridgeRequest;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "daum-login-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Login implements DaumLoginBridgeRequest {
        public static final Parcelable.Creator CREATOR;
        public static final Login INSTANCE;

        static {
            Login.INSTANCE = new Login();  // 初始化器: Ljava/lang/Object;-><init>()V
            Login.CREATOR = new i();
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof Login;
        }

        @Override
        public int hashCode() {
            return 0x1FD8CE75;
        }

        @Override  // net.daum.mf.login.ui.DaumLoginBridgeRequest
        public Intent put(Intent intent0) {
            return g.put(this, intent0);
        }

        @Override
        public String toString() {
            return "Login";
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
            A.checkNotNullParameter(parcel0, "out");
            parcel0.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001A\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001A\u0010\u000B\u001A\u00020\n2\b\u0010\t\u001A\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000B\u0010\fJ\u0010\u0010\r\u001A\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u0007J \u0010\u0012\u001A\u00020\u00112\u0006\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\u0010\u001A\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lnet/daum/mf/login/ui/DaumLoginBridgeRequest$MailCreation;", "Lnet/daum/mf/login/ui/DaumLoginBridgeRequest;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "daum-login-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class MailCreation implements DaumLoginBridgeRequest {
        public static final Parcelable.Creator CREATOR;
        public static final MailCreation INSTANCE;

        static {
            MailCreation.INSTANCE = new MailCreation();  // 初始化器: Ljava/lang/Object;-><init>()V
            MailCreation.CREATOR = new j();
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof MailCreation;
        }

        @Override
        public int hashCode() {
            return 0xDF578D2A;
        }

        @Override  // net.daum.mf.login.ui.DaumLoginBridgeRequest
        public Intent put(Intent intent0) {
            return g.put(this, intent0);
        }

        @Override
        public String toString() {
            return "MailCreation";
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
            A.checkNotNullParameter(parcel0, "out");
            parcel0.writeInt(1);
        }
    }

    public static final f Companion;

    static {
        DaumLoginBridgeRequest.Companion = f.a;
    }

    Intent put(Intent arg1);
}

