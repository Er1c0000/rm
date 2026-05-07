package top.rangming.nrv.module.nrv.admin.dto.ops;

import top.rangming.nrv.module.nrv.admin.dto.BaseDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Data
public class WarnNoLicenseRankDTO extends BaseDTO {

    private Long warnTimeStart;
    private Integer type;
    private Integer limit;

}
