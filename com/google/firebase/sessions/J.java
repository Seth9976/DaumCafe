package com.google.firebase.sessions;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class j {
    public final DataCollectionState a;
    public final DataCollectionState b;
    public final double c;

    public j() {
        this(null, null, 0.0, 7, null);
    }

    public j(DataCollectionState dataCollectionState0, DataCollectionState dataCollectionState1, double f) {
        A.checkNotNullParameter(dataCollectionState0, "performance");
        A.checkNotNullParameter(dataCollectionState1, "crashlytics");
        super();
        this.a = dataCollectionState0;
        this.b = dataCollectionState1;
        this.c = f;
    }

    public j(DataCollectionState dataCollectionState0, DataCollectionState dataCollectionState1, double f, int v, s s0) {
        if((v & 1) != 0) {
            dataCollectionState0 = DataCollectionState.COLLECTION_SDK_NOT_INSTALLED;
        }
        if((v & 2) != 0) {
            dataCollectionState1 = DataCollectionState.COLLECTION_SDK_NOT_INSTALLED;
        }
        if((v & 4) != 0) {
            f = 1.0;
        }
        this(dataCollectionState0, dataCollectionState1, f);
    }

    public final DataCollectionState component1() {
        return this.a;
    }

    public final DataCollectionState component2() {
        return this.b;
    }

    public final double component3() {
        return this.c;
    }

    public final j copy(DataCollectionState dataCollectionState0, DataCollectionState dataCollectionState1, double f) {
        A.checkNotNullParameter(dataCollectionState0, "performance");
        A.checkNotNullParameter(dataCollectionState1, "crashlytics");
        return new j(dataCollectionState0, dataCollectionState1, f);
    }

    public static j copy$default(j j0, DataCollectionState dataCollectionState0, DataCollectionState dataCollectionState1, double f, int v, Object object0) {
        if((v & 1) != 0) {
            dataCollectionState0 = j0.a;
        }
        if((v & 2) != 0) {
            dataCollectionState1 = j0.b;
        }
        if((v & 4) != 0) {
            f = j0.c;
        }
        return j0.copy(dataCollectionState0, dataCollectionState1, f);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof j)) {
            return false;
        }
        if(this.a != ((j)object0).a) {
            return false;
        }
        return this.b == ((j)object0).b ? A.areEqual(this.c, ((j)object0).c) : false;
    }

    public final DataCollectionState getCrashlytics() {
        return this.b;
    }

    public final DataCollectionState getPerformance() {
        return this.a;
    }

    public final double getSessionSamplingRate() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return Double.hashCode(this.c) + (this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        return "DataCollectionStatus(performance=" + this.a + ", crashlytics=" + this.b + ", sessionSamplingRate=" + this.c + ')';
    }
}

