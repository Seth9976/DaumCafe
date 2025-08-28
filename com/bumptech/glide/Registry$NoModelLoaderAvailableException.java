package com.bumptech.glide;

import java.util.List;

public class Registry.NoModelLoaderAvailableException extends Registry.MissingComponentException {
    public Registry.NoModelLoaderAvailableException(Class class0, Class class1) {
        super("Failed to find any ModelLoaders for model: " + class0 + " and data: " + class1);
    }

    public Registry.NoModelLoaderAvailableException(Object object0) {
        super("Failed to find any ModelLoaders registered for model class: " + object0.getClass());
    }

    public Registry.NoModelLoaderAvailableException(Object object0, List list0) {
        super("Found ModelLoaders for model class: " + list0 + ", but none that handle this specific model instance: " + object0);
    }
}

