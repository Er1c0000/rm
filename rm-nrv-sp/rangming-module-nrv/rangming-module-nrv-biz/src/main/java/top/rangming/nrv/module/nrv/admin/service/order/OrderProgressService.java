package top.rangming.nrv.module.nrv.admin.service.order;

public interface OrderProgressService {
    Long getOrderProgressNum(String licenseId);

    String getLicenseIdByPlateNo(String plateNo);

    String getPlateNoByLicenseId(String licenseId);
}
