package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.Lifecycle.State;
import java.util.ArrayList;
import java.util.Map;

@SuppressLint({"BanParcelableUsage"})
final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public final int[] b;
    public final ArrayList c;
    public final int[] d;
    public final int[] e;
    public final int f;
    public final String g;
    public final int h;
    public final int i;
    public final CharSequence j;
    public final int k;
    public final CharSequence l;
    public final ArrayList m;
    public final ArrayList n;
    public final boolean o;

    static {
        BackStackRecordState.CREATOR = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public BackStackRecordState(Parcel parcel0) {
        super();
        this.b = parcel0.createIntArray();
        this.c = parcel0.createStringArrayList();
        this.d = parcel0.createIntArray();
        this.e = parcel0.createIntArray();
        this.f = parcel0.readInt();
        this.g = parcel0.readString();
        this.h = parcel0.readInt();
        this.i = parcel0.readInt();
        Parcelable.Creator parcelable$Creator0 = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.j = (CharSequence)parcelable$Creator0.createFromParcel(parcel0);
        this.k = parcel0.readInt();
        this.l = (CharSequence)parcelable$Creator0.createFromParcel(parcel0);
        this.m = parcel0.createStringArrayList();
        this.n = parcel0.createStringArrayList();
        this.o = parcel0.readInt() != 0;
    }

    public BackStackRecordState(a a0) {
        super();
        int v = a0.c.size();
        this.b = new int[v * 6];
        if(!a0.i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.c = new ArrayList(v);
        this.d = new int[v];
        this.e = new int[v];
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            P0 p00 = (P0)a0.c.get(v1);
            this.b[v2] = p00.a;
            this.c.add((p00.b == null ? null : p00.b.mWho));
            this.b[v2 + 1] = p00.c;
            this.b[v2 + 2] = p00.d;
            this.b[v2 + 3] = p00.e;
            int v3 = v2 + 5;
            this.b[v2 + 4] = p00.f;
            v2 += 6;
            this.b[v3] = p00.g;
            this.d[v1] = p00.h.ordinal();
            this.e[v1] = p00.i.ordinal();
        }
        this.f = a0.h;
        this.g = a0.k;
        this.h = a0.v;
        this.i = a0.l;
        this.j = a0.m;
        this.k = a0.n;
        this.l = a0.o;
        this.m = a0.p;
        this.n = a0.q;
        this.o = a0.r;
    }

    public final void a(a a0) {
        int v = 0;
        for(int v1 = 0; true; ++v1) {
            int[] arr_v = this.b;
            boolean z = true;
            if(v >= arr_v.length) {
                break;
            }
            P0 p00 = new P0();  // 初始化器: Ljava/lang/Object;-><init>()V
            p00.a = arr_v[v];
            if(A0.isLoggingEnabled(2)) {
                Log.v("FragmentManager", "Instantiate " + a0 + " op #" + v1 + " base fragment #" + arr_v[v + 1]);
            }
            Lifecycle.State[] arr_lifecycle$State = Lifecycle.State.values();
            p00.h = arr_lifecycle$State[this.d[v1]];
            Lifecycle.State[] arr_lifecycle$State1 = Lifecycle.State.values();
            p00.i = arr_lifecycle$State1[this.e[v1]];
            if(arr_v[v + 1] == 0) {
                z = false;
            }
            p00.c = z;
            int v2 = arr_v[v + 2];
            p00.d = v2;
            int v3 = arr_v[v + 3];
            p00.e = v3;
            int v4 = v + 5;
            int v5 = arr_v[v + 4];
            p00.f = v5;
            v += 6;
            int v6 = arr_v[v4];
            p00.g = v6;
            a0.d = v2;
            a0.e = v3;
            a0.f = v5;
            a0.g = v6;
            a0.a(p00);
        }
        a0.h = this.f;
        a0.k = this.g;
        a0.i = true;
        a0.l = this.i;
        a0.m = this.j;
        a0.n = this.k;
        a0.o = this.l;
        a0.p = this.m;
        a0.q = this.n;
        a0.r = this.o;
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public a instantiate(A0 a00) {
        a a0 = new a(a00);
        this.a(a0);
        a0.v = this.h;
        for(int v = 0; true; ++v) {
            ArrayList arrayList0 = this.c;
            if(v >= arrayList0.size()) {
                break;
            }
            String s = (String)arrayList0.get(v);
            if(s != null) {
                P0 p00 = (P0)a0.c.get(v);
                p00.b = a00.c.b(s);
            }
        }
        a0.d(1);
        return a0;
    }

    public a instantiate(A0 a00, Map map0) {
        a a0 = new a(a00);
        this.a(a0);
        for(int v = 0; true; ++v) {
            ArrayList arrayList0 = this.c;
            if(v >= arrayList0.size()) {
                break;
            }
            String s = (String)arrayList0.get(v);
            if(s != null) {
                J j0 = (J)map0.get(s);
                if(j0 == null) {
                    throw new IllegalStateException(androidx.compose.ui.contentcapture.a.t(new StringBuilder("Restoring FragmentTransaction "), this.g, " failed due to missing saved state for Fragment (", s, ")"));
                }
                ((P0)a0.c.get(v)).b = j0;
                continue;
            }
        }
        return a0;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeIntArray(this.b);
        parcel0.writeStringList(this.c);
        parcel0.writeIntArray(this.d);
        parcel0.writeIntArray(this.e);
        parcel0.writeInt(this.f);
        parcel0.writeString(this.g);
        parcel0.writeInt(this.h);
        parcel0.writeInt(this.i);
        TextUtils.writeToParcel(this.j, parcel0, 0);
        parcel0.writeInt(this.k);
        TextUtils.writeToParcel(this.l, parcel0, 0);
        parcel0.writeStringList(this.m);
        parcel0.writeStringList(this.n);
        parcel0.writeInt(((int)this.o));
    }
}

