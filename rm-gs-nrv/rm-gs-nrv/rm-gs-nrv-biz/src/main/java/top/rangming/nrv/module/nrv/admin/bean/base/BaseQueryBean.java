package top.rangming.nrv.module.nrv.admin.bean.base;

import lombok.Data;

import java.io.Serializable;

@Data
public class BaseQueryBean extends PageBean implements Serializable {

    /** 默认地址，从全局配置中获取 */
    private String address;

    /** 行政区划编码 */
    private String distractCodes;

    /** 公司 ID（为 "0" 或空格时无效） */
    private String companyId;

    /** 公司名称 */
    private String companyName;

    /** 敏感数据是否加密标识 */
    private Integer sensitiveDataEncryption;

    /** 业务类别 */
    private String businessCategory;

    /**
     * 自定义设置公司 ID，过滤掉无效值
     */
    public void setCompanyId(String companyId) {
        if (!"0".equals(companyId) && !" ".equals(companyId)) {
            this.companyId = companyId;
        }
    }

    /**
     * 过滤 companyId：如果为 "0" 或空格，则置为 null
     */
    public static <T extends BaseQueryBean> void filterCompanyId(T item) {
        if ("0".equals(item.getCompanyId()) || " ".equals(item.getCompanyId())) {
            item.setCompanyId(null);
        }
    }
}
