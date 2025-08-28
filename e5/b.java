package E5;

import com.google.firebase.analytics.FirebaseAnalytics.ConsentStatus;
import com.google.firebase.analytics.FirebaseAnalytics.ConsentType;
import java.util.LinkedHashMap;
import java.util.Map;

public final class b {
    public ConsentStatus a;
    public ConsentStatus b;

    public b() {
        super();
    }

    public final Map asMap() {
        Map map0 = new LinkedHashMap();
        ConsentStatus firebaseAnalytics$ConsentStatus0 = this.a;
        if(firebaseAnalytics$ConsentStatus0 != null) {
            map0.put(ConsentType.AD_STORAGE, firebaseAnalytics$ConsentStatus0);
        }
        ConsentStatus firebaseAnalytics$ConsentStatus1 = this.b;
        if(firebaseAnalytics$ConsentStatus1 != null) {
            map0.put(ConsentType.ANALYTICS_STORAGE, firebaseAnalytics$ConsentStatus1);
        }
        return map0;
    }

    public final ConsentStatus getAdStorage() {
        return this.a;
    }

    public final ConsentStatus getAnalyticsStorage() {
        return this.b;
    }

    public final void setAdStorage(ConsentStatus firebaseAnalytics$ConsentStatus0) {
        this.a = firebaseAnalytics$ConsentStatus0;
    }

    public final void setAnalyticsStorage(ConsentStatus firebaseAnalytics$ConsentStatus0) {
        this.b = firebaseAnalytics$ConsentStatus0;
    }
}

