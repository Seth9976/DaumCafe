package com.kakao.editortracker;

import android.net.Uri.Builder;
import com.google.common.base.z;
import com.kakao.editortracker.data.Service;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.text.T;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001!B7\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007\u0012\u000E\u0010\b\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t\u0012\u0006\u0010\n\u001A\u00020\u000B¢\u0006\u0002\u0010\fJ\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0005HÆ\u0003J\u000B\u0010\u0018\u001A\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u0019\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\tHÆ\u0003J\t\u0010\u001A\u001A\u00020\u000BHÆ\u0003JE\u0010\u001B\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\b\u0002\u0010\n\u001A\u00020\u000BHÆ\u0001J\u0013\u0010\u001C\u001A\u00020\u000B2\b\u0010\u001D\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001E\u001A\u00020\u001FHÖ\u0001J\t\u0010 \u001A\u00020\u0007HÖ\u0001R\u0019\u0010\b\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\n\u001A\u00020\u000B¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u0011R\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/kakao/editortracker/EditorTrackerConfig;", "", "trackDomain", "Lcom/kakao/editortracker/EditorTrackDomain;", "service", "Lcom/kakao/editortracker/data/Service;", "editorVersion", "", "editorPlugins", "", "isTrackEnabled", "", "(Lcom/kakao/editortracker/EditorTrackDomain;Lcom/kakao/editortracker/data/Service;Ljava/lang/String;Ljava/util/List;Z)V", "getEditorPlugins", "()Ljava/util/List;", "getEditorVersion", "()Ljava/lang/String;", "()Z", "getService", "()Lcom/kakao/editortracker/data/Service;", "getTrackDomain", "()Lcom/kakao/editortracker/EditorTrackDomain;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "Builder", "editortracker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class EditorTrackerConfig {
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000B\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003¢\u0006\u0002\u0010\u0007J\u0006\u0010 \u001A\u00020!R\"\u0010\b\u001A\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\n\u0010\u000B\"\u0004\b\f\u0010\rR\u001C\u0010\u000E\u001A\u0004\u0018\u00010\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000F\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001A\u0010\u0013\u001A\u00020\u0014X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0013\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001A\u0010\u0018\u001A\u00020\u0014X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u000E\u0010\u0004\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0002\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001A\u0010\u001A\u001A\u00020\u001BX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u001C\u0010\u001D\"\u0004\b\u001E\u0010\u001F¨\u0006\""}, d2 = {"Lcom/kakao/editortracker/EditorTrackerConfig$Builder;", "", "serviceKey", "", "serviceDomain", "serviceReferrer", "serviceVersionName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "editorPlugins", "", "getEditorPlugins", "()Ljava/util/List;", "setEditorPlugins", "(Ljava/util/List;)V", "editorVersion", "getEditorVersion", "()Ljava/lang/String;", "setEditorVersion", "(Ljava/lang/String;)V", "isDebugMode", "", "()Z", "setDebugMode", "(Z)V", "isTrackEnabled", "setTrackEnabled", "trackDomain", "Lcom/kakao/editortracker/EditorTrackDomain;", "getTrackDomain", "()Lcom/kakao/editortracker/EditorTrackDomain;", "setTrackDomain", "(Lcom/kakao/editortracker/EditorTrackDomain;)V", "build", "Lcom/kakao/editortracker/EditorTrackerConfig;", "editortracker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Builder {
        private List editorPlugins;
        private String editorVersion;
        private boolean isDebugMode;
        private boolean isTrackEnabled;
        private final String serviceDomain;
        private final String serviceKey;
        private final String serviceReferrer;
        private final String serviceVersionName;
        private EditorTrackDomain trackDomain;

        public Builder(String s, String s1, String s2, String s3) {
            A.checkNotNullParameter(s, "serviceKey");
            A.checkNotNullParameter(s1, "serviceDomain");
            A.checkNotNullParameter(s2, "serviceReferrer");
            A.checkNotNullParameter(s3, "serviceVersionName");
            super();
            this.serviceKey = s;
            this.serviceDomain = s1;
            this.serviceReferrer = s2;
            this.serviceVersionName = s3;
            this.trackDomain = EditorTrackDomain.Companion.from(this.isDebugMode);
            this.isTrackEnabled = true;
        }

        public final EditorTrackerConfig build() {
            EditorTrackDomain editorTrackDomain0 = this.trackDomain;
            String s = this.serviceKey;
            String s1 = this.serviceDomain;
            String s2 = this.serviceReferrer;
            if(T.isBlank(s2)) {
                s2 = new Uri.Builder().scheme("https").authority(this.serviceDomain).toString();
                A.checkNotNullExpressionValue(s2, "toString(...)");
            }
            EditorTrackerConfig editorTrackerConfig0 = new EditorTrackerConfig(editorTrackDomain0, new Service(s, s1, s2, this.serviceKey + "-android-" + this.serviceVersionName), this.editorVersion, this.editorPlugins, this.isTrackEnabled);
            Logger.INSTANCE.setEnabled(this.isDebugMode);
            return editorTrackerConfig0;
        }

        public final List getEditorPlugins() {
            return this.editorPlugins;
        }

        public final String getEditorVersion() {
            return this.editorVersion;
        }

        public final EditorTrackDomain getTrackDomain() {
            return this.trackDomain;
        }

        public final boolean isDebugMode() {
            return this.isDebugMode;
        }

        public final boolean isTrackEnabled() {
            return this.isTrackEnabled;
        }

        public final void setDebugMode(boolean z) {
            this.isDebugMode = z;
        }

        public final void setEditorPlugins(List list0) {
            this.editorPlugins = list0;
        }

        public final void setEditorVersion(String s) {
            this.editorVersion = s;
        }

        public final void setTrackDomain(EditorTrackDomain editorTrackDomain0) {
            A.checkNotNullParameter(editorTrackDomain0, "<set-?>");
            this.trackDomain = editorTrackDomain0;
        }

        public final void setTrackEnabled(boolean z) {
            this.isTrackEnabled = z;
        }
    }

    private final List editorPlugins;
    private final String editorVersion;
    private final boolean isTrackEnabled;
    private final Service service;
    private final EditorTrackDomain trackDomain;

    public EditorTrackerConfig(EditorTrackDomain editorTrackDomain0, Service service0, String s, List list0, boolean z) {
        A.checkNotNullParameter(editorTrackDomain0, "trackDomain");
        A.checkNotNullParameter(service0, "service");
        super();
        this.trackDomain = editorTrackDomain0;
        this.service = service0;
        this.editorVersion = s;
        this.editorPlugins = list0;
        this.isTrackEnabled = z;
    }

    public final EditorTrackDomain component1() {
        return this.trackDomain;
    }

    public final Service component2() {
        return this.service;
    }

    public final String component3() {
        return this.editorVersion;
    }

    public final List component4() {
        return this.editorPlugins;
    }

    public final boolean component5() {
        return this.isTrackEnabled;
    }

    public final EditorTrackerConfig copy(EditorTrackDomain editorTrackDomain0, Service service0, String s, List list0, boolean z) {
        A.checkNotNullParameter(editorTrackDomain0, "trackDomain");
        A.checkNotNullParameter(service0, "service");
        return new EditorTrackerConfig(editorTrackDomain0, service0, s, list0, z);
    }

    public static EditorTrackerConfig copy$default(EditorTrackerConfig editorTrackerConfig0, EditorTrackDomain editorTrackDomain0, Service service0, String s, List list0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            editorTrackDomain0 = editorTrackerConfig0.trackDomain;
        }
        if((v & 2) != 0) {
            service0 = editorTrackerConfig0.service;
        }
        if((v & 4) != 0) {
            s = editorTrackerConfig0.editorVersion;
        }
        if((v & 8) != 0) {
            list0 = editorTrackerConfig0.editorPlugins;
        }
        if((v & 16) != 0) {
            z = editorTrackerConfig0.isTrackEnabled;
        }
        return editorTrackerConfig0.copy(editorTrackDomain0, service0, s, list0, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof EditorTrackerConfig)) {
            return false;
        }
        if(this.trackDomain != ((EditorTrackerConfig)object0).trackDomain) {
            return false;
        }
        if(!A.areEqual(this.service, ((EditorTrackerConfig)object0).service)) {
            return false;
        }
        if(!A.areEqual(this.editorVersion, ((EditorTrackerConfig)object0).editorVersion)) {
            return false;
        }
        return A.areEqual(this.editorPlugins, ((EditorTrackerConfig)object0).editorPlugins) ? this.isTrackEnabled == ((EditorTrackerConfig)object0).isTrackEnabled : false;
    }

    public final List getEditorPlugins() {
        return this.editorPlugins;
    }

    public final String getEditorVersion() {
        return this.editorVersion;
    }

    public final Service getService() {
        return this.service;
    }

    public final EditorTrackDomain getTrackDomain() {
        return this.trackDomain;
    }

    @Override
    public int hashCode() {
        int v = this.trackDomain.hashCode();
        int v1 = this.service.hashCode();
        int v2 = 0;
        int v3 = this.editorVersion == null ? 0 : this.editorVersion.hashCode();
        List list0 = this.editorPlugins;
        if(list0 != null) {
            v2 = list0.hashCode();
        }
        return Boolean.hashCode(this.isTrackEnabled) + (((v1 + v * 0x1F) * 0x1F + v3) * 0x1F + v2) * 0x1F;
    }

    public final boolean isTrackEnabled() {
        return this.isTrackEnabled;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("EditorTrackerConfig(trackDomain=");
        stringBuilder0.append(this.trackDomain);
        stringBuilder0.append(", service=");
        stringBuilder0.append(this.service);
        stringBuilder0.append(", editorVersion=");
        stringBuilder0.append(this.editorVersion);
        stringBuilder0.append(", editorPlugins=");
        stringBuilder0.append(this.editorPlugins);
        stringBuilder0.append(", isTrackEnabled=");
        return z.l(stringBuilder0, this.isTrackEnabled, ")");
    }
}

