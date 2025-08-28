package com.google.gson.internal;

public final class l implements F {
    public final Class a;

    public l(Class class0) {
        super();
        this.a = class0;
    }

    @Override  // com.google.gson.internal.F
    public Object construct() {
        Class class0;
        try {
            class0 = this.a;
            return U.INSTANCE.newInstance(class0);
        }
        catch(Exception exception0) {
            throw new RuntimeException("Unable to create instance of " + class0 + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", exception0);
        }
    }
}

