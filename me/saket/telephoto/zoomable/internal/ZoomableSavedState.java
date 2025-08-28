package me.saket.telephoto.zoomable.internal;

import O.i;
import O.j;
import O.r;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.ui.layout.V0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import me.saket.telephoto.zoomable.b;
import me.saket.telephoto.zoomable.f;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0081\b\u0018\u00002\u00060\u0001j\u0002`\u0002B%\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\n\u001A\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000BJ4\u0010\f\u001A\u00020\u00002\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000F\u001A\u00020\u000EHÖ\u0001¢\u0006\u0004\b\u000F\u0010\u0010J\u0010\u0010\u0012\u001A\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001A\u0010\u0017\u001A\u00020\u00162\b\u0010\u0015\u001A\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001A\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0013J \u0010\u001E\u001A\u00020\u001D2\u0006\u0010\u001B\u001A\u00020\u001A2\u0006\u0010\u001C\u001A\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u001E\u0010\u001F¨\u0006 "}, d2 = {"Lme/saket/telephoto/zoomable/internal/ZoomableSavedState;", "Landroid/os/Parcelable;", "Lme/saket/telephoto/zoomable/internal/AndroidParcelable;", "", "offsetX", "offsetY", "userZoom", "<init>", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)V", "Lme/saket/telephoto/zoomable/f;", "gestureTransformation", "()Lme/saket/telephoto/zoomable/f;", "copy", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)Lme/saket/telephoto/zoomable/internal/ZoomableSavedState;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "zoomable_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ZoomableSavedState implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public final Float b;
    public final Float c;
    public final Float d;

    static {
        ZoomableSavedState.CREATOR = new s();
    }

    public ZoomableSavedState(Float float0, Float float1, Float float2) {
        super();
        this.b = float0;
        this.c = float1;
        this.d = float2;
    }

    public final ZoomableSavedState copy(Float float0, Float float1, Float float2) {
        return new ZoomableSavedState(float0, float1, float2);
    }

    public static ZoomableSavedState copy$default(ZoomableSavedState zoomableSavedState0, Float float0, Float float1, Float float2, int v, Object object0) {
        if((v & 1) != 0) {
            float0 = zoomableSavedState0.b;
        }
        if((v & 2) != 0) {
            float1 = zoomableSavedState0.c;
        }
        if((v & 4) != 0) {
            float2 = zoomableSavedState0.d;
        }
        return zoomableSavedState0.copy(float0, float1, float2);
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
        if(!(object0 instanceof ZoomableSavedState)) {
            return false;
        }
        if(!A.areEqual(this.b, ((ZoomableSavedState)object0).b)) {
            return false;
        }
        return A.areEqual(this.c, ((ZoomableSavedState)object0).c) ? A.areEqual(this.d, ((ZoomableSavedState)object0).d) : false;
    }

    public final f gestureTransformation() {
        Float float0 = this.b;
        if(float0 != null) {
            float f = (float)float0;
            Float float1 = this.c;
            if(float1 != null) {
                return this.d == null ? null : new f(j.Offset(f, ((float)float1)), new b(V0.ScaleFactor(0.0f, 0.0f), ((float)this.d), null), i.Companion.getZero-F1C5BW0(), r.Companion.getZero-NH-jbRc(), null);
            }
        }
        return null;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.b == null ? 0 : this.b.hashCode();
        int v2 = this.c == null ? 0 : this.c.hashCode();
        Float float0 = this.d;
        if(float0 != null) {
            v = float0.hashCode();
        }
        return (v1 * 0x1F + v2) * 0x1F + v;
    }

    @Override
    public String toString() {
        return "ZoomableSavedState(offsetX=" + this.b + ", offsetY=" + this.c + ", userZoom=" + this.d + ")";
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        Float float0 = this.b;
        if(float0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            parcel0.writeFloat(((float)float0));
        }
        Float float1 = this.c;
        if(float1 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            parcel0.writeFloat(((float)float1));
        }
        Float float2 = this.d;
        if(float2 == null) {
            parcel0.writeInt(0);
            return;
        }
        parcel0.writeInt(1);
        parcel0.writeFloat(((float)float2));
    }
}

