package top.rangming.nrv.module.nrv.admin.dal.dataobject.adl;
import lombok.Data;

@Data
public class DriverVehicleDO {

    private String plateNo;

    private String bodyColor;

    private String brand;

    private String fuelType;

    private String name;

    private String phone;

    private String idcardNo;

    private String companyName;

    private Long orderNumber;

    // 车照
    private String photoUrl;

    // 证件照
    private String portraitPhotoUrl;

}
