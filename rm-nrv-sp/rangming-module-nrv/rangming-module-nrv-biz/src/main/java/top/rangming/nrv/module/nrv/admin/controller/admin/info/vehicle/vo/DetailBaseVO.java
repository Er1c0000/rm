package top.rangming.nrv.module.nrv.admin.controller.admin.info.vehicle.vo;

import lombok.Data;

/**
 * 基础信息VO
 *
 * @author adminRm01
 */

@Data
public class DetailBaseVO {

    private String companyName;
    private String companyNameAlias;
    private String vehicleNo;

    private String plateColor;
    private Integer seats;

    private String brand;
    private String model;

    private String vehicleType;
    private String ownerName;

    private String vehicleColor;
    private String engineId;

    private String vin;

    private Long certifyDateA;

    private String fuelType;

    private String engineDisplace;

    private String photoId;

    private String certificate;

    private String transAgency;


    private Integer address;


    private String transArea;

    private Long transDateStart;

    private Long transDateStop;

    private Long certifyDateB;

    private String fixState;

    private Long nextFixDate;

    private String checkState;

    private String feePrintId;

    private String gpsBrand;

    private String gpsModel;

    private String gpsImei;

    private Long gpsInstallDate;

    private Long registerDate;

    private Integer commercialType;

    private String fareType;

    private Integer state;



}