package ru.oxelen.youtrackapi.client;

import ru.oxelen.youtrackapi.specification.Specifications;

public abstract class BaseClient {
    protected Specifications specs;

    protected BaseClient(Specifications specs) {
        this.specs = specs;
    }
}
