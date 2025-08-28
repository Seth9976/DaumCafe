package androidx.activity.compose;

import U7.p;
import androidx.activity.G;
import androidx.activity.d;
import kotlinx.coroutines.V;
import kotlinx.coroutines.channels.r;

public final class k extends G {
    public V a;
    public p b;
    public OnBackInstance c;

    public k(boolean z, V v0, p p0) {
        super(z);
        this.a = v0;
        this.b = p0;
    }

    public final p getCurrentOnBack() {
        return this.b;
    }

    public final V getOnBackScope() {
        return this.a;
    }

    @Override  // androidx.activity.G
    public void handleOnBackCancelled() {
        super.handleOnBackCancelled();
        OnBackInstance onBackInstance0 = this.c;
        if(onBackInstance0 != null) {
            onBackInstance0.cancel();
        }
        OnBackInstance onBackInstance1 = this.c;
        if(onBackInstance1 != null) {
            onBackInstance1.setPredictiveBack(false);
        }
    }

    @Override  // androidx.activity.G
    public void handleOnBackPressed() {
        OnBackInstance onBackInstance0 = this.c;
        if(onBackInstance0 != null && !onBackInstance0.isPredictiveBack()) {
            onBackInstance0.cancel();
            this.c = null;
        }
        if(this.c == null) {
            this.c = new OnBackInstance(this.a, false, this.b, this);
        }
        OnBackInstance onBackInstance1 = this.c;
        if(onBackInstance1 != null) {
            onBackInstance1.close();
        }
        OnBackInstance onBackInstance2 = this.c;
        if(onBackInstance2 != null) {
            onBackInstance2.setPredictiveBack(false);
        }
    }

    @Override  // androidx.activity.G
    public void handleOnBackProgressed(d d0) {
        super.handleOnBackProgressed(d0);
        OnBackInstance onBackInstance0 = this.c;
        if(onBackInstance0 != null) {
            r.box-impl(onBackInstance0.send-JP2dKIU(d0));
        }
    }

    @Override  // androidx.activity.G
    public void handleOnBackStarted(d d0) {
        super.handleOnBackStarted(d0);
        OnBackInstance onBackInstance0 = this.c;
        if(onBackInstance0 != null) {
            onBackInstance0.cancel();
        }
        if(this.isEnabled()) {
            this.c = new OnBackInstance(this.a, true, this.b, this);
        }
    }

    public final void setCurrentOnBack(p p0) {
        this.b = p0;
    }

    public final void setIsEnabled(boolean z) {
        if(!z && this.isEnabled()) {
            OnBackInstance onBackInstance0 = this.c;
            if(onBackInstance0 != null) {
                onBackInstance0.cancel();
            }
        }
        this.setEnabled(z);
    }

    public final void setOnBackScope(V v0) {
        this.a = v0;
    }
}

