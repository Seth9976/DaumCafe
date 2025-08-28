package V0;

import D0.h;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.util.Log;
import androidx.core.util.l;
import java.util.ArrayList;
import java.util.Collections;

public final class d {
    public final e a;

    public d(e e0) {
        super();
        if(e0 == null) {
            e0 = new g();
        }
        this.a = e0;
    }

    public m create(Context context0) {
        h h0;
        ProviderInfo providerInfo0 = null;
        PackageManager packageManager0 = context0.getPackageManager();
        l.checkNotNull(packageManager0, "Package manager required to locate emoji font provider");
        Intent intent0 = new Intent("androidx.content.action.LOAD_EMOJI_FONT");
        e e0 = this.a;
        for(Object object0: e0.queryIntentContentProviders(packageManager0, intent0, 0)) {
            ProviderInfo providerInfo1 = e0.getProviderInfo(((ResolveInfo)object0));
            if(providerInfo1 != null && (providerInfo1.applicationInfo != null && (providerInfo1.applicationInfo.flags & 1) == 1)) {
                providerInfo0 = providerInfo1;
                break;
            }
        }
        if(providerInfo0 == null) {
            h0 = null;
        }
        else {
            try {
                String s = providerInfo0.authority;
                String s1 = providerInfo0.packageName;
                Signature[] arr_signature = e0.getSigningSignatures(packageManager0, s1);
                ArrayList arrayList0 = new ArrayList();
                for(int v = 0; v < arr_signature.length; ++v) {
                    arrayList0.add(arr_signature[v].toByteArray());
                }
                h0 = new h(s, s1, "emojicompat-emoji-font", Collections.singletonList(arrayList0));
            }
            catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", packageManager$NameNotFoundException0);
                h0 = null;
            }
        }
        return h0 != null ? new N(context0, h0) : null;
    }
}

