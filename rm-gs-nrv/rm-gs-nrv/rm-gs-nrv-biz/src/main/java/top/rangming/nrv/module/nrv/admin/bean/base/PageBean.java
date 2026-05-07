package top.rangming.nrv.module.nrv.admin.bean.base;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.Data;

import java.io.Serializable;

@Data
public class PageBean<T> implements Serializable {

    private String column;          // 排序字段
    private Boolean desc = true;    // 是否降序
    private Integer pageIndex;      // 当前页
    private Integer rowsSize;       // 每页条数
    private Integer exportSize = 3000;
    private Integer exportPage = 1;
}