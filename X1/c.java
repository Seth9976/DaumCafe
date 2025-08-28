package x1;

import android.adservices.measurement.DeletionRequest.Builder;
import android.adservices.measurement.WebSourceParams.Builder;
import android.adservices.measurement.WebSourceRegistrationRequest.Builder;
import android.adservices.measurement.WebTriggerRegistrationRequest.Builder;
import android.net.Uri;
import java.util.ArrayList;

public abstract class c {
    public static DeletionRequest.Builder a() {
        return new DeletionRequest.Builder();
    }

    public static WebSourceParams.Builder f(Uri uri0) {
        return new WebSourceParams.Builder(uri0);
    }

    public static WebSourceRegistrationRequest.Builder g(ArrayList arrayList0, Uri uri0) {
        return new WebSourceRegistrationRequest.Builder(arrayList0, uri0);
    }

    public static WebTriggerRegistrationRequest.Builder h(ArrayList arrayList0, Uri uri0) {
        return new WebTriggerRegistrationRequest.Builder(arrayList0, uri0);
    }

    public static void i() {
    }

    public static void n() {
    }

    public static void o() {
    }
}

