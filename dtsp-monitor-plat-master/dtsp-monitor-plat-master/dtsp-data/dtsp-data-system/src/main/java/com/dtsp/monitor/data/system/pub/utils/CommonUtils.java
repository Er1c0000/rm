package com.dtsp.monitor.data.system.pub.utils;

import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.data.system.pub.domain.DtSchoolChg;
import com.dtsp.monitor.data.system.pub.domain.DtSchoolChgbasedata;
import com.dtsp.monitor.data.system.pub.enums.Chgtypes;
import com.dtsp.monitor.data.system.pub.enums.SourcesType;

import java.time.LocalDateTime;
import java.util.Set;

public class CommonUtils {

    public static void collectChgData(Set<ChgData> origin,
                                      Set<ChgData> updata,
                                      String source,
                                      String oldValue,
                                      String newValue,
                                      Integer datatype) {
        ChgData org = new ChgData(source, oldValue, datatype);
        ChgData up = new ChgData(source, newValue, datatype);
        origin.add(org);
        updata.add(up);
    }

    public static DtSchoolChgbasedata initChgData(String inscode,String basecode, Chgtypes chgtype, Set<ChgData> origin, Set<ChgData> updata) {
        DtSchoolChgbasedata data = new DtSchoolChgbasedata();
        data.setInscode(inscode);
        data.setChgtype(chgtype.getCode());
        data.setBasecode(basecode);
        data.setChgTime(LocalDateTime.now());
        data.setOldData(JSONObject.toJSONString(origin));
        data.setNewData(JSONObject.toJSONString(updata));
        data.setSourcesType(SourcesType.JISHI.getCode());
        data.setUpdateBy("sys");
        return data;
    }

}
