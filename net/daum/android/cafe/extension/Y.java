package net.daum.android.cafe.extension;

import android.content.Intent;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.os.e;
import java.io.Serializable;
import kotlin.jvm.internal.A;
import u0.m;

public abstract class y {
    public static final Parcelable getParcelableCompat(Bundle bundle0, String s, Class class0) {
        A.checkNotNullParameter(bundle0, "<this>");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(class0, "clazz");
        return (Parcelable)e.getParcelable(bundle0, s, class0);
    }

    public static final Parcelable getParcelableExtraCompat(Intent intent0, String s, Class class0) {
        A.checkNotNullParameter(intent0, "<this>");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(class0, "clazz");
        return (Parcelable)m.getParcelableExtra(intent0, s, class0);
    }

    public static final Serializable getSerializableCompat(Bundle bundle0, String s, Class class0) {
        A.checkNotNullParameter(bundle0, "<this>");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(class0, "clazz");
        if(Build.VERSION.SDK_INT >= 34) {
            return bundle0.getSerializable(s, class0);
        }
        Serializable serializable0 = bundle0.getSerializable(s);
        return serializable0 == null ? null : serializable0;
    }

    public static final Serializable getSerializableExtraCompat(Intent intent0, String s, Class class0) {
        A.checkNotNullParameter(intent0, "<this>");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(class0, "clazz");
        if(Build.VERSION.SDK_INT >= 34) {
            return intent0.getSerializableExtra(s, class0);
        }
        Serializable serializable0 = intent0.getSerializableExtra(s);
        return serializable0 == null ? null : serializable0;
    }

    public static final Parcelable requireParcelableCompat(Bundle bundle0, String s, Class class0) {
        A.checkNotNullParameter(bundle0, "<this>");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(class0, "clazz");
        Parcelable parcelable0 = y.getParcelableCompat(bundle0, s, class0);
        A.checkNotNull(parcelable0, "null cannot be cast to non-null type T of net.daum.android.cafe.extension.IntentKt.requireParcelableCompat");
        return parcelable0;
    }

    public static final Parcelable requireParcelableExtraCompat(Intent intent0, String s, Class class0) {
        A.checkNotNullParameter(intent0, "<this>");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(class0, "clazz");
        Parcelable parcelable0 = y.getParcelableExtraCompat(intent0, s, class0);
        A.checkNotNull(parcelable0, "null cannot be cast to non-null type T of net.daum.android.cafe.extension.IntentKt.requireParcelableExtraCompat");
        return parcelable0;
    }

    public static final Serializable requireSerializableCompat(Bundle bundle0, String s, Class class0) {
        A.checkNotNullParameter(bundle0, "<this>");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(class0, "clazz");
        Serializable serializable0 = y.getSerializableCompat(bundle0, s, class0);
        A.checkNotNull(serializable0, "null cannot be cast to non-null type T of net.daum.android.cafe.extension.IntentKt.requireSerializableCompat");
        return serializable0;
    }

    public static final Serializable requireSerializableExtraCompat(Intent intent0, String s, Class class0) {
        A.checkNotNullParameter(intent0, "<this>");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(class0, "clazz");
        Serializable serializable0 = y.getSerializableExtraCompat(intent0, s, class0);
        A.checkNotNull(serializable0, "null cannot be cast to non-null type T of net.daum.android.cafe.extension.IntentKt.requireSerializableExtraCompat");
        return serializable0;
    }
}

