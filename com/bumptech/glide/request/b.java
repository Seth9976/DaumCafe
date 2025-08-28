package com.bumptech.glide.request;

public final class b implements e, f {
    public final Object a;
    public final f b;
    public volatile e c;
    public volatile e d;
    public RequestCoordinator.RequestState e;
    public RequestCoordinator.RequestState f;

    public b(Object object0, f f0) {
        super();
        this.e = RequestCoordinator.RequestState.CLEARED;
        this.f = RequestCoordinator.RequestState.CLEARED;
        this.a = object0;
        this.b = f0;
    }

    @Override  // com.bumptech.glide.request.e
    public void begin() {
        Object object0 = this.a;
        __monitor_enter(object0);
        try {
            RequestCoordinator.RequestState requestCoordinator$RequestState0 = RequestCoordinator.RequestState.RUNNING;
            if(this.e != requestCoordinator$RequestState0) {
                this.e = requestCoordinator$RequestState0;
                this.c.begin();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override  // com.bumptech.glide.request.f
    public boolean canNotifyCleared(e e0) {
        boolean z = true;
        Object object0 = this.a;
        __monitor_enter(object0);
        try {
            if(this.b != null && !this.b.canNotifyCleared(this) || !e0.equals(this.c)) {
                z = false;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return z;
    }

    @Override  // com.bumptech.glide.request.f
    public boolean canNotifyStatusChanged(e e0) {
        boolean z = true;
        Object object0 = this.a;
        __monitor_enter(object0);
        try {
            if(this.b != null && !this.b.canNotifyStatusChanged(this) || !(this.e == RequestCoordinator.RequestState.FAILED ? e0.equals(this.d) && (this.f == RequestCoordinator.RequestState.SUCCESS || this.f == RequestCoordinator.RequestState.FAILED) : e0.equals(this.c))) {
                z = false;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return z;
    }

    @Override  // com.bumptech.glide.request.f
    public boolean canSetImage(e e0) {
        boolean z;
        Object object0 = this.a;
        __monitor_enter(object0);
        try {
            z = this.b == null || this.b.canSetImage(this);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return z;
    }

    @Override  // com.bumptech.glide.request.e
    public void clear() {
        Object object0 = this.a;
        __monitor_enter(object0);
        try {
            RequestCoordinator.RequestState requestCoordinator$RequestState0 = RequestCoordinator.RequestState.CLEARED;
            this.e = requestCoordinator$RequestState0;
            this.c.clear();
            if(this.f != requestCoordinator$RequestState0) {
                this.f = requestCoordinator$RequestState0;
                this.d.clear();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override  // com.bumptech.glide.request.f
    public f getRoot() {
        f f1;
        Object object0 = this.a;
        __monitor_enter(object0);
        try {
            f f0 = this.b;
            f1 = f0 == null ? this : f0.getRoot();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return f1;
    }

    @Override  // com.bumptech.glide.request.f, com.bumptech.glide.request.e
    public boolean isAnyResourceSet() {
        boolean z;
        Object object0 = this.a;
        __monitor_enter(object0);
        try {
            z = this.c.isAnyResourceSet() || this.d.isAnyResourceSet();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return z;
    }

    @Override  // com.bumptech.glide.request.e
    public boolean isCleared() {
        __monitor_enter(this.a);
        __monitor_exit(this.a);
        return this.e == RequestCoordinator.RequestState.CLEARED && this.f == RequestCoordinator.RequestState.CLEARED;
    }

    @Override  // com.bumptech.glide.request.e
    public boolean isComplete() {
        __monitor_enter(this.a);
        __monitor_exit(this.a);
        return this.e == RequestCoordinator.RequestState.SUCCESS || this.f == RequestCoordinator.RequestState.SUCCESS;
    }

    // 去混淆评级： 低(30)
    @Override  // com.bumptech.glide.request.e
    public boolean isEquivalentTo(e e0) {
        return e0 instanceof b && this.c.isEquivalentTo(((b)e0).c) && this.d.isEquivalentTo(((b)e0).d);
    }

    @Override  // com.bumptech.glide.request.e
    public boolean isRunning() {
        __monitor_enter(this.a);
        __monitor_exit(this.a);
        return this.e == RequestCoordinator.RequestState.RUNNING || this.f == RequestCoordinator.RequestState.RUNNING;
    }

    @Override  // com.bumptech.glide.request.f
    public void onRequestFailed(e e0) {
        Object object0 = this.a;
        __monitor_enter(object0);
        try {
            if(!e0.equals(this.d)) {
                this.e = RequestCoordinator.RequestState.FAILED;
                RequestCoordinator.RequestState requestCoordinator$RequestState0 = RequestCoordinator.RequestState.RUNNING;
                if(this.f != requestCoordinator$RequestState0) {
                    this.f = requestCoordinator$RequestState0;
                    this.d.begin();
                }
                goto label_8;
            }
            goto label_10;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_8:
        __monitor_exit(object0);
        return;
    label_10:
        this.f = RequestCoordinator.RequestState.FAILED;
        f f0 = this.b;
        if(f0 != null) {
            try {
                f0.onRequestFailed(this);
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
        }
        __monitor_exit(object0);
    }

    @Override  // com.bumptech.glide.request.f
    public void onRequestSuccess(e e0) {
        Object object0 = this.a;
        __monitor_enter(object0);
        try {
            if(e0.equals(this.c)) {
                this.e = RequestCoordinator.RequestState.SUCCESS;
            }
            else if(e0.equals(this.d)) {
                this.f = RequestCoordinator.RequestState.SUCCESS;
            }
            f f0 = this.b;
            if(f0 != null) {
                f0.onRequestSuccess(this);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override  // com.bumptech.glide.request.e
    public void pause() {
        Object object0 = this.a;
        __monitor_enter(object0);
        try {
            RequestCoordinator.RequestState requestCoordinator$RequestState0 = RequestCoordinator.RequestState.RUNNING;
            if(this.e == requestCoordinator$RequestState0) {
                this.e = RequestCoordinator.RequestState.PAUSED;
                this.c.pause();
            }
            if(this.f == requestCoordinator$RequestState0) {
                this.f = RequestCoordinator.RequestState.PAUSED;
                this.d.pause();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public void setRequests(e e0, e e1) {
        this.c = e0;
        this.d = e1;
    }
}

