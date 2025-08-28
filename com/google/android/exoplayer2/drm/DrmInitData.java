package com.google.android.exoplayer2.drm;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.compose.animation.j0;
import j4.Y;
import j4.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import r3.k;
import w3.m;

public final class DrmInitData implements Parcelable, Comparator {
    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator CREATOR;
        public int b;
        public final UUID c;
        public final byte[] data;
        public final String licenseServerUrl;
        public final String mimeType;

        static {
            SchemeData.CREATOR = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
        }

        public SchemeData(Parcel parcel0) {
            super();
            this.c = new UUID(parcel0.readLong(), parcel0.readLong());
            this.licenseServerUrl = parcel0.readString();
            this.mimeType = (String)Y.castNonNull(parcel0.readString());
            this.data = parcel0.createByteArray();
        }

        public SchemeData(UUID uUID0, String s, String s1, byte[] arr_b) {
            super();
            this.c = (UUID)a.checkNotNull(uUID0);
            this.licenseServerUrl = s;
            this.mimeType = (String)a.checkNotNull(s1);
            this.data = arr_b;
        }

        public SchemeData(UUID uUID0, String s, byte[] arr_b) {
            this(uUID0, null, s, arr_b);
        }

        // 去混淆评级： 低(30)
        public boolean canReplace(SchemeData drmInitData$SchemeData0) {
            return this.hasData() && !drmInitData$SchemeData0.hasData() && this.matches(drmInitData$SchemeData0.c);
        }

        public SchemeData copyWithData(byte[] arr_b) {
            return new SchemeData(this.c, this.licenseServerUrl, this.mimeType, arr_b);
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            if(!(object0 instanceof SchemeData)) {
                return false;
            }
            return object0 == this ? true : Y.areEqual(this.licenseServerUrl, ((SchemeData)object0).licenseServerUrl) && Y.areEqual(this.mimeType, ((SchemeData)object0).mimeType) && Y.areEqual(this.c, ((SchemeData)object0).c) && Arrays.equals(this.data, ((SchemeData)object0).data);
        }

        public boolean hasData() {
            return this.data != null;
        }

        @Override
        public int hashCode() {
            if(this.b == 0) {
                this.b = Arrays.hashCode(this.data) + j0.e((this.c.hashCode() * 0x1F + (this.licenseServerUrl == null ? 0 : this.licenseServerUrl.hashCode())) * 0x1F, 0x1F, this.mimeType);
            }
            return this.b;
        }

