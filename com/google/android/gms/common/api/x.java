package com.google.android.gms.common.api;

public abstract class x implements w {
    public x() {
        super();
    }

    public abstract void onFailure(Status arg1);

    @Override  // com.google.android.gms.common.api.w
    public final void onResult(v v0) {
        Status status0 = v0.getStatus();
        if(status0.isSuccess()) {
            this.onSuccess(v0);
            return;
        }
        this.onFailure(status0);
    }

    public abstract void onSuccess(v arg1);
}

