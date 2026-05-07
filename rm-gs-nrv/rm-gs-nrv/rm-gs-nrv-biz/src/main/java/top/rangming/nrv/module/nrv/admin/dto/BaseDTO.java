package top.rangming.nrv.module.nrv.admin.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.io.Serializable;

@Data
public class BaseDTO implements Serializable {
    private String address;
    private String distractCodes;
}