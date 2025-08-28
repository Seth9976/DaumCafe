package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@SuppressLint({"BanParcelableUsage"})
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000E\b\u0007\u0018\u0000 \u001C2\u00020\u0001:\u0001\u001DB\u0019\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0010\u0012\u0006\u0010\t\u001A\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u000F\u0010\f\u001A\u00020\u000BH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001F\u0010\u0011\u001A\u00020\u00102\u0006\u0010\u000E\u001A\u00020\b2\u0006\u0010\u000F\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000F\u0010\u0013\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001A\u0004\b\u0017\u0010\u0014R\u0019\u0010\u0005\u001A\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001A\u0004\b\u001A\u0010\u001B¨\u0006\u001E"}, d2 = {"Landroidx/activity/result/ActivityResult;", "Landroid/os/Parcelable;", "", "resultCode", "Landroid/content/Intent;", "data", "<init>", "(ILandroid/content/Intent;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "toString", "()Ljava/lang/String;", "dest", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "b", "I", "getResultCode", "c", "Landroid/content/Intent;", "getData", "()Landroid/content/Intent;", "Companion", "androidx/activity/result/b", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class ActivityResult implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public static final b Companion;
    public final int b;
    public final Intent c;

    static {
        ActivityResult.Companion = new b(null);
        ActivityResult.CREATOR = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public ActivityResult(int v, Intent intent0) {
        super();
        this.b = v;
        this.c = intent0;
    }

    public ActivityResult(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        this(parcel0.readInt(), (parcel0.readInt() == 0 ? null : ((Intent)Intent.CREATOR.createFromParcel(parcel0))));
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Intent getData() {
        return this.c;
    }

    public final int getResultCode() {
        return this.b;
    }

    public static final String resultCodeToString(int v) {
        return ActivityResult.Companion.resultCodeToString(v);
    }

    @Override
    public String toString() {
        return "ActivityResult{resultCode=" + ActivityResult.Companion.resultCodeToString(this.b) + ", data=" + this.c + '}';
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeInt(this.b);
        Intent intent0 = this.c;
        parcel0.writeInt((intent0 == null ? 0 : 1));
        if(intent0 != null) {
            intent0.writeToParcel(parcel0, v);
        }
    }
}

