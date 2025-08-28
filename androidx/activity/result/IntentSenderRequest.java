package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@SuppressLint({"BanParcelableUsage"})
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0002#$B1\b\u0000\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006\u0012\b\b\u0002\u0010\b\u001A\u00020\u0006¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0010\u0012\u0006\u0010\f\u001A\u00020\u000B¢\u0006\u0004\b\t\u0010\rJ\u000F\u0010\u000E\u001A\u00020\u0006H\u0016¢\u0006\u0004\b\u000E\u0010\u000FJ\u001F\u0010\u0013\u001A\u00020\u00122\u0006\u0010\u0010\u001A\u00020\u000B2\u0006\u0010\u0011\u001A\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001A\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001A\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001A\u001A\u0004\b\u001B\u0010\u001CR\u0017\u0010\u0007\u001A\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001D\u0010\u001E\u001A\u0004\b\u001F\u0010\u000FR\u0017\u0010\b\u001A\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010\u001E\u001A\u0004\b!\u0010\u000F¨\u0006%"}, d2 = {"Landroidx/activity/result/IntentSenderRequest;", "Landroid/os/Parcelable;", "Landroid/content/IntentSender;", "intentSender", "Landroid/content/Intent;", "fillInIntent", "", "flagsMask", "flagsValues", "<init>", "(Landroid/content/IntentSender;Landroid/content/Intent;II)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "describeContents", "()I", "dest", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "b", "Landroid/content/IntentSender;", "getIntentSender", "()Landroid/content/IntentSender;", "c", "Landroid/content/Intent;", "getFillInIntent", "()Landroid/content/Intent;", "d", "I", "getFlagsMask", "e", "getFlagsValues", "Companion", "androidx/activity/result/o", "androidx/activity/result/q", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class IntentSenderRequest implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public static final q Companion;
    public final IntentSender b;
    public final Intent c;
    public final int d;
    public final int e;

    static {
        IntentSenderRequest.Companion = new q(null);
        IntentSenderRequest.CREATOR = new p();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public IntentSenderRequest(IntentSender intentSender0, Intent intent0, int v, int v1) {
        A.checkNotNullParameter(intentSender0, "intentSender");
        super();
        this.b = intentSender0;
        this.c = intent0;
        this.d = v;
        this.e = v1;
    }

    public IntentSenderRequest(IntentSender intentSender0, Intent intent0, int v, int v1, int v2, s s0) {
        if((v2 & 2) != 0) {
            intent0 = null;
        }
        if((v2 & 4) != 0) {
            v = 0;
        }
        if((v2 & 8) != 0) {
            v1 = 0;
        }
        this(intentSender0, intent0, v, v1);
    }

    public IntentSenderRequest(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        Parcelable parcelable0 = parcel0.readParcelable(IntentSender.class.getClassLoader());
        A.checkNotNull(parcelable0);
        this(((IntentSender)parcelable0), ((Intent)parcel0.readParcelable(Intent.class.getClassLoader())), parcel0.readInt(), parcel0.readInt());
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Intent getFillInIntent() {
        return this.c;
    }

    public final int getFlagsMask() {
        return this.d;
    }

    public final int getFlagsValues() {
        return this.e;
    }

    public final IntentSender getIntentSender() {
        return this.b;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeParcelable(this.b, v);
        parcel0.writeParcelable(this.c, v);
        parcel0.writeInt(this.d);
        parcel0.writeInt(this.e);
    }
}

