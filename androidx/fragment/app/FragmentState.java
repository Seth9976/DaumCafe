package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.lifecycle.Lifecycle.State;

@SuppressLint({"BanParcelableUsage"})
final class FragmentState implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public final String b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final int g;
    public final String h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final int m;
    public final String n;
    public final int o;
    public final boolean p;

    static {
        FragmentState.CREATOR = new K0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public FragmentState(Parcel parcel0) {
        super();
        this.b = parcel0.readString();
        this.c = parcel0.readString();
        boolean z = false;
        this.d = parcel0.readInt() != 0;
        this.e = parcel0.readInt() != 0;
        this.f = parcel0.readInt();
        this.g = parcel0.readInt();
        this.h = parcel0.readString();
        this.i = parcel0.readInt() != 0;
        this.j = parcel0.readInt() != 0;
        this.k = parcel0.readInt() != 0;
        this.l = parcel0.readInt() != 0;
        this.m = parcel0.readInt();
        this.n = parcel0.readString();
        this.o = parcel0.readInt();
        if(parcel0.readInt() != 0) {
            z = true;
        }
        this.p = z;
    }

    public FragmentState(J j0) {
        super();
        this.b = j0.getClass().getName();
        this.c = j0.mWho;
        this.d = j0.mFromLayout;
        this.e = j0.mInDynamicContainer;
        this.f = j0.mFragmentId;
        this.g = j0.mContainerId;
        this.h = j0.mTag;
        this.i = j0.mRetainInstance;
        this.j = j0.mRemoving;
        this.k = j0.mDetached;
        this.l = j0.mHidden;
        this.m = j0.mMaxState.ordinal();
        this.n = j0.mTargetWho;
        this.o = j0.mTargetRequestCode;
        this.p = j0.mUserVisibleHint;
    }

    public final J a(V v0, ClassLoader classLoader0) {
        J j0 = v0.instantiate(classLoader0, this.b);
        j0.mWho = this.c;
        j0.mFromLayout = this.d;
        j0.mInDynamicContainer = this.e;
        j0.mRestored = true;
        j0.mFragmentId = this.f;
        j0.mContainerId = this.g;
        j0.mTag = this.h;
        j0.mRetainInstance = this.i;
        j0.mRemoving = this.j;
        j0.mDetached = this.k;
        j0.mHidden = this.l;
        Lifecycle.State[] arr_lifecycle$State = Lifecycle.State.values();
        j0.mMaxState = arr_lifecycle$State[this.m];
        j0.mTargetWho = this.n;
        j0.mTargetRequestCode = this.o;
        j0.mUserVisibleHint = this.p;
        return j0;
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder(0x80);
        stringBuilder0.append("FragmentState{");
        stringBuilder0.append(this.b);
        stringBuilder0.append(" (");
        stringBuilder0.append(this.c);
        stringBuilder0.append(")}:");
        if(this.d) {
            stringBuilder0.append(" fromLayout");
        }
        if(this.e) {
            stringBuilder0.append(" dynamicContainer");
        }
        int v = this.g;
        if(v != 0) {
            stringBuilder0.append(" id=0x");
            stringBuilder0.append(Integer.toHexString(v));
        }
        String s = this.h;
        if(s != null && !s.isEmpty()) {
            stringBuilder0.append(" tag=");
            stringBuilder0.append(s);
        }
        if(this.i) {
            stringBuilder0.append(" retainInstance");
        }
        if(this.j) {
            stringBuilder0.append(" removing");
        }
        if(this.k) {
            stringBuilder0.append(" detached");
        }
        if(this.l) {
            stringBuilder0.append(" hidden");
        }
        String s1 = this.n;
        if(s1 != null) {
            stringBuilder0.append(" targetWho=");
            stringBuilder0.append(s1);
            stringBuilder0.append(" targetRequestCode=");
            stringBuilder0.append(this.o);
        }
        if(this.p) {
            stringBuilder0.append(" userVisibleHint");
        }
        return stringBuilder0.toString();
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.b);
        parcel0.writeString(this.c);
        parcel0.writeInt(((int)this.d));
        parcel0.writeInt(((int)this.e));
        parcel0.writeInt(this.f);
        parcel0.writeInt(this.g);
        parcel0.writeString(this.h);
        parcel0.writeInt(((int)this.i));
        parcel0.writeInt(((int)this.j));
        parcel0.writeInt(((int)this.k));
        parcel0.writeInt(((int)this.l));
        parcel0.writeInt(this.m);
        parcel0.writeString(this.n);
        parcel0.writeInt(this.o);
        parcel0.writeInt(((int)this.p));
    }
}

