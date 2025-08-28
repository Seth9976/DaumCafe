package com.bumptech.glide;

public class Registry.NoResultEncoderAvailableException extends Registry.MissingComponentException {
    public Registry.NoResultEncoderAvailableException(Class class0) {
        super("Failed to find result encoder for resource class: " + class0 + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
    }
}

