package top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo;

import lombok.Data;
import java.util.List;

@Data
public class StadBaseDriverInfoRespVO {
    private DriverData driver;
    private List<NameValue> sex;
    private List<NameValue> taxi;
    private AgeData age;

    @Data
    public static class DriverData {
        private List<Integer> data;
        private List<String> xData;
    }

    @Data
    public static class NameValue {
        private String name;
        private String value;

        public NameValue() {}

        public NameValue(String name, String value) {
            this.name = name;
            this.value = value;
        }
    }

    @Data
    public static class AgeData {
        private List<AgeDetail> data;
        private Integer maxCount;
    }

    @Data
    public static class AgeDetail {
        private String name;
        private List<Integer> value;
    }
}
