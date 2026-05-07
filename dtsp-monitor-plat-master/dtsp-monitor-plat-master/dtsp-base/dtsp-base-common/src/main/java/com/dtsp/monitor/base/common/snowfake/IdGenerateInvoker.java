package com.dtsp.monitor.base.common.snowfake;

import java.io.Serializable;

public interface IdGenerateInvoker {
    Serializable nextId();
}
