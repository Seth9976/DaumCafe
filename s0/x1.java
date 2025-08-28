package s0;

import android.app.RemoteInput;
import android.content.Intent;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public final class x1 {
    public static final int EDIT_CHOICES_BEFORE_SENDING_AUTO = 0;
    public static final int EDIT_CHOICES_BEFORE_SENDING_DISABLED = 1;
    public static final int EDIT_CHOICES_BEFORE_SENDING_ENABLED = 2;
    public static final String EXTRA_RESULTS_DATA = "android.remoteinput.resultsData";
    public static final String RESULTS_CLIP_LABEL = "android.remoteinput.results";
    public static final int SOURCE_CHOICE = 1;
    public static final int SOURCE_FREE_FORM_INPUT;
    public final String a;
    public final CharSequence b;
    public final CharSequence[] c;
    public final boolean d;
    public final int e;
    public final Bundle f;
    public final HashSet g;

    public x1(String s, CharSequence charSequence0, CharSequence[] arr_charSequence, boolean z, int v, Bundle bundle0, HashSet hashSet0) {
        super();
        this.a = s;
        this.b = charSequence0;
        this.c = arr_charSequence;
        this.d = z;
        this.e = v;
        this.f = bundle0;
        this.g = hashSet0;
        if(this.getEditChoicesBeforeSending() == 2 && !this.getAllowFreeFormInput()) {
            throw new IllegalArgumentException("setEditChoicesBeforeSending requires setAllowFreeFormInput");
        }
    }

    public static void addDataResultToIntent(x1 x10, Intent intent0, Map map0) {
        t1.a(x10, intent0, map0);
    }

    public static void addResultsToIntent(x1[] arr_x1, Intent intent0, Bundle bundle0) {
        RemoteInput[] arr_remoteInput;
        if(arr_x1 == null) {
            arr_remoteInput = null;
        }
        else {
            RemoteInput[] arr_remoteInput1 = new RemoteInput[arr_x1.length];
            for(int v = 0; v < arr_x1.length; ++v) {
                arr_remoteInput1[v] = s1.fromCompat(arr_x1[v]);
            }
            arr_remoteInput = arr_remoteInput1;
        }
        s1.a(arr_remoteInput, intent0, bundle0);
    }

    public boolean getAllowFreeFormInput() {
        return this.d;
    }

    public Set getAllowedDataTypes() {
        return this.g;
    }

    public CharSequence[] getChoices() {
        return this.c;
    }

    public static Map getDataResultsFromIntent(Intent intent0, String s) {
        return t1.c(intent0, s);
    }

    public int getEditChoicesBeforeSending() {
        return this.e;
    }

    public Bundle getExtras() {
        return this.f;
    }

    public CharSequence getLabel() {
        return this.b;
    }

    public String getResultKey() {
        return this.a;
    }

    public static Bundle getResultsFromIntent(Intent intent0) {
        return s1.b(intent0);
    }

    public static int getResultsSource(Intent intent0) {
        return u1.a(intent0);
    }

    // 去混淆评级： 低(30)
    public boolean isDataOnly() {
        return !this.getAllowFreeFormInput() && (this.getChoices() == null || this.getChoices().length == 0) && this.getAllowedDataTypes() != null && !this.getAllowedDataTypes().isEmpty();
    }

    public static void setResultsSource(Intent intent0, int v) {
        u1.b(intent0, v);
    }
}

