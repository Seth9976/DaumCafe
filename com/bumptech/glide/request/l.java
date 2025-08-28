package com.bumptech.glide.request;

public final class l implements e, f {
    public final f a;
    public final Object b;
    public volatile e c;
    public volatile e d;
    public RequestCoordinator.RequestState e;
    public RequestCoordinator.RequestState f;
    public boolean g;

    public l(Object object0, f f0) {
        super();
        this.e = RequestCoordinator.RequestState.CLEARED;
        this.f = RequestCoordinator.RequestState.CLEARED;
        this.b = object0;
        this.a = f0;
    }

    @Override  // com.bumptech.glide.request.e
    public void begin() {
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            this.g = true;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        try {
            if(this.e != RequestCoordinator.RequestState.SUCCESS) {
                RequestCoordinator.RequestState requestCoordinator$RequestState0 = RequestCoordinator.RequestState.RUNNING;
                if(this.f != requestCoordinator$RequestState0) {
                    this.f = requestCoordinator$RequestState0;
                    this.d.begin();
                }
            }
            if(this.g) {
                RequestCoordinator.RequestState requestCoordinator$RequestState1 = RequestCoordinator.RequestState.RUNNING;
                if(this.e != requestCoordinator$RequestState1) {
                    this.e = requestCoordinator$RequestState1;
                    this.c.begin();
                }
            }
            goto label_17;
        }
        catch(Throwable throwable1) {
        }
        try {
            this.g = false;
            throw throwable1;
        label_17:
            this.g = false;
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
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            if(this.a != null && !this.a.canNotifyCleared(this) || !e0.equals(this.c) || this.e == RequestCoordinator.RequestState.PAUSED) {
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
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            if(this.a != null && !this.a.canNotifyStatusChanged(this) || !e0.equals(this.c) || this.isAnyResourceSet()) {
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
        boolean z = true;
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            if(this.a != null && !this.a.canSetImage(this) || !e0.equals(this.c) && this.e == RequestCoordinator.RequestState.SUCCESS) {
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

    @Override  // com.bumptech.glide.request.e
    public void clear() {
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            this.g = false;
            this.e = RequestCoordinator.RequestState.CLEARED;
            this.f = RequestCoordinator.RequestState.CLEARED;
            this.d.clear();
            this.c.clear();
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
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            f f0 = this.a;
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
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            z = this.d.isAnyResourceSet() || this.c.isAnyResourceSet();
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
        __monitor_enter(this.b);
        __monitor_exit(this.b);
        return this.e == RequestCoordinator.RequestState.CLEARED;
    }

    @Override  // com.bumptech.glide.request.e
    public boolean isComplete() {
        __monitor_enter(this.b);
        __monitor_exit(this.b);
        return this.e == RequestCoordinator.RequestState.SUCCESS;
    }

    @Override  // com.bumptech.glide.request.e
    public boolean isEquivalentTo(e e0) {
        if(e0 instanceof l) {
            if(this.c == null) {
                if(((l)e0).c == null) {
                    return this.d == null ? ((l)e0).d == null : this.d.isEquivalentTo(((l)e0).d);
                }
            }
            else if(this.c.isEquivalentTo(((l)e0).c)) {
                return this.d == null ? ((l)e0).d == null : this.d.isEquivalentTo(((l)e0).d);
            }
        }
        return false;
    }

    @Override  // com.bumptech.glide.request.e
    public boolean isRunning() {
        __monitor_enter(this.b);
        __monitor_exit(this.b);
        return this.e == RequestCoordinator.RequestState.RUNNING;
    }

    @Override  // com.bumptech.glide.request.f
    public void onRequestFailed(e e0) {
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            if(!e0.equals(this.c)) {
                this.f = RequestCoordinator.RequestState.FAILED;
                goto label_4;
            }
            goto label_6;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_4:
        __monitor_exit(object0);
        return;
    label_6:
        this.e = RequestCoordinator.RequestState.FAILED;
        f f0 = this.a;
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
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            if(!e0.equals(this.d)) {
                this.e = RequestCoordinator.RequestState.SUCCESS;
                f f0 = this.a;
                if(f0 != null) {
                    f0.onRequestSuccess(this);
                }
                if(!this.f.isComplete()) {
                    this.d.clear();
                }
                goto label_9;
            }
            goto label_11;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_9:
        __monitor_exit(object0);
        return;
        try {
        label_11:
            this.f = RequestCoordinator.RequestState.SUCCESS;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override  // com.bumptech.glide.request.e
    public void pause() {
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            if(!this.f.isComplete()) {
                this.f = RequestCoordinator.RequestState.PAUSED;
                this.d.pause();
            }
            if(!this.e.isComplete()) {
                this.e = RequestCoordinator.RequestState.PAUSED;
                this.c.pause();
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