        // 去混淆评级： 低(20)
        public boolean matches(UUID uUID0) {
            return k.UUID_NIL.equals(this.c) || uUID0.equals(this.c);
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
            parcel0.writeLong(this.c.getMostSignificantBits());
            parcel0.writeLong(this.c.getLeastSignificantBits());
            parcel0.writeString(this.licenseServerUrl);
            parcel0.writeString(this.mimeType);
            parcel0.writeByteArray(this.data);
        }
    }

    public static final Parcelable.Creator CREATOR;
    public final SchemeData[] b;
    public int c;
    public final int schemeDataCount;
    public final String schemeType;

    static {
        DrmInitData.CREATOR = new m();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public DrmInitData(Parcel parcel0) {
        super();
        this.schemeType = parcel0.readString();
        SchemeData[] arr_drmInitData$SchemeData = (SchemeData[])Y.castNonNull(parcel0.createTypedArray(SchemeData.CREATOR));
        this.b = arr_drmInitData$SchemeData;
        this.schemeDataCount = arr_drmInitData$SchemeData.length;
    }

    public DrmInitData(String s, List list0) {
        this(s, false, ((SchemeData[])list0.toArray(new SchemeData[0])));
    }

    public DrmInitData(String s, boolean z, SchemeData[] arr_drmInitData$SchemeData) {
        super();
        this.schemeType = s;
        if(z) {
            arr_drmInitData$SchemeData = (SchemeData[])arr_drmInitData$SchemeData.clone();
        }
        this.b = arr_drmInitData$SchemeData;
        this.schemeDataCount = arr_drmInitData$SchemeData.length;
        Arrays.sort(arr_drmInitData$SchemeData, this);
    }

    public DrmInitData(String s, SchemeData[] arr_drmInitData$SchemeData) {
        this(s, true, arr_drmInitData$SchemeData);
    }

    public DrmInitData(List list0) {
        this(null, false, ((SchemeData[])list0.toArray(new SchemeData[0])));
    }

    public DrmInitData(SchemeData[] arr_drmInitData$SchemeData) {
        this(null, arr_drmInitData$SchemeData);
    }

    public int compare(SchemeData drmInitData$SchemeData0, SchemeData drmInitData$SchemeData1) {
        UUID uUID0 = k.UUID_NIL;
        if(uUID0.equals(drmInitData$SchemeData0.c)) {
            return uUID0.equals(drmInitData$SchemeData1.c) ? 0 : 1;
        }
        return drmInitData$SchemeData0.c.compareTo(drmInitData$SchemeData1.c);
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.compare(((SchemeData)object0), ((SchemeData)object1));
    }

    // 去混淆评级： 低(20)
    public DrmInitData copyWithSchemeType(String s) {
        return Y.areEqual(this.schemeType, s) ? this : new DrmInitData(s, false, this.b);
    }

    public static DrmInitData createSessionCreationData(DrmInitData drmInitData0, DrmInitData drmInitData1) {
        String s;
        ArrayList arrayList0 = new ArrayList();
        if(drmInitData0 == null) {
            s = null;
        }
        else {
            s = drmInitData0.schemeType;
            SchemeData[] arr_drmInitData$SchemeData = drmInitData0.b;
            for(int v = 0; v < arr_drmInitData$SchemeData.length; ++v) {
                SchemeData drmInitData$SchemeData0 = arr_drmInitData$SchemeData[v];
                if(drmInitData$SchemeData0.hasData()) {
                    arrayList0.add(drmInitData$SchemeData0);
                }
            }
        }
        if(drmInitData1 != null) {
            if(s == null) {
                s = drmInitData1.schemeType;
            }
            int v1 = arrayList0.size();
            SchemeData[] arr_drmInitData$SchemeData1 = drmInitData1.b;
            int v2 = 0;
            while(v2 < arr_drmInitData$SchemeData1.length) {
                SchemeData drmInitData$SchemeData1 = arr_drmInitData$SchemeData1[v2];
                if(drmInitData$SchemeData1.hasData()) {
                    int v3 = 0;
                    while(true) {
                        if(v3 < v1) {
                            if(((SchemeData)arrayList0.get(v3)).c.equals(drmInitData$SchemeData1.c)) {
                                break;
                            }
                            else {
                                ++v3;
                                continue;
                            }
                        }
                        arrayList0.add(drmInitData$SchemeData1);
                        break;
                    }
                }
                ++v2;
            }
        }
        return arrayList0.isEmpty() ? null : new DrmInitData(s, arrayList0);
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
        if(object0 != null) {
            Class class0 = object0.getClass();
            return DrmInitData.class == class0 && (Y.areEqual(this.schemeType, ((DrmInitData)object0).schemeType) && Arrays.equals(this.b, ((DrmInitData)object0).b));
        }
        return false;
    }

    public SchemeData get(int v) {
        return this.b[v];
    }

    @Deprecated
    public SchemeData get(UUID uUID0) {
        SchemeData[] arr_drmInitData$SchemeData = this.b;
        for(int v = 0; v < arr_drmInitData$SchemeData.length; ++v) {
            SchemeData drmInitData$SchemeData0 = arr_drmInitData$SchemeData[v];
            if(drmInitData$SchemeData0.matches(uUID0)) {
                return drmInitData$SchemeData0;
            }
        }
        return null;
    }

    @Override
    public int hashCode() {
        if(this.c == 0) {
            this.c = (this.schemeType == null ? 0 : this.schemeType.hashCode()) * 0x1F + Arrays.hashCode(this.b);
        }
        return this.c;
    }

    public DrmInitData merge(DrmInitData drmInitData0) {
        a.checkState(this.schemeType == null || (drmInitData0.schemeType == null || TextUtils.equals(this.schemeType, drmInitData0.schemeType)));
        return new DrmInitData((this.schemeType == null ? drmInitData0.schemeType : this.schemeType), ((SchemeData[])Y.nullSafeArrayConcatenation(this.b, drmInitData0.b)));
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.schemeType);
        parcel0.writeTypedArray(this.b, 0);
    }
}

