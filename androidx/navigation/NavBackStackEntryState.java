package androidx.navigation;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.lifecycle.Lifecycle.State;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@SuppressLint({"BanParcelableUsage"})
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000B\b\u0001\u0018\u0000 .2\u00020\u0001:\u0001/B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ/\u0010\u0011\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\f\u001A\u00020\u000B2\u0006\u0010\u000E\u001A\u00020\r2\b\u0010\u0010\u001A\u0004\u0018\u00010\u000F¢\u0006\u0004\b\u0011\u0010\u0012J\u000F\u0010\u0014\u001A\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001F\u0010\u0019\u001A\u00020\u00182\u0006\u0010\u0016\u001A\u00020\u00062\u0006\u0010\u0017\u001A\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001AR\u0017\u0010 \u001A\u00020\u001B8\u0006¢\u0006\f\n\u0004\b\u001C\u0010\u001D\u001A\u0004\b\u001E\u0010\u001FR\u0017\u0010$\u001A\u00020\u00138\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001A\u0004\b#\u0010\u0015R\u0019\u0010*\u001A\u0004\u0018\u00010%8\u0006¢\u0006\f\n\u0004\b&\u0010\'\u001A\u0004\b(\u0010)R\u0017\u0010-\u001A\u00020%8\u0006¢\u0006\f\n\u0004\b+\u0010\'\u001A\u0004\b,\u0010)¨\u00060"}, d2 = {"Landroidx/navigation/NavBackStackEntryState;", "Landroid/os/Parcelable;", "Landroidx/navigation/s;", "entry", "<init>", "(Landroidx/navigation/s;)V", "Landroid/os/Parcel;", "inParcel", "(Landroid/os/Parcel;)V", "Landroid/content/Context;", "context", "Landroidx/navigation/NavDestination;", "destination", "Landroidx/lifecycle/Lifecycle$State;", "hostLifecycleState", "Landroidx/navigation/B;", "viewModel", "instantiate", "(Landroid/content/Context;Landroidx/navigation/NavDestination;Landroidx/lifecycle/Lifecycle$State;Landroidx/navigation/B;)Landroidx/navigation/s;", "", "describeContents", "()I", "parcel", "i", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "", "b", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "id", "c", "I", "getDestinationId", "destinationId", "Landroid/os/Bundle;", "d", "Landroid/os/Bundle;", "getArgs", "()Landroid/os/Bundle;", "args", "e", "getSavedState", "savedState", "Companion", "androidx/navigation/u", "navigation-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class NavBackStackEntryState implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public static final u Companion;
    public final String b;
    public final int c;
    public final Bundle d;
    public final Bundle e;

    static {
        NavBackStackEntryState.Companion = new u(null);
        NavBackStackEntryState.CREATOR = new t();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public NavBackStackEntryState(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "inParcel");
        super();
        String s = parcel0.readString();
        A.checkNotNull(s);
        this.b = s;
        this.c = parcel0.readInt();
        this.d = parcel0.readBundle(NavBackStackEntryState.class.getClassLoader());
        Bundle bundle0 = parcel0.readBundle(NavBackStackEntryState.class.getClassLoader());
        A.checkNotNull(bundle0);
        this.e = bundle0;
    }

    public NavBackStackEntryState(s s0) {
        A.checkNotNullParameter(s0, "entry");
        super();
        this.b = s0.getId();
        this.c = s0.getDestination().getId();
        this.d = s0.getArguments();
        Bundle bundle0 = new Bundle();
        this.e = bundle0;
        s0.saveState(bundle0);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Bundle getArgs() {
        return this.d;
    }

    public final int getDestinationId() {
        return this.c;
    }

    public final String getId() {
        return this.b;
    }

    public final Bundle getSavedState() {
        return this.e;
    }

    public final s instantiate(Context context0, NavDestination navDestination0, Lifecycle.State lifecycle$State0, B b0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(navDestination0, "destination");
        A.checkNotNullParameter(lifecycle$State0, "hostLifecycleState");
        Bundle bundle0 = this.d;
        if(bundle0 != null) {
            bundle0.setClassLoader(context0.getClassLoader());
            return s.Companion.create(context0, navDestination0, bundle0, lifecycle$State0, b0, this.b, this.e);
        }
        return s.Companion.create(context0, navDestination0, null, lifecycle$State0, b0, this.b, this.e);
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "parcel");
        parcel0.writeString(this.b);
        parcel0.writeInt(this.c);
        parcel0.writeBundle(this.d);
        parcel0.writeBundle(this.e);
    }
}

