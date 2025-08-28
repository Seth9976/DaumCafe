package com.google.android.gms.common.internal.safeparcel;

import android.os.Parcel;

public class SafeParcelReader.ParseException extends RuntimeException {
    public SafeParcelReader.ParseException(String s, Parcel parcel0) {
        super(s + " Parcel: pos=" + parcel0.dataPosition() + " size=" + parcel0.dataSize());
    }
}

