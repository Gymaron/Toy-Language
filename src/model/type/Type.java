package model.type;

import model.value.Value;

public interface Type {
    Value getDefault();
    Type deepCopy();
}
